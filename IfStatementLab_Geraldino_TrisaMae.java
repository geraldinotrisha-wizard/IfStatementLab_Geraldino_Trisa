/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.ifstatementlab_geraldino_trisamae;

/**
 *
 * @author hp
 */
import java.util.Scanner;
public class IfStatementLab_Geraldino_TrisaMae {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        

      System.out.println("Problem 1"); 
      Scanner input= new Scanner(System.in);
      System.out.println("What is your Age?");
      int age=input.nextInt();
      
        
        
      
        if (age <13){
            System.out.println("You are a child!"); 
        }  else if (age<=19){
            System.out.println("You are a teenager!");
        }  else {
            System.out.println("You are an Adult!");
        }
        
      
      System.out.println();         
      System.out.println("Problem 2");
      System.out.println("What is today's temperature (in C)");
      int temp=input.nextInt();
        
        
        if (temp<0){
            System.out.println("You are experiencing Freezing weather levels");
        } else if (temp<=25){
            System.out.println("You are experiencing Normal weather levels");
        } else {
            System.out.println("You are experiencing Hot Levels");
        }
        
      System.out.println();
      System.out.println("Problem 3");
      System.out.println("What is your Grade in Senior High School?");
      int scr=input.nextInt();
      
        if (scr<75){
            System.out.println("You have Failed!");
        } else if (scr<=89) {
            System.out.println("You are Good!");
        } else {
            System.out.println("You are Excellent!");
        }
        
      System.out.println();
      System.out.println("Problem 4");
      System.out.println("Input any radius of a circle");
      double rad=input.nextDouble();
      
        if (rad<=0){
            System.out.println("Invalid Radius");
        } else { 
            double circ=(Math.PI * Math.pow(rad, 2));
            double area=(2 * Math.PI * rad);
            
            System.out.println("Circumference:" +circ);
            System.out.println("Area:" +area);
        }
        
      System.out.println();
      System.out.println("Problem 5");
      System.out.println("Input any Integer");
      int integer=input.nextInt();
     
      if (integer % 2==0){
          System.out.println("This is an Even number!");
      } else{
          System.out.println("This is an Odd number!");
          
      }
        
    }
}
    
    

