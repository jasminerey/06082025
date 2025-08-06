//Objects Class --> gabutuh main method
public class Friend {
    //property class
    String nama;
    int usia;
    String hobi;

    //constructor 
    public Friend(String n, Integer u, String h) {
        nama = n; 
        usia = u;
        hobi = h;
    }
    
    public void print() {
        System.out.println(nama);
        System.out.println("usia : " + usia);
        System.out.println(hobi);

    }


}
