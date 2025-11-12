public class rectangle{
    private double width;
    private double length;

    public rectangle(double width, double length){
        this.width = width;
        this.length = length;
    }
    public double calculateArea(){


        return width*length;
    }
    public void display(){
        System.out.println(" les parametre sont ");
        System.out.println(" longuer :  "+length);
        System.out.println(" largeur :  "+width);
        System.out.println(" l'air est : "+calculateArea());
    }
    public static void main(){
        rectangle R1 = new rectangle(10,20);
        R1.display();
    }

}