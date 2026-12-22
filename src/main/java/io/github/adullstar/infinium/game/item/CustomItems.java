package io.github.adullstar.infinium.game.item;


import io.github.adullstar.infinium.api.item.ItemBuilder;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.api.utils.PersistentData;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

public enum CustomItems {

    // ==================== VOID GEAR & RESOURCES ====================

    VOID_EYE(new ItemBuilder(Material.ENDER_EYE)
            .addGlow()
            .setLore(Lore.VOID_RESOURCE.toList)
            .setDisplayName("&7&lVoid Eye")
            .setNBT(1, "VOID")),

    VOID_PICKAXE(new ItemBuilder(Material.NETHERITE_PICKAXE)
            .setDisplay(ChatFormatter.component("&7&lVoid Pickaxe"))
            .setLore(Lore.VoidTool.toList)
            .addEnchant(Enchantment.EFFICIENCY, 7)
            .setUnbreakable(true)
            .setNBT(1, "VOID")
            .addData("VOID_TOOLS")),

    VOID_AXE(new ItemBuilder(Material.NETHERITE_AXE)
            .setDisplayName(ChatFormatter.component("&7&lVoid Axe"))
            .addEnchant(Enchantment.EFFICIENCY, 7)
            .setLore(Lore.VoidTool.toList)
            .addAttributeModifier(Attribute.ATTACK_DAMAGE, modifier("void_axe_damage", 13, EquipmentSlotGroup.MAINHAND))
            .addAttributeModifier(Attribute.ATTACK_SPEED, modifier("void_axe_speed", -3.0, EquipmentSlotGroup.MAINHAND))
            .setUnbreakable(true)
            .addData("VOID_TOOLS")
            .setNBT(1, "VOID")),

    VOID_SHOVEL(new ItemBuilder(Material.NETHERITE_SHOVEL)
            .setNBT(1, "VOID")
            .setDisplayName(ChatFormatter.component("&7&lVoid Shovel"))
            .setLore(Lore.VoidTool.toList)
            .addEnchant(Enchantment.EFFICIENCY, 7)
            .setUnbreakable(true)
            .addData("VOID_TOOLS")),

    VOID_HOE(new ItemBuilder(Material.NETHERITE_HOE)
            .setNBT(1, "VOID")
            .setDisplayName(ChatFormatter.component("&7&lVoid Hoe"))
            .setLore(Lore.VoidTool.toList)
            .addEnchant(Enchantment.EFFICIENCY, 7)
            .setUnbreakable(true)
            .addData("VOID_TOOLS")),

    VOID_SWORD(new ItemBuilder(Material.NETHERITE_SWORD)
            .setDisplayName(ChatFormatter.component("&7&lVoid Sword"))
            .setLore(Lore.VoidWeapon.toList)
            .addAttributeModifier(Attribute.ATTACK_DAMAGE, modifier("void_sword_damage", 11, EquipmentSlotGroup.MAINHAND))
            .addAttributeModifier(Attribute.ATTACK_SPEED, modifier("void_sword_speed", -2.4, EquipmentSlotGroup.MAINHAND))
            .setUnbreakable(true)
            .addData("VOID_TOOLS")
            .setNBT(1, "VOID")),

    VOID_BOW(new ItemBuilder(Material.BOW)
            .setNBT(1, "VOID")
            .setDisplayName(ChatFormatter.component("&7&lVoid Bow"))
            .setLore(Lore.VoidBow.toList)
            .addEnchant(Enchantment.POWER, 10)
            .setUnbreakable(true)
            .addData("VOID_TOOLS")),

    VOID_SHIELD(new ItemBuilder(Material.SHIELD)
            .setNBT(1, "VOID")
            .setLore(Lore.VoidShield.toList)
            .setDisplayName(ChatFormatter.component("&7&lVoid Shield"))
            .addGlow()
            .setUnbreakable(true)
            .addData("VOID_TOOLS")
            .addAttributeModifier(Attribute.MAX_HEALTH, modifier("void_shield_health", 4, EquipmentSlotGroup.MAINHAND))),

