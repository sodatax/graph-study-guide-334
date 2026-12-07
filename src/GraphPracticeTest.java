import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

public class GraphPracticeTest {

  // ---------- helpers ----------

  private static Vertex<Integer> iv(int value) {
    return new Vertex<>(value);
  }

  private static Vertex<String> sv(String value) {
    return new Vertex<>(value);
  }

  /** Adds a directed edge from -> to. */
  private static <T> void edge(Vertex<T> from, Vertex<T> to) {
    from.neighbors.add(to);
  }

  // ---------- stringsStartingWith ----------

  // Tests for stringsStartingWith
  @Test
  public void stringsStartingWith_nullStart() {
    assertEquals(new ArrayList<String>(), GraphPractice.stringsStartingWith(null, 'a'));
  }

  // Tests for stringsStartingWith
  @Test
  public void stringsStartingWith_docExample() {
    Vertex<String> apple = sv("apple");
    Vertex<String> banana = sv("banana");
    Vertex<String> avocado = sv("avocado");
    Vertex<String> apricot = sv("apricot");
    edge(apple, banana);
    edge(apple, avocado);
    edge(banana, apricot);
    edge(avocado, apricot);

    assertEquals(
        Arrays.asList("apple", "apricot", "avocado"),
        GraphPractice.stringsStartingWith(apple, 'a'));
  }

  // Tests for stringsStartingWith
  @Test
  public void stringsStartingWith_noMatches() {
    Vertex<String> dog = sv("dog");
    Vertex<String> cat = sv("cat");
    edge(dog, cat);

    assertEquals(new ArrayList<String>(), GraphPractice.stringsStartingWith(dog, 'z'));
  }

  // Tests for stringsStartingWith
  @Test
  public void stringsStartingWith_duplicatesOnDifferentVertices() {
    Vertex<String> ant1 = sv("ant");
    Vertex<String> ant2 = sv("ant");
    Vertex<String> bee = sv("bee");
    edge(ant1, ant2);
    edge(ant1, bee);

    assertEquals(Arrays.asList("ant", "ant"), GraphPractice.stringsStartingWith(ant1, 'a'));
  }

  // Tests for stringsStartingWith
  @Test
  public void stringsStartingWith_cycleDoesNotLoopForever() {
    Vertex<String> x = sv("x");
    Vertex<String> y = sv("y");
    edge(x, y);
    edge(y, x);

    assertEquals(Arrays.asList("x"), GraphPractice.stringsStartingWith(x, 'x'));
  }

  // Tests for stringsStartingWith
  @Test
  public void stringsStartingWith_caseSensitive() {
    Vertex<String> upper = sv("Apple");
    Vertex<String> lower = sv("apple");
    edge(upper, lower);

    assertEquals(Arrays.asList("apple"), GraphPractice.stringsStartingWith(upper, 'a'));
  }

  // Tests for stringsStartingWith
  @Test
  public void stringsStartingWith_onlyReachableVerticesCount() {
    Vertex<String> start = sv("start");
    Vertex<String> sky = sv("sky");
    Vertex<String> unreachable = sv("sun");
    edge(start, sky);
    edge(unreachable, start);

    assertEquals(
        Arrays.asList("sky", "start"), GraphPractice.stringsStartingWith(start, 's'));
  }

  // ---------- hasSelfLoop ----------

  // Tests for hasSelfLoop
  @Test
  public void hasSelfLoop_nullStart() {
    assertFalse(GraphPractice.hasSelfLoop(null));
  }

  // Tests for hasSelfLoop
  @Test
  public void hasSelfLoop_singleVertexNoLoop() {
    assertFalse(GraphPractice.hasSelfLoop(iv(1)));
  }

  // Tests for hasSelfLoop
  @Test
  public void hasSelfLoop_singleVertexWithLoop() {
    Vertex<Integer> a = iv(1);
    edge(a, a);
    assertTrue(GraphPractice.hasSelfLoop(a));
  }

