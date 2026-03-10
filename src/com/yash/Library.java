package com.yash;

import java.util.ArrayList;

public class Library{

    ArrayList<Book> books= new ArrayList<>();

    void addBook(Book book){
        boolean bookExists=false;
        for (Book i:books) {
            if(book.name.equals(i.name)){
                bookExists=true;
                break;
            }
        }
        if(bookExists){
            System.out.println(book.name + " book is already present.");}
        else{
            books.add(book);
            System.out.println(book.name + " book added successfully");
        }
    }

    void issueBook(Book book){
        boolean bookExists=false;
        for (Book i:books) {
            if(book.name.equals(i.name)){
                bookExists=true;
                if (!i.isIssued){
                    i.isIssued=true;
                    System.out.println(i.name + " book issued successfully");
                }else {
                    System.out.println(i.name + " book is already issued.");
                }
                return;
            }
        }
        if(!bookExists){
            System.out.println(book.name +" book does not exists in library.");
        }
    }


    void returnBook(Book book){
        boolean doesExist = false;
        for(Book i:books){
            if(i.name.equals(book.name)){
                doesExist=true;
                if(!i.isIssued){
                    System.out.println(i.name + " book was never issued");
                    return;
                }else {
                    i.isIssued=false;
                    System.out.println(i.name + " book is returned successfully.");
                    return;
                }
            }
        }
        if(!doesExist){
            System.out.println(book.name + " book does not exist in library");
        }
    }

    void displayAvailableBooks(){
        boolean availableFound=false;
        for(Book i:books){
            if(!i.isIssued){
                if(!availableFound){
                    System.out.println("Remaining books in Library:");
                }
                availableFound=true;
                System.out.println("Name: "+i.name + " | " + "Book ID: " + i.id);
            }
        }
        if(!availableFound){
            System.out.println("All books are issued . There is no remaining book in library.");
        }
    }

    void displayIssuedBooks(){
        boolean issuedFound=false;
        for(Book i:books){
            if(i.isIssued){
                if(!issuedFound){
                    System.out.println("Issued books from Library:");
                }
                issuedFound=true;
                System.out.println("Name: "+i.name + " | " + "Book ID: " + i.id);
            }
        }
        if(!issuedFound){
            System.out.println("No book is issued from library.");
        }
    }



}
