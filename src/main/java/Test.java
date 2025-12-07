import Elements.*;

public class Test {
    public static void main(String[] args) {
        Computer computer = new Computer();
        computer.setVga(new Monitor());
        computer.view("Elements.Monitor");
        computer.setVga(new VideoProjector());
        computer.view("video Projector");

        VgaHdmiAdapter adapter = new VgaHdmiAdapter();
        adapter.setHdmi(new Tv());
        computer.setVga(adapter);
        computer.view("the adapter is working fine");
    }
}
