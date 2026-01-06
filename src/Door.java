import java.util.*;

public class Door {
    String name;
    String description;
    String validKey;
    boolean locked;

    public Door(String name, String description, String validKey, boolean locked){
        this.name = name;
        this.description = description;
        this.validKey = validKey;
        this.locked = locked;
    }

    public boolean unlockDoor(Player player, String item){
        if(!locked){
            System.out.println("Doors already unlocked");
            return true;
        } if(player.checkIfItemExistOnInventory(item) && validKey.equals(item)){
            System.out.println("Door unlock");
            return false;
        }
        return true;
    }


}
