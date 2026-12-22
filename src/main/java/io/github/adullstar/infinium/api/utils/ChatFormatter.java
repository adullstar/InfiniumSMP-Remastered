package io.github.adullstar.infinium.api.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentIteratorType;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatFormatter {

    public static void debug(String message) {
        Bukkit.broadcast(ChatFormatter.component(message));
    }

    public static Component name = component("&8&l[&6&lInfinium &5&lSMP&8&l] ");
    public static Component prefix = component("&8&l[&6&lInfinium &5&lSMP&8&l]&9 >> &f");

    public static final String SPECIAL_RUNE_COLOR = "#2CD4D4";
    public static final String DEATH_MESSAGE_COLOR = "#560464";
    public static final List<String> DEATH_COLOR_ANIMATION = List.of(
            "#710A10", "#CA101B", "#F20917", "#F12D74",
            "#CE36C9", "#BE0CCC", "#8C0EB0", "#5C1371"
    );


    public static String getLastCause(EntityDamageEvent event) {
        if (event == null) return "Desconocido";

        String cause = switch (event.getCause()) {
            case HOT_FLOOR -> "Bloque de magma";
            case STARVATION -> "Hambre";
            case CONTACT -> "Contacto";
            case CRAMMING -> "Aplastamiento por entidades";
            case CUSTOM -> "Custom";
            case DRAGON_BREATH -> "Aliento de dragón";
            case LAVA -> "Lava";
            case FIRE, FIRE_TICK -> "Fuego";
            case VOID -> "Vacío";
            case FALL -> "Caída";
            case FLY_INTO_WALL -> "Energía cinética";
            case WITHER -> "Wither";
            case POISON -> "Veneno";
            case SUFFOCATION -> "Asfixia";
            case THORNS -> "Espinas";
            case BLOCK_EXPLOSION, ENTITY_EXPLOSION -> "Explosión";
            case LIGHTNING -> "Rayo";
            case DROWNING -> "Ahogamiento";
            case SUICIDE -> "Suicidio";
            case FREEZE -> "Congelamiento";
            case PROJECTILE -> "Proyectil";
            case ENTITY_ATTACK, ENTITY_SWEEP_ATTACK -> "Entidad";
            default -> "Desconocido";
        };

        if (!(event instanceof EntityDamageByEntityEvent byEntity)) {
            return cause;
        }

        Entity damager = byEntity.getDamager();
        Entity responsible = getResponsibleEntity(damager);

        return switch (event.getCause()) {
            case PROJECTILE, ENTITY_EXPLOSION, ENTITY_ATTACK, ENTITY_SWEEP_ATTACK ->
                    cause + " &7[" + responsible.getName() + "&7]";
            default -> cause;
        };
    }

    private static Entity getResponsibleEntity(Entity damager) {
        if (damager instanceof Projectile projectile
                && projectile.getShooter() instanceof Entity shooter) {
            return shooter;
        }
        return damager;
    }
    public static String capitalizeWords(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        String modifiedInput = input.replace("_", " ");

        String[] words = modifiedInput.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                String capitalized = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
                result.append(capitalized).append(" ");
            }
        }

        return result.toString().trim();
    }

    public static String convertUnicode(String unicodeInput) {
        if (unicodeInput.startsWith("\\u")) unicodeInput = unicodeInput.substring(2);

        int unicodeValue = Integer.parseInt(unicodeInput, 16);

        char[] charArray = Character.toChars(unicodeValue);

        return new String(charArray);
    }

    public static String tinyCaps(String text) {
        final var styledText = new StringBuilder();
        for (var textChar : text.toCharArray()) {
            final var characterString = String.valueOf(textChar);
            styledText.append(formatMap.getOrDefault(textChar, characterString));
        }
        return styledText.toString();
    }

    private static final Map<Character, String> formatMap = createFormatMap();

    private static Map<Character, String> createFormatMap() {
        Map<Character, String> map = new HashMap<>();
        map.put('a', "ᴀ");
        map.put('b', "ʙ");
        map.put('c', "ᴄ");
        map.put('d', "ᴅ");
        map.put('e', "ᴇ");
        map.put('f', "ғ");
        map.put('g', "ɢ");
        map.put('h', "ʜ");
        map.put('i', "ɪ");
        map.put('j', "ᴊ");
        map.put('k', "ᴋ");
        map.put('l', "ʟ");
        map.put('m', "ᴍ");
        map.put('n', "ɴ");
        map.put('o', "ᴏ");
        map.put('p', "ᴘ");
        map.put('q', "ǫ");
        map.put('r', "ʀ");
        map.put('t', "ᴛ");
        map.put('u', "ᴜ");
        map.put('v', "ᴠ");
        map.put('w', "ᴡ");
        map.put('y', "ʏ");
        map.put('z', "ᴢ");
        return map;
    }

    public static String wrapHexCodes(String text) {
        Pattern pattern = Pattern.compile("<gradient:[^>]+>[^<]+</gradient>|#[0-9a-fA-F]{6}");
        Matcher matcher = pattern.matcher(text);

        HashSet<Object> wrappedHexCodes = new HashSet<>();
        while (matcher.find()) {
            String hexCode = matcher.group();

            if (hexCode.startsWith("<gradient:")) continue;
            if (wrappedHexCodes.contains(hexCode)) continue;

            String wrappedHex = "<" + hexCode + ">";
            text = text.replace(hexCode, wrappedHex);

            wrappedHexCodes.add(hexCode);
        }

        return text;
    }

    public static Component component(String text) {
        String newText = text;
        boolean italic = false;
        Matcher chatColorMatcher = Pattern.compile("&[0-9a-f]").matcher(newText);

        while (chatColorMatcher.find()) {
            char char1 = chatColorMatcher.group(0).charAt(1);
            newText = newText.replace(chatColorMatcher.group(0), getHex(char1));
        }

        Matcher hexMatcher = Pattern.compile("#([a-fA-F0-9]{6})((?:(?!#[a-fA-F0-9]{6})[\s\\S])*)").matcher(newText);

        TextComponent.@NotNull Builder component = Component.text();
        while (hexMatcher.find()) {
            var textGroup = hexMatcher.group(2);
            Matcher decorationMatcher = Pattern.compile("&([k-o]{1})((?:(?!&[k-o]{1})[\\s\\S])*)").matcher(textGroup);
            TextComponent.@NotNull Builder decorationComponent = Component.text();

            while (decorationMatcher.find()) {
                var decorationText = decorationMatcher.group(2);
                var decoration = getDecoration(decorationMatcher.group(1).charAt(0));

                if(decoration.equals(TextDecoration.ITALIC)) italic = !italic;

                decorationComponent.append(Component.text(decorationText).decorate(decoration));
            }
            if (Component.IS_NOT_EMPTY.test(decorationComponent.build())) {
                component.append(decorationComponent.color(TextColor.fromHexString("#"+hexMatcher.group(1))));
            } else {
                component.append(Component.text(textGroup).color(TextColor.fromHexString("#"+hexMatcher.group(1))));
            }
        }
        TextComponent fcomponent = component.build();
        return Component.IS_NOT_EMPTY.test(fcomponent) ? fcomponent.decoration(TextDecoration.ITALIC, italic) : Component.text(text).decoration(TextDecoration.ITALIC, italic);
    }



    private static TextDecoration getDecoration(char symbol) {
        return switch (symbol) {
            case 'l' -> TextDecoration.BOLD;
            case 'k' -> TextDecoration.OBFUSCATED;
            case 'm' -> TextDecoration.STRIKETHROUGH;
            case 'n' -> TextDecoration.UNDERLINED;
            case 'o' -> TextDecoration.ITALIC;
            default -> null;
        };
    }

    private static String getHex(char symbol) {
        return switch(symbol) {
            case '0' -> "#000000";
            case '1' -> "#0000AA";
            case '2' -> "#00AA00";
            case '3' -> "#00AAAA";
            case '4' -> "#AA0000";
            case '5' -> "#AA00AA";
            case '6' -> "#FFAA00";
            case '7' -> "#AAAAAA";
            case '8' -> "#555555";
            case '9' -> "#5555FF";
            case 'a' -> "#55FF55";
            case 'b' -> "#55FFFF";
            case 'c' -> "#FF5555";
            case 'd' -> "#FF55FF";
            case 'e' -> "#FFFF55";
            default -> "#FFFFFF";
        };
    }

    public static String deserialize(Component text) {
        String[] deserializedText = new String[1];
        deserializedText[0] = "";
        text.spliterator(ComponentIteratorType.DEPTH_FIRST).forEachRemaining(component -> {
            if (component instanceof TextComponent textComponent) {
                TextColor color = textComponent.color();

                if (color != null) {
                    deserializedText[0] += TextColor.fromHexString(color.asHexString()) + textComponent.content();
                } else if (Component.IS_NOT_EMPTY.test(textComponent)) {
                    deserializedText[0] += textComponent.content();
                }
            }
        });
        return deserializedText[0];
    }

    public static Component miniMessage(String message) {
        MiniMessage miniMessage = MiniMessage.miniMessage();
        return miniMessage.deserialize(message);
    }

}