    VOID_FRAGMENT(new ItemBuilder(Material.AMETHYST_SHARD)
            .setNBT(1, "VOID")
            .setLore(Lore.VOID_RESOURCE.toList)
            .addGlow()
            .setUnbreakable(true)
            .setDisplayName("&7&lVoid Fragment")),

    VOID_ESSENCE(new ItemBuilder(Material.DIAMOND)
            .setNBT(1, "VOID")
            .setLore(Lore.VOID_RESOURCE.toList)
            .setUnbreakable(true)
            .addGlow()
            .setDisplayName("&7&lVoid Essence")),

    VOID_AMETHYST(new ItemBuilder(Material.LARGE_AMETHYST_BUD)
            .setNBT(1, "VOID")
            .setLore(Lore.VOID_RESOURCE.toList)
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .addGlow()
            .setDisplayName("&b&lVoid Amethyst")),

    ABYSS_FEATHER(new ItemBuilder(Material.FEATHER)
            .setNBT(1, "VOID")
            .setUnbreakable(true)
            .addGlow()
            .setDisplayName("&7&lAbyss Feather")
            .setLore(Lore.VOID_RESOURCE.toList)),

    VOID_WINGS(new ItemBuilder(Material.ELYTRA)
            .setNBT(1, "VOID")
            .addData("Void_Armor")
            .addGlow()
            .setUnbreakable(true)
            .addAttributeModifier(Attribute.ARMOR, modifier("void_wings_armor", 2, EquipmentSlotGroup.CHEST))
            .addAttributeModifier(Attribute.ARMOR_TOUGHNESS, modifier("void_wings_toughness", 3, EquipmentSlotGroup.CHEST))
            .setDisplayName("&7&lVoid Wings")),

    NIGHTMARE_ESSENCE(new ItemBuilder(Material.RAW_GOLD)
            .setNBT(1, "NIGHTMARE")
            .addGlow()
            .setUnbreakable(true)
            .setDisplayName("&4&lNightmare Essence")
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    VOID_HELMET(new ItemBuilder(Material.NETHERITE_HELMET)
            .setNBT(1, "VOID")
            .setUnbreakable(true)
            .setLore(Lore.VoidArmor.toList)
            .setDisplayName("&7&lVoid Helmet")
            .addData("Void_Armor")),

    VOID_CHESTPLATE(new ItemBuilder(Material.NETHERITE_CHESTPLATE)
            .setNBT(1, "VOID")
            .setLore(Lore.VoidArmor.toList)
            .setUnbreakable(true)
            .setDisplayName("&7&lVoid Chestplate")
            .addData("Void_Armor")),

    VOID_LEGGINGS(new ItemBuilder(Material.NETHERITE_LEGGINGS)
            .setNBT(1, "VOID")
            .setLore(Lore.VoidArmor.toList)
            .setUnbreakable(true)
            .setDisplayName("&7&lVoid Leggings")
            .addData("Void_Armor")),

    VOID_BOOTS(new ItemBuilder(Material.NETHERITE_BOOTS)
            .setNBT(1, "VOID")
            .setLore(Lore.VoidArmor.toList)
            .setUnbreakable(true)
            .setDisplayName("&7&lVoid Boots")
            .addData("Void_Armor")),

    VOID_CLUSTER(new ItemBuilder(Material.CARROT_ON_A_STICK)
            .setNBT(1, "VOID")
            .setUnbreakable(true)
            .addGlow()
            .setDisplayName("&7&lVoid Cluster")
            .setLore(Lore.VoidCluster.toList)),

    VOID_PEARL(new ItemBuilder(Material.ENDER_PEARL)
            .setNBT(1, "VOID")
            .setUnbreakable(true)
            .setDisplayName("&7&lVoid Pearl")
            .addData("Void_Pearl")
            .addData("VOID")),

    VOID_TOTEM(new ItemBuilder(Material.TOTEM_OF_UNDYING)
            .addGlow()
            .setDisplayName("&bVoid Totem")
            .setLore(Lore.VOID_TOTEM.toList)
            .addData("VOID_TOTEM")
            .setNBT(1, "VOID_TOTEM")
            .setNBT("TOTEM_TYPE", "VOID")),

    VOIDED_MALACHITE_BOW(new ItemBuilder(Material.BOW)
            .setNBT(1, "VOIDED_MALACHITE")
            .setUnbreakable(true)
            .addGlow()
            .setDisplayName("&9&lVoided Malachite Bow")
            .addData("Voided_Bow")
            .addEnchant(Enchantment.POWER, 50)),

    // ==================== MAGMA GEAR & ITEMS ====================

    MAGMA_PICKAXE(new ItemBuilder(Material.NETHERITE_PICKAXE)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaTool.toList)
            .setDisplayName(ChatFormatter.component("&6&lMagma Pickaxe"))
            .addEnchant(Enchantment.EFFICIENCY, 10)
            .setUnbreakable(true)
            .addData("MAGMA_TOOLS")),

    MAGMA_AXE(new ItemBuilder(Material.NETHERITE_AXE)
            .setDisplayName(ChatFormatter.component("&6&lMagma Axe"))
            .setLore(Lore.MagmaTool.toList)
            .setNBT(1, "MAGMA")
            .addEnchant(Enchantment.EFFICIENCY, 10)
            .addAttributeModifier(Attribute.ATTACK_DAMAGE, modifier("magma_axe_damage", 15, EquipmentSlotGroup.MAINHAND))
            .addAttributeModifier(Attribute.ATTACK_SPEED, modifier("magma_axe_speed", -2.4, EquipmentSlotGroup.MAINHAND))
            .setUnbreakable(true)
            .addData("MAGMA_TOOLS")),

    MAGMA_SHOVEL(new ItemBuilder(Material.NETHERITE_SHOVEL)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaTool.toList)
            .setDisplayName(ChatFormatter.component("&6&lMagma Shovel"))
            .addEnchant(Enchantment.EFFICIENCY, 10)
            .setUnbreakable(true)
            .addData("MAGMA_TOOLS")),

    MAGMA_HOE(new ItemBuilder(Material.NETHERITE_HOE)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaTool.toList)
            .setDisplayName(ChatFormatter.component("&6&lMagma Hoe"))
            .addEnchant(Enchantment.EFFICIENCY, 10)
            .setUnbreakable(true)
            .addData("MAGMA_TOOLS")),

    MAGMA_SWORD(new ItemBuilder(Material.NETHERITE_SWORD)
            .setDisplayName(ChatFormatter.component("&6&lMagma Sword"))
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaWeapon.toList)
            .addAttributeModifier(Attribute.ATTACK_DAMAGE, modifier("magma_sword_damage", 13, EquipmentSlotGroup.MAINHAND))
            .addAttributeModifier(Attribute.ATTACK_SPEED, modifier("magma_sword_speed", -1.8, EquipmentSlotGroup.MAINHAND))
            .setUnbreakable(true)
            .addData("MAGMA_TOOLS")),

    MAGMA_BOW(new ItemBuilder(Material.BOW)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaBow.toList)
            .setDisplayName(ChatFormatter.component("&6&lMagma Bow"))
            .addEnchant(Enchantment.POWER, 25)
            .setUnbreakable(true)
            .addData("MAGMA_TOOLS")),

    MAGMA_TRIDENT(new ItemBuilder(Material.TRIDENT)
            .setNBT(1, "MAGMA")
            .setDisplayName(ChatFormatter.component("&6&lMagma Trident"))
            .addEnchant(Enchantment.IMPALING, 10)
            .addItemFlag(ItemFlag.HIDE_ENCHANTS)
            .setUnbreakable(true)
            .addData("MALACHITE_TOOLS")
            .addData("MALACHITE_TRIDENT")
            .addData("MAGMA_TRIDENT")
            .addData("VOID_TOOLS")
            .setLore(Lore.TRIDENT.toList)),

    MAGMA_SHIELD(new ItemBuilder(Material.SHIELD)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaShield.toList)
            .addAttributeModifier(Attribute.MOVEMENT_SPEED, modifier("magma_shield_speed", 0.02, EquipmentSlotGroup.MAINHAND))
            .addAttributeModifier(Attribute.MAX_HEALTH, modifier("magma_shield_health", 6, EquipmentSlotGroup.MAINHAND))
            .setDisplayName(ChatFormatter.component("&6&lMagma Shield"))
            .addGlow()
            .setUnbreakable(true)
            .addData("MAGMA_TOOLS")
            .addData("MAGMA_SHIELD")),

    MAGMA_TOTEM(new ItemBuilder(Material.TOTEM_OF_UNDYING)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MAGMA_TOTEM.toList)
            .addAttributeModifier(Attribute.MAX_HEALTH, modifier("magma_totem_offhand_health", 8, EquipmentSlotGroup.OFFHAND))
            .addAttributeModifier(Attribute.MAX_HEALTH, modifier("magma_totem_hand_health", 8, EquipmentSlotGroup.MAINHAND))
            .setUnbreakable(true)
            .addGlow()
            .setDisplayName("&6&lMagma Totem")
            .addData("MAGMA_TOTEM")
            .setNBT("TOTEM_TYPE", "MAGMA")),

    MAGMA_INGOT(new ItemBuilder(Material.NETHERITE_INGOT)
            .setNBT(1, "MAGMA")
            .setUnbreakable(true)
            .setDisplayName("&6&lMagma Ingot")
            .addData("MAGMA")),

    MAGMA_HELMET(new ItemBuilder(Material.NETHERITE_HELMET)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaArmor.toList)
            .setUnbreakable(true)
            .setDisplayName("&6&lMagma Helmet")
            .addData("MAGMA_ARMOR")),

    MAGMA_CHESTPLATE(new ItemBuilder(Material.NETHERITE_CHESTPLATE)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaArmor.toList)
            .setUnbreakable(true)
            .setDisplayName("&6&lMagma Chestplate")
            .addData("MAGMA_ARMOR")),

    MAGMA_WINGS(new ItemBuilder(Material.ELYTRA)
            .setNBT(1, "MAGMA")
            .addData("MAGMA_ARMOR")
            .addGlow()
            .setUnbreakable(true)
            .addAttributeModifier(Attribute.ARMOR, modifier("magma_wings_armor", 4, EquipmentSlotGroup.CHEST))
            .addAttributeModifier(Attribute.ARMOR_TOUGHNESS, modifier("magma_wings_toughness", 3, EquipmentSlotGroup.CHEST))
            .setDisplayName("&6&lMagma Wings")),

    MAGMA_LEGGINGS(new ItemBuilder(Material.NETHERITE_LEGGINGS)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaArmor.toList)
            .setUnbreakable(true)
            .setDisplayName("&6&lMagma Leggings")
            .addData("MAGMA_ARMOR")),

    MAGMA_BOOTS(new ItemBuilder(Material.NETHERITE_BOOTS)
            .setNBT(1, "MAGMA")
            .setLore(Lore.MagmaArmor.toList)
            .setUnbreakable(true)
            .setDisplayName("&6&lMagma Boots")
            .addData("MAGMA_ARMOR")),

    // ==================== RUNES ====================

    IMMUNITY_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_IMMUNITY")
            .setUnbreakable(true)
            .setDisplayName("&a&lImmunity Rune")
            .addData("Rune_Type", "Base")
            .addData("Rune", "Immunity")
            .addData("Immunity_Rune")
            .setLore(Lore.IMMUNITY_RUNE.toList)),

    RESISTANCE_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_RESISTANCE")
            .setUnbreakable(true)
            .setDisplayName("&9&lResistance Rune")
            .addData("Rune_Type", "Base")
            .addData("Rune", "Resistance")
            .addData("Resistance_Rune")
            .setLore(Lore.RESISTANCE_RUNE.toList)),

    SPEED_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_SPEED")
            .setUnbreakable(true)
            .setDisplayName("&b&lSpeed Rune")
            .addData("Rune_Type", "Base")
            .addData("Speed_Rune")
            .addData("Rune", "Speed")
            .setLore(Lore.SPEED_RUNE.toList)),

    FIRE_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_FIRE")
            .setUnbreakable(true)
            .setDisplayName("&e&lFire Rune")
            .addData("Rune_Type", "Base")
            .addData("Fire_Rune")
            .addData("Rune", "Fire")
            .setLore(Lore.FIRE_RUNE.toList)),

    WITHER_RUNE(new ItemBuilder(Material.PRISMARINE_CRYSTALS)
            .setNBT(1, "RUNE_EXPLOSIVE")
            .setUnbreakable(true)
            .setDisplayName("&4&lWither Rune")
            .addData("Special_Rune", "Wither")
            .addData("Explosive_Rune")
            .setLore(Lore.EXPLOSIVE_RUNE.toList)),

    RESURRECT_RUNE(new ItemBuilder(Material.PRISMARINE_CRYSTALS)
            .setNBT(1, "RESURRECT_RUNE")
            .setUnbreakable(true)
            .setDisplayName("&5&l&k|| " + ChatFormatter.SPECIAL_RUNE_COLOR + "&lResurrect Rune" + " &5&l&k||")
            .addData("how", "Resurrect")
            .addData("Explosive_Rune")
            .setLore(Lore.RESURRECT_RUNE.toList)),

    BERSERK_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_BERSERK")
            .setUnbreakable(true)
            .setDisplayName("&d&lBerserk Rune")
            .addData("Rune_Type", "Void")
            .addData("Rune", "Berserk")
            .addData("Berserk_Rune")
            .setLore(Lore.BERSERKER_RUNE.toList)),

    BLITZ_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_BLITZ")
            .setUnbreakable(true)
            .setDisplayName("&d&lBlitz Rune")
            .addData("Rune_Type", "Void")
            .addData("Rune", "Blitz")
            .addData("Blitz_Rune")
            .setLore(Lore.BLITZ_RUNE.toList)),

    PANIC_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_PANIC")
            .setUnbreakable(true)
            .setDisplayName("&d&lPanic Rune")
            .addData("Rune", "Panic")
            .addData("Panic_Rune")
            .addData("Rune_Type", "Void")
            .setLore(Lore.PANIC_RUNE.toList)),

    FROST_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_FROST")
            .setUnbreakable(true)
            .setDisplayName("&d&lFrost Rune")
            .addData("Rune", "Frost")
            .addData("Frost_Rune")
            .addData("Rune_Type", "Void")
            .setLore(Lore.FROST_RUNE.toList)),

    VOID_RUNE(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setNBT(1, "RUNE_VOID")
            .setUnbreakable(true)
            .setDisplayName("&d&lVoid Rune")
            .addData("Rune", "Void")
            .addData("Void_Rune")
            .addData("Rune_Type", "Void")
            .setLore(Lore.VOID_RUNE.toList)),

    // ==================== DELIGHT TOOLS ====================

    DELIGHT_PICKAXE(new ItemBuilder(Material.NETHERITE_PICKAXE)
            .setNBT(1, "DELIGHT_TOOL")
            .addData("DELIGHT_TOOL")
            .setDisplayName("&6&lDelight Pickaxe")
            .setLore(Lore.DELIGHT_TOOL.toList)
            .setUnbreakable(true)
            .addEnchant(Enchantment.EFFICIENCY, 5)
            .addEnchant(Enchantment.FORTUNE, 10)),

    DELIGHT_HOE(new ItemBuilder(Material.NETHERITE_HOE)
            .setNBT(1, "DELIGHT_TOOL")
            .setLore(Lore.DELIGHT_TOOL.toList)
            .setDisplayName("&6&lDelight Hoe")
            .addData("DELIGHT_TOOL")
            .setUnbreakable(true)
            .addEnchant(Enchantment.EFFICIENCY, 5)
            .addEnchant(Enchantment.FORTUNE, 10)),

    DELIGHT_SHOVEL(new ItemBuilder(Material.NETHERITE_SHOVEL)
            .setNBT(1, "DELIGHT_TOOL")
            .setLore(Lore.DELIGHT_TOOL.toList)
            .setDisplayName("&6&lDelight Shovel")
            .addData("DELIGHT_TOOL")
            .setUnbreakable(true)
            .addEnchant(Enchantment.EFFICIENCY, 5)
            .addEnchant(Enchantment.FORTUNE, 10)),

    DELIGHT_AXE(new ItemBuilder(Material.NETHERITE_AXE)
            .setNBT(1, "DELIGHT_TOOL")
            .setLore(Lore.DELIGHT_TOOL.toList)
            .setDisplayName("&6&lDelight Axe")
            .addData("DELIGHT_TOOL")
            .setUnbreakable(true)
            .addEnchant(Enchantment.EFFICIENCY, 5)
            .addEnchant(Enchantment.FORTUNE, 10)),

    // ==================== MISC & CONSUMABLES ====================

    PILLS(new ItemBuilder(Material.GOLDEN_APPLE)
            .setNBT(1, "PILLS")
            .setDisplayName("&4&lSanity Pill")
            .addData("SANITY_PILLS")
            .addData("PILL")),

    RED_PILL(new ItemBuilder(Material.ENCHANTED_GOLDEN_APPLE)
            .setNBT(1, "RED_PILLS")
            .setDisplayName("&c&lRed Sanity Pill")
            .addData("PILL")
            .addData("RED_PILLS")),

    HOW(new ItemBuilder(Material.STRUCTURE_BLOCK)
            .setDisplayName("&dHow")
            .setAmount(1)
            .setNBT(1, "HOW")
            .addData("How", "How")),

    KAIROS_CLOCK(new ItemBuilder(Material.CLOCK)
            .setNBT(1, "CLOCK")
            .setUnbreakable(true)
            .addGlow()
            .setDisplayName("&5&lKairos' Clock")
            .addData("CLOCK")),

    ENDER_WAND(new ItemBuilder(Material.STICK)
            .setNBT(1, "WAND")
            .addGlow()
            .setDisplayName("&5&lEnder Wand")
            .addData("ENDER_WAND")
            .setLore(Lore.ENDER_WAND.toList)),

    GRAPPLING_HOOK(new ItemBuilder(Material.FISHING_ROD)
            .setNBT(1, "HOOK")
            .setUnbreakable(true)
            .setDisplayName("&6&lGrappling Hook")
            .addData("GRAPPLING_HOOK")),

    BUNDLES(new ItemBuilder(Material.BUNDLE)
            .addData("BUNDLE")
            .setDisplayName("&6Bundle")),

    WARDEN_AXE(new ItemBuilder(Material.NETHERITE_AXE)
            .addEnchant(Enchantment.SHARPNESS, 15)
            .setDisplayName(ChatFormatter.component("&6Warden's Axe"))
            .setNBT(1, "WARDEN_AXE")),

    NOVA_TOTEM(new ItemBuilder(Material.NETHERITE_INGOT)
            .addGlow()
            .setUnbreakable(true)
            .setDisplayName("&6&l&k???")),

    SOUL_SPEED(new ItemBuilder(Material.ENCHANTED_BOOK)
            .addGlow()
            .setDisplayName("&4&lSoul Speed Merger")
            .setLore(Lore.SOUL_SPEED_MERGER.toList)
            .setNBT(1, "SOUL_SPEED_MERGE")
            .addData("SOUL_SPEED_MERGER")),

    LOOTING(new ItemBuilder(Material.ENCHANTED_BOOK)
            .addGlow()
            .setDisplayName("&e&lLooting Merger")
            .setLore(Lore.LOOTING_MERGER.toList)
            .setNBT(1, "LOOTING_MERGE")
            .addData("LOOTING_MERGER")),

    NETHERITE_CARROT(new ItemBuilder(Material.GOLDEN_CARROT)
            .setDisplayName("&8&lNetherite Carrot")
            .setNBT(1, "NETHERITE_CARROT")
            .addGlow()
            .addData("NETHERITE_CARROT")),

    KEY_CARD(new ItemBuilder(Material.BOOK)
            .setDisplayName(ChatFormatter.component("&405 KEYCARD"))
            .setLore(Lore.KEYCARD.toList)
            .setUnbreakable(true)
            .setNBT(1, "KEYCARD")
            .addData("KEYCARD")),

    STRUCTURE_VOID(new ItemBuilder(Material.STRUCTURE_VOID)
            .setDisplayName("&r")
            .addData("NO_PLACE")),

    // ==================== NIGHTMARE ITEMS ====================

    NIGHTMARE_STEM(new ItemBuilder(Material.CRIMSON_STEM)
            .setDisplayName("&4&lNightmare Stem")
            .setNBT(1, "NIGHTMARE_STEM")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setLore(Lore.NIGHTMARE_ITEM.toList)
            .setUnbreakable(true)),

    NIGHTMARE_LOG(new ItemBuilder(Material.DARK_OAK_LOG)
            .setDisplayName("&4&lNightmare Log")
            .setNBT(1, "NIGHTMARE_LOG")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setLore(Lore.NIGHTMARE_ITEM.toList)
            .setUnbreakable(true)),

    NIGHTMARE_ARROW(new ItemBuilder(Material.SPECTRAL_ARROW)
            .setDisplayName("&4&lNightmare Arrow")
            .setNBT(1, "NIGHTMARE_ARROW")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    GHOUL_COBWEB(new ItemBuilder(Material.COBWEB)
            .setDisplayName("&4&lGhoul Cobweb")
            .setNBT(1, "GHOUL_COBWEB")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_OBSIDIAN(new ItemBuilder(Material.CRYING_OBSIDIAN)
            .setDisplayName("&4&lNightmare Obsidian")
            .setNBT(1, "NIGHTMARE_OBSIDIAN")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_DIAMOND(new ItemBuilder(Material.DIAMOND)
            .setDisplayName("&4&lNightmare Diamond")
            .setNBT(1, "NIGHTMARE_DIAMOND")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    REINFORCED_IRON(new ItemBuilder(Material.IRON_BLOCK)
            .setDisplayName("&4&lReinforced Iron")
            .setNBT(1, "NIGHTMARE_IRON")
            .addData("NO_PLACE")
            .addData("NIGHTMARE_ITEM")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    REINFORCED_GOLD(new ItemBuilder(Material.GOLD_BLOCK)
            .setDisplayName("&4&lReinforced Gold")
            .addData("NO_PLACE")
            .setNBT(1, "NIGHTMARE_GOLD")
            .addData("NIGHTMARE_ITEM")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_SNOW(new ItemBuilder(Material.SNOW_BLOCK)
            .setDisplayName("&4&lNightmare Snow")
            .addGlow()
            .setNBT(1, "NIGHTMARE_SNOW")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_SAND(new ItemBuilder(Material.SOUL_SAND)
            .setDisplayName("&4&lNightmare Sand")
            .setNBT(1, "NIGHTMARE_SAND")
            .addData("NO_PLACE")
            .addData("NIGHTMARE_ITEM")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_COPPER(new ItemBuilder(Material.COPPER_INGOT)
            .setDisplayName("&4&lNightmare Copper")
            .setNBT(1, "NIGHTMARE_COPPER")
            .addData("NO_PLACE")
            .addData("NIGHTMARE_ITEM")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_INGOT(new ItemBuilder(Material.NETHERITE_INGOT)
            .setDisplayName("&4&lNightmare Ingot")
            .setNBT(1, "NIGHTMARE_INGOT")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_FUNGUS(new ItemBuilder(Material.CRIMSON_FUNGUS)
            .setDisplayName("&4&lNightmare Fungus")
            .setNBT(1, "NIGHTMARE_FUNGUS")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    NIGHTMARE_ROOT(new ItemBuilder(Material.CRIMSON_ROOTS)
            .setDisplayName("&4&lNightmare Root")
            .setNBT(1, "NIGHTMARE_ROOT")
            .addData("NIGHTMARE_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.NIGHTMARE_ITEM.toList)),

    // ==================== GHOUL DROPS ====================

    GHOUL_BONE(new ItemBuilder(Material.BONE)
            .setDisplayName("&1&lGhoul Bone")
            .setNBT(1, "GHOUL_BONE")
            .addData("GHOUL_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.GHOUL_ITEM.toList)),

    GHOUL_FLESH(new ItemBuilder(Material.ROTTEN_FLESH)
            .setDisplayName("&1&lGhoul Flesh")
            .setNBT(1, "GHOUL_FLESH")
            .addData("GHOUL_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.GHOUL_ITEM.toList)),

    GHOUL_STRING(new ItemBuilder(Material.STRING)
            .setDisplayName("&1&lGhoul String")
            .setNBT(1, "GHOUL_STRING")
            .addData("GHOUL_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.GHOUL_ITEM.toList)),

    GHOUL_POWDER(new ItemBuilder(Material.GUNPOWDER)
            .setDisplayName("&1&lGhoul TNT")
            .setNBT(1, "GHOUL_TNT")
            .addData("GHOUL_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.GHOUL_ITEM.toList)),

    // ==================== VOID DROPS ====================

    VOID_BONE(new ItemBuilder(Material.BONE)
            .setDisplayName("&b&lVoid Bone")
            .setNBT(1, "VOID_BONE")
            .addData("VOID_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.VOID_RESOURCE.toList)),

    VOID_FLESH(new ItemBuilder(Material.ROTTEN_FLESH)
            .setDisplayName("&b&lVoid Flesh")
            .setNBT(1, "VOID_FLESH")
            .addData("VOID_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.VOID_RESOURCE.toList)),

    // ==================== DELIGHT ITEMS ====================

    DELIGHT_AMETHYST(new ItemBuilder(Material.AMETHYST_BLOCK)
            .setDisplayName("&6&lDelight Amethyst")
            .setNBT(1, "DELIGHT_AMETHYST")
            .addGlow()
            .addData("DELIGHT_ITEM")
            .addData("NO_PLACE")
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_SOIL(new ItemBuilder(Material.SOUL_SOIL)
            .setDisplayName("&6&lDelight Soil")
            .setNBT(1, "DELIGHT_SOIL")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_LEAVES(new ItemBuilder(Material.OAK_LEAVES)
            .setDisplayName("&6&lDelight Leave")
            .setNBT(1, "DELIGHT_LEAVE")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_CHORUS(new ItemBuilder(Material.POPPED_CHORUS_FRUIT)
            .setDisplayName("&6&lDelight Chorus")
            .setNBT(1, "DELIGHT_CHORUS")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    ENCHANTED_VOID_STONE(new ItemBuilder(Material.END_STONE)
            .setDisplayName("&d&lEnchanted Void Stone")
            .setNBT(1, "DELIGHT_STONE")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_COAL(new ItemBuilder(Material.COAL)
            .setDisplayName("&6&lDelight Coal")
            .setNBT(1, "DELIGHT_COAL")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_IRON(new ItemBuilder(Material.IRON_INGOT)
            .setDisplayName("&6&lDelight Iron")
            .setNBT(1, "DELIGHT_IRON")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_GOLD(new ItemBuilder(Material.GOLD_INGOT)
            .setDisplayName("&6&lDelight Gold")
            .setNBT(1, "DELIGHT_GOLD")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_REDSTONE(new ItemBuilder(Material.REDSTONE)
            .setDisplayName("&6&lDelight Redstone")
            .setNBT(1, "DELIGHT_REDSTONE")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_LAPIS(new ItemBuilder(Material.LAPIS_LAZULI)
            .setDisplayName("&6&lDelight Lapis")
            .setNBT(1, "DELIGHT_LAPIS")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_DIAMOND(new ItemBuilder(Material.DIAMOND)
            .setDisplayName("&6&lDelight Diamond")
            .setNBT(1, "DELIGHT_DIAMOND")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_EMERALD(new ItemBuilder(Material.EMERALD)
            .setDisplayName("&6&lDelight Emerald")
            .setNBT(1, "DELIGHT_EMERALD")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList)),

    DELIGHT_RELIC(new ItemBuilder(Material.CARROT_ON_A_STICK)
            .setDisplayName("&6&lDelight Relic")
            .setNBT(1, "DELIGHT_RELIC")
            .addData("DELIGHT_RELIC")
            .addGlow()
            .setLore(Lore.DELIGHT_RELIC.toList)),

    MAGMA_SHARD(new ItemBuilder(Material.PRISMARINE_SHARD)
            .setDisplayName("&6&lMagma Shard")
            .setNBT(1, "MAGMA_SHARD")
            .addData("NO_PLACE")
            .addData("DELIGHT_ITEM")
            .addGlow()
            .setUnbreakable(true)
            .setLore(Lore.DELIGHT_ITEM.toList));


    private final ItemBuilder builder;

    CustomItems(ItemBuilder builder) {
        this.builder = builder;
    }

    public ItemStack build() {
        return builder.build().clone();
    }

    private static AttributeModifier modifier(String key, double amount, EquipmentSlotGroup slot) {
        return new AttributeModifier(PersistentData.key(key), amount, AttributeModifier.Operation.ADD_NUMBER, slot);
    }

}
