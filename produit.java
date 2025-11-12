public class produit{
    private int id;
    private String name;
    private int age;

    public produit(int id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }
    public void  displayProduit(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public static void main(String[] args) {
        produit p1 = new produit(101, "Laptop", 8500);
        p1.displayProduit();
    }

}