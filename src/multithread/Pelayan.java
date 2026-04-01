/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multithread;

/**
 *
 * @author Dito
 */
public class Pelayan implements Runnable{
    private MejaPesanan meja;
    private String namaPelayan;
    
    public Pelayan(MejaPesanan meja, String namaPelayan){
        this.meja = meja;
        this.namaPelayan = namaPelayan;
    }

    @Override
    public void run() {
       for(int i = 0; i<1; i++){
           meja.ambilKopi(this.namaPelayan);
           try{
               Thread.sleep(1000);
           }catch(InterruptedException e){
               
               System.out.println("Pelayan diinterupsi");
           
           }
       }
       
        System.out.println("Kopi telah diambil semua oleh pelayan");
    }
}
