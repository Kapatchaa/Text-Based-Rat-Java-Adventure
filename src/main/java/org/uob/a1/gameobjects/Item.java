package org.uob.a1.gameobjects;

public class Item {
    private String name;
    private String description;
    private Room usedIn;
    private String usedText;
    private String type;
    private Object target;

    public Item(String name, String description, Room usedIn, String usedText, String type, Object target) {
        this.name = name;
        this.description = description;
        this.usedIn = usedIn;
        this.usedText = usedText;
        this.type = type;
        this.target = target;
    }

    public String getDescription(){
        return this.description;
    }

    public String getName(){
        return this.name;
    }

    public Room getUsedIn(){
        return this.usedIn;
    }

    public Object getTarget(){
        return this.target;
    }

    public String getType(){
        return this.type;
    }

    public String use(){
        return this.usedText;
    }
}
