package com.berta.game.core.character.generators;

import java.util.List;
import java.util.Random;

public class NameGenerator {
    public static final List<String> NAMES = List.of(
            "Aelric", "Aelthar", "Aerin", "Aldric", "Aldren", "Althaea", "Amarion", "Anselm",
            "Aranthor", "Aric", "Arlen", "Armand", "Artemis", "Asgorn", "Ashryn", "Asterion",
            "Astrid", "Aurelia", "Aurelion", "Avaryn", "Balor", "Balthor", "Belric", "Bendrin",
            "Beren", "Berric", "Bram", "Brennor", "Briala", "Caelum", "Caeric", "Caldor",
            "Calen", "Calyth", "Caradoc", "Cedric", "Cerys", "Ciaran", "Corvin", "Darian",
            "Dael", "Daeron", "Dain", "Dalfon", "Delric", "Demeris", "Doran", "Draven",
            "Duran", "Eadric", "Eamon", "Eldric", "Eldrin", "Elira", "Elowen", "Elric",
            "Ember", "Emrys", "Eryndor", "Evander", "Faelan", "Faelith", "Fendrel", "Fenric",
            "Fenwyn", "Galen", "Garrick", "Gavriel", "Gendry", "Geran", "Gildor", "Gorath",
            "Grimwald", "Hadrian", "Halric", "Haldor", "Harlan", "Havric", "Heliora", "Heron",
            "Ilyan", "Ilyra", "Inara", "Isolde", "Jareth", "Jorund", "Kael", "Kaelan",
            "Kaelis", "Kaeron", "Kaldor", "Kieran", "Korvin", "Lareth", "Leoric", "Lirien",
            "Lucan", "Lucius", "Lyra", "Maelis", "Maeron", "Marek", "Marwyn", "Melisandre",
            "Merric", "Mira", "Nadira", "Nael", "Naeris", "Nareth", "Nerion", "Nerissa",
            "Nivian", "Oberon", "Orin", "Orwyn", "Osric", "Perrin", "Quillon", "Rael",
            "Raelin", "Ragnar", "Ravyn", "Renwick", "Rhiannon", "Roderic", "Rowan", "Sable",
            "Sael", "Sariel", "Selene", "Seraphine", "Seric", "Soren", "Sylas", "Sylvie",
            "Theron", "Thorin", "Torren", "Ulric", "Valen", "Valeria", "Varyn", "Vael",
            "Velora", "Veradis", "Veylan", "Vhalor", "Virel", "Weylin", "Wulfric", "Xandor",
            "Xelara", "Yorath", "Ysolde", "Zarek", "Zavian", "Zelric", "Zorath", "Zyra",
            "Abyssal", "Amber", "Ashen", "Blight", "Bloodmoon", "Brightforge", "Bronzeclaw",
            "Cinder", "Crystal", "Dawnstar", "Duskwind", "Emberfall", "Evernight", "Frostmere",
            "Glimmer", "Gravetide", "Hallow", "Ironbark", "Ironveil", "Moonwhisper", "Nightbloom",
            "Nightfall", "Oakheart", "Onyx", "Pyre", "Quicksilver", "Ravencrest", "Shadowfen",
            "Silverwind", "Stormcrown", "Sunspire", "Thornroot", "Umber", "Verdant", "Violet",
            "Wintermere", "Wyvern", "Dreadmoor", "Starfall", "Dragonspire", "Blackthorn",
            "Whiteoak", "Goldleaf", "Redwynd", "Bluevale", "Greenhollow", "Ashgrove",
            "Mistwood", "Fallowmere", "Wolfen", "Hawthorne", "Ridgewatch", "Deepdelve",
            "Skyrend", "Stoneveil", "Emberthorn", "Frostbane", "Grimhold", "Lionshade",
            "Duskforge", "Silversong", "Brighthelm", "Darkwater", "Stormreach", "Sunvale"
    );

    public static String getRandomName(Random random) {
        return NAMES.get(random.nextInt(NAMES.size()));
    }
}
