import java.util.*;

public class Player {
    Room currentRoom;
    List<Item> inventory = new ArrayList<>();

    public Player(Room startingRoom){
        this.currentRoom = startingRoom;
    }

    public void showInventory(){
        if(inventory.isEmpty()){
            System.out.println("Nothing...");
        } else {
            for(Item i : inventory){
                System.out.println(i.name + " ");
            }
            System.out.println();
        }
    }

    public boolean checkIfItemExistOnInventory(String itemName){
        for(Item i : inventory){
            if(i.name.equals(itemName)){
                return true;
            }
        }
        return false;
    }

    public void passDoor(){

    }
}
