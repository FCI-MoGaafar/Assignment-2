package org.example;
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String[] movieNames = enterMovieNames();
        char[][][] moviesSeats = new char[movieNames.length][5][6];
        for (int i = 0; i < movieNames.length; i++) {
            moviesSeats[i]=initialSeats();
        }
        while (true) {
            char[][] selectMovie=selectFilm(moviesSeats,movieNames);
            menu(selectMovie,movieNames);
        }


    }
    //=====================initialSeats==================================
    public static char[][] initialSeats() {
        char[][] seats = {{'o', 'o', 'o', 'o', 'o', 'o'}, {'o', 'o', 'o', 'o', 'o', 'o'}, {'o', 'o', 'o', 'o', 'o', 'o'},
                {'o', 'o', 'o', 'o', 'o', 'o'}, {'o', 'o', 'o', 'o', 'o', 'o'}};
        return seats;
    }
    //=====================enter Movie Names===============================
    public static String[] enterMovieNames(){
        while (true){
            System.out.println("Enter the number of movies");
            if(input.hasNextByte()){
                byte numOfMovies = input.nextByte();
                input.nextLine();
                String[] movieNames = new String[numOfMovies];
                for (int i = 0; i < numOfMovies; i++) {
                    System.out.println("Enter movie " + (i + 1) + ": ");
                    movieNames[i] = input.nextLine();
                }
                return movieNames;
            }
            else{
                System.out.println("Invalid input");
                input.next();
            }

        }

    }
    //=======================selectFilm==================================
    public static char[][] selectFilm(char[][][] seats, String[] movieNames) {
        while (true) {
            for (int i = 0; i < movieNames.length; i++) {
                System.out.println((i + 1) + " - " + movieNames[i]);
            }
            System.out.println("Enter your choice");
            if (input.hasNextByte()) {
                byte choice = input.nextByte();
                if (choice >= 1 && choice <= movieNames.length) {
                    return seats[choice - 1];
                }

            }
            else {
                System.out.println("Invalid choice");
                input.next();
            }

        }

    }

    //================================menu==================================
    public static void menu(char[][] film,String[] movies) {
        boolean flag = true;
        while (flag) {
            System.out.println("=============Welcome to Cinema Ticket Booking System=============");
            System.out.println("1. Display Seats\n" +
                    "2. Book Seat\n" +
                    "3. Cancel Booking\n" +
                    "4. Show all movies.\n" +
                    "5. Show number of available and booked seats\n" +
                    "6. Change Movie\n"+
                    "0. Exit");
            System.out.println("Enter your choice:");
            if (input.hasNextByte()) {
                byte choice = input.nextByte();
                switch (choice) {
                    case 1:
                        displaySeats(film);
                        break;
                    case 2:
                        bookSeats(film);
                        break;
                    case 3:
                        cancelBooking(film);
                        break;
                    case 4:
                        showAllMovies(movies);
                        break;
                    case 5:
                        availableSeats(film);
                        break;
                    case 6:
                        return;
                    case 0:
                        flag = false;
                        break;
                    default:
                        System.out.println("Invalid choice");

                }
            } else {
                System.out.println("Invalid choice");
                input.next();
            }
        }
    }

    //================================display seats==========================
    public static void displaySeats(char[][] seats) {
        System.out.print("  ");
        for (int j = 1; j <= seats[0].length; j++) {
            System.out.print(j+" ");
        }
        System.out.println();
        for (int i = 0; i < seats.length; i++) {
            System.out.print(i+1+" ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }
    // ===============================read Seat==============================
    public static byte[] readSeat()
    {
        byte[] seat = new byte[2];
        while (true) {
            byte row, col;
            System.out.println("Enter the row number : from 1 to 5");
            if (input.hasNextByte()) {
                row = input.nextByte();
                if (row > 5 || row <= 0) {
                    System.out.println("Invalid row");
                    continue;
                }
            } else {
                System.out.println("Invalid row");
                input.next();
                continue;
            }
            System.out.println("Enter the seat number from 1 to 6 : ");
            if (input.hasNextByte()) {
                col = input.nextByte();
                if (col > 6 || col <= 0) {
                    System.out.println("Invalid col");
                    continue;
                }
            } else {
                System.out.println("Invalid col");
                input.next();
                continue;
            }
            seat[0]=row;
            seat[1]=col;
            return seat;
        }
    }
    //================================book seats=============================
    public static void bookSeats(char[][] seats) {
        while (true) {
            byte[] seat=readSeat();
            if (seats[seat[0]-1][seat[1] - 1] == 'o') {
                seats[seat[0]-1][seat[1] - 1] = 'x';
                System.out.println("The seat has been successfully booked.");
                break;
            } else {
                System.out.println("The seat is booked; please choose another seat.");
            }
        }


    }



    //==========================Cancel Booking==================================
    public static void cancelBooking(char[][] seats) {
        while (true) {
            byte[] seat=readSeat();
            if (seats[seat[0]-1][seat[1] - 1] == 'x') {
                seats[seat[0]-1][seat[1] - 1] = 'o';
                System.out.println("The booking has been successfully cancelled.");
                break;
            } else {
                System.out.println("The seat number is incorrect; enter the correct seat number.");
            }

        }
    }
    //============================Show all movies.======================
    public static void showAllMovies(String[] movies) {
        for (int i = 0; i < movies.length; i++) {
            System.out.print(movies[i]+" , ");
        }
        System.out.println();
    }
    //=======================Show number of available and booked seats===================
    public static void availableSeats(char[][] seats) {
        byte available=0,booked=0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'o') {
                    available++;
                }
                else
                    booked++;
            }
        }
        System.out.println("available seats: "+available+" booked seats: "+booked);
    }
}