  // Tests for hasSelfLoop
  @Test
  public void hasSelfLoop_loopDeeperInGraph() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    edge(a, b);
    edge(b, c);
    edge(c, c);
    assertTrue(GraphPractice.hasSelfLoop(a));
  }

  // Tests for hasSelfLoop
  @Test
  public void hasSelfLoop_cycleWithoutSelfLoop() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    edge(b, a);
    assertFalse(GraphPractice.hasSelfLoop(a));
  }

  // Tests for hasSelfLoop
  @Test
  public void hasSelfLoop_loopIsUnreachable() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    edge(a, b);
    edge(c, c);
    edge(c, a); // c reaches a, but a cannot reach c
    assertFalse(GraphPractice.hasSelfLoop(a));
  }

  // Tests for hasSelfLoop
  @Test
  public void hasSelfLoop_sameDataDifferentVerticesIsNotSelfLoop() {
    Vertex<Integer> a1 = iv(7);
    Vertex<Integer> a2 = iv(7);
    edge(a1, a2);
    assertFalse(GraphPractice.hasSelfLoop(a1));
  }

  // ---------- sumReachable ----------

  // Tests for sumReachable
  @Test
  public void sumReachable_nullStart() {
    assertEquals(0, GraphPractice.sumReachable(null));
  }

  // Tests for sumReachable
  @Test
  public void sumReachable_singleVertex() {
    assertEquals(5, GraphPractice.sumReachable(iv(5)));
  }

  // Tests for sumReachable
  @Test
  public void sumReachable_diamondCountsSharedVertexOnce() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    edge(one, two);
    edge(one, three);
    edge(two, four);
    edge(three, four);
    assertEquals(10, GraphPractice.sumReachable(one));
  }

  // Tests for sumReachable
  @Test
  public void sumReachable_cycle() {
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    edge(three, four);
    edge(four, three);
    assertEquals(7, GraphPractice.sumReachable(three));
  }

  // Tests for sumReachable
  @Test
  public void sumReachable_negativeValues() {
    Vertex<Integer> five = iv(5);
    Vertex<Integer> negTwo = iv(-2);
    edge(five, negTwo);
    assertEquals(3, GraphPractice.sumReachable(five));
  }

  // Tests for sumReachable
  @Test
  public void sumReachable_ignoresVerticesThatOnlyPointIn() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> upstream = iv(100);
    edge(a, b);
    edge(upstream, a);
    assertEquals(3, GraphPractice.sumReachable(a));
  }

  // ---------- evenPathExists ----------

  // Tests for evenPathExists
  @Test
  public void evenPathExists_nullInputs() {
    Vertex<Integer> two = iv(2);
    assertFalse(GraphPractice.evenPathExists(null, two));
    assertFalse(GraphPractice.evenPathExists(two, null));
    assertFalse(GraphPractice.evenPathExists(null, null));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_sameVertexEven() {
    Vertex<Integer> two = iv(2);
    assertTrue(GraphPractice.evenPathExists(two, two));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_sameVertexOdd() {
    Vertex<Integer> three = iv(3);
    assertFalse(GraphPractice.evenPathExists(three, three));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_simpleEvenChain() {
    Vertex<Integer> two = iv(2);
    Vertex<Integer> four = iv(4);
    Vertex<Integer> six = iv(6);
    edge(two, four);
    edge(four, six);
    assertTrue(GraphPractice.evenPathExists(two, six));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_oddVertexBlocksOnlyPath() {
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> six = iv(6);
    edge(two, three);
    edge(three, six);
    assertFalse(GraphPractice.evenPathExists(two, six));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_docExampleSecondPathIsValid() {
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> six = iv(6);
    Vertex<Integer> eight = iv(8);
    edge(two, three);
    edge(three, six);
    edge(two, eight);
    edge(eight, six);
    assertTrue(GraphPractice.evenPathExists(two, six));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_endingVertexOdd() {
    Vertex<Integer> two = iv(2);
    Vertex<Integer> four = iv(4);
    Vertex<Integer> five = iv(5);
    edge(two, four);
    edge(four, five);
    assertFalse(GraphPractice.evenPathExists(two, five));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_edgesAreDirected() {
    Vertex<Integer> two = iv(2);
    Vertex<Integer> four = iv(4);
    edge(two, four);
    assertFalse(GraphPractice.evenPathExists(four, two));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_cycleWithUnreachableTarget() {
    Vertex<Integer> two = iv(2);
    Vertex<Integer> four = iv(4);
    Vertex<Integer> ten = iv(10);
    edge(two, four);
    edge(four, two);
    assertFalse(GraphPractice.evenPathExists(two, ten));
  }

  // Tests for evenPathExists
  @Test
  public void evenPathExists_zeroAndNegativeEvensCount() {
    Vertex<Integer> zero = iv(0);
    Vertex<Integer> negFour = iv(-4);
    edge(zero, negFour);
    assertTrue(GraphPractice.evenPathExists(zero, negFour));
  }

  // ---------- countSinks ----------

  // Tests for countSinks
  @Test
  public void countSinks_nullStart() {
    assertEquals(0, GraphPractice.countSinks(null));
  }

  // Tests for countSinks
  @Test
  public void countSinks_singleVertexIsSink() {
    assertEquals(1, GraphPractice.countSinks(iv(1)));
  }

  // Tests for countSinks
  @Test
  public void countSinks_twoSeparateSinks() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    edge(one, two);
    edge(one, three);
    assertEquals(2, GraphPractice.countSinks(one));
  }

  // Tests for countSinks
  @Test
  public void countSinks_sharedSinkCountedOnce() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    edge(one, two);
    edge(one, three);
    edge(two, four);
    edge(three, four);
    assertEquals(1, GraphPractice.countSinks(one));
  }

  // Tests for countSinks
  @Test
  public void countSinks_docExample() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    edge(one, two);
    edge(two, four);
    edge(one, three);
    edge(three, four);
    assertEquals(1, GraphPractice.countSinks(one));
  }

  // Tests for countSinks
  @Test
  public void countSinks_cycleHasNoSinks() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    edge(b, a);
    assertEquals(0, GraphPractice.countSinks(a));
  }

  // Tests for countSinks
  @Test
  public void countSinks_selfLoopIsNotASink() {
    Vertex<Integer> a = iv(1);
    edge(a, a);
    assertEquals(0, GraphPractice.countSinks(a));
  }

  // Tests for countSinks
  @Test
  public void countSinks_onlyReachableSinksCount() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> hidden = iv(3);
    edge(a, b);
    edge(hidden, a); // hidden points into the graph but is not reachable from a
    assertEquals(1, GraphPractice.countSinks(a));
  }
}
