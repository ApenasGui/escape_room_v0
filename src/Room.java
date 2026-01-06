import java.util.*;

public class Room {
    String name;
    String description;
    List<Item> items = new ArrayList<>();
    Map<String, Door> doors = new HashMap<>();

    public Room(String name, String description){
        this.name = name;
        this.description = description;
    }

    public void addItems(Item item){
        items.add(item);
    }

    public void addDoors(String direction, Door door){
        doors.put(direction, door);
    }

    public String describe(){
        return description;
    }
    public void searchItems(){

        if(!items.isEmpty()){
            System.out.println("You see: ");
            for (Item i : items){
                System.out.println(i.name + " ");
            }
            System.out.println();
        } else {
            System.out.println("There's no item in this room");
        }
    }

    public String seeDoors(){
        System.out.println("Doors: ");

        for(String d : doors.keySet()){
            return doors + " ";
        }
        System.out.println();
        return "";
    }

}
