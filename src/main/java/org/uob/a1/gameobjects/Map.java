package org.uob.a1.gameobjects;

public class Map {
    private Room currentRoom;
    private Player player = new Player();
    private Score score = new Score();
    private boolean isRunning = true;
    public Map(Room startingRoom) {
        this.currentRoom = startingRoom;
    }

    public Map() {
        Room R0 = new Room("Sewer Entrance", "The Sewer Entrance is the main hotspot for all rats to meet up. Famously Pink Rat performed a fesitval here."); // Room declerations 
        Room R1 = new Room("Garbage Dump", "The Garbage Dump well... it's kinda in the name."); 
        Room R2 = new Room("Throne Room", "The Throne Room is the largest room in the sewer dedicated to the Rat King who guards a suspicious metal door.");
        Room R3 = new Room("Ceremoncy Plaza", "The Ceremony Plaza is an meuseum dedicated to one item. The Fancy Cheese. It's loved and admired by every rat.");
        Room R4 = new Room("Tech Tunnels", "The Tech Tunnels are a selection of excibated paths created by human phone users.");
        Room R5 = new Room("Vault", "The Vault is used to store the Rat King's most valuable item which currently is your wife."); 
        
        Exit R0North = new Exit("north", R4, false); // Exit declerations
        R0.addExit(R0North); // Assignment to room
        Exit R0South = new Exit("south", R2, false);
        R0.addExit(R0South);
        Exit R0East = new Exit("east", R1, false);
        R0.addExit(R0East);
        Exit R0West = new Exit("west", R3, false);
        R0.addExit(R0West);
        
        Exit R1West = new Exit("west", R0, false);
        R1.addExit(R1West);
        
        Exit R2North = new Exit("north", R0, false);
        R2.addExit(R2North);
        Exit R2East = new Exit("east", R4, false);
        R2.addExit(R2East);
        Exit R2West = new Exit("west", R5, true);
        R2.addExit(R2West);
        
        Exit R3East = new Exit("east", R0, false);
        R3.addExit(R3East);
        
        Exit R4East = new Exit("east", R0, false);
        R4.addExit(R4East);
        Exit R4West = new Exit("west", R2, false);
        R4.addExit(R4West);
        
        Exit R5East = new Exit("east", R2, false);
        R5.addExit(R5East);

        Item R3Item = new Item("Fancy Cheese", "A piece of cheese displayed for it's amazing and perfect ratio of cheese to cheese.", R2, "The Cheese was so fancy that the rat king took it and ran.", "key", R2West);// Item declerations
        R3.addItem(R3Item); // assignment to room

        Item R4Item = new Item("Techy Cheese", "A piece of cheese left behind by a human phone user that intertwined with the cables in the tunnel.", R2, "The Cheese was not so fancy. The Rat King stared at you.", "False Key", R2West);
        R4.addItem(R4Item);

        Item R1Item = new Item("Moldy Cheese", "A piece of cheese left for a bit toooo long. Even rats have standards.", R5, "And the punchline is... \n To get to the cheese. HAHA! I hope that was worth it.", "joke key", R2West); 
        R1.addItem(R1Item);

        Npc R2NPC = new Npc("Rat King", "HAHA! I am the Rat King, I have taken your wife. I will never let her go. (well unless I have some fancy cheese)");
        R2.addNpc(R2NPC);

        Npc R5NPC = new Npc("Rat Wife", "Thank you for saving me Rat Husband. As a reward, here is a joke \n Why did the rat cross the road? If you want the punchline, get me some moldy cheese.");
        R5.addNpc(R5NPC);

        setCurrentRoom(R0);
        Map theMap = new Map(R0);
        
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        this.isRunning = running;
    }

    public void setCurrentRoom(Room room){
        this.currentRoom = room;
    }
    
    public Room getCurrentRoom() {
        return this.currentRoom;
    }

    public Player getPlayer(){
        return this.player;
    }

    public Score getScore(){
        return this.score;
    }
}
