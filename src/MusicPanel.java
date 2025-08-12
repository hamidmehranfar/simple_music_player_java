import javazoom.jl.decoder.JavaLayerException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class MusicPanel extends JPanel implements ActionListener {
    private final JButton playBtn;
    private final JButton nextBtn;
    private final JButton previousBtn;

    private final ImageIcon playIcon=new ImageIcon("E:\\play.png");
    private final ImageIcon pauseIcon=new ImageIcon("E:\\pause.png");
//    private final ImageIcon nextIcon=new ImageIcon("E:\\next.png");
//    private final ImageIcon previousIcon=new ImageIcon("E:\\play.png");

    private Read read=Read.getRead();

    public MusicPanel(){
        FlowLayout layout=new FlowLayout(FlowLayout.CENTER,20,10);
        this.setLayout(layout);
        this.setPreferredSize(new Dimension(800,80));

        playBtn=new JButton(playIcon);
        playBtn.setPreferredSize(new Dimension(50,50));
        playBtn.addActionListener(this);

        nextBtn=new JButton("Next");
        nextBtn.setPreferredSize(new Dimension(100,30));
        nextBtn.addActionListener(this);

        previousBtn=new JButton("Previous");
        previousBtn.setPreferredSize(new Dimension(100,30));
        previousBtn.addActionListener(this);

        JSlider slider=new JSlider(JSlider.HORIZONTAL);
        slider.setPreferredSize(new Dimension(700,50));

        this.add(slider);
        this.add(previousBtn);
        this.add(playBtn);
        this.add(nextBtn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == playBtn) {
                if (read.getSelectedIndex()!=-1) {
                    if(read.getPreviousMusic().equals(read.getSelectedMusic())){
                        if(!read.isPlaying()){
                            read.resume();
                            playBtn.setIcon(pauseIcon);
                        }
                        else{
                            read.pause();
                            playBtn.setIcon(playIcon);
                        }
                    }
                    else{
                        if(read.isPlaying()){
                            read.stop();
                        }
                        read.play();
                        playBtn.setIcon(pauseIcon);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Please select music", "Warninrg", JOptionPane.WARNING_MESSAGE);
                }
            } else if (e.getSource() == nextBtn) {
                if(read.isPlaying()){
                    read.stop();
                }
                read.next();
                playBtn.setIcon(pauseIcon);
            } else if (e.getSource() == previousBtn) {
                if(read.isPlaying()){
                    read.stop();
                }
                read.previous();
                playBtn.setIcon(pauseIcon);
            }
        }
        catch (IOException | JavaLayerException ex){
            ex.printStackTrace();
        }
    }
}
