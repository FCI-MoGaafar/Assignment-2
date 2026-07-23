package org.example;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
public class Main {
    static Scanner input=new Scanner(System.in);
    public static void main(String[] args) {
        String[] studentName=fillArrayName();
        byte[][] grades=fillGrades(studentName);
        boolean check=true;
        while (check==true){
            System.out.println("========================================");
            System.out.println("1. Show All Students names.\n" +
                    "2. Show all Students grades in each subject.\n" +
                    "3. Search Student by name.\n" +
                    "4. Count Passed Students\n" +
                    "0. Exit");
            System.out.println("========================================");
            if (input.hasNextByte()){
                byte choice=input.nextByte();
                switch (choice){
                    case 1:
                        displayArrayName(studentName);
                        break;
                    case 2:
                        displayGrades(grades,studentName);
                        break;
                    case 3:
                        searchByName(studentName,grades);
                        break;
                    case 4:
                        countPassedStudents(studentName,grades);
                        break;
                    case 0:
                        check=false;
                        break;
                    default:
                        System.out.println("Invalid choice");

                }
            }
            else{
                System.out.println("Invalid Input");
                input.next();
            }
        }



    }
    //==========fillArrayName============================
    public static String[] fillArrayName(){
        String[] studentName=new String[5];
        for(int i=0;i<5;i++){
            System.out.println("Enter student name "+(i+1)+" : ");
            studentName[i]=input.next();
        }
        return studentName;

    }
    //==============displayArrayName===================================
    public static void displayArrayName(String[] studentName){
        for(int i=0;i<studentName.length;i++){
            System.out.println("Student "+(i+1)+" : "+studentName[i]);
        }
    }
    //===============fillGrades=========================================
    public static byte[][] fillGrades(String[] studentName){
        byte[][] grades=new byte[5][3];
        for(int i=0;i<grades.length;i++){
            System.out.println("Enter the grades for the student "+studentName[i]);
            for(int j=0;j<grades[i].length;j++){
                byte value;
                if (j==0){
                    System.out.println("physics : ");
                    if (input.hasNextByte()){
                        value=input.nextByte();
                        if (value<0||value>100){
                            System.out.println("invalid value ");
                            j--;
                        }
                        else
                            grades[i][j]=value;
                    }
                    else{
                        System.out.println("invalid value ");
                        j--;
                        input.next();
                    }

                }
                else if (j==1){
                    System.out.println("Chemistry : ");
                    if (input.hasNextByte()){
                        value=input.nextByte();
                        if (value<0||value>100){
                            System.out.println("invalid value ");
                            j--;
                        }
                        else
                            grades[i][j]=value;
                    }
                    else{
                        System.out.println("invalid value ");
                        j--;
                        input.next();
                    }
                }
                else {
                    System.out.println("Math : ");
                    if (input.hasNextByte()){
                        value=input.nextByte();
                        if (value<0||value>100){
                            System.out.println("invalid value ");
                            j--;
                        }
                        else
                            grades[i][j]=value;
                    }
                    else{
                        System.out.println("invalid value ");
                        j--;
                        input.next();
                    }
                }

            }
        }
        return  grades;
    }
    //================displayGrades================================
    public static void displayGrades(byte[][] grades,String[] studentName){
        String[] subjects={"physics","Chemistry","Math"};
        int sumPhysics=0,sumChemistry=0,sumMath=0;
        byte highestDegreePhysics=grades[0][0],highestDegreeChemistry=grades[0][1],highestDegreeMath=grades[0][2];
        for(int i=0;i<grades.length;i++){
            System.out.println("Student "+(i+1)+" : "+studentName[i]);
            for(int j=0;j<grades[i].length;j++) {
                System.out.print(subjects[j]+" : "+ grades[i][j] + " ("+latterGrade(grades[i][j])+") , ");
                if (j==0){
                    sumPhysics=sumPhysics+grades[i][j];
                    if (highestDegreePhysics<=grades[i][j]){
                        highestDegreePhysics=grades[i][j];
                    }
                }
                else if (j==1){
                    sumChemistry=sumChemistry+grades[i][j];
                    if (highestDegreeChemistry<=grades[i][j]){
                        highestDegreeChemistry=grades[i][j];
                    }
                }
                else{
                    sumMath=sumMath+grades[i][j];
                    if (highestDegreeMath<=grades[i][j]){
                        highestDegreeMath=grades[i][j];
                    }
                }

            }

            System.out.println();
        }
        System.out.print("Average Physics : "+((float)sumPhysics/grades.length)+" , ");
        System.out.print("Average Chemistry : "+((float)sumChemistry/grades.length)+" , ");
        System.out.println("Average math : "+((float)sumMath/grades.length));
        System.out.print("Highest Degree Physics : "+highestDegreePhysics+" , ");
        System.out.print("Highest Degree Chemistry : "+highestDegreeChemistry+" , ");
        System.out.println("Highest Degree math : "+highestDegreeMath);
    }
    //==============searchByName============================
    public static void searchByName(String[] studentName,byte[][] grades){
        System.out.println("Enter the student name : ");
        String name=input.next();
        boolean found=false;
        for(int i=0;i<studentName.length;i++){
            if (studentName[i].equals(name)){
                System.out.println("student is found "+studentName[i]+"'s grades : ");
                System.out.print("physics : "+grades[i][0]+" , ");
                System.out.print("Chemistry : "+grades[i][1]+" , ");
                System.out.println("Math : "+grades[i][2]);
                found=true;
            }
        }
        if(!found){
            System.out.println("student is not found ");
        }
    }
    //================countPassedStudents===============================
    public static void countPassedStudents(String[] studentName,byte[][] grades){
        byte passed=0;
        boolean[] index=new boolean[studentName.length];
        for(byte i=0;i<grades.length;i++){
            boolean flag=false;
            for(byte j=0;j<grades[i].length;j++){
                if (grades[i][j]<50){
                    flag=true;
                    break;
                }

            }
            if(!flag){
                passed++;
                index[i]=true;
            }
        }
        if (passed!=0){
            System.out.println("Total passed students : "+passed+" and they are");
            for(byte i=0;i<studentName.length;i++){
                if(index[i]){
                    System.out.println(studentName[i]);
                }
            }
        }
        else
            System.out.println("No passed students ");


    }
    //=============latterGrade=====================================
    public static char latterGrade(byte x){
        if (x>=85){
            return 'A';
        }
        else if (x>=75){
            return 'B';
        }
        else if (x>=65){
            return 'C';
        }
        else if (x>=50){
            return 'D';
        }
        else return 'F';
    }


}