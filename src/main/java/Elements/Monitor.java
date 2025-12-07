package Elements;

public class Monitor implements Vga{
    @Override
    public void print(String message) {
        System.out.println("******** Elements.Monitor *******");
        System.out.println(message);
        System.out.println("************************");
    }
}
