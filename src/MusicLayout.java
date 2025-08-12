import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import java.awt.*;

public class MusicLayout extends JFrame {
    public MusicLayout(){
        this.setTitle("Music Player");
        this.setSize(800,800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        SpringLayout layout=new SpringLayout();
        this.setLayout(layout);

        MusicPanel musicPanel=new MusicPanel();
        ListPanel listPanel=new ListPanel();

        Container cont=this.getContentPane();
        layout.putConstraint(SpringLayout.SOUTH,musicPanel,10,SpringLayout.SOUTH,cont);
        layout.putConstraint(SpringLayout.WEST,musicPanel,0,SpringLayout.WEST,cont);

        layout.putConstraint(SpringLayout.NORTH,listPanel,10,SpringLayout.NORTH,cont);
        layout.putConstraint(SpringLayout.WEST,musicPanel,0,SpringLayout.WEST,cont);

        this.add(musicPanel);
        this.add(listPanel);
        this.setVisible(true);
    }
}

class ListPanel extends JPanel{
    DefaultListModel<String> valuesModel;
    JList<String> values;

    Read read=Read.getRead();

    public ListPanel(){
        this.setPreferredSize(new Dimension(800,500));
        FlowLayout layout=new FlowLayout(FlowLayout.CENTER,20,0);
        this.setLayout(layout);

        valuesModel=new DefaultListModel<>();
        values=new JList<>(valuesModel);
        values.setPreferredSize(new Dimension(500,500));
        values.setFont(new Font(Font.DIALOG,Font.PLAIN,20));
        values.addListSelectionListener(e->listListener());

        read.setValues(values);
        read.setModel(valuesModel);

        addValues();

        JScrollPane scrollPane=new JScrollPane(values,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setPreferredSize(new Dimension(500,500));



        this.add(scrollPane);
    }

    private void addValues() {
        String[] names = read.readMusics();
        for (String s : names) {
            valuesModel.addElement(s);
        }
    }

    private void listListener(){
        read.setSelectedMusic(values.getSelectedIndex());
    }
}
