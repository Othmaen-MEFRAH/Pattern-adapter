package Elements;

public class Tv implements Hdmi{
    @Override
    public void plot(byte[] data) {
        System.out.println("++++++++++++++ TV plot ++++++++++++++");
        System.out.println("TV plot data: " + new String(data));
    }
}
