// JCount.java

/*
 Basic GUI/Threading exercise.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JCount extends JPanel {
	private JLabel label;
	private JTextField field;
	private JButton stop;
	private JButton start;
	private Worker worker;

	private static class Worker extends Thread {
        private final JLabel label;
		private final int target;
		private boolean running = true;
		private static final int variabe = 10000;
		private static final int sleepTime = 100;

		public Worker(JLabel label, int target) {
			this.label = label;
			this.target = target;
		}
        @Override
		public void run() {
             for (int i = 0; i <= target && running == true; i++) {
                 if(i % variabe== 0){
					 final int curCount = i;
					 SwingUtilities.invokeLater(() ->{
						 label.setText(Integer.toString(curCount));
					 });
                     try {
                         Thread.sleep(sleepTime);
                     } catch (InterruptedException e) {
                         running = false;
						 break;
                     }
                 }
			 }
			SwingUtilities.invokeLater(() ->{
				if(running == true) {
					label.setText("Done");
				}else{
					label.setText("Stopped");
				}
			});
		}
		public void stopCount(){
			running = false;
			interrupt();
		}
	}


	public JCount() {
		// Set the JCount to use Box layout
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		
		// YOUR CODE HERE
		field = new JTextField("");
		stop = new JButton("Stop");
		start = new JButton("Start");
		label = new JLabel("0");
		start.addActionListener(e -> {
			if(worker != null){
				worker.stopCount();
				worker = null;
			}
			int target = Integer.parseInt(field.getText());
			worker = new Worker(label, target);
			worker.start();
		});
        stop.addActionListener(e -> {
			if(worker != null){
				worker.stopCount();
				worker = null;
			}
		});
		add(field);
		add(label);
		add(start);
		add(stop);
		add(Box.createRigidArea(new Dimension(0, 40)));
	}
	
	static public void main(String[] args)  {
		// Creates a frame with 4 JCounts in it.
		// (provided)

		SwingUtilities.invokeLater(() -> {
			JFrame frame = new JFrame("The Count");
			frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
			frame.add(new JCount());
			frame.add(new JCount());
			frame.add(new JCount());
			frame.add(new JCount());
			frame.pack();
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setVisible(true);
		});

	}
}

