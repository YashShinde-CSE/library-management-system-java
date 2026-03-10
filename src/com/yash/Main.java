package com.yash;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lab=new Library();
        Scanner in=new Scanner(System.in);


        while(true){
            System.out.println("----Yash`s Library----");
            System.out.println("1 Add Book");
            System.out.println("2 Issue Book");
            System.out.println("3 Return Book");
            System.out.println("4 Display Available Books");
            System.out.println("5 Display Issued Books");
            System.out.println("6 Exit");

            System.out.println();
            System.out.print("Enter choice:");
            int choice= in.nextInt();

            switch (choice){
                case 1:{
                    Book book=new Book();
                    System.out.print("Enter book name:");
                    String name=in.next();
                    book.name=name;

                    System.out.print("Enter book Id:");
                    int id=in.nextInt();
                    book.id=id;

                    lab.addBook(book);
                    System.out.println();
                    break;}

                case 2:{
                    Book book =new Book();
                    System.out.print("Enter book name:");
                    String name2=in.next();
                    book.name=name2;

                    lab.issueBook(book);
                    System.out.println();
                    break;}

                case 3:{
                    Book book =new Book();
                    System.out.print("Enter book name:");
                    String name3=in.next();
                    book.name=name3;

                    lab.returnBook(book);
                    System.out.println();
                    break;}

                case 4:{
                    lab.displayAvailableBooks();
                    System.out.println();
                    break;}

                case 5:{
                    lab.displayIssuedBooks();
                    System.out.println();
                    break;}


                case 6:{
                    System.out.println("Exiting program....");
                    System.out.println();
                    return;
                }
            }
        }

    }
}
