import java.util.Scanner;

class Book{
int Id;
String bookName, bookAuther;
void display(){
    System.out.println("Id: "+Id+"  |  Book Name: "+bookName+"  |  Author: "+bookAuther);
}
 Book(int Id, String bookName,String bookAuther){
    this.Id=Id;
    this.bookName=bookName;
    this.bookAuther=bookAuther;
}


}

public class LibraryManangementSystem {
   static Scanner sc = new Scanner(System.in);
     static Book[] books = new Book[100];
    static int bookcount= 0;
    
public  static void addBook(){
    System.out.println("enter book id ");
    int Id= sc.nextInt();
    sc.nextLine();
    System.out.println("enetr book name");
    String bookName=sc.nextLine();
    System.out.println("enetr book auther name ");
    String bookAuther= sc.nextLine();

    books[bookcount] = new Book(Id, bookName,bookAuther);
    bookcount++;
    System.out.println("Book added successfully\n");
    
}
public static void viewBook(){
    if(bookcount==0){
System.out.println("Books are not available in Library  ");
    }else{
        System.out.println("Books available in the library:\n");
        for(int i=0; i<bookcount; i++){
            books[i].display();
        }
}
}
 public static void searchBook(){
    System.out.println("Enter book id to search:");
    int Id= sc.nextInt();
    boolean found = false;
    for(int i=0; i<bookcount; i++){
        if(books[i].Id==Id){
            System.out.println("Book found:");
            books[i].display();
            found = true;
            break;
        }
    }
    if(!found) System.out.println("Book not found.");
    
    }
    public static void deleteBook(){
        System.out.println("Enter book id to delete:");
        int Id= sc.nextInt();
        boolean found = false;
        for(int i=0; i<bookcount; i++){
            if(books[i].Id==Id){
                for(int j=i; j<bookcount-1; j++){
                    books[j]= books[j+1];

                }
                books[bookcount-1]= null;
                bookcount--;
                System.out.println("Book deleted successfully.");
                found = true;
                break;
            }
        }
        if(!found) System.out.println("Book not found.");
    }
    
    public static void updateBook(){
        System.out.println("Enter book id to update:");
        int Id = sc.nextInt();
        sc.nextLine();
        boolean found = false;
        for(int i=0; i<bookcount; i++){
            if(books[i].Id==Id){
                System.out.println("Enter new book name (leave blank to keep current):");
                String name = sc.nextLine();
                System.out.println("Enter new author name (leave blank to keep current):");
                String author = sc.nextLine();
                if(!name.isBlank()) books[i].bookName = name;
                if(!author.isBlank()) books[i].bookAuther = author;
                System.out.println("Book updated successfully.");
                found = true;
                break;
            }
        }
        if(!found) System.out.println("Book not found.");
    }
    
    
 

 
public static void main(String[] args) {
    
    System.out.println("Welcome to the Library Management System");
    int choice;
        do {
            System.out.println("\n--- *******Library Management System Menu****** ---");
            System.out.println("1. Add Book ");
            System.out.println("2. View Book ");
            System.out.println("3. Search Book ");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewBook();
                    break;
                    case 3:
                        searchBook();
                        break;
                        case 4:
                            updateBook();
                            break;
                        case 5:
                            deleteBook();
                            break;
                    case 6:
                        System.out.println("Exit.");
                        break;
                default:
                    System.out.println("invalid choice ! Try gain");
                    break;
            }
        }while (choice !=6);
        sc.close();
}
}  
