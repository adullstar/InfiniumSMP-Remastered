package io.github.adullstar.infinium.game.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandCompletion;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Subcommand;
import co.aikar.commands.annotation.Syntax;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.game.eclipse.EclipseManager;
import io.github.adullstar.infinium.game.item.CustomItems;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Locale;

@CommandAlias("staff")
@CommandPermission("infinium.staff")
public class StaffCommand extends BaseCommand {

    @Subcommand("item")
    @CommandCompletion("@staffitems")
    public void item(CommandSender sender, @Default("menu") String itemName) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(ChatFormatter.component("&cEste comando solo puede usarlo un jugador."));
            return;
        }

        if (itemName.equalsIgnoreCase("menu")) {
            StaffItemMenu.open(player);
            return;
        }

        String enumName = itemName.trim().replace('-', '_').toUpperCase(Locale.ROOT);
        try {
            StaffItemMenu.giveItem(player, CustomItems.valueOf(enumName));
        } catch (IllegalArgumentException exception) {
            player.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component(
                    "&cNo existe el item personalizado &e" + itemName + "&c. Usa &e/staff item &cpara verlos.")));
        }
    }

    @Subcommand("eclipse start")
    @CommandCompletion("<horas>")
    public void eclipseStart(CommandSender sender, double hours) {
        EclipseManager.start(hours);
        sender.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component("&7Se ha activado correctamente el eclipse &6&lSOLAR &7con duracion de: &6&l" + hours + " &7horas.")));


    }

    @Subcommand("eclipse end")
    public void endEclipse(CommandSender sender) {
        EclipseManager.end();
        sender.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component("&7Se ha desactivado correctamente el eclipse.")));
    }

    @Subcommand("setday")
    @Syntax("&cUso: /staff setday <día>")
    public void setDay(CommandSender sender, int day) {
        if (day < 0) {
            sender.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component("&cEl día no puede ser negativo.")));
            return;
        }

        var dataManager = InfiniumSMP.getInstance().getDataManager();
        dataManager.setDay(day);
        var gameData = dataManager.getGameData();
        sender.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component(
                "&7Día del juego establecido a &e&l" + gameData.getDay()
                        + "&7. Fecha de inicio guardada: &e" + gameData.getStartDate() + "&7."
        )));
    }
}
