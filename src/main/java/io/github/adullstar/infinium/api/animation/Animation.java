package io.github.adullstar.infinium.api.animation;

import co.aikar.taskchain.TaskChain;
import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.game.player.InfiniumPlayer;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Animation {

    public enum AnimationType {ANIMATION, TITLE};


    public static void initImageTo(Player player) {
        TaskChain<Object> chain = InfiniumSMP.getInstance().newChain();
        List<Character> animationList = getFramesCharsIntegers(0, 79);
        animationList.forEach(chara -> chain.delay(80, TimeUnit.MILLISECONDS).sync(() ->
                player.showTitle(Title.title(ChatFormatter.component(chara + ""), ChatFormatter.component(" "), Title.Times.times(Duration.ZERO, Duration.ofMillis(2500), Duration.ZERO)))));
        chain.sync(TaskChain::abort).execute();
    }


    protected static TaskChain<Object> chainTask = null;

    public static void initImage(List<Player> players) {
        if(chainTask != null) {
            chainTask.abortChain();
            chainTask = null;
        }
        TaskChain<Object> chain = InfiniumSMP.getInstance().newChain();
        List<Character> animationList = getFramesCharsIntegers(0, 79);
        animationList.forEach(chara -> chain.delay(80, TimeUnit.MILLISECONDS).sync(() -> players.forEach(pl ->
                pl.showTitle(Title.title(ChatFormatter.component(chara + ""), ChatFormatter.component(" "), Title.Times.times(Duration.ZERO, Duration.ofMillis(2500), Duration.ZERO)))))); // 50 ticks

        chain.sync(TaskChain::abort).execute(() -> Bukkit.getScheduler().runTask(InfiniumSMP.getInstance() ,() -> chainTask = null));
        chainTask = chain;
    }




    private static final HashMap<Player, BukkitTask> activateTasks = new HashMap<>();
    protected static Integer titleID = null;
    protected static String[] title = {"I", "n", "f", "i", "n", "i", "u", "m", " ", "S", "M", "P"};

    public static void initTitleTo(Player p, Player died) {
        final int[] i = {0};
        if(activateTasks.containsKey(p)){
            activateTasks.get(p).cancel();
            activateTasks.remove(p);
        }
        BukkitTask run = new BukkitRunnable() {
            @Override
            public void run() {
                Title sender = Title.title(ChatFormatter.miniMessage("<gradient:#C90DEE:#8EEFDE>title</gradient>".replaceAll("title", getTitle(i[0]))),
                        ChatFormatter.miniMessage("<gradient:gray:black:dark_gray> ¡%player% cessit infinitum inanis! </gradient>".replaceAll("%player%", died.getName())), Title.Times.times(Duration.ZERO,Duration.ofSeconds(2),Duration.ZERO));
                p.showTitle(sender);

                if(i[0] == title.length) {
                    this.cancel();
                    activateTasks.remove(p);
                }
                i[0]++;
            }
        }.runTaskTimer(InfiniumSMP.getInstance(), 0L, 5L);
        activateTasks.put(p, run);
    }


    public static void initTitle(List<Player> players, Player died) {
        final int[] i = {0};
        if(titleID != null) {
            Bukkit.getScheduler().cancelTask(titleID);
            titleID = null;
        }

        titleID = Bukkit.getScheduler().scheduleSyncRepeatingTask(InfiniumSMP.getInstance(), () -> {
            Title sender = Title.title(ChatFormatter.miniMessage("<gradient:#C90DEE:#8EEFDE>title</gradient>".replaceAll("title", getTitle(i[0]))),
                    ChatFormatter.miniMessage("<gradient:gray:black:dark_gray> ¡%player% cessit infinitum inanis! </gradient>".replaceAll("%player%", died.getName())), Title.Times.times(Duration.ZERO,Duration.ofSeconds(2),Duration.ZERO));
            for (Player player : players) player.showTitle(sender);

            if(i[0] == title.length) {
                Bukkit.getScheduler().cancelTask(titleID);
            }
            i[0]++;

        }, 0L, 12L);
    }



    public static String getTitle(int i) {
        StringBuilder builder = new StringBuilder();
        for(int c = 0; c < i; c++) {
            builder.append(title[c]);
        }
        return builder.toString();
    }




    public static void initAnimation(Player died){
        List<Player> titleList = new ArrayList<>();
        List<Player> imageList = new ArrayList<>();
        Bukkit.getOnlinePlayers().forEach(player -> {
            InfiniumPlayer infiniumPlayer = InfiniumPlayer.getPlayer(player);
            if (infiniumPlayer.getPlayerData().getAnimationType().equals(AnimationType.ANIMATION)) imageList.add(player);
            else titleList.add(player);
        });
        if(!titleList.isEmpty()) Animation.initTitle(titleList, died);

        if(!imageList.isEmpty()) Animation.initImage(imageList);

    }

    public static List<Character> getFramesCharsIntegers(int from, int until) {
        List<Character> chars = new ArrayList<>();

        while (from <= until)
            chars.add(unescapeString(String.format("\\uE%03d", from++)).charAt(0));

        return chars;
    }


    /**
     * From
     * https://stackoverflow.com/questions/3537706/how-to-unescape-a-java-string-literal-in-java
     *
     */
    private static String unescapeString(String oldstr) {

        /*
         * In contrast to fixing Java's broken regex charclasses, this one need be no
         * bigger, as unescaping shrinks the string here, where in the other one, it
         * grows it.
         */

        StringBuffer newstr = new StringBuffer(oldstr.length());

        boolean saw_backslash = false;

        for (int i = 0; i < oldstr.length(); i++) {
            int cp = oldstr.codePointAt(i);
            if (oldstr.codePointAt(i) > Character.MAX_VALUE) {
                i++; /**** WE HATES UTF-16! WE HATES IT FOREVERSES!!! ****/
            }

            if (!saw_backslash) {
                if (cp == '\\') {
                    saw_backslash = true;
                } else {
                    newstr.append(Character.toChars(cp));
                }
                continue; /* switch  \*/
            }

            if (cp == '\\') {
                saw_backslash = false;
                newstr.append('\\');
                newstr.append('\\');
                continue; /* switch */
            }

            switch (cp) {

                case 'r':
                    newstr.append('\r');
                    break; /* switch */

                case 'n':
                    newstr.append('\n');
                    break; /* switch */

                case 'f':
                    newstr.append('\f');
                    break; /* switch */

                /* PASS a \b THROUGH!! */
                case 'b':
                    newstr.append("\\b");
                    break; /* switch */

                case 't':
                    newstr.append('\t');
                    break; /* switch */

                case 'a':
                    newstr.append('\007');
                    break; /* switch */

                case 'e':
                    newstr.append('\033');
                    break; /* switch */

                /*
                 * A "control" character is what you getStatLevelPercentaje when you xor its codepoint with
                 * '@'==64. This only makes sense for ASCII, and may not yield a "control"
                 * character after all.
                 *
                 * Strange but true: "\c{" is ";", "\c}" is "=", etc.
                 */
                case 'c': {
                    if (++i == oldstr.length()) {
                        die("trailing \\c");
                    }
                    cp = oldstr.codePointAt(i);
                    /*
                     * don't need to grok surrogates, as next line blows them up
                     */
                    if (cp > 0x7f) {
                        die("expected ASCII after \\c");
                    }
                    newstr.append(Character.toChars(cp ^ 64));
                    break; /* switch */
                }

                case '8':
                case '9':
                    die("illegal octal digit");
                    /* NOTREACHED */

                    /*
                     * may be 0 to 2 octal digits following this one so back up one for fallthrough
                     * to next case; unread this digit and fall through to next case.
                     */
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                    --i;
                    /* FALLTHROUGH */

                    /*
                     * Can have 0, 1, or 2 octal digits following a 0 this permits larger values
                     * than octal 377, up to octal 777.
                     */
                case '0': {
                    if (i + 1 == oldstr.length()) {
                        /* found \0 at end of string */
                        newstr.append(Character.toChars(0));
                        break; /* switch */
                    }
                    i++;
                    int digits = 0;
                    int j;
                    for (j = 0; j <= 2; j++) {
                        if (i + j == oldstr.length()) {
                            break; /* for */
                        }
                        /* safe because will unread surrogate */
                        int ch = oldstr.charAt(i + j);
                        if (ch < '0' || ch > '7') {
                            break; /* for */
                        }
                        digits++;
                    }
                    if (digits == 0) {
                        --i;
                        newstr.append('\0');
                        break; /* switch */
                    }
                    int value = 0;
                    try {
                        value = Integer.parseInt(oldstr.substring(i, i + digits), 8);
                    } catch (NumberFormatException nfe) {
                        die("invalid octal value for \\0 escape");
                    }
                    newstr.append(Character.toChars(value));
                    i += digits - 1;
                    break; /* switch */
                } /* end case '0' */

                case 'x': {
                    if (i + 2 > oldstr.length()) {
                        die("string too short for \\x escape");
                    }
                    i++;
                    boolean saw_brace = false;
                    if (oldstr.charAt(i) == '{') {
                        /* ^^^^^^ ok to ignore surrogates here */
                        i++;
                        saw_brace = true;
                    }
                    int j;
                    for (j = 0; j < 8; j++) {

                        if (!saw_brace && j == 2) {
                            break; /* for */
                        }

                        /*
                         * ASCII test also catches surrogates
                         */
                        int ch = oldstr.charAt(i + j);
                        if (ch > 127) {
                            die("illegal non-ASCII hex digit in \\x escape");
                        }

                        if (saw_brace && ch == '}') {
                            break;
                            /* for */ }

                        if (!((ch >= '0' && ch <= '9') || (ch >= 'a' && ch <= 'f') || (ch >= 'A' && ch <= 'F'))) {
                            die(String.format("illegal hex digit #%d '%c' in \\x", ch, ch));
                        }

                    }
                    if (j == 0) {
                        die("empty braces in \\x{} escape");
                    }
                    int value = 0;
                    try {
                        value = Integer.parseInt(oldstr.substring(i, i + j), 16);
                    } catch (NumberFormatException nfe) {
                        die("invalid hex value for \\x escape");
                    }
                    newstr.append(Character.toChars(value));
                    if (saw_brace) {
                        j++;
                    }
                    i += j - 1;
                    break; /* switch */
                }

                case 'u': {
                    if (i + 4 > oldstr.length()) {
                        die("string too short for \\u escape");
                    }
                    i++;
                    int j;
                    for (j = 0; j < 4; j++) {
                        /* this also handles the surrogate issue */
                        if (oldstr.charAt(i + j) > 127) {
                            die("illegal non-ASCII hex digit in \\u escape");
                        }
                    }
                    int value = 0;
                    try {
                        value = Integer.parseInt(oldstr.substring(i, i + j), 16);
                    } catch (NumberFormatException nfe) {
                        die("invalid hex value for \\u escape");
                    }
                    newstr.append(Character.toChars(value));
                    i += j - 1;
                    break; /* switch */
                }

                case 'U': {
                    if (i + 8 > oldstr.length()) {
                        die("string too short for \\U escape");
                    }
                    i++;
                    int j;
                    for (j = 0; j < 8; j++) {
                        /* this also handles the surrogate issue */
                        if (oldstr.charAt(i + j) > 127) {
                            die("illegal non-ASCII hex digit in \\U escape");
                        }
                    }
                    int value = 0;
                    try {
                        value = Integer.parseInt(oldstr.substring(i, i + j), 16);
                    } catch (NumberFormatException nfe) {
                        die("invalid hex value for \\U escape");
                    }
                    newstr.append(Character.toChars(value));
                    i += j - 1;
                    break; /* switch */
                }

                default:
                    newstr.append('\\');
                    newstr.append(Character.toChars(cp));
                    /*
                     * say(String.format( "DEFAULT unrecognized escape %c passed through", cp));
                     */
                    break; /* switch */

            }
            saw_backslash = false;
        }

        /* weird to leave one at the end */
        if (saw_backslash) {
            newstr.append('\\');
        }

        return newstr.toString();
    }

    /**
     * Private util to crash with a useful message.
     *
     * @param foa String to be printed in the exception
     */
    private static final void die(String foa) {
        throw new IllegalArgumentException(foa);
    }
}
