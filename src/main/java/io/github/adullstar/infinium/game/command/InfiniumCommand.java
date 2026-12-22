package io.github.adullstar.infinium.game.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandCompletion;
import co.aikar.commands.annotation.Subcommand;
import co.aikar.commands.annotation.Syntax;
import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.animation.Animation;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.game.player.InfiniumPlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@CommandAlias("infinium")
public class InfiniumCommand extends BaseCommand {


    @Subcommand("dia")
    public void getDay(CommandSender sender) {
        int day = InfiniumSMP.getInstance().getDataManager().getGameData().getDay();
        sender.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component("&eEl dia es: &b&l" + day + "&e.")));
    }


    @Subcommand("animation")
    @CommandCompletion("animation|title")
    @Syntax("&c&lError! &7Usa /infinium animation <Tipo de Animacion>.")
    public void selectAnimationType(Player sender, String type) {
        switch (type.toLowerCase()) {
            case "image", "img", "imagen", "animation" -> {
                InfiniumPlayer infiniumPlayer = InfiniumPlayer.getPlayer(sender);
                infiniumPlayer.getPlayerData().setAnimationType(Animation.AnimationType.ANIMATION);
                sender.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component("&7Has cambiado tu tipo de animacion a: &6&lImagen")));
            }

            case "text", "title" -> {
                InfiniumPlayer infiniumPlayer = InfiniumPlayer.getPlayer(sender);
                infiniumPlayer.getPlayerData().setAnimationType(Animation.AnimationType.TITLE);
                sender.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component("&7Has cambiado tu tipo de animacion a: &6&lTitulo")));
            }

            //default -> sender.sendMessage(invalidCommand);
        }
    }
}
