/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package kalkulator;

/**
 *
 * @author User-19
 */
public class KALKULATOR {

    /**
     * @param args the command line arguments
     */
   public static void main(String[] args) {
        // TODO code application logic here
       
        penjumlahan jumlah = new  penjumlahan(5,8,"Program penjumlahan");
        pengurangan kurang = new pengurangan (8,3,"program pengurangan");
        perkalian kali = new perkalian (6,4,"program perkalian");
        pembagian bagi = new pembagian (27,3,"program pembagian");
        kuadrat kuadrat = new kuadrat (3,"program kuadrat");
        akar akar = new akar (9,"program akar");
    }
    
private static class penjumlahan {
    

    public penjumlahan(int a, int b, String keterangan ){
        System.out.println(keterangan);
        
        int c;
        c = a+b;
        System.out.println(c);
    }
}
    private static class pengurangan {
        public pengurangan(int a, int b, String keterangan ){
            System.out.println(keterangan);
            
            int c;
            c = a-b;
            System.out.println(c);
        }
    }
    private static class perkalian {
        public perkalian(int a, int b, String keterangan ){
            System.out.println(keterangan);
            
            int c;
            c = a*b;
            System.out.println(c);
        }
    }
    private static class pembagian {
        public pembagian(int a, int b, String keterangan ){
            System.out.println(keterangan);
            
            int c;
            c = a/b;
            System.out.println(c);
        }
    }
    private static class kuadrat {
        public kuadrat(int a, String keterangan ){
            System.out.println(keterangan);
            
            int c;
            c = a*a;
            System.out.println(c);
        }
    }
    private static class akar {
        public akar(int a, String keterangan ){
            System.out.println(keterangan);
            
            double c = Math.sqrt(a);
            System.out.println(c);
        }

    }
    
}
