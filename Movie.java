public  class Movie{
    private String  title;
    private int  rating;
    public Movie(String title,  int rating){
        this.title= title;
        this.rating = rating;
    }


public void displayRating() {
    System.out.println(" Movie: " + title);
    System.out.println(" Rating: " + rating);
  if (rating>8){
    System.out.println("Excellent");
  }
    else
         if(rating<= 8 &&  rating>=5)
    {
        System.out.println("good");
    }
         else {
             System.out.println("poor");
         }}
    public static void main(String[] args) {
        Movie m1 = new Movie("titanic", 9);
        m1.displayRating();
         }
}