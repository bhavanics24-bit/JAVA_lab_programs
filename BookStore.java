import java.util.Scanner;
class Book{
    private String name;
    private String author;
    private double price;
    private int numpages;

    public Book(String name,String author,double price,int numpages)
    {
        this.name=name;
        this.author=author;
        this.price=price;
        this.numpages=numpages;
    }
    public String getName(){
        return name;
    }
    public String getAuthor(){
        return author;
    }
    public double getprice(){
        return price;
    }
    public int getnumpages(){
        return numpages;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAuthor(String author){
        this.author=author;
    }
    public void setprice(double price){
        this.price=price;
    }
    public void setnumpages(int numpages){
        this.numpages=numpages;
    }
    @Override
    public String toString(){
        return "Book Details:\n"+"Name:"+name+"\n"+"Author:"+author+"\n"+"Price:"+String.format("%2f",price)+"\n"+"Number of Pages:"+numpages;
    }
}
public class BookStore{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the number of books to create:");
        int n=scanner.nextInt();
        scanner.nextLine();

        Book[] books=new Book[n];

        for(int i=0;i<n;i++){
            System.out.println("\n Enter details for Book"+(i+1)+":");
            
            System.out.print("ENTER BOOK NAME:");
            String name=scanner.nextLine();

            System.out.print("ENTER AUTHOR NAME:");
            String author=scanner.nextLine();

            System.out.print("ENTER PRICE:");
            double price=scanner.nextDouble();

            System.out.print("ENTER NUMBER OF PAGES:");
            int numpages=scanner.nextInt();

            scanner.nextLine();

            books[i]=new Book(name,author,price,numpages);
        }
        System.out.println("DISPLAYING BOOK DETAILS\n");
        for(int i=0;i<n;i++){
            System.out.println("\n"+books[i].toS2tring());
        }
        scanner.close();
    }
}
