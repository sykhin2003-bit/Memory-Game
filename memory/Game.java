package memory;
import javax.swing.JFrame;
public class Game {
 
	public static void main(String[] args) {
		JFrame frame = new JFrame ("Memory Game");
		Panel panel = new Panel();
		frame.add(panel);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(400,500);
		frame.setLocation(500,150);
		frame.setVisible(true);
 
	}
 
}