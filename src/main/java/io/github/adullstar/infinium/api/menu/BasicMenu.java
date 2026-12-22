package io.github.adullstar.infinium.api.menu;

import io.github.adullstar.infinium.api.item.ItemBuilder;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public abstract class BasicMenu implements InventoryHolder {

    private final Inventory inventory;

    protected BasicMenu(int size, String title) {
        if (size < 9 || size > 54 || size % 9 != 0) {
            throw new IllegalArgumentException("El tamaño debe ser múltiplo de 9 entre 9 y 54");
        }

        this.inventory = Bukkit.createInventory(
                this,
                size,
                ChatFormatter.component(title)
        );
    }

    @Override
    public final Inventory getInventory() {
        return inventory;
    }

    public final void open(HumanEntity viewer) {
        viewer.openInventory(inventory);
    }

    public final void close(HumanEntity viewer) {
        viewer.closeInventory();
    }

    protected final void setItem(int slot, ItemStack item) {
        checkSlot(slot);
        inventory.setItem(slot, item == null ? null : item.clone());
    }

    protected final void setItem(int slot, ItemBuilder item) {
        setItem(slot, item.build());
    }

    protected final void setItems(ItemStack item, int firstSlot, int lastSlot) {
        if (firstSlot > lastSlot) {
            throw new IllegalArgumentException("El slot inicial no puede ser mayor que el final");
        }
        for (int slot = firstSlot; slot <= lastSlot; slot++) {
            setItem(slot, item);
        }
    }

    protected final void setItems(ItemStack item, int... slots) {
        for (int slot : slots) {
            setItem(slot, item);
        }
    }

    protected final void fillEmptySlots(ItemStack item) {
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            if (inventory.getItem(slot) == null) {
                setItem(slot, item);
            }
        }
    }

    private void checkSlot(int slot) {
        if (slot < 0 || slot >= inventory.getSize()) {
            throw new IndexOutOfBoundsException("Slot inválido: " + slot);
        }
    }

    public abstract void onClick(InventoryClickEvent event);

}
