class Books {

   static String title;
   static String author;
   static Long ratings;
   static Long reviews;
   static Long price;
   static String offer;
   static String pages;
   static String language;
   static String salepackage;

   public static void main(String[] anything){

       title = "Java Programming";
       author = "James Gosling";
       ratings = 18000l;
       reviews = 2500l;
       price = 499l;
       offer = "20% off";
       pages = "350 pages";
       language = "English";
       salepackage = "1 Book";

      System.out.println(title);
      System.out.println(author);
      System.out.println(ratings);
      System.out.println(reviews);
      System.out.println(price);
      System.out.println(offer);
      System.out.println(pages);
      System.out.println(language);
      System.out.println(salepackage);
   }
}
