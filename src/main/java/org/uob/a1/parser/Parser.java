package org.uob.a1.parser;

import org.uob.a1.gameobjects.*;

public class Parser {

    public Parser() {}

    public String parse(Map map, String input) {
        input = input.toLowerCase();
        Draw draw = new Draw();
        Room theRoom = map.getCurrentRoom();
        Item theItem = theRoom.getItem();
        Player thePlayer = map.getPlayer();
        Item thePlayerItem = thePlayer.getItem();
        Npc theNpc = theRoom.getNpc();
        Score theScore = map.getScore();
        String theItemName = "WBAEV7O8 NWR4V";
        String theNpcName = "WBAEV7O8 NWR4V";
        String thePlayerItemName = "WBAEV7O8 NWR4V"; //to inatlise before if
        if (theItem != null){
            theItemName = theItem.getName();
            theItemName = theItemName.toLowerCase();
        }
        if (theNpc != null){
            theNpcName = theNpc.getName();
            theNpcName = theNpcName.toLowerCase();
        }
        if (thePlayerItem != null){
            thePlayerItemName = thePlayerItem.getName();
            thePlayerItemName = thePlayerItemName.toLowerCase();
        }

        draw.update(theRoom, thePlayerItem); // used for non-change to save lines, repeats on map change
        // move
        
        if (input.equals("move north")) {
            Exit exit = theRoom.getExit("north");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved North. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        }

        else if (input.equals("move south")) {;
            Exit exit = theRoom.getExit("south");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved South. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        }

        else if (input.equals("move west")) {
            Exit exit = theRoom.getExit("west");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved West. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        }

        else if (input.equals("move east")) {
            Exit exit = theRoom.getExit("east");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved East. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        } 
        
        // look

        else if (input.equals("look")){
            return theRoom.toString(theItem, theNpc);
        }


        // look item

        else if (input.equals("look "+theItemName)){
            return theItem.getDescription();
        }


        // inventory
            
        else if (input.equals("inventory")){
            return thePlayer.displayItem();
        }

        // take
            
        else if ((input.equals("take "+theItemName) || input.equals("get "+theItemName)) && theItem != null){
            if (thePlayer.addItem(theItem).equals("NA")){
                return "You are already carrying a piece of cheese. Rats aren't that strong you know.";
            } else {
                theRoom.removeItem();
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You have taken the "+theItemName+".";
            }
        }

        // drop

        else if (input.equals("drop")){
            if (thePlayer.canRemoveItem().equals("NA")){
                return "You are not holding a piece of cheese to drop.";
            } else {
                if (theRoom.canRemoveItem() == false){
                    String droppedItem = thePlayer.getItem().getName();
                    theRoom.addItem(thePlayer.getItem());
                    thePlayer.removeItem();
                    draw.update(map.getCurrentRoom(), thePlayer.getItem());
                    return "You have dropped " +droppedItem+".";
                } else {
                    return "There is already a piece of cheese here. You cannot drop another.";
                }
            }
            
        }

        // use

        else if (input.equals("activate "+ thePlayerItemName) || input.equals("use "+ thePlayerItemName)){
            if (theRoom == thePlayerItem.getUsedIn()){
                if (thePlayerItem.getType().equals("key")){
                    Exit unlockedExit = (Exit) thePlayerItem.getTarget();
                    unlockedExit.unlock();
                    theRoom.removeNpc();
                    thePlayer.removeItem();
                    draw.update(map.getCurrentRoom(), thePlayer.getItem());
                    theScore.update("unlock");
                }
                thePlayer.removeItem();
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return thePlayerItem.use();
            }
            return "You can't do that here.";
        }

        else if (input.equals("talk "+theNpcName) || (input.equals("talk to "+theNpcName))){
            return theNpc.getName() + " says " + theNpc.getDialogue();
    
        }

        // score

        else if (input.equals("score")){
            return "Your current score is: " + theScore.getScore()+".";
        }

        // help me

        else if (input.equals("help")){
            return "Here is a list of commands:"
            +"\n move <direction> (to Move in: North, East, South, West)"
           +"\n look (To gain information about the area)"
           +"\n look <item> (To gain information about an item in an area)"
           +"\n take/get <item> (To take an item in an area)"
           +"\n inventory (To see what item you are holding)"
           +"\n use/activate <item> (To use an item in an area)"
           +"\n drop (To drop the item you are holding)"
           +"\n talk/talk to <npc> (To talk to an NPC in an area)"
           +"\n score (To see your current score)"
           +"\n quit/exit (To leave my game... don't make me cry)"
           +"\n help (To see this message (shocker))";
        }
        // quit
        
        else if ((input.equals("quit")) || (input.equals("exit"))){
            map.setRunning(false);
            return "You have quit the game."; 
        } else {
            return "Not a valid input. Please try again.";
        }  
    }
}
