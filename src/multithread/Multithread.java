/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package multithread;

/**
 *
 * @author Dito
 */
public class Multithread {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MejaPesanan meja = new MejaPesanan();
        
        Barista barista = new Barista(meja);
        
        Thread threadPelayanRegular = new Thread(new Pelayan(meja, "Pelayan Regular"), "Thread Pelayan Regular");
        Thread threadPelayanVIP = new Thread(new Pelayan(meja, "Pelayan VIP"), "Thread Pelayan VIP");

        threadPelayanVIP.setPriority(Thread.MAX_PRIORITY);
        threadPelayanRegular.setPriority(Thread.MIN_PRIORITY);
        
        barista.start();
        threadPelayanRegular.start();
        threadPelayanVIP.start();
        
        if(barista.isAlive()){
            System.out.println("Barista sedang bekerja");
        }else{
            System.out.println("Barista nganggur");
        }
        
        try{
            
            barista.join();
            threadPelayanRegular.join();
            threadPelayanVIP.join();
            
        }catch(InterruptedException e){
            System.out.println("Proses diInterupsi");            
        }
        
        System.out.println("\n=== SEMUA PROSES SELESAI. KANTIN TUTUP ===");
    }
    
}
