// TabooTest.java
// Taboo class tests -- nothing provided.

import junit.framework.TestCase;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class TabooTest extends TestCase {
    public void testTaboo1(){
        Taboo<String> taboo;
        List<String> rules = new ArrayList<>();
        rules.add("a");
        rules.add("c");
        rules.add("a");
        rules.add("b");
        taboo = new Taboo<>(rules);


        Set<String> expected = new HashSet<>();
        expected.add("c");
        expected.add("b");
        assertEquals(expected, taboo.noFollow("a"));


        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("c");
        list.add("b");
        list.add("x");
        list.add("c");
        list.add("a");
        List<String> expected2 = new ArrayList<>();
        expected2.add("a");
        expected2.add("x");
        expected2.add("c");
        taboo.reduce(list);
        assertEquals(expected2, list);
    }

    public void testTaboo2(){
        Taboo<Integer> taboo;
        List<Integer> rules = new ArrayList<>();
        rules.add(1);
        rules.add(2);
        rules.add(1);
        rules.add(3);
        taboo = new Taboo<>(rules);

        Set<Integer> expected = new HashSet<>();
        expected.add(2);
        expected.add(3);
        assertEquals(expected, taboo.noFollow(1));
        Set<Integer> expected2 = new HashSet<>();
        assertEquals(expected2, taboo.noFollow(4));


        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(4);
        list.add(1);
        list.add(3);
        List<Integer> expected3 = new ArrayList<>();
        expected3.add(1);
        expected3.add(4);
        expected3.add(1);
        taboo.reduce(list);
        assertEquals(expected3, list);
    }
    public void testTaboo3(){
        Taboo<Integer> taboo;
        List<Integer> rules = new ArrayList<>();
        rules.add(1);
        rules.add(1);
        rules.add(1);
        rules.add(2);
        taboo = new Taboo<>(rules);
        Set<Integer> expectedNoFollow = new HashSet<>();
        expectedNoFollow.add(1);
        expectedNoFollow.add(2);
        assertEquals(expectedNoFollow, taboo.noFollow(1));
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(2);
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        taboo.reduce(list);
        assertEquals(expected, list);
    }

    public void testTaboo4(){
        Taboo<Integer> taboo;
        List<Integer> rules = new ArrayList<>();
        rules.add(1);
        rules.add(2);
        rules.add(2);
        rules.add(3);
        taboo = new Taboo<>(rules);
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(3);
        taboo.reduce(list);
        assertEquals(expected, list);
    }

    public void testTaboo5(){
        Taboo<Integer> taboo;
        List<Integer> rules = new ArrayList<>();
        rules.add(1);
        rules.add(null);
        rules.add(2);
        rules.add(3);
        taboo = new Taboo<>(rules);
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(2);
        taboo.reduce(list);
        assertEquals(expected, list);
    }
}
