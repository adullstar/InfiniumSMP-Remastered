package io.github.adullstar.infinium.api.item;

import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.api.utils.PersistentData;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ItemBuilder {
    private ItemMeta meta;
    private ItemStack item;

    public ItemBuilder(ItemStack item) {this.item = item;}
    public ItemBuilder(Material material) {this.item = new ItemStack(material);}

    public ItemBuilder setDisplay(String display) {
        return setDisplay(ChatFormatter.component(display));
    }

    public ItemBuilder setDisplay(Component display) {
        this.meta = this.item.getItemMeta();
        this.meta.displayName(display);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setDisplayName(String display) {
        return setDisplay(display);
    }

    public ItemBuilder setDisplayName(Component display) {
        return setDisplay(display);
    }

    public ItemBuilder setAmount(int amount) {
        this.item.setAmount(amount);
        return this;
    }

    public ItemBuilder setID(String value) {
        this.meta = this.item.getItemMeta();
        PersistentData.set(meta, "id", PersistentDataType.STRING, value);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setNBT(int value, String key) {
        this.meta = this.item.getItemMeta();
        PersistentData.set(meta, key, PersistentDataType.INTEGER, value);
        PersistentData.set(meta, "id", PersistentDataType.STRING, key);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setNBT(String key, String value) {
        this.meta = this.item.getItemMeta();
        PersistentData.set(meta, key, PersistentDataType.STRING, value);
        PersistentData.set(meta, "id", PersistentDataType.STRING, key);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder addData(String key) {
        this.meta = this.item.getItemMeta();
        PersistentData.set(meta, key, PersistentDataType.INTEGER, 1);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder addData(String key, String value) {
        return setCustomData(key, value);
    }

    public ItemBuilder setCustomData(String key, String value) {
        this.meta = this.item.getItemMeta();
        PersistentData.set(meta, key, PersistentDataType.STRING, value);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setLore(List<Component> lore) {
        this.meta = this.item.getItemMeta();
        this.meta.lore(lore);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setLore(String text) {return this.setLore(text, "&7");}

    public ItemBuilder setLore(String text, String color) {
        this.meta = this.item.getItemMeta();
        final var lore = new ArrayList<Component>();
        if (this.meta.lore() != null) lore.addAll(this.meta.lore());
        for (var lines : this.splitLoreLines(text, color)) lore.add(ChatFormatter.component(lines));
        this.meta.lore(lore);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder addLore(String value) {
        final var lore = new ArrayList<Component>();
        this.meta = this.item.getItemMeta();
        if (this.meta.lore() != null) {
            lore.addAll(this.meta.lore());
        }
        lore.add(ChatFormatter.component(value));
        this.meta.lore(lore);
        this.item.setItemMeta(this.meta);
        return this;
    }




    public ItemBuilder setOwner(String ownerName) {
        final var meta = (SkullMeta) this.item.getItemMeta();
        final var player = Bukkit.getOfflinePlayer(ownerName);
        meta.setOwningPlayer(player);
        PersistentData.set(meta, "owner", PersistentDataType.STRING, ownerName);
        this.item.setItemMeta(meta);
        return this;
    }

    public ItemBuilder addEnchant(Enchantment enchantment, int amplified) {
        this.meta = this.item.getItemMeta();
        this.meta.addEnchant(enchantment, amplified, true);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setUnbreakable(boolean unbreakable) {
        this.meta = this.item.getItemMeta();
        this.meta.setUnbreakable(unbreakable);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder addGlow() {
        return setGlint(true);
    }

    public ItemBuilder setGlint(boolean glint) {
        this.meta = this.item.getItemMeta();
        if (glint) {
            this.meta.addEnchant(Enchantment.UNBREAKING, 1, true);
            this.meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        }
        else {
            this.meta.removeEnchant(Enchantment.UNBREAKING);
            this.meta.removeItemFlags(ItemFlag.HIDE_ENCHANTS);
        }
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setFlag(ItemFlag... flag) {
        this.meta = this.item.getItemMeta();
        this.meta.addItemFlags(flag);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder addItemFlag(ItemFlag... flag) {
        return setFlag(flag);
    }

    public ItemBuilder setAttribute(Attribute attribute, AttributeModifier modifier) {
        this.meta = this.item.getItemMeta();
        this.meta.addAttributeModifier(attribute, modifier);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder addAttributeModifier(Attribute attribute, AttributeModifier modifier) {
        return setAttribute(attribute, modifier);
    }

    public ItemBuilder setColor(Color color) {
        this.meta = this.item.getItemMeta();
        if (!item.getType().name().contains("LEATHER")) return this;

        LeatherArmorMeta leatherMeta = (LeatherArmorMeta) this.meta;
        leatherMeta.setColor(color);
        this.item.setItemMeta(this.meta);
        return this;
    }

    public ItemBuilder setRocketPower(int power) {
        FireworkMeta fireworkMeta = (FireworkMeta) this.item.getItemMeta();

        if (fireworkMeta != null) {
            fireworkMeta.setPower(power);
            this.item.setItemMeta(fireworkMeta);
        }
        return this;
    }

    public ItemStack build() {return this.item;}

    public String getID() {return PersistentData.get(this.item.getItemMeta(), "id", PersistentDataType.STRING);}

    public String getCustomData(String key) {return PersistentData.get(this.item.getItemMeta(), key, PersistentDataType.STRING);}

    public String getOwner() {return PersistentData.get(this.item.getItemMeta(), "owner", PersistentDataType.STRING);}

    private List<String> splitLoreLines(@NotNull String text, String color) {
        final var lore = new ArrayList<String>();
        final var builder = new StringBuilder();
        var line = "";
        for (var word : text.split("\\s+")) {
            if (builder.length() + word.length() + 1 > 28) {
                lore.add(line);
                builder.setLength(0);
            }
            builder.append(word).append(" ");
            line = color + builder.toString().trim();
        }
        if (!builder.isEmpty()) lore.add(line);
        return lore;
    }
}
