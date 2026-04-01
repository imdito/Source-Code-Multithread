/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multithread;

/**
 *
 * @author Dito
 */
public class Barista extends Thread {
    private MejaPesanan meja;
    
    public Barista(MejaPesanan meja){
        this.meja = meja;
    }
   
   @Override
   public void run(){
       String[] daftarKopi = {"Kopi Susu", "Americano", "Latte"};
       for(String k : daftarKopi){
           meja.taruhKopi(k);
           try{
               Thread.sleep(1000);
           }catch(InterruptedException e){
               System.out.println("Barista diinterupsi");
           }
       }
       
       System.out.println("Barista telah menaruh semua kopi");
   }
    
    
}
