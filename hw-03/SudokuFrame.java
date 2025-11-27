//import javax.swing.*;
//import javax.swing.border.TitledBorder;
//import javax.swing.event.*;
//
//import java.awt.*;
//import java.awt.event.*;
//
//
// public class SudokuFrame extends JFrame {
//	private JButton checkButton;
//	private JCheckBox checkbox;
//
//
//	public SudokuFrame() {
//		super("Sudoku Solver");
//
//		// YOUR CODE HERE
//
//		// Could do this:
//		// setLocationByPlatform(true);
//
//		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//		pack();
//		setVisible(true);
//	}
//
//
//	public static void main(String[] args) {
//		// GUI Look And Feel
//		// Do this incantation at the start of main() to tell Swing
//		// to use the GUI LookAndFeel of the native platform. It's ok
//		// to ignore the exception.
//		try {
//			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//		} catch (Exception ignored) { }
//
//		SudokuFrame frame = new SudokuFrame();
//	}
//
//}














import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SudokuFrame extends JFrame {
	private JTextArea sourceTextArea;
	private JTextArea resultTextArea;
	private JCheckBox autoCheckBox;
	private JButton checkButton;

	public SudokuFrame() {
		super("Sudoku Solver");
		setLayout(new BorderLayout(4, 4));
		sourceTextArea = new JTextArea(15, 20);
		sourceTextArea.setBorder(new TitledBorder("Source Puzzle"));
		add(sourceTextArea, BorderLayout.CENTER);
		resultTextArea = new JTextArea(15, 20);
		resultTextArea.setBorder(new TitledBorder("Results"));
		add(resultTextArea, BorderLayout.EAST);
		JPanel controlPanel = new JPanel();
		controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.X_AXIS));
		checkButton = new JButton("Check");
		autoCheckBox = new JCheckBox("Auto", true);
		controlPanel.add(checkButton);
		controlPanel.add(autoCheckBox);
		add(controlPanel, BorderLayout.SOUTH);
		checkButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				solveSudoku();
			}
		});
		sourceTextArea.getDocument().addDocumentListener(new DocumentListener() {
			@Override
			public void insertUpdate(DocumentEvent e) {
				if (autoCheckBox.isSelected() == true) solveSudoku();

			}
			@Override
			public void removeUpdate(DocumentEvent e) {
				if (autoCheckBox.isSelected() == true) solveSudoku();

			}
			@Override
			public void changedUpdate(DocumentEvent e) {

			}
		});
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		pack();
		setVisible(true);
	}

	private void solveSudoku() {
		String input = sourceTextArea.getText();
		try {
			Sudoku sudoku = new Sudoku(input);
			int solutions = sudoku.solve();
			if (solutions <= 0) resultTextArea.setText("No solution");
			else {
				String result = sudoku.getSolutionText() + "\n" + "solutions:" + solutions + "\n" + "elapsed:" + sudoku.getElapsed() + "ms\n";
				resultTextArea.setText(result);
			}
		} catch (Exception ex) {
			resultTextArea.setText("Parsing problem");
		}
	}

	public static void main(String[] args) {
		new SudokuFrame();
	}
}
