package org.uob.a1.gameobjects;

public class Exit {
    private boolean locked;
    private Room destination;
    private String name;

    public Exit(String name, Room destination, boolean locked) {
        this.locked = locked;
        this.destination = destination;
        this.name = name;
    }

    public Room getDestination(){
        return destination;
    }

    public String getName(){
        return name;
    }

    public boolean getLocked(){
        return locked;
    }

    public void unlock(){
        this.locked = false;
    }
}
