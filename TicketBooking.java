package com.example;

import java.util.Scanner;


public class TicketBooking {
    static char[][] seats = new char[5][6];
    static String[] movieNames = {"Superman","Avatar","Minecraft","Inside Out","F1"};
    static int bookingCounter=0;
    public static void main(String[] args) {
        System.out.println("============Ticket Booking System==============");
        initSeats();
        Scanner sc=new Scanner(System.in);
        int options;
        while (true) { 
            System.err.println("1. Display Seats");
            System.err.println("2. Book Seat");
            System.err.println("3. Cancel Booking");
            System.err.println("4. Show all movies");
            System.err.println("5. Show number of available and booked seats");
            System.err.println("0. Exit");
            System.err.print("=>");
            options=sc.nextInt();
            switch (options) {
                case 1->displaySeats();
                case 2->bookSeat();
                case 3->cancelBookedSeat();
                case 4->showMovies();
                case 5->showAvailableSeatsNumber();
                case 0-> {
                    System.err.println("Thanks for using our APP!");
                    return;}
            }

            
        }

    }

    static void showAvailableSeatsNumber(){
        System.out.println("Booked:"+ (bookingCounter));
        System.out.println("Available:"+ (30-bookingCounter));
    }

    static void showMovies(){
        for (int i = 0; i < movieNames.length; i++) {
            System.err.print(movieNames[i]+" ");
        }
        System.err.println();

    }

    static void initSeats(){
        // initially set all seats to available
        for(int i=0;i<seats.length;i++){
            for(int j=0;j<seats[0].length;j++){
                seats[i][j]='O';
            } 
        }
    }


    static void displaySeats(){
                // print all seats 
        if(bookingCounter>=(0.8*seats.length*seats[0].length)){
            System.err.println("--- Hall is almost Full !!!---");

        }        
        for(int i=0;i<seats.length;i++){
            System.out.printf("Row[%d] ",i+1);
            for(int j=0;j<seats[0].length;j++){
                System.out.print(" "+ seats[i][j]+"  ");
            } 
            System.out.println();
        }

    }

    // book a seat 
    static void bookSeat()
    {
        int r,c,seatNumber;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter seat Number");
        seatNumber=sc.nextInt();

        r=seatNumber/10;
        c=seatNumber%10;

        if(r>5||r<1||c<1||c>6){
            System.err.println("Invalid Input");
            System.err.println("Choose a row from 1 to 5 and a column from 1 to 6");
            return;

        }

        if(seats[r-1][c-1]=='O'){
            seats[r-1][c-1]='X';
            bookingCounter++;
            System.err.println("Seat booked successfully");
        }
        else{
            System.err.println("Seat is already booked!");
        }
        displaySeats();

    }

    static void cancelBookedSeat()
    {
        int r,c,seatNumber;
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter seat Number");
        seatNumber=sc.nextInt();

        r=seatNumber/10;
        c=seatNumber%10;

        if(r>5||r<1||c<1||c>6){
            System.err.println("Invalid Input");
            System.err.println("Choose a row from 1 to 5 and a column from 1 to 6");
            return;

        }
        if(seats[r-1][c-1]=='X'){
            seats[r-1][c-1]='O';
            bookingCounter--;
            System.err.println("Booking cancelled successfully");
        }
        else{
            System.err.println("Seat is already not booked!");
        }
        displaySeats();

    }
}

