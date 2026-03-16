/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quartoprojeto;
import java.util.Scanner;
       
/**
 *
 * @author Aluno
 */
public class QuintoProjeto {
     
        public static void main(String[] args) {
        Scanner leitor = new Scanner (System.in);
        System.out.println ("Digite um numero");
        double metros = leitor.nextDouble();
        double centimetros = metros *100;
        System.out.println ("Em centímetros é:" + centimetros);
        }
}
