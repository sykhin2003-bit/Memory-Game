package memory;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
 
public class Panel extends JPanel{
	
	Cards cards = new Cards();
	JButton[] buttons;
	boolean[]opened;
	long start,end;
	
	int firstIndex = -1;
	boolean playerTurn = true;
	Map<String,List<Integer>> memory = new HashMap<>();
	
	public  Panel() {
		setLayout(new GridLayout(4,5));
		setBackground(java.awt.Color.DARK_GRAY);
		int size = cards.getSize();
		buttons = new JButton[size];
		opened = new boolean [size];
		
		for (int i = 0; i < size; i++) {
			
			buttons[i]= new JButton("?");
			buttons[i].setBackground(java.awt.Color.WHITE);
			buttons[i].setForeground(java.awt.Color.BLACK);
			buttons[i].setBorderPainted(true);
			buttons[i].addActionListener(new Listener(i));
			add(buttons[i]);
		}
		cards.shuffle();
		start = System.currentTimeMillis();
	}
	class Listener implements ActionListener{
		int index;
		
		Listener(int index){
			this.index = index;
		}
		public void actionPerformed(ActionEvent e) {
			if(!playerTurn || opened[index] || index == firstIndex)
				return;
			String val = cards.getValue(index);
			buttons[index].setText(val);
			remember(index);
			
			if (firstIndex == -1) {
				firstIndex = index;
			} else {
				check(index);
			}
		}
	}
	private void check(int secondIndex) {
		if(cards.getValue(firstIndex).equals(cards.getValue(secondIndex))) {
			buttons[firstIndex].setBackground(java.awt.Color.GREEN);
			buttons[secondIndex].setBackground(java.awt.Color.GREEN);
			opened[firstIndex] = true;
			opened[secondIndex]= true;
			firstIndex = -1;
			checkFinish();
			} else {
				playerTurn = false;
				Timer timer = new Timer(800,e -> {
					buttons[firstIndex].setText("?");
					buttons[firstIndex].setBackground(java.awt.Color.WHITE);
					buttons[secondIndex].setText("?");
					buttons[secondIndex].setBackground(java.awt.Color.WHITE);
					
							firstIndex = -1;
							aiTurn();
				});
				timer.setRepeats(false);
				timer.start();
			}
	}
	private void aiTurn() {
		Timer aiTimer = new Timer(800,null);
		aiTimer.addActionListener(new ActionListener() {
			int step = 0 ;
			int aiFirst,aiSecond;
			
			public void actionPerformed(ActionEvent e) {
				if (step == 0) {
					aiFirst = pickCard(-1);
					buttons[aiFirst].setText(cards.getValue(aiFirst));
					buttons[aiFirst].setBackground(java.awt.Color.YELLOW);
					
					remember(aiFirst);
					step++;
					
				} else if ( step == 1) {
					aiSecond = pickCard(aiFirst);
					buttons[aiSecond].setText(cards.getValue(aiSecond));
					buttons[aiSecond].setBackground(java.awt.Color.YELLOW);
					remember(aiSecond);
					step++;
					
				} else  {
					if (cards.getValue(aiFirst).equals(cards.getValue(aiSecond))) {
						buttons[aiFirst].setBackground(java.awt.Color.GREEN);
						buttons[aiSecond].setBackground(java.awt.Color.GREEN);
						 opened[aiFirst] = true;
						 opened[aiSecond]= true;
					} else {
						buttons[aiFirst].setText("?");
						buttons[aiFirst].setBackground(java.awt.Color.WHITE);
						buttons[aiSecond].setText("?");
						buttons[aiSecond].setBackground(java.awt.Color.WHITE);
					}
					aiTimer.stop();
					checkFinish();
					playerTurn = true;
				}
			}
		});
		aiTimer.start();
	}
	private int pickCard(int exclude){
		for (String key : memory.keySet()) {
			List<Integer>list = memory.get(key);
			for (int idx : list) {
				if(!opened[idx] && idx != exclude) {
					if (exclude != -1 && cards.getValue(idx).equals(cards.getValue(exclude))) return idx;
				
				}
			}
		}
		int r;
		do { r = (int)(Math.random()* cards.getSize());}
		while (opened[r] || r == exclude);
		return r;
			
		}
	private void remember (int index) {
		String val = cards.getValue(index);
		memory.putIfAbsent(val,new ArrayList<>());
		if (! memory.get(val).contains(index))	
				memory.get(val).add(index);
	}
		private void checkFinish() {
			for (boolean b : opened)if(!b) return;
			end = System.currentTimeMillis();
			JOptionPane.showMessageDialog(this,"クリア! " +( end - start) /1000.0 + "秒");
		}
		@Override
		public String toString() {
			return "Panel [cards=" + cards + ", buttons=" + Arrays.toString(buttons) + ", opened="
					+ Arrays.toString(opened) + ", start=" + start + ", end=" + end + ", firstIndex=" + firstIndex
					+ ", playerTurn=" + playerTurn + ", memory=" + memory + "]";
		}
		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode(buttons);
			result = prime * result + Arrays.hashCode(opened);
			result = prime * result + Objects.hash(cards, end, firstIndex, memory, playerTurn, start);
			return result;
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Panel other = (Panel) obj;
			return Arrays.equals(buttons, other.buttons) && Objects.equals(cards, other.cards) && end == other.end
					&& firstIndex == other.firstIndex && Objects.equals(memory, other.memory)
					&& Arrays.equals(opened, other.opened) && playerTurn == other.playerTurn && start == other.start;
		}
		public Cards getCards() {
			return cards;
		}
		public void setCards(Cards cards) {
			this.cards = cards;
		}
		public JButton[] getButtons() {
			return buttons;
		}
		public void setButtons(JButton[] buttons) {
			this.buttons = buttons;
		}
		public boolean[] getOpened() {
			return opened;
		}
		public void setOpened(boolean[] opened) {
			this.opened = opened;
		}
		public long getStart() {
			return start;
		}
		public void setStart(long start) {
			this.start = start;
		}
		public long getEnd() {
			return end;
		}
		public void setEnd(long end) {
			this.end = end;
		}
		public int getFirstIndex() {
			return firstIndex;
		}
		public void setFirstIndex(int firstIndex) {
			this.firstIndex = firstIndex;
		}
		public boolean isPlayerTurn() {
			return playerTurn;
		}
		public void setPlayerTurn(boolean playerTurn) {
			this.playerTurn = playerTurn;
		}
		public Map<String, List<Integer>> getMemory() {
			return memory;
		}
		public void setMemory(Map<String, List<Integer>> memory) {
			this.memory = memory;
		}
}