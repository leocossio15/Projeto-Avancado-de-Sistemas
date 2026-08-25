public class TesteMain {
    public static void main(String[] args) {
        MemoriaS hd = new HD("46327",10,MemoriaS.MB);
        MemoriaS cd = new CD(650,MemoriaS.MB);

        System.out.println("Série do HD: " + ((HD) hd).getNumeroSerie() + " Perda: " + hd.getPerda() + "%");
        System.out.println(((CD) cd).getEstado());
    }    
}
