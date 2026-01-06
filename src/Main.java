import java.util.*;

void main() {
    Scanner playerTexts = new Scanner(System.in);

    Item keyForRoom2 = new Item("key","A yellow key");
    Item lighter = new Item("lighter", "old lighter");

    Room bedroom = new Room("bedroom", "A bed, a table and a chair");
    Door doorForRoom2 = new Door("Door", "A yellow door", "key", true);

    bedroom.addItems(keyForRoom2);
    bedroom.addItems(lighter);

    bedroom.addDoors("North", doorForRoom2);

    Player player = new Player(bedroom);

    boolean gameRunning = true;

    System.out.println("You wake in a bed");
    System.out.println("Type 'help' to see the commands");

    while(gameRunning){
        System.out.println("You see a " + bedroom.describe());
        System.out.print("What do you want to do? \n > ");

        String playerAction = playerTexts.nextLine().toLowerCase();
        String[] commands = playerAction.split(" ");

        switch (commands[0]) {
            case "exit" -> {
                System.out.println("Confirm exit: YES or NO");
                String exitConfirmation = playerTexts.nextLine().toLowerCase();
                if (exitConfirmation.equals("yes")) {
                    gameRunning = false;
                } else {
                    System.out.println("Continuing game");
                }
            }

            case "help" -> System.out.println(" TEST \n SEE \n EXIT \n");

            case "test" -> System.out.println("Command is working!! \n");

            case "see" -> {
                // aqui vai só resetar o jogo, não precisa colocar comando de describe já que o inicio já mostra
            }

            case "inventory" -> player.showInventory();

            case "take" -> {
                Item lootedItem = null;
                for(Item i : player.currentRoom.items){
                    System.out.println("You see " + i.name);
                }

                System.out.println("Pickup...");
                String playerLootSelection = playerTexts.nextLine().toLowerCase();

                for(Item i : player.currentRoom.items){
                    if (i.name.equalsIgnoreCase(playerLootSelection)){
                        lootedItem = i;
                    }
                }

                if(lootedItem != null){
                    player.currentRoom.items.remove(lootedItem);
                    player.inventory.add(lootedItem);
                    System.out.println("You take the " + lootedItem.name);
                }
            }

            case "go" -> {
                String doorInTheCurrentRoom = player.currentRoom.doors.toString();
                System.out.println(doorInTheCurrentRoom);
                System.out.println("Choose direction: ");
                String playerDirectionChoice = playerTexts.nextLine().toLowerCase();

                    if (playerDirectionChoice.equals("north")) {
                        System.out.println("You see a locked yellow door");
                        System.out.println("Try 'OPEN'. If locked try 'USE' + 'ITEM' ");
                    }
                    else if (playerDirectionChoice.equals("back")) {
                        System.out.println("You step away from the door, for now");
                    }
                    else {
                        System.out.println("Theres no door in this direction");
                    }

            }
            default -> System.out.println("Command not found. Try Using 'help' to see all commands available");
        }
    }
    System.out.println("Closing game");
    playerTexts.close();
}