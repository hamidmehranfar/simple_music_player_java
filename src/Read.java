import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

import javax.swing.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Read {
    private static final Read read=new Read();
    private Read(){}

    public String path="E:\\Musics\\";
    private String selectedMusic="";
    private String previousMusic="";
    private int selectedIndex=-1;
    private int playIndex=-1;
    private boolean isPlaying=false;
    private int musicTime;
    private int remainTime;

    private FileInputStream inputStream;
    private Player player;
    private JList<String> values;
    private DefaultListModel<String> model;

    public static Read getRead(){
        return read;
    }

    public String[] readMusics(){
        File[] musics=new File(path).listFiles();
        String[] values;
        if(musics!=null) {
            values=new String[musics.length];
            for (int i=0;i<musics.length;i++) {
                values[i]=musics[i].getName().replace(".mp3","");
            }
        }
        else values=new String[0];

        return values;
    }

    public void play() throws IOException, JavaLayerException {
        inputStream=new FileInputStream(path+selectedMusic+".mp3");
        player=new Player(inputStream);

        previousMusic=selectedMusic;
        playIndex=selectedIndex;
        musicTime=inputStream.available();
        remainTime=0;

        Thread playThread=playMusic();
        playThread.start();
        isPlaying=true;
    }

    public void pause() throws IOException {
        remainTime=inputStream.available();
        inputStream.close();
        player.close();
        isPlaying=false;
    }

    public void resume() throws IOException, JavaLayerException {
        inputStream=new FileInputStream(path+selectedMusic+".mp3");
        player=new Player(inputStream);

        inputStream.skip(musicTime-remainTime);

        Thread playThread=playMusic();
        playThread.start();
        isPlaying=true;
    }

    public void next() throws IOException, JavaLayerException {
        int size=model.size();

        if(playIndex==size-1) values.setSelectedIndex(0);
        else values.setSelectedIndex(playIndex+1);

        play();
    }

    public void previous() throws IOException, JavaLayerException {
        int size=model.size();

        if(playIndex==0) values.setSelectedIndex(size-1);
        else values.setSelectedIndex(playIndex-1);

        play();
    }

    private Thread playMusic(){

        return new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    player.play();
                } catch (JavaLayerException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void stop() throws IOException {
        inputStream.close();
        player.close();
        isPlaying=false;
    }

    public boolean isPlaying(){
        return isPlaying;
    }

    public void setValues(JList<String> values){
        this.values=values;
    }

    public void setModel(DefaultListModel<String> model){
        this.model=model;
    }

    public void setSelectedMusic(int selectedIndex){
        this.selectedIndex=selectedIndex;
        this.selectedMusic=model.get(selectedIndex);
    }

    public String getPreviousMusic(){
        return this.previousMusic;
    }

    public String getSelectedMusic(){
        return this.selectedMusic;
    }

    public int getSelectedIndex(){
        return this.selectedIndex;
    }
}
