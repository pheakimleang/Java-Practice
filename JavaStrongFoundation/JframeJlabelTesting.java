package JavaStrongFoundation;

import javax.swing.*;

public class JframeJlabelTesting {
    public static void main(String[]args){
        JFrame frame = new JFrame("hello world!");
        frame.setSize(700,700);
        frame.setVisible(true);
        JLabel jlabel = new JLabel("Hello, world", JLabel.CENTER);
        frame.add(jlabel);
    }
}
