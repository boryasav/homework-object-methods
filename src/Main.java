public class Main {
    public static void main(String[] args) {
        Author stephenKing = new Author("Stephen", "King"),
                richardMatheson = new Author("Richard", "Matheson");

        Book myFavoriteBook = new Book("I Am Legend", richardMatheson, 1954),
                brotherFavoriteBook = new Book("The Shining", stephenKing, 1977);

        myFavoriteBook.setPublishingYear(2000);

        Book theShining = new Book("The Shining", stephenKing, 2008);

        System.out.println(brotherFavoriteBook.equals(theShining));
    }
}