/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tarifasdetransporte;

/**
 *
 * @author FATEC ZONA LESTE
 */

import java.util.Scanner;

public class TarifasDeTransporte {

    public static void main(String[] args) {
        
        
                Scanner scanner = new Scanner(System.in);
        try{
            
            System.out.println("Escolha um tipo de passagem");
            
            int opcao = scanner.nextInt() ;
            
            switch (opcao) {
                
                case 1:
                    
                    System.out.println("Onibus Urbano");
                
                break;
                
                case 2:
                    
                    System.out.println("Metro");
                    
                break;
                
                case 3:
                    
                    System.out.println("Trem Intermunicipal");
                    
                break;
                
                case 4:
                    
                    System.out.println("Ônibus rodoviario");
                    
                break;
                
                
                 
                
                 
                
                
                
                
              
                
                
                
            
                
            }

            
        }
        catch(Exception e){
            
        }
        
            finally{
        
        }
                
        
        
         
        
        
    }
}
