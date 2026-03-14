import java.awt.*;
import javax.swing.*;

public class ChristmasTree {
    public static void main(String[] args) {
        int height = 10;
        StringBuilder tree = new StringBuilder("<html><div style='text-align:center;'>");

        for (int t = 0; t < 2; t++) {
            for (int i = 0; i < height; i++) {
                for (int j = 0; j < height - i - 1; j++) {
                    tree.append("&nbsp;");
                }
                for (int k = 0; k < (2 * i + 1); k++) {
                
                    if (Math.random() < 0.2) {
                        tree.append("<span style='color:red;'>*</span>");
                    } else {
                        tree.append("<span style='color:green;'>*</span>");
                    }
                }
                tree.append("<br>");
            }
        }

        for (int i = 0; i < height - 1; i++) {
            tree.append("&nbsp;");
        }
        tree.append("<span style='color:brown;'>||</span><br>");

        tree.append("</div></html>");

        JLabel label = new JLabel(tree.toString());
        label.setFont(new Font("Monospaced", Font.BOLD, 16));
        JOptionPane.showMessageDialog(null, label, "Merry Christmas!", JOptionPane.PLAIN_MESSAGE);
    }
}
