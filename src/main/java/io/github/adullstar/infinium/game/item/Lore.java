package io.github.adullstar.infinium.game.item;

import io.github.adullstar.infinium.api.utils.ChatFormatter;
import net.kyori.adventure.text.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Lore {



    VoidWeapon(
            "",
            "&7Crafteado con las almas del Vacio.",
            "",
            "&7&lHabilidad: &7Void Touch",
            "&6Los enemigos alcanzados se",
            "&6iluminan e inmovilizan por un ",
            "&6corto lapso de tiempo."),


    VoidTool(
            "",
            "&7Crafteado con las almas del Vacio.",
            "",
            "&7&lHabilidad: &7Void Drill",
            "&6Le permite ir 7 veces mas rapido",
            "&6a la hora de romper bloques."),


    VoidBow(
            "",
            "&7Crafteado con las almas del Vacio.",
            "",
            "&7&lHabilidad: &7Void Discharge",
            "&6Los enemigos alcanzados por las flechas",
            "&6de este arco son ralentizados ",
            "&6e iluminados por un",
            "&6corto lapso de tiempo."),


    VoidShield(
            "",
            "&7Crafteado con las almas del Vacio.",
            "",
            "&7&lHabilidad: &7Void Defense",
            "&6Este escudo esta hecho de materiales",
            "&6de otras lineas temporales, ",
            "&6haciendolo irrompible ante ataques",
            "&6de enemigos de este mundo."),

    VoidArmor(
            "",
            "&7Crafteado con las almas del Vacio.",
            "",
            "&7&lHabilidad: &7Void Defense",
            "&6Esta pieza de armadura esta hecha de",
            "&6materiales de otras lineas temporales, ",
            "&6haciendola irrompible ante ataques",
            "&6de enemigos de este mundo."),

    MagmaWeapon(
            "",
            "&eCrafteado con la esencia",
            "&ede los minerales más valiosos.",
            "",
            "&e&lHabilidad: &eMagma Edge",
            "&6Los golpes del filo de esta arma",
            "&6inflingen veneno, debilidad y lentitud",
            "&6a quien sea que se tope en su camino."),

    MagmaTool(
            "",
            "&eCrafteado con la esencia",
            "&ede los minerales más valiosos",
            "",
            "&e&lHabilidad: &eMalachite Exhuming",
            "&6Le permite ir 10 veces mas rapido",
            "&6a la hora de romper bloques."),

    MagmaArmor(
            "",
            "&eCrafteado con la esencia",
            "&ede los minerales más valiosos.",
            "",
            "&e&lHabilidad: &eMagma Defense",
            "&6Al juntar y reforzar distintos",
            "&6materiales de otras lineas temporales,",
            "&6esta pieza de armadura ha conseguido",
            "&6una dureza que supera a cualquier otra."),

    MagmaShield(
            "",
            "&eCrafteado con la esencia",
            "&ede los minerales más valiosos.",
            "",
            "&e&lHabilidad: &eMagma Defense",
            "&6Al juntar y reforzar distintos",
            "&6materiales de otras lineas temporales,",
            "&6este escudo ha conseguido una",
            "&6dureza que supera a cualquier otra."),

    MagmaBow(
            "",
            "&eCrafteado con la esencia",
            "&ede los minerales más valiosos",
            "",
            "&e&lHabilidad: &eMagma Discharge",
            "&6Los enemigos alcanzados por las flechas",
            "&6de este arco son inmovilizados,",
            "&6envenenados y debilitados por",
            "&6un corto lapso de tiempo."),

    NIGHTMARE_ITEM(
            "",
            "&4Creado por el extracto de una pesadilla."),

    GHOUL_ITEM(
            "",
            "&1Extraido del cuerpo de un necrófago."),

    SOUL_SPEED_MERGER(
            "",
            "&4Creado por el extracto de una pesadilla.",
            "",
            "&4&lHabilidad: &4Soul Speed Merge",
            "&6Al utilizar este item, tus",
            "&6botas equipadas recibiran el",
            "&6Encantamiento Soul Speed VI."),

    LOOTING_MERGER(
            "",
            "&eAntiguo artilugio utilizado",
            "&epor Barba Negra.",
            "",
            "&e&lHabilidad: &eLooting Merge",
            "&6Este item le da el encantamiento",
            "&6looting VI al objeto que lleves",
            "&6en la mano secundaria."),

    VOID_RESOURCE(
            "",
            "&7Creado utilizando las almas del vacio."),

    DELIGHT_ITEM(
            "",
            "&eExtraido de los minerales mas valiosos."),

    DELIGHT_RELIC(
            "",
            "&eCreado utilizando los restos",
            "&ede antiguas reliquias."),

    TRIDENT(
            "#CB9334Riptide &6&lV", //Simular que tiene riptive V
            "",
            "&cTan caliente y poderoso",
            "&ccomo el mismo infierno.",
            "",
            "&c&lHabilidad: &cConductividad Infernal",
            "&6Este tridente reduce el daño de caida ",
            "&6en un 75% al llevarlo en la mano principal."),


    VoidCluster(
            "",
            "&7Crafteado con los restos del vacio",
            "",
            "&7&lHabilidad: &7Maldición del tiempo",
            "&7Este objeto evita la maldición del tiempo"),


    ENDER_WAND(
            "",
            "&5Fabricada con los residuos de",
            "&5entidades de otra dimension",
            "",
            "&5&lHabilidad: &5Teleport",
            "&6Te Teletransporta hasta ",
            "&68 bloques hacia donde estas mirando."),

    MAGMA_TOTEM(
            "",
            "&eCrafteado con la esencia",
            "&ede los minerales más valiosos.",
            "",
            "&e&lHabilidad: &eMalachite Health",
            "&6Al llevar este totem equipado recibes",
            "&64 corazones de vida adicionales."),

    DELIGHT_TOOL(
            "",
            "&eCreado con los restos de la",
            "&eesencia de minerales antiguos."),

    IMMUNITY_RUNE(
            "",
            "&aCreada por los integrantes",
            "&ade civilizaciones pasadas.",
            "",
            "&a&lHabilidad: &aInmunidad",
            "&6Al utilizar esta runa, recibes",
            "&640 segundos de immunidad al daño."),

    RESISTANCE_RUNE(
            "",
            "&9Creada por los integrantes",
            "&9de civilizaciones pasadas.",
            "",
            "&9&lHabilidad: &9Resistencia",
            "&6Al utilizar esta runa, recibes",
            "&660 segundos de resistencia IV."),

    SPEED_RUNE(
            "",
            "&bCreada por los integrantes",
            "&bde civilizaciones pasadas.",
            "",
            "&b&lHabilidad: &bSpeed Boost",
            "&6Al utilizar esta runa, recibes",
            "&645 segundos de speed IV."),

    FIRE_RUNE(
            "",
            "&eCreada por los integrantes",
            "&ede civilizaciones pasadas.",
            "",
            "&e&lHabilidad: &eFire Aura",
            "&6Al utilizar esta runa, prendes",
            "&6en fuego a todos los mobs cercanos."),

    EXPLOSIVE_RUNE(
            "",
            "&4Creada por los integrantes",
            "&4de civilizaciones pasadas.",
            "",
            "&4&lHabilidad: &4Wither Shoot",
            "&6Al utilizar esta runa, disparas una",
            "&6wither skull que deja efectos",
            "&6negativos al impactar."),

    BERSERKER_RUNE(
            "",
            "&dCreada con los restos de",
            "&dcreaturas del vacio.",
            "",
            "&d&lHabilidad: &dBerserk",
            "&6Al utilizar esta runa, recibes",
            "&61 minuto de fuerza V y speed 3."),

    BLITZ_RUNE(
            "",
            "&dCreada con los restos de",
            "&dcreaturas del vacio.",
            "",
            "&d&lHabilidad: &dBlitz",
            "&6Al utilizar esta runa, recibes",
            "&63 minutos de speed 8."),

    PANIC_RUNE(
            "",
            "&dCreada con los restos de",
            "&dcreaturas del vacio.",
            "",
            "&d&lHabilidad: &dPanic Effect",
            "&6Al utilizar esta runa, recibes 30",
            "&6segundos de jump boost 9 y slow falling."),

    FROST_RUNE(
            "",
            "&dCreada con los restos de",
            "&dcreaturas del vacio.",
            "",
            "&d&lHabilidad: &dFrost Aura",
            "&6Al utilizar esta runa, dejas",
            "&6congelados a todos los mobs cercanos."),

    VOID_RUNE(
            "",
            "&dCreada con los restos de",
            "&dcreaturas del vacio.",
            "",
            "&d&lHabilidad: &d&l&k???",
            "&6Al utilizar esta runa, recibes",
            "&6todos los &6&l&k??? &6existentes."),
    KEYCARD(
            "",
            "&f&lSCP ",
            "&fSecure, Contain, Protect.",
            "&f05 Level KeyCard"

    ),
    RESURRECT_RUNE(
            "",
            "&4Creada por los integrantes",
            "&4de civilizaciones pasadas.",
            "",
            "&4&lHabilidad: &4Revived",
            "&6Revive a un jugador",
            "&6al azar al usarse",
            "&6solo se puede usar 1 vez.",
            "",
            "&6Desactivada Hasta El Dia &b&k??"),
    VOID_TOTEM(
            "",
            "&7Crafteado con las almas del Vacio.",
            "",
            "&7&lHabilidad: &bVoid Immunity",
            "&6Al utilizar este tótem, recibes",
            "&615 segundos de immunidad al daño.",
            "",
            "&c&l⚠ Advertencia Este totem Añade &4&l3 &cT&lotems a tus totems usados."
    ),




    ;
    public final List<Component> toList;
    Lore(String... lore) {
        this.toList = Arrays.stream(lore).map(ChatFormatter::component).collect(Collectors.toList());
    }



}
