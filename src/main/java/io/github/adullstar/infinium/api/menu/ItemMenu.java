package io.github.adullstar.infinium.api.menu;

import io.github.adullstar.infinium.api.item.ItemBuilder;
import io.github.adullstar.infinium.game.item.CustomItems;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryClickEvent;

public class ItemMenu extends BasicMenu {

    private static final int ITEMS_PER_PAGE = 45;
    private static final int PREVIOUS_PAGE_SLOT = 45;
    private static final int PAGE_INDICATOR_SLOT = 49;
    private static final int NEXT_PAGE_SLOT = 53;
    private static final CustomItems[] ITEMS = CustomItems.values();

    private int page;

    public ItemMenu() {
        super(54, "&5Menu de Items");
        renderPage();
    }

    private void renderPage() {
        getInventory().clear();

        int firstItemIndex = page * ITEMS_PER_PAGE;
        int lastItemIndex = Math.min(firstItemIndex + ITEMS_PER_PAGE, ITEMS.length);
        for (int itemIndex = firstItemIndex; itemIndex < lastItemIndex; itemIndex++) {
            setItem(itemIndex - firstItemIndex, ITEMS[itemIndex].build());
        }

        Material previousMaterial = page > 0 ? Material.ARROW : Material.BARRIER;
        String previousName = page > 0 ? "&aPágina anterior" : "&cNo hay página anterior";
        setItem(PREVIOUS_PAGE_SLOT, new ItemBuilder(previousMaterial).setDisplayName(previousName));

        setItem(PAGE_INDICATOR_SLOT, new ItemBuilder(Material.PAPER)
                .setDisplayName("&ePágina " + (page + 1) + " / " + getPageCount()));

        Material nextMaterial = page + 1 < getPageCount() ? Material.ARROW : Material.BARRIER;
        String nextName = page + 1 < getPageCount() ? "&aPágina siguiente" : "&cNo hay página siguiente";
        setItem(NEXT_PAGE_SLOT, new ItemBuilder(nextMaterial).setDisplayName(nextName));
    }

    private int getPageCount() {
        return Math.max(1, (ITEMS.length + ITEMS_PER_PAGE - 1) / ITEMS_PER_PAGE);
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        if (event.getClickedInventory() != getInventory()) return;

        int clickedSlot = event.getSlot();
        if (clickedSlot == PREVIOUS_PAGE_SLOT && page > 0) {
            page--;
            renderPage();
        } else if (clickedSlot == NEXT_PAGE_SLOT && page + 1 < getPageCount()) {
            page++;
            renderPage();
        }
    }
}
