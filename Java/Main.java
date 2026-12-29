

public class Main {
    public static void main(String[]args) {

        MonsterCard darkMagician = new MonsterCard(
                    "Dark Magician",
                    "The ultimate wizard in terms of attack and defense.",
                    "Normal",
                    "46986414",
                    "Spellcaster",
                    "Dark",
                    7,
                    2500,
                    2100
                    

        );


        MonsterCard blueEyesDragon = new MonsterCard(
                    "Blue-Eyes White Dragon",
                    "This legendary dragon is a powerful engine of destruction.",
                    "Normal",
                    "89631139",
                    "Dragon",
                    "LIGHT",
                    8,
                    3000,
                    2500
        );

        SpellCard mysticalSpaceTyphoon = new SpellCard(
                    "Mystical Space Typhhon",
                    "Target 1 Spell/Trap on the field; destroy that target.",
                    "Spell",
                    "05318639",
                    "Quick-Play"
        );

        SpellCard monsterReborn = new SpellCard(
                    "Monster Reborn",
                    "Target 1 monster in either GY; Special Summon it.",
                    "Spell",
                    "83764718",
                    "Normal"
        );

        TrapCard mirrorForce = new TrapCard(
                    "Mirror Force",
                    "When an opponent's monster declares an attack: Destroy all your opponent's Attack Position monsters.",
                    "Trap",
                    "44095762",
                    "Normal"
        );

        //Create collection manager
        CardCollection myCollection = new CardCollection();

        //Add Cards to collection
        myCollection.addCard(blueEyesDragon);
        myCollection.addCard(darkMagician);
        myCollection.addCard(mysticalSpaceTyphoon);
        myCollection.addCard(monsterReborn);
        myCollection.addCard(mirrorForce);
       //Display all cards
        myCollection.displayCollection();

        //Test Boolean methods
        System.out.println(blueEyesDragon.isStrongMonster());
        System.out.println(blueEyesDragon.isHighLevel());

        //Display Totalcards
        System.out.println("Total Cards: " + myCollection.getTotalCards());

        // Create two different versions of Blue-Eyes White Dragon

        CollectionItem blueEyesCommon = new CollectionItem(
            blueEyesDragon,
            "Common",
            "Unlimited",
            2
        );

        CollectionItem blueEyesUltraRare = new CollectionItem(
            blueEyesDragon,
            "Ultra Rare",
            "1st Edition",
            1
        );

        System.out.println("\n--- Blue-Eyes Common ---");
        blueEyesCommon.displayItem();

        System.out.println("\n--- Blue-Eyes Ultra Rare ---");
        blueEyesUltraRare.displayItem();

        blueEyesCommon.addQuantity(1);
        blueEyesCommon.addQuantity(0);
        blueEyesCommon.addQuantity(-2);

        blueEyesCommon.removeQuantity(5);
        blueEyesCommon.addQuantity(2);

        System.out.println("\n--- Removal Tests ---");

        blueEyesCommon.removeQuantity(1);
        blueEyesCommon.displayItem();

        blueEyesCommon.removeQuantity(5);
        blueEyesCommon.displayItem();

        blueEyesCommon.removeQuantity(-1);
        blueEyesCommon.displayItem();

        blueEyesCommon.addQuantity(2);
        blueEyesCommon.displayItem();

        System.out.println("\n--- After Quantity Tests ---");
        blueEyesCommon.displayItem();

    }
}
