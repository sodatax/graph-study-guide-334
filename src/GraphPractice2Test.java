import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

public class GraphPractice2Test {

  // ---------- helpers ----------

  private static Vertex<Integer> iv(int value) {
    return new Vertex<>(value);
  }

  /** Adds a directed edge from -> to. */
  private static <T> void edge(Vertex<T> from, Vertex<T> to) {
    from.neighbors.add(to);
  }

  // ---------- maxReachable ----------

  // Tests for maxReachable
  @Test
  public void maxReachable_nullStart() {
    assertEquals(Integer.MIN_VALUE, GraphPractice2.maxReachable(null));
  }

  // Tests for maxReachable
  @Test
  public void maxReachable_singleVertex() {
    assertEquals(5, GraphPractice2.maxReachable(iv(5)));
  }

  // Tests for maxReachable
  @Test
  public void maxReachable_docExample() {
    Vertex<Integer> three = iv(3);
    Vertex<Integer> nine = iv(9);
    Vertex<Integer> one = iv(1);
    Vertex<Integer> four = iv(4);
    edge(three, nine);
    edge(three, one);
    edge(nine, four);
    edge(one, four);

    assertEquals(9, GraphPractice2.maxReachable(three));
    assertEquals(4, GraphPractice2.maxReachable(one));
  }

  // Tests for maxReachable
  @Test
  public void maxReachable_startingVertexIsTheMax() {
    Vertex<Integer> ten = iv(10);
    Vertex<Integer> two = iv(2);
    edge(ten, two);
    assertEquals(10, GraphPractice2.maxReachable(ten));
  }

  // Tests for maxReachable
  @Test
  public void maxReachable_allNegativeValues() {
    Vertex<Integer> a = iv(-5);
    Vertex<Integer> b = iv(-3);
    Vertex<Integer> c = iv(-9);
    edge(a, b);
    edge(b, c);
    assertEquals(-3, GraphPractice2.maxReachable(a));
  }

  // Tests for maxReachable
  @Test
  public void maxReachable_cycle() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> seven = iv(7);
    edge(one, seven);
    edge(seven, one);
    assertEquals(7, GraphPractice2.maxReachable(one));
  }

  // Tests for maxReachable
  @Test
  public void maxReachable_ignoresUnreachableLargerVertex() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> upstream = iv(100);
    edge(upstream, a);
    assertEquals(1, GraphPractice2.maxReachable(a));
  }

  // ---------- hasCycle ----------

  // Tests for hasCycle
  @Test
  public void hasCycle_nullStart() {
    assertFalse(GraphPractice2.hasCycle(null));
  }

  // Tests for hasCycle
  @Test
  public void hasCycle_singleVertexNoNeighbors() {
    assertFalse(GraphPractice2.hasCycle(iv(1)));
  }

  // Tests for hasCycle
  @Test
  public void hasCycle_selfLoop() {
    Vertex<Integer> a = iv(1);
    edge(a, a);
    assertTrue(GraphPractice2.hasCycle(a));
  }

  // Tests for hasCycle
  @Test
  public void hasCycle_twoVertexCycle() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    edge(b, a);
    assertTrue(GraphPractice2.hasCycle(a));
  }

  // Tests for hasCycle
  @Test
  public void hasCycle_diamondIsNotACycle() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    edge(one, two);
    edge(one, three);
    edge(two, four);
    edge(three, four);
    assertFalse(GraphPractice2.hasCycle(one));
  }

  // Tests for hasCycle
  @Test
  public void hasCycle_simpleChain() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    edge(a, b);
    edge(b, c);
    assertFalse(GraphPractice2.hasCycle(a));
  }

  // Tests for hasCycle
  @Test
  public void hasCycle_cycleDoesNotIncludeStart() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    edge(a, b);
    edge(b, c);
    edge(c, b);
    assertTrue(GraphPractice2.hasCycle(a));
  }

  // Tests for hasCycle
  @Test
  public void hasCycle_cycleIsUnreachable() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    Vertex<Integer> d = iv(4);
    edge(a, b);
    edge(c, d);
    edge(d, c);
    edge(c, a); // the cycle points into a's graph, but a cannot reach it
    assertFalse(GraphPractice2.hasCycle(a));
  }

  // ---------- shortestPathLength ----------

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_nullInputs() {
    Vertex<Integer> a = iv(1);
    assertEquals(-1, GraphPractice2.shortestPathLength(null, a));
    assertEquals(-1, GraphPractice2.shortestPathLength(a, null));
    assertEquals(-1, GraphPractice2.shortestPathLength(null, null));
  }

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_sameVertex() {
    Vertex<Integer> a = iv(1);
    assertEquals(0, GraphPractice2.shortestPathLength(a, a));
  }

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_directNeighbor() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    assertEquals(1, GraphPractice2.shortestPathLength(a, b));
  }

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_docExampleShortcut() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    edge(one, two);
    edge(two, three);
    edge(three, four);
    edge(one, four);

    assertEquals(1, GraphPractice2.shortestPathLength(one, four));
    assertEquals(-1, GraphPractice2.shortestPathLength(four, one));
  }

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_picksShorterOfTwoLongPaths() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    Vertex<Integer> d = iv(4);
    Vertex<Integer> e = iv(5);
    edge(a, b);
    edge(b, c);
    edge(c, d); // a -> b -> c -> d is length 3
    edge(a, e);
    edge(e, d); // a -> e -> d is length 2
    assertEquals(2, GraphPractice2.shortestPathLength(a, d));
  }

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_noPath() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    edge(a, b);
    assertEquals(-1, GraphPractice2.shortestPathLength(a, c));
  }

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_edgesAreDirected() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    assertEquals(-1, GraphPractice2.shortestPathLength(b, a));
  }

  // Tests for shortestPathLength
  @Test
  public void shortestPathLength_cycleWithUnreachableTarget() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    edge(a, b);
    edge(b, a);
    assertEquals(-1, GraphPractice2.shortestPathLength(a, c));
  }

  // ---------- countWithinSteps ----------

  // Tests for countWithinSteps
  @Test
  public void countWithinSteps_nullStart() {
    assertEquals(0, GraphPractice2.countWithinSteps(null, 3));
  }

  // Tests for countWithinSteps
  @Test
  public void countWithinSteps_negativeSteps() {
    assertEquals(0, GraphPractice2.countWithinSteps(iv(1), -1));
  }

  // Tests for countWithinSteps
  @Test
  public void countWithinSteps_zeroStepsCountsOnlyStart() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    assertEquals(1, GraphPractice2.countWithinSteps(a, 0));
  }

  // Tests for countWithinSteps
  @Test
  public void countWithinSteps_docExample() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    Vertex<Integer> five = iv(5);
    edge(one, two);
    edge(two, three);
    edge(three, four);
    edge(one, five);

    assertEquals(1, GraphPractice2.countWithinSteps(one, 0));
    assertEquals(3, GraphPractice2.countWithinSteps(one, 1));
    assertEquals(4, GraphPractice2.countWithinSteps(one, 2));
    assertEquals(5, GraphPractice2.countWithinSteps(one, 3));
    assertEquals(5, GraphPractice2.countWithinSteps(one, 100));
  }

  // Tests for countWithinSteps
  @Test
  public void countWithinSteps_cycle() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    edge(b, a);
    assertEquals(2, GraphPractice2.countWithinSteps(a, 5));
  }

  // Tests for countWithinSteps
  @Test
  public void countWithinSteps_vertexReachableByLongAndShortPath() {
    // a -> b -> c -> d, and also a -> c directly.
    // c is first discovered via the long route (a -> b -> c) if you go depth-first,
    // but d is still only 2 steps away via a -> c -> d.
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    Vertex<Integer> d = iv(4);
    edge(a, b);
    edge(a, c);
    edge(b, c);
    edge(c, d);
    assertEquals(4, GraphPractice2.countWithinSteps(a, 2));
  }

  // ---------- canReachAll ----------

  // Tests for canReachAll
  @Test
  public void canReachAll_nullStart() {
    List<Vertex<Integer>> targets = new ArrayList<>();
    assertFalse(GraphPractice2.canReachAll(null, targets));
  }

  // Tests for canReachAll
  @Test
  public void canReachAll_emptyTargets() {
    assertTrue(GraphPractice2.canReachAll(iv(1), new ArrayList<Vertex<Integer>>()));
  }

  // Tests for canReachAll
  @Test
  public void canReachAll_startIsItsOwnTarget() {
    Vertex<Integer> a = iv(1);
    assertTrue(GraphPractice2.canReachAll(a, List.of(a)));
  }

  // Tests for canReachAll
  @Test
  public void canReachAll_docExample() {
    Vertex<Integer> one = iv(1);
    Vertex<Integer> two = iv(2);
    Vertex<Integer> three = iv(3);
    Vertex<Integer> four = iv(4);
    Vertex<Integer> five = iv(5);
    edge(one, two);
    edge(two, three);
    edge(one, four);

    assertTrue(GraphPractice2.canReachAll(one, List.of(three, four)));
    assertFalse(GraphPractice2.canReachAll(one, List.of(three, five)));
  }

  // Tests for canReachAll
  @Test
  public void canReachAll_oneUnreachableTargetFails() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    Vertex<Integer> c = iv(3);
    edge(a, b);
    assertFalse(GraphPractice2.canReachAll(a, List.of(b, c)));
  }

  // Tests for canReachAll
  @Test
  public void canReachAll_cycle() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    edge(b, a);
    assertTrue(GraphPractice2.canReachAll(a, List.of(a, b)));
  }

  // Tests for canReachAll
  @Test
  public void canReachAll_edgesAreDirected() {
    Vertex<Integer> a = iv(1);
    Vertex<Integer> b = iv(2);
    edge(a, b);
    assertFalse(GraphPractice2.canReachAll(b, List.of(a)));
  }
}
