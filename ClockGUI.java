import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClockGUI extends JFrame {
    private ClockDisplay clock;
    private JLabel label;

    public ClockGUI(ClockDisplay clock) {
        this.clock = clock;

        setTitle("Happy Clock ^-^");
        setSize(500, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.BLACK);

        label = new JLabel(clock.getTime(), SwingConstants.CENTER);
        label.setForeground(Color.CYAN);
        label.setFont(new Font("Consolas", Font.BOLD, 70));
        add(label);

        Timer timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clock.timeTick();
                label.setText(clock.getTime());
            }
        });
        timer.start();

        setVisible(true);
    }

    public static void main(String[] args) {
        ClockDisplay cd = new ClockDisplay();
        cd.setTime(21, 34, 40);
        new ClockGUI(cd);
    }
}
