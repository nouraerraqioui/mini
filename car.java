public class car{
    private String brand;
    private String model;
    private int year;

    public car(){
        this.brand ="Unknown" ;
        this.model ="Unknown" ;
        this.year =0;
    }
    public car(String brand, String model, int year){
        this.brand=brand;
        this.model=model;
        this.year=year;
    }
 public void displayCar(){
        System.out.println("le brand est : "+brand);
        System.out.println("le model est : "+model);
        System.out.println("le year est : "+year);
 }
    public static void main(String[] args) {

        car car1 = new car("Toyota", "Corolla", 2020);
        car1.displayCar();
    }

}