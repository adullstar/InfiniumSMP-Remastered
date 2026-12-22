package io.github.adullstar.infinium.game.mobs;

import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap.InfiniumMob;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.api.utils.PersistentData;
import io.github.adullstar.infinium.game.item.CustomItems;
import io.github.adullstar.infinium.game.world.WorldsManager;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.boss.BarStyle;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.*;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public final class spawnCustomCreatures {

    private static final int INF = PotionEffect.INFINITE_DURATION;

    private static final PotionEffect FIRE_RES = new PotionEffect(PotionEffectType.FIRE_RESISTANCE, INF, 0);
    private static final PotionEffect INVISIBILITY = new PotionEffect(PotionEffectType.INVISIBILITY, INF, 0);
    private static final PotionEffect SPEED_1 = new PotionEffect(PotionEffectType.SPEED, INF, 0);
    private static final PotionEffect SPEED_2 = new PotionEffect(PotionEffectType.SPEED, INF, 1);
    private static final PotionEffect SPEED_3 = new PotionEffect(PotionEffectType.SPEED, INF, 2);
    private static final PotionEffect SPEED_4 = new PotionEffect(PotionEffectType.SPEED, INF, 3);
    private static final PotionEffect SPEED_5 = new PotionEffect(PotionEffectType.SPEED, INF, 4);
    private static final PotionEffect STRENGTH_2 = new PotionEffect(PotionEffectType.STRENGTH, INF, 1);
    private static final PotionEffect STRENGTH_3 = new PotionEffect(PotionEffectType.STRENGTH, INF, 2);
    private static final PotionEffect STRENGTH_4 = new PotionEffect(PotionEffectType.STRENGTH, INF, 3);
    private static final PotionEffect STRENGTH_5 = new PotionEffect(PotionEffectType.STRENGTH, INF, 4);
    private static final PotionEffect RESISTANCE_4 = new PotionEffect(PotionEffectType.RESISTANCE, INF, 3);
    private static final PotionEffect WEAKNESS_MAX = new PotionEffect(PotionEffectType.WEAKNESS, INF, 255);

    private spawnCustomCreatures() {}

    // ==================== MERCHANTS ====================

    public static void runeMerchant(Villager v) {
        setupMerchant(v, "&6Rune Merchant", 250, Villager.Type.SWAMP, "RUNE_MERCHANT");
    }

    public static void voidMerchant(Villager v) {
        setupMerchant(v, "&6Rune Merchant", 250, Villager.Type.SWAMP, "VOID_MERCHANT");
    }

    public static void nightmareMerchant(Villager v) {
        setupMerchant(v, "&4&lNightmare Merchant", 254, Villager.Type.PLAINS, "NIGHTMARE_MERCHANT");
    }

    public static void nightmareMerchant2(Villager v) {
        setupMerchant(v, "&4&lNightmare Merchant", 254, Villager.Type.PLAINS, "NIGHTMARE_MERCHANT_2");
    }

    public static void ResurrectRuneMerchant(Villager v) {
        setupMerchant(v, "&4&l&k|| &5&LResurrect Merchant &4&l&k||", 254, Villager.Type.JUNGLE, "KEYCARD_MERCHANT");
    }

    // ==================== MOBS BÁSICOS ====================

    public static void Firened(Drowned drowned) {
        setName(drowned, "&4Firened");
        setMaxHealth(drowned, 20);
        equipMainHand(drowned, new ItemStack(Material.TRIDENT), false);
        drowned.addPotionEffect(FIRE_RES);
        CustomEntity.set(drowned, "FIRENED");
        tag(drowned, InfiniumMob.FIRENED);
    }

    public static void PoweredCreeper(Creeper creeper) {
        creeper.setPowered(true);
        setName(creeper, "&6Powered Creeper");
        tag(creeper, InfiniumMob.POWERED_CREEPER);
    }

    public static void PowerXXVSkeleton(Skeleton sk) {
        setName(sk, "&6Power XXV Skeleton");
        equipBow(sk, 25, 0, true);
        tag(sk, InfiniumMob.POWER_XXV_SKELETON);
    }

    public static void KillerBee(Bee bee) {
        setName(bee, "&6&lAvispa asesina");
        bee.setAnger(Short.MAX_VALUE);
        setMaxHealth(bee, 25);
        tag(bee, InfiniumMob.KILLER_BEE);
    }

    // ==================== NIGHTMARE MOBS ====================

    public static void NightmareSkeleton(Skeleton sk) {
        setName(sk, "&4Nightmare Skeleton");
        multiplyMaxHealth(sk, 1.5);
        equipBow(sk, 50, 0, true);
        sk.setShouldBurnInDay(false);
        tag(sk, InfiniumMob.NIGHTMARE_SKELETON, "NIGHTMARE");
    }

    public static void NightmareBlaze(Blaze blaze) {
        setName(blaze, "&4Nightmare Blaze");
        multiplyMaxHealth(blaze, 2.0);
        tag(blaze, InfiniumMob.NIGHTMARE_BLAZE, "NIGHTMARE");
    }

    public static void NightmareHoglin(Hoglin hoglin) {
        setName(hoglin, "&4Nightmare Hoglin");
        setMaxHealth(hoglin, 120);
        setBaseAttribute(hoglin, Attribute.ATTACK_DAMAGE, 30);
        multiplyBaseAttribute(hoglin, Attribute.ATTACK_KNOCKBACK, 2.0);
        hoglin.setImmuneToZombification(true);
        hoglin.setIsAbleToBeHunted(false);
        tag(hoglin, InfiniumMob.NIGHTMARE_HOGLIN, "NIGHTMARE");
    }

    public static void NightmareBrute(PiglinBrute brute) {
        setName(brute, "&4Nightmare Brute");
        setMaxHealth(brute, 50);
        brute.addPotionEffect(STRENGTH_3);
        brute.addPotionEffect(SPEED_1);
        brute.setImmuneToZombification(true);
        tag(brute, InfiniumMob.NIGHTMARE_BRUTE, "NIGHTMARE");
    }

    public static void NightmareWSkeleton(WitherSkeleton wk) {
        setName(wk, "&4Nightmare Wither Skeleton");
        equipBow(wk, 45, 0, false);
        tag(wk, InfiniumMob.NIGHTMARE_WSKELETON, "NIGHTMARE");
    }

    public static void NightmareGhast(Ghast ghast) {
        setName(ghast, "&4Nightmare Ghast");
        setMaxHealth(ghast, 95);
        tag(ghast, InfiniumMob.NIGHTMARE_GHAST, "NIGHTMARE");
    }

    // ==================== GHOUL MOBS ====================

    public static void GhoulZombie(Zombie zombie) {
        setName(zombie, "&1Ghoul Zombie");
        setMaxHealth(zombie, 60);
        zombie.addPotionEffect(SPEED_3);
        zombie.addPotionEffect(STRENGTH_3);
        removeArmor(zombie);
        tag(zombie, InfiniumMob.GHOUL_ZOMBIE, "GHOUL");
    }

    public static void GhoulSkeleton(WitherSkeleton skeleton) {
        int power = (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() >= 14) ? 45 : 35;
        setName(skeleton, "&1Ghoul Skeleton");
        setMaxHealth(skeleton, 40);
        equipBow(skeleton, power, 0, true);
        tag(skeleton, InfiniumMob.GHOUL_SKELETON, "GHOUL");
    }

    public static void GhoulEnderman(Enderman enderman) {
        setName(enderman, "&1Ghoul Enderman");
        setMaxHealth(enderman, 50);
        setBaseAttribute(enderman, Attribute.ATTACK_DAMAGE, 20);
        tag(enderman, InfiniumMob.GHOUL_ENDERMAN, "GHOUL");
    }

    public static void GhoulSpider(Spider spider) {
        setName(spider, "&1Ghoul Spider");
        setMaxHealth(spider, 40);
        spider.addPotionEffect(SPEED_3);
        spider.addPotionEffect(STRENGTH_5);
        tag(spider, InfiniumMob.GHOUL_SPIDER, "GHOUL");
    }

    public static void GhoulCreeper(Creeper creeper) {
        setName(creeper, "&1Ghoul Creeper");
        creeper.setPowered(true);
        creeper.setExplosionRadius(6);
        setBaseAttribute(creeper, Attribute.MOVEMENT_SPEED, 0.23);
        multiplyMaxHealth(creeper, 2.0);
        setFuse(creeper, (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() < 35) ? 40 : 18);
        tag(creeper, InfiniumMob.GHOUL_CREEPER, "GHOUL");
    }

    public static void GhoulPhantom(Phantom phantom) {
        setName(phantom, "&1Ghoul Phantom");
        setMaxHealth(phantom, 120);
        setBaseAttribute(phantom, Attribute.ATTACK_DAMAGE, 30);
        tag(phantom, InfiniumMob.GHOUL_PHANTOM, "GHOUL");
    }

    public static void GhoulScientist(Witch witch) {
        setName(witch, "&1Ghoul Scientist");
        multiplyMaxHealth(witch, 1.25);
        setBaseAttribute(witch, Attribute.MOVEMENT_SPEED, 0.3);
        tag(witch, InfiniumMob.GHOUL_SCIENTIST, "GHOUL");
    }

    // ==================== VOID MOBS ====================

    public static void VoidEnderman(Enderman enderman) {
        setName(enderman, "&bVoid Enderman");
        setMaxHealth(enderman, 60);
        setBaseAttribute(enderman, Attribute.ATTACK_DAMAGE, isInVoid(enderman) ? 50 : 20);
        tag(enderman, InfiniumMob.VOID_ENDERMAN, "VOID");
    }

    public static void VoidSkeleton(Skeleton skeleton) {
        boolean inVoid = isInVoid(skeleton);
        setName(skeleton, "&bVoid Skeleton");
        setMaxHealth(skeleton, inVoid ? 120 : 40);
        equipBow(skeleton, inVoid ? 120 : 60, inVoid ? 5 : 0, true);
        skeleton.setShouldBurnInDay(false);
        tag(skeleton, InfiniumMob.VOID_SKELETON, "VOID");
    }

    public static void VoidCreeper(Creeper creeper) {
        boolean inVoid = isInVoid(creeper);
        setName(creeper, "&bVoid Creeper");
        creeper.setPowered(true);
        creeper.removePotionEffect(PotionEffectType.INVISIBILITY);
        setFuse(creeper, 25);

        if (inVoid) {
            setMaxHealth(creeper, 50);
            creeper.setExplosionRadius(25);
            setBaseAttribute(creeper, Attribute.MOVEMENT_SPEED, 0.5);
        } else {
            setMaxHealth(creeper, 25);
            creeper.setExplosionRadius(10);
        }
        tag(creeper, InfiniumMob.VOID_CREEPER, "VOID");
    }

    public static void VoidGhast(Ghast ghast) {
        setName(ghast, "&bVoid Ghast");
        setMaxHealth(ghast, 120);
        tag(ghast, InfiniumMob.VOID_GHAST, "VOID");
    }

    public static void VoidShulker(Shulker shulker) {
        setName(shulker, "&bVoid Shulker");
        setMaxHealth(shulker, 80, 50);
        shulker.setColor(DyeColor.LIGHT_BLUE);
        tag(shulker, InfiniumMob.VOID_SHULKER, "VOID");
    }

    public static void VoidZombie(Zombie zombie) {
        setName(zombie, "&bVoid Zombie");
        setMaxHealth(zombie, 20);
        zombie.setShouldBurnInDay(false);
        zombie.addPotionEffect(STRENGTH_2);
        zombie.addPotionEffect(SPEED_2);
        multiplyBaseAttribute(zombie, Attribute.ATTACK_DAMAGE, 2.75);
        removeArmor(zombie);
        tag(zombie, InfiniumMob.VOID_ZOMBIE, "VOID");
    }

    public static void VoidSpider(Spider spider) {
        boolean inVoid = isInVoid(spider);
        setName(spider, "&bVoid Spider");
        setMaxHealth(spider, 25);
        spider.addPotionEffect(inVoid ? SPEED_3 : SPEED_2);
        spider.addPotionEffect(inVoid ? STRENGTH_5 : STRENGTH_2);
        tag(spider, InfiniumMob.VOID_SPIDER, "VOID");
    }

    public static void VoidRaider(Pillager pillager) {
        ItemStack crossbow = new ItemStack(Material.CROSSBOW);
        if (isInVoid(pillager)) {
            crossbow.addEnchantment(Enchantment.QUICK_CHARGE, 2);
            crossbow.addEnchantment(Enchantment.MULTISHOT, 1);
            multiplyMaxHealth(pillager, 2.0);
        } else {
            setMaxHealth(pillager, 20);
            crossbow.addUnsafeEnchantment(Enchantment.INFINITY, 10);
        }
        setName(pillager, "&bVoid Raider");
        removeArmor(pillager);
        equipMainHand(pillager, crossbow, true);
        tag(pillager, InfiniumMob.VOID_RAIDER, "VOID");
    }

    // ==================== OTROS MOBS ====================

    public static void AbyssChicken(Chicken chicken) {
        setName(chicken, "&2Pollo Abismal");
        setMaxHealth(chicken, 40);
        chicken.addPotionEffect(SPEED_3);
        tag(chicken, InfiniumMob.ABYSSAL_CHICKEN);
    }

    public static void ExplosiveDog(Wolf wolf) {
        setName(wolf, "&6Sabueso Suicida");
        setMaxHealth(wolf, 40);
        wolf.addPotionEffect(SPEED_3);
        wolf.setAngry(true);
        tag(wolf, InfiniumMob.EXPLOSIVE_DOG);
    }

    public static void LionFish(PufferFish fish) {
        setName(fish, "&6Lion fish");
        setMaxHealth(fish, 15);
        tag(fish, InfiniumMob.LION_FISH);
    }

    public static void nuclearSquid(Squid squid) {
        setName(squid, "&6Nuclear bomb");
        setMaxHealth(squid, 40);
        tag(squid, InfiniumMob.NUCLEAR_SQUID);
    }

    public static void BlackHole(Creeper creeper) {
        setName(creeper, "&dBlack Hole");
        setMaxHealth(creeper, 4);
        creeper.setPowered(true);
        creeper.setExplosionRadius(75);
        setFuse(creeper, 4);
        creeper.addPotionEffect(SPEED_3);
        creeper.addPotionEffect(INVISIBILITY);
        tag(creeper, InfiniumMob.BLACK_HOLE);
    }

    public static void ExplosiveSilverfish(Silverfish ent) {
        setName(ent, "&6Silverfish Explosivo");
        setMaxHealth(ent, 8);
        ent.addPotionEffect(SPEED_1);
        tag(ent, InfiniumMob.EXPLOSIVE_SILVERFISH);
    }

    public static void ExplosiveEndermite(Endermite ent) {
        setName(ent, "&5Endermite Explosivo");
        setMaxHealth(ent, 8);
        ent.addPotionEffect(SPEED_1);
        tag(ent, InfiniumMob.EXPLOSIVE_ENDERMITE);
    }

    // ==================== ILLAGERS Y ESPECIALES ====================

    public static void EnteEspiritual(Vex vex) {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        sword.addEnchantment(Enchantment.SHARPNESS, 5);
        equipMainHand(vex, sword, false);
        setName(vex, "&4Spiritual Entity");
        setMaxHealth(vex, 20);
        if (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() >= 28) {
            vex.addPotionEffect(RESISTANCE_4);
            multiplyBaseAttribute(vex, Attribute.ATTACK_DAMAGE, 2.0);
        }
        tag(vex, InfiniumMob.ENTE_ESPIRITUAL);
    }

    public static void ExplosiveSorcerer(Evoker evoker) {
        setName(evoker, "&4Explosive Sorcerer");
        if (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() >= 14) {
            setMaxHealth(evoker, 80);
        }
        tag(evoker, InfiniumMob.EXPLOSIVE_SORCERER);
    }

    public static void Raider(Pillager pillager) {
        ItemStack crossbow = new ItemStack(Material.CROSSBOW);
        crossbow.addEnchantment(Enchantment.QUICK_CHARGE, 3);
        crossbow.addUnsafeEnchantment(Enchantment.MULTISHOT, 3);
        setName(pillager, "&bRaider");
        equipMainHand(pillager, crossbow, true);
        if (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() >= 14) {
            multiplyMaxHealth(pillager, 1.25);
        }
        tag(pillager, InfiniumMob.RAIDER);
    }

    public static void Berserker(Vindicator vindicator) {
        ItemStack axe = new ItemStack(Material.NETHERITE_AXE);
        axe.addUnsafeEnchantment(Enchantment.SHARPNESS, (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() >= 42) ? 50 : 25);
        setName(vindicator, "&4Berserker");
        setMaxHealth(vindicator, 60);
        equipMainHand(vindicator, axe, true);
        tag(vindicator, InfiniumMob.BERSERKER);
    }

    public static void BerserkerBeast(Ravager ravager) {
        setName(ravager, "&4Berserker's Beast");
        setMaxHealth(ravager, 120);
        ravager.addPotionEffect(STRENGTH_4);
        tag(ravager, InfiniumMob.BERSERKER_BEAST);
    }

    public static void EnderChampitoro(Ravager ravager) {
        setName(ravager, "&bEnder Champitoro");
        setMaxHealth(ravager, 1);
        ravager.addPotionEffect(WEAKNESS_MAX);
    }

    public static void PowerXLWk(WitherSkeleton wk) {
        setName(wk, "&8Power 40 Wither Skeleton");
        equipBow(wk, 40, 0, true);
    }

    public static void ShatteredWither(Wither wither) {
        setName(wither, "&9Shattered Wither Boss");
        setMaxHealth(wither, 750);
        wither.getBossBar().setStyle(BarStyle.SEGMENTED_12);
        tag(wither, InfiniumMob.SHATTERED_WITHER);
    }

    public static void NightStalker(Skeleton sk) {
        setName(sk, "&0Night Stalker");
        setMaxHealth(sk, 150);
        equipBow(sk, 255, 0, true); // Era Short.MAX_VALUE; tope real en MC 1.20.5+ es 255
    }

    public static void NightPack(Horse horse) {
        setName(horse, "&0NightPack Horse");
        setMaxHealth(horse, 200);
        horse.addPotionEffect(SPEED_4);
        horse.addPotionEffect(STRENGTH_4);
        Skeleton sk = horse.getWorld().spawn(horse.getLocation(), Skeleton.class, SpawnReason.CUSTOM, spawnCustomCreatures::NightStalker);
        horse.addPassenger(sk);
    }

    // ==================== MOBS DÍA 63+ ====================

    public static void DeathLot(Enderman enderman) {
        setName(enderman, "&5Deathlot");
        setMaxHealth(enderman, 250);
        multiplyBaseAttribute(enderman, Attribute.ATTACK_DAMAGE, 20.0);
    }

    public static void SacredLot(Enderman enderman) {
        setName(enderman, "&5Sacredlot");
        setMaxHealth(enderman, 150);
        multiplyBaseAttribute(enderman, Attribute.ATTACK_DAMAGE, 10.0);
        enderman.addPotionEffect(SPEED_5);
    }

    public static void MagmaEnderman(Enderman enderman) {
        setName(enderman, "&6Magma Enderman");
        setMaxHealth(enderman, 500);
        multiplyBaseAttribute(enderman, Attribute.ATTACK_DAMAGE, 25.0);
        enderman.addPotionEffect(SPEED_4);
    }

    public static void SnowHunter(Stray stray) {
        setName(stray, "&5Snow Hunter");
        setMaxHealth(stray, 150);
        equipBow(stray, 100, 0, true);
    }

    public static void VoidSpectrum(Vex vex) {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        sword.addUnsafeEnchantment(Enchantment.KNOCKBACK, 140);
        setName(vex, "&5Void Spectrum");
        setMaxHealth(vex, 100);
        equipMainHand(vex, sword, true);
    }

    public static void MagmaWither(Wither wither) {
        setName(wither, "&6&lMagma Wither Boss");
        setMaxHealth(wither, 1500);
        wither.getBossBar().setStyle(BarStyle.SEGMENTED_6);
        tag(wither, InfiniumMob.MAGMA_WITHER);
    }

    public static void infernalChicken(Chicken chicken) {
        setName(chicken, "&4&lInfernal Chicken");
        setMaxHealth(chicken, 160);
        chicken.setGravity(false);
        chicken.teleport(chicken.getLocation().add(0.0, 7.5, 0.0));
        WitherSkeleton sk = chicken.getWorld().spawn(
                chicken.getLocation(),
                WitherSkeleton.class,
                SpawnReason.CUSTOM,
                spawnCustomCreatures::NightmareWSkeleton
        );
        chicken.addPassenger(sk);
    }

    public static void WardensSlave(Zombie zombie) {
        removeArmor(zombie);
        EntityEquipment eq = zombie.getEquipment();
        if (eq != null) {
            eq.setHelmet(new ItemStack(Material.SCULK_SENSOR));
            eq.setHelmetDropChance(0.0F);
            eq.setItemInMainHand(CustomItems.WARDEN_AXE.build());
        }
        setName(zombie, "&5Warden's Minion");
        setMaxHealth(zombie, 42.0);
    }

    public static void FRANCISCANO(Phantom phantom) {
        setName(phantom, "&6Franciscano Huecheverría Garbano");
        setMaxHealth(phantom, 20000);
    }

    // ==================== HELPERS ====================

    private static void setupMerchant(Villager v, String name, int resistanceAmp, Villager.Type type, String key) {
        setName(v, name);
        v.setInvulnerable(true);
        v.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, INF, resistanceAmp));
        v.setVillagerLevel(1);
        v.setVillagerType(type);
        PersistentData.set(v, key, PersistentDataType.INTEGER, 1);
    }

    private static void setName(LivingEntity ent, String text) {
        ent.customName(ChatFormatter.component(text));
        // Cuando migres Utils.format a Adventure Component: ent.customName(Utils.component(text));
    }

    private static void setMaxHealth(LivingEntity ent, double maxHealth) {
        setMaxHealth(ent, maxHealth, maxHealth);
    }

    private static void setMaxHealth(LivingEntity ent, double maxHealth, double currentHealth) {
        AttributeInstance attr = ent.getAttribute(Attribute.MAX_HEALTH);
        if (attr != null) {
            attr.setBaseValue(maxHealth);
        }
        ent.setHealth(Math.min(currentHealth, maxHealth));
    }

    private static void multiplyMaxHealth(LivingEntity ent, double factor) {
        AttributeInstance attr = ent.getAttribute(Attribute.MAX_HEALTH);
        if (attr == null) return;
        double newMax = attr.getBaseValue() * factor;
        attr.setBaseValue(newMax);
        ent.setHealth(newMax);
    }

    private static void setBaseAttribute(LivingEntity ent, Attribute attribute, double value) {
        AttributeInstance attr = ent.getAttribute(attribute);
        if (attr != null) {
            attr.setBaseValue(value);
        }
    }

    private static void multiplyBaseAttribute(LivingEntity ent, Attribute attribute, double factor) {
        AttributeInstance attr = ent.getAttribute(attribute);
        if (attr != null) {
            attr.setBaseValue(attr.getBaseValue() * factor);
        }
    }

    private static void equipBow(LivingEntity ent, int power, int punch, boolean clearArmor) {
        ItemStack bow = new ItemStack(Material.BOW);
        bow.addUnsafeEnchantment(Enchantment.POWER, power);
        if (punch > 0) {
            bow.addUnsafeEnchantment(Enchantment.PUNCH, punch);
        }
        if (clearArmor) {
            removeArmor(ent);
        }
        equipMainHand(ent, bow, true);
    }

    private static void equipMainHand(LivingEntity ent, ItemStack item, boolean zeroDrop) {
        EntityEquipment eq = ent.getEquipment();
        if (eq == null) return;
        eq.setItemInMainHand(item);
        if (zeroDrop) {
            eq.setItemInMainHandDropChance(0.0F);
        }
    }

    private static void removeArmor(LivingEntity ent) {
        EntityEquipment eq = ent.getEquipment();
        if (eq == null) return;
        eq.setHelmet(null);
        eq.setChestplate(null);
        eq.setLeggings(null);
        eq.setBoots(null);
    }

    private static void setFuse(Creeper creeper, int ticks) {
        creeper.setMaxFuseTicks(ticks);
        creeper.setFuseTicks(ticks);
    }

    private static boolean isInVoid(Entity ent) {
        return ent.getWorld().equals(WorldsManager.theVoid);
    }

    private static void tag(LivingEntity ent, InfiniumMob mob) {
        PersistentData.set(ent, mob.name(), PersistentDataType.INTEGER, 1);
    }

    private static void tag(LivingEntity ent, InfiniumMob mob, String customType) {
        PersistentData.set(ent, mob.name(), PersistentDataType.INTEGER, 1);
        CustomEntity.setType(ent, customType);
    }
}
