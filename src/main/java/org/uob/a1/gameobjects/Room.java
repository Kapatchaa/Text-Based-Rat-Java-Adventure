package org.uob.a1.gameobjects;

public class Room {
    private String name;
    private String description;
    private Exit North; //exits
    private Exit South;
    private Exit West;
    private Exit East;
    private Item item;
    private Npc npc;

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
        this.North = null; 
        this.South = null;
        this.West = null;
        this.East = null;
        this.item = null;
        this.npc = null;
        
    }

    public void addExit(Exit exit) {
        String direction = exit.getName();
        if (direction == "north"){
            North = exit;
        }
        else if (direction == "south"){
            South = exit;
        }
        else if (direction == "west"){
            West = exit;
        }
        else if (direction == "east"){
            East = exit;
        }
        
    }
    public Exit getExit(String direction){
        if (direction == "north"){
            return North;
        }
        else if (direction == "south"){
            return South;
        }
        else if (direction == "west"){
            return West;
        }
        else if (direction == "east"){
            return East;
        } else {
            return null;
        }
    }

    public void addItem(Item item) {
        this.item = item;
    }

    public void removeItem(){
        this.item = null;
    }

    public boolean canRemoveItem(){
        if (item == null){
            return false;
        } else {
            return true;
        }
    }

    public Item getItem(){
        return this.item;
    }

    public void addNpc(Npc npc) {
        this.npc = npc;
    }

    public void removeNpc() {
        this.npc = null;
    }

    public Npc getNpc() {
        return this.npc;
    }

    public String getName(){
        return this.name;
    }

    public String getDescription(){
        return this.description;
    }

    public String toString(Item item, Npc npc){
        String possibleExits = "";
        String possibleItem = "";
        String possibleNpc = "";
        if (this.North != null) {
            possibleExits += "north" + " ";
        }
        if (this.West != null) {
            possibleExits += "west"+ " ";
        }
        if (this.South != null) {
            possibleExits += "south"+ " ";
        }
        if (this.East != null) {
            possibleExits += "east"+ " ";
        }
        if (this.item != null) {
            possibleItem = "\n There is an item in this room called "+item.getName()+ ".";
        }
        if (this.npc != null) {
            possibleNpc = "\n There is an Npc in this room called "+npc.getName()+ ".";
        }
        return "You are currently in "+this.name+ ": "+this.description+"\n The possible exits are: "+possibleExits + possibleNpc + possibleItem;
    }
}
