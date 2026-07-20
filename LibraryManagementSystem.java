import java.util.*;
class Book {
    int bookId;
    String title;
    String author;
    boolean issued;
    
    Book(int bookId, String title, String author, boolean issued) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = issued;
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> list = new ArrayList<>();
        HashMap<Integer, Book> map = new HashMap<>();
        
        while(true) {
            
            System.out.println("***** Library Management System *****");
            
            System.out.println("\n1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.println();
            System.out.print("Enter Your Choice: ");
            
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    
                    System.out.print("Enter Title: ");
                    sc.nextLine();
                    String title = sc.nextLine();
                    
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    
                    System.out.println("Book Added!");
                    Book b = new Book(id, title, author, false);
                    list.add(b);
                    map.put(id, b);
                    break;
                    
                case 2:
                    System.out.println("Book Details: ");
                    
                    if(list.isEmpty()) {
                        System.out.println("No Books Available");
                    }
                    for(Book bb : list) {
                        System.out.println("Book ID: " + bb.bookId);
                        System.out.println("Book Title: " + bb.title);
                        System.out.println("Book Author: " + bb.author);
                        System.out.println("Issued: " + bb.issued);
                        System.out.println();
                    }
                    break;
                    
                case 3:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();
                    
                    if(map.containsKey(searchId)) {
                        Book book = map.get(searchId);
                        
                        System.out.println("Book Found!");
                        System.out.println("Book ID: " + book.bookId);
                        System.out.println("Book Title: " + book.title);
                        System.out.println("Book Author: " + book.author);
                        System.out.println("Issued: " + book.issued);
                        System.out.println();
                    } else {
                        System.out.println("Book Not Found");
                    }
                    break;
                    
                case 4:
                    System.out.print("Enter Book ID: ");
                    int issuedBook = sc.nextInt();
                    
                    if(map.containsKey(issuedBook)) {
                        Book bk = map.get(issuedBook);
                        
                        if(bk.issued == false) {
                            bk.issued = true;
                            System.out.println("Book Issued Successfully");
                        } else {
                            System.out.println("Book Already Issued");
                        }
                    }
                    break;
                    
                case 5:
                    System.out.print("Enter Book ID: ");
                    int returnedBook = sc.nextInt();
                    
                    if(map.containsKey(returnedBook)) {
                        Book bbb = map.get(returnedBook);
                        
                        if(bbb.issued == true) {
                            bbb.issued = false;
                            System.out.println("Book Returned Successfully");
                        } else {
                            System.out.println("Book Was Not Issued");
                        }
                    }
                    break;
                    
                case 6:
                    System.out.print("Enter Book ID: ");
                    int deleteBook = sc.nextInt();
                    
                    System.out.println("Book Details: ");
                    if(map.containsKey(deleteBook)) {
                        map.remove(deleteBook);
                        
                        for(int i=0; i<list.size(); i++) {
                            if(list.get(i).bookId == deleteBook) {
                                list.remove(i);
                                break;
                            }
                        }
                        System.out.println("Book Deleted Successfully");
                    } 
                    break;
                    
                case 7:
                    System.out.println("Exiting...");
                    return;
                    
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}