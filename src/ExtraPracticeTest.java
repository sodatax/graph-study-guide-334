import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ExtraPracticeTest {

// ----------------------------------------- sumPositiveVertices()
  @Test
  public void testSumPositiveThroughNegative() {
    Vertex<Integer> v1 = new Vertex<>(5);
    Vertex<Integer> v2 = new Vertex<>(-2);
    Vertex<Integer> v3 = new Vertex<>(7);
    v1.neighbors.add(v2);
    v2.neighbors.add(v3);
    assertEquals(12, ExtraPractice.sumPositiveVertices(v1));
  }

  @Test
  public void testSumPositiveCycleAndDuplicateData() {
    Vertex<Integer> v1 = new Vertex<>(5);
    Vertex<Integer> v2 = new Vertex<>(5);
    Vertex<Integer> v3 = new Vertex<>(0);
    v1.neighbors.add(v2);
    v1.neighbors.add(v3);
    v2.neighbors.add(v3);
    v3.neighbors.add(v1);
    assertEquals(10, ExtraPractice.sumPositiveVertices(v1));
  }

  @Test
  public void testSumPositiveNullAndNegative() {
    assertEquals(0, ExtraPractice.sumPositiveVertices(null));
    assertEquals(0, ExtraPractice.sumPositiveVertices(new Vertex<>(-5)));
  }

  // ----------------------------------------- sortedEvenReachable()
  @Test
  public void testSortedEvenReachable() {
    Vertex<Integer> v1 = new Vertex<>(4);
    Vertex<Integer> v2 = new Vertex<>(3);
    Vertex<Integer> v3 = new Vertex<>(-2);
    Vertex<Integer> v4 = new Vertex<>(4);
    v1.neighbors.add(v2);
    v2.neighbors.add(v3);
    v3.neighbors.add(v4);
    assertEquals(List.of(-2, 4, 4), ExtraPractice.sortedEvenReachable(v1));
  }

  @Test
  public void testSortedEvenCycleAndSharedNeighbor() {
    Vertex<Integer> v1 = new Vertex<>(1);
    Vertex<Integer> v2 = new Vertex<>(6);
    Vertex<Integer> v3 = new Vertex<>(2);
    Vertex<Integer> v4 = new Vertex<>(0);
    v1.neighbors.add(v2);
    v1.neighbors.add(v3);
    v2.neighbors.add(v4);
    v3.neighbors.add(v4);
    v4.neighbors.add(v1);
    assertEquals(List.of(0, 2, 6), ExtraPractice.sortedEvenReachable(v1));
  }

  @Test
  public void testSortedEvenEmpty() {
    assertEquals(List.of(), ExtraPractice.sortedEvenReachable(null));
    assertEquals(List.of(), ExtraPractice.sortedEvenReachable(new Vertex<>(3)));
  }

  // ----------------------------------------- hasReachableCycle()
  @Test
  public void testReachableCycleNotIncludingStart() {
    Vertex<Integer> v1 = new Vertex<>(1);
    Vertex<Integer> v2 = new Vertex<>(2);
    Vertex<Integer> v3 = new Vertex<>(3);
    v1.neighbors.add(v2);
    v2.neighbors.add(v3);
    v3.neighbors.add(v2);
    assertTrue(ExtraPractice.hasReachableCycle(v1));
  }

  @Test
  public void testReachableCycleSelfLoop() {
    Vertex<String> v1 = new Vertex<>("A");
    v1.neighbors.add(v1);
    assertTrue(ExtraPractice.hasReachableCycle(v1));
  }

  @Test
  public void testMultiplePathsWithoutCycle() {
    Vertex<Integer> v1 = new Vertex<>(1);
    Vertex<Integer> v2 = new Vertex<>(2);
    Vertex<Integer> v3 = new Vertex<>(3);
    Vertex<Integer> v4 = new Vertex<>(4);
    v1.neighbors.add(v2);
    v1.neighbors.add(v3);
    v2.neighbors.add(v4);
    v3.neighbors.add(v4);
    assertFalse(ExtraPractice.hasReachableCycle(v1));
  }

  @Test
  public void testDisconnectedCycleAndNull() {
    Vertex<Integer> v1 = new Vertex<>(1);
    Vertex<Integer> v2 = new Vertex<>(2);
    v2.neighbors.add(v2);
    assertFalse(ExtraPractice.hasReachableCycle(v1));
    assertFalse(ExtraPractice.hasReachableCycle(null));
  }

// ----------------------------------------- hasReachableSelfLoop
  @Test
  public void testStartingVertexHasSelfLoop() {
      Vertex<Integer> v1 = new Vertex<>(1);

      v1.neighbors.add(v1);

      assertTrue(ExtraPractice.hasReachableSelfLoop(v1));
  }

  @Test
  public void testReachableSelfLoop() {
      Vertex<Integer> v1 = new Vertex<>(1);
      Vertex<Integer> v2 = new Vertex<>(2);
      Vertex<Integer> v3 = new Vertex<>(3);

      v1.neighbors.add(v2);
      v2.neighbors.add(v3);
      v3.neighbors.add(v3);

      assertTrue(ExtraPractice.hasReachableSelfLoop(v1));
  }

  @Test
  public void testCycleWithoutSelfLoop() {
      Vertex<Integer> v1 = new Vertex<>(1);
      Vertex<Integer> v2 = new Vertex<>(2);
      Vertex<Integer> v3 = new Vertex<>(3);

      v1.neighbors.add(v2);
      v2.neighbors.add(v3);
      v3.neighbors.add(v1);

      assertFalse(ExtraPractice.hasReachableSelfLoop(v1));
  }

  @Test
  public void testUnreachableSelfLoop() {
      Vertex<Integer> v1 = new Vertex<>(1);
      Vertex<Integer> v2 = new Vertex<>(2);
      Vertex<Integer> v3 = new Vertex<>(3);

      v1.neighbors.add(v2);
      v3.neighbors.add(v3);

      assertFalse(ExtraPractice.hasReachableSelfLoop(v1));
  }

  @Test
  public void testMultipleBranches() {
      Vertex<Integer> v1 = new Vertex<>(1);
      Vertex<Integer> v2 = new Vertex<>(2);
      Vertex<Integer> v3 = new Vertex<>(3);
      Vertex<Integer> v4 = new Vertex<>(4);

      v1.neighbors.add(v2);
      v1.neighbors.add(v3);
      v2.neighbors.add(v2);
      v3.neighbors.add(v4);

      assertTrue(ExtraPractice.hasReachableSelfLoop(v1));
  }

  @Test
  public void testDuplicateValuesWithoutSelfLoop() {
      Vertex<Integer> v1 = new Vertex<>(5);
      Vertex<Integer> v2 = new Vertex<>(5);

      v1.neighbors.add(v2);

      assertFalse(ExtraPractice.hasReachableSelfLoop(v1));
  }

  @Test
  public void testSingleVertexWithoutSelfLoop() {
      Vertex<Integer> v1 = new Vertex<>(1);

      assertFalse(ExtraPractice.hasReachableSelfLoop(v1));
  }

  @Test
  public void testNullStartingVertex() {
      assertFalse(ExtraPractice.hasReachableSelfLoop(null));
  }

  // ----------------------------------------- negativePathExists()
  @Test
  public void testNegativePathWithMultipleBranches() {
    Map<Integer, Set<Integer>> graph = Map.of(
        -1, Set.of(-2, 4), -2, Set.of(-3),
        -3, Set.of(), 4, Set.of(-3));
    assertTrue(ExtraPractice.negativePathExists(graph, -1, -3));
  }

  @Test
  public void testNegativePathBlockedByZero() {
    Map<Integer, Set<Integer>> graph = Map.of(
        -1, Set.of(0), 0, Set.of(-3), -3, Set.of());
    assertFalse(ExtraPractice.negativePathExists(graph, -1, -3));
  }

  @Test
  public void testNegativePathCycleAndMissingTarget() {
    Map<Integer, Set<Integer>> graph = Map.of(
        -1, Set.of(-2), -2, Set.of(-1, -3), -4, Set.of());
    assertFalse(ExtraPractice.negativePathExists(graph, -1, -3));
    assertFalse(ExtraPractice.negativePathExists(graph, -1, -4));
    assertFalse(ExtraPractice.negativePathExists(graph, -5, -1));
  }

  @Test
  public void testNegativePathToSelf() {
    Map<Integer, Set<Integer>> graph = Map.of(-1, Set.of(), 0, Set.of(), 1, Set.of());
    assertTrue(ExtraPractice.negativePathExists(graph, -1, -1));
    assertFalse(ExtraPractice.negativePathExists(graph, 0, 0));
    assertFalse(ExtraPractice.negativePathExists(graph, 1, 1));
    assertFalse(ExtraPractice.negativePathExists(graph, -2, -2));
  }
}
