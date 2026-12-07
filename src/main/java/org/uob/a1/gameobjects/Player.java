package org.uob.a1.gameobjects;

public class Player {
    private Item playerItem;
    
    public Player(){
        playerItem = null;
    }

    public String addItem(Item item){
        if (playerItem != null){
            return "NA";
        } else {
            playerItem = item;
            return "success";
        }
    }

    public String canRemoveItem(){
        if (playerItem == null){
            return "NA";
        } else {
            return "success";
        }
    }

    public void removeItem(){
        playerItem = null;
    }

    public String displayItem(){
        if (playerItem != null){
            return "Your item is "+ playerItem.getName()+".";
        } else {
            return "You have no item.";
        }
    }

    public Item getItem(){
        return playerItem;
    }
}

