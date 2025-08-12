import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

import java.io.FileInputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args){
        new MusicLayout();
    }

    private static void read() throws IOException, JavaLayerException, InterruptedException {
        String path="E:\\Musics\\Otnicka - Where Are You.mp3";
        FileInputStream inputStream=new FileInputStream(path);

        Player player=new Player(inputStream);
        int time=inputStream.available();

        Thread thread=new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    player.play();

                } catch (JavaLayerException e) {
                    e.printStackTrace();
                }
            }
        });
        thread.start();

        Thread.sleep(2000);
        inputStream.skip(time-1000000);
//        Scanner scanner=new Scanner(System.in);
//        scanner.close();
    }
}
