class comp {
    public void playmusic() {
        System.out.println("Playing music...");
    }

    public String getMeAPen(int cost) {
        if (cost > 10) {
            return "You can buy a pen";
        } else {
            return "You cannot buy a pen";
        }
    }
} // Closing brace for comp added here

public class Demo {
    public static void main(String[] args) {
        comp c = new comp(); 
        c.playmusic();
        String result = c.getMeAPen(15);
        System.out.println(result);
    }
}
