public class Item {
    String name;
    String description;

    public Item(String name, String description){
        this.name = name;
        this.description = description;
    }

    public void itemDescription(){
        System.out.println(description);
    }

    public void itemAnalyse(){
        System.out.println("Testes futuros");
    }
}
