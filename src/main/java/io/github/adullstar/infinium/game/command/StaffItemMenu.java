package io.github.adullstar.infinium.game.command;

import io.github.adullstar.infinium.api.item.ItemBuilder;
import io.github.adullstar.infinium.api.menu.BasicMenu;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.game.item.CustomItems;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

public class StaffItemMenu extends BasicMenu {

    private static final int ITEMS_PER_PAGE = 45;
    private static final int PREVIOUS_PAGE_SLOT = 45;
    private static final int PAGE_INDICATOR_SLOT = 49;
    private static final int NEXT_PAGE_SLOT = 53;
    private static final CustomItems[] ITEMS = CustomItems.values();

    private static StaffItemMenu[] pages;

    private final int page;

    private StaffItemMenu(int page) {
        super(54, "&5Items de Staff");
        this.page = page;
        renderPage();
    }

    public static void open(Player player) {
        StaffItemMenu.getPages()[0].openFor(player);
    }

    private void openFor(Player player) {
        super.open(player);
    }

    private static StaffItemMenu[] getPages() {
        if (pages == null) {
            pages = new StaffItemMenu[getPageCount()];
            for (int page = 0; page < pages.length; page++) {
                pages[page] = new StaffItemMenu(page);
            }
        }
        return pages;
    }

    private void renderPage() {
        int firstItemIndex = page * ITEMS_PER_PAGE;
        int lastItemIndex = Math.min(firstItemIndex + ITEMS_PER_PAGE, ITEMS.length);
        for (int itemIndex = firstItemIndex; itemIndex < lastItemIndex; itemIndex++) {
            setItem(itemIndex - firstItemIndex, ITEMS[itemIndex].build());
        }

        boolean hasPreviousPage = page > 0;
        setItem(PREVIOUS_PAGE_SLOT, new ItemBuilder(hasPreviousPage ? Material.ARROW : Material.BARRIER)
                .setDisplayName(hasPreviousPage ? "&aPágina anterior" : "&cNo hay página anterior"));

        setItem(PAGE_INDICATOR_SLOT, new ItemBuilder(Material.PAPER)
                .setDisplayName("&ePágina " + (page + 1) + " / " + getPageCount()));

        boolean hasNextPage = page + 1 < getPageCount();
        setItem(NEXT_PAGE_SLOT, new ItemBuilder(hasNextPage ? Material.ARROW : Material.BARRIER)
                .setDisplayName(hasNextPage ? "&aPágina siguiente" : "&cNo hay página siguiente"));
    }

    private static int getPageCount() {
        return Math.max(1, (ITEMS.length + ITEMS_PER_PAGE - 1) / ITEMS_PER_PAGE);
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        if (event.getClickedInventory() != getInventory()) return;
        if (!(event.getWhoClicked() instanceof Player player)) return;

        int clickedSlot = event.getSlot();
        if (clickedSlot == PREVIOUS_PAGE_SLOT && page > 0) {
            getPages()[page - 1].openFor(player);
            return;
        }
        if (clickedSlot == NEXT_PAGE_SLOT && page + 1 < getPageCount()) {
            getPages()[page + 1].openFor(player);
            return;
        }

        if (clickedSlot >= ITEMS_PER_PAGE) return;
        int itemIndex = page * ITEMS_PER_PAGE + clickedSlot;
        if (itemIndex < ITEMS.length) {
            giveItem(player, ITEMS[itemIndex]);
        }
    }

    static void giveItem(Player player, CustomItems item) {
        var leftovers = player.getInventory().addItem(item.build());
        leftovers.values().forEach(stack -> player.getWorld().dropItemNaturally(player.getLocation(), stack));
        player.sendMessage(ChatFormatter.prefix.append(ChatFormatter.component(
                "&7Recibiste: &e" + ChatFormatter.capitalizeWords(item.name()))));
    }
}
