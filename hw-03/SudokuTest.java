import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class SudokuTest {

    @Test
    public void test1() {
        Sudoku.main(null);
        Sudoku sudoku1 = new Sudoku(Sudoku.easyGrid);
        int ans = sudoku1.solve();
        assertTrue(ans == 1);
        assertTrue(!sudoku1.getSolutionText().contains("0"));
        String s1 = sudoku1.toString();
        Sudoku sudoku2 = new Sudoku(Sudoku.easyGrid);
        String s2 = sudoku2.toString();
        assertTrue(s1.equals(s2));
    }

    @Test
    public void test2() {
        Sudoku.main(null);
        Sudoku sudoku1 = new Sudoku(Sudoku.mediumGrid);
        int ans = sudoku1.solve();
        assertTrue(ans == 1);
        assertTrue(!sudoku1.getSolutionText().contains("0"));
        String s1 = sudoku1.toString();
        Sudoku sudoku2 = new Sudoku(Sudoku.mediumGrid);
        String s2 = sudoku2.toString();
        assertTrue(s1.equals(s2));
    }


    @Test
    public void test3() {
        Sudoku.main(null);
        Sudoku sudoku1 = new Sudoku(Sudoku.hardGrid);
        int ans = sudoku1.solve();
        assertTrue(ans == 6);
        assertTrue(!sudoku1.getSolutionText().contains("0"));
        String s1 = sudoku1.toString();
        Sudoku sudoku2 = new Sudoku(Sudoku.hardGrid);
        String s2 = sudoku2.toString();
        assertTrue(s1.equals(s2));
    }


    @Test
    public void test4() {
        Sudoku sudoku1 = new Sudoku(Sudoku.hardGrid);
        String s1 = sudoku1.toString();
        Sudoku tmp = new Sudoku(s1);
        Sudoku sudoku2 = new Sudoku(Sudoku.hardGrid);
        assertTrue(sudoku1.toString().equals(sudoku2.toString()));
    }

}