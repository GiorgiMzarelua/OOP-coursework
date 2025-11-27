import java.awt.*;
import javax.swing.*;

@SuppressWarnings("serial")
public class JBrainTetris extends JTetris {
    private DefaultBrain brain;
    private boolean DEBUG = false;
    private int currentCount;
    private Brain.Move bestMove;
    private Brain.Move move;
    protected JCheckBox brainMode;
    protected JSlider adversary;
    protected JCheckBox animateFall;
    protected JLabel okStatus;

    public JBrainTetris(int pixels) {
        super(pixels);
        brain = new DefaultBrain();
        currentCount = 0;
        bestMove = new Brain.Move();
    }

    public static void main(String[] args) {
        JBrainTetris tetris = new JBrainTetris(16);
        JFrame frame = JBrainTetris.createFrame(tetris);
        frame.setVisible(true);
    }

    @Override
    public JComponent createControlPanel() {
        JPanel panel = (JPanel) super.createControlPanel();
        panel.add(Box.createVerticalStrut(12));
        panel.add(new JLabel("Brain:"));
        brainMode = new JCheckBox("Brain Active");
        panel.add(brainMode);
        JPanel little = new JPanel();
        little.add(Box.createVerticalStrut(25));
        little.add(new JLabel("Adversary:"));
        adversary = new JSlider(0, 100, 0); // min, max, current
        adversary.setPreferredSize(new Dimension(100, 15));
        little.setMaximumSize(new Dimension(400, 100));
        little.add(adversary);
        panel.add(little);
        JPanel okPanel = new JPanel();
        okStatus = new JLabel("OK");
        okPanel.add(okStatus);
        panel.add(okPanel);
        return panel;
    }

    @Override
    public void tick(int verb) {
        if (brainMode.isSelected() && verb == DOWN) {
            board.undo();
            if (count != currentCount) {
                currentCount = count;
                bestMove = brain.bestMove(board, currentPiece, board.getHeight(), bestMove);
            }
            if (bestMove != null) {
                if (!currentPiece.equals(bestMove.piece)) super.tick(ROTATE);
                if (currentX < bestMove.x) super.tick(RIGHT);
                else if (currentX > bestMove.x) super.tick(LEFT);
            }
        }
        super.tick(verb);
    }

    @Override
    public Piece pickNextPiece() {
        int adversaryValue = adversary.getValue();
        int rand = (int) (Math.random() * 100);
        if (rand >= adversaryValue) {
            okStatus.setText("ok");
            return super.pickNextPiece();
        }
        else {
            okStatus.setText("*ok*");
            double worstScore = -1e20;
            Piece worstPiece = null;
            for (Piece piece : pieces) {
                Brain.Move move = brain.bestMove(board, piece, board.getHeight(), null);
                if (move != null && move.score > worstScore) {
                    worstScore = move.score;
                    worstPiece = piece;
                }
            }
            if(worstPiece != null) return worstPiece;
            return super.pickNextPiece();
        }
    }
}