import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JLabel titleLbl;
    private JButton startBtn;
    private JButton quitBtn;
    private JTextArea resultsTA;

    private JScrollPane resultsScroller;

    private JPanel titlePnl;

    private JPanel centerPnl;

    private JPanel btnPnl;

    private JPanel resultsPnl;

    Font titleFont = new Font("SansSerif", Font.BOLD, 24);
    Font textAreaFont = new Font("Monospaced", Font.PLAIN, 14);
    Color teal = new Color(0, 150, 136);     // R, G, B values
    Color pink = new Color(255, 105, 180);


    public RecursiveLister() {
        setTitle("Recursive Lister");
        setSize(900, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230, 230, 250));


        titlePnl = new JPanel();
        titlePnl.setBackground(new Color(230, 230, 250));
        titleLbl = new JLabel("Recursive Lister");
        titleLbl.setFont(titleFont);
        titlePnl.add(titleLbl);


        startBtn = new JButton("START");
        startBtn.addActionListener(e -> handleStartButton());
        startBtn.setBackground(teal);
        startBtn.setForeground(Color.black);


        quitBtn = new JButton("QUIT");
        quitBtn.addActionListener(e -> {
            System.exit(0);
        });
        quitBtn.setBackground(pink);
        quitBtn.setForeground(Color.black);

        Dimension buttonSize = new Dimension(100, 30);  // width, height
        startBtn.setPreferredSize(buttonSize);
        quitBtn.setPreferredSize(buttonSize);

        btnPnl = new JPanel();
        btnPnl.setBackground(new Color(230, 230, 250));
        btnPnl.add(startBtn);
        btnPnl.add(quitBtn);


       resultsPnl = new JPanel(new BorderLayout());
       resultsTA = new JTextArea(30,40);
       resultsTA.setEditable(false);
       resultsTA.setFont(textAreaFont);
       resultsScroller = new JScrollPane(resultsTA);
       resultsPnl.add(resultsScroller,BorderLayout.CENTER);
       resultsPnl.setBackground(new Color(230, 230, 250));

       centerPnl = new JPanel(new GridLayout(1,2));
       centerPnl.add(btnPnl);
       centerPnl.add(resultsPnl);

        add(titlePnl, BorderLayout.NORTH);
        add(centerPnl, BorderLayout.CENTER);

    }


    private void handleStartButton() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION){
                File selectedFolder = chooser.getSelectedFile();
                resultsTA.setText("");

                listFilesInFolder(selectedFolder);
            }

    }

    private void listFilesInFolder(File folder) {
        File [] children = folder.listFiles();
        if (children == null){
            return;
        }

        for (File item : children){
            if (item.isFile()){
                resultsTA.append(item.getPath() + "\n");
            }
            else if (item.isDirectory()){
                listFilesInFolder(item);
            }
        }
    }




    public static void main(String[] args) {
        RecursiveLister frame= new RecursiveLister();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}