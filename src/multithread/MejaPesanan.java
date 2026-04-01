/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multithread;

/**
 *
 * @author Dito
 */
public class MejaPesanan  {
    
    private String namaKopi;
    private boolean tersedia = false;
    
    public synchronized void taruhKopi(String kopi){
        while(tersedia){
            try{
                wait();
            }catch(InterruptedException e){}
        }
        
        this.namaKopi = kopi;
        this.tersedia = true;
        System.out.println("Barista Selesai membuat: " + kopi);
        notify();
    
    }
    
    public synchronized void ambilKopi(String namaPelayan){
        while(!tersedia){
            try{
                wait();
            }catch(InterruptedException e){}
        }
        
        System.out.println(namaPelayan+  " mengambil " + namaKopi + " untuk pelanggan");
        this.tersedia = false;
        notify();
    }
    
}
