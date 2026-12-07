import java.util.*;

public class GraphPractice2 {

  /**
   * Returns the largest value among all vertices reachable from the starting vertex
   * (including the starting vertex itself).
   * If the starting vertex is null, returns Integer.MIN_VALUE.
   *
   * Example:
   * Consider a graph where:
   *   3 --> 9
   *   |     |
   *   v     v
   *   1 --> 4
   * Starting from 3, the reachable values are 3, 9, 1, and 4, so the result is 9.
   * Starting from 1, the reachable values are 1 and 4, so the result is 4.
   *
   * @param starting the starting vertex (may be null)
   * @return the maximum reachable value, or Integer.MIN_VALUE if starting is null
   */
  public static int maxReachable(Vertex<Integer> starting) {
    return maxReachable(starting, new HashSet<>());
  }

  private static int maxReachable(Vertex<Integer> current, Set<Vertex<Integer>> visited){
    if(current==null || visited.contains(current)) return Integer.MIN_VALUE;
    visited.add(current);
    
    int maxVal = current.data;

    for(Vertex<Integer> neighbor : current.neighbors){
      int maxNeighbor = maxReachable(neighbor, visited);
      if(maxNeighbor>maxVal) maxVal= maxNeighbor;
    }

    return maxVal;
  }

  /**
   * Returns true if and only if there is a cycle among the vertices reachable from
   * the starting vertex. A cycle is a path that leads from a vertex back to itself
   * by following one or more edges. A self-loop counts as a cycle.
   * A cycle that cannot be reached from the starting vertex does not count.
   * The cycle does not need to include the starting vertex itself.
   * If the starting vertex is null, returns false.
   *
   * Note: a vertex that can be reached by two different paths (a "diamond") is NOT
   * by itself a cycle.
   *
   * Example:
   * Consider a graph where:
   *   A --> B --> C
   *         ^     |
   *         +-----+
   * Starting from A, the method returns true because B -> C -> B is a cycle.
   *
   * Consider a graph where:
   *   1 --> 2
   *   |     |
   *   v     v
   *   3 --> 4
   * Starting from 1, the method returns false because there is no way to return to a vertex.
   *
   * @param <T> the type of data stored in the vertex
   * @param starting the starting vertex (may be null)
   * @return true if a cycle is reachable from starting, false otherwise
   */
  public static <T> boolean hasCycle(Vertex<T> starting) {
    return hasCycle(starting, new HashSet<>());
  }

  private static <T> boolean hasCycle(Vertex<T> current, Set<Vertex<T>> visited){
    if(current==null) return false;
    if(visited.contains(current)) return true;
    visited.add(current);

    for(Vertex<T> neighbor : current.neighbors){
      if(hasCycle(neighbor, visited)) return true;
    }

    visited.remove(current);
    return false;
  }

  /**
   * Returns the length of the shortest path (the fewest number of edges) from the
   * start vertex to the end vertex.
   * A vertex is always reachable from itself with a path length of 0.
   * If either vertex is null, or if there is no path from start to end, returns -1.
   *
   * Example:
   * Consider a graph where:
   *   1 --> 2 --> 3 --> 4
   *   |                 ^
   *   +-----------------+
   * From 1 to 4, there are two paths: 1 -> 2 -> 3 -> 4 (length 3) and 1 -> 4 (length 1).
   * The shortest has length 1.
   * From 4 to 1, there is no path, so the result is -1.
   *
   * @param <T> the type of data stored in the vertex
   * @param start the starting vertex (may be null)
   * @param end the target vertex (may be null)
   * @return the number of edges on the shortest path, or -1 if none exists
   */
  public static <T> int shortestPathLength(Vertex<T> start, Vertex<T> end) {
    // TODO
    throw new UnsupportedOperationException("not implemented");
  }

  // private static <T> int shortestPathLength(Vertex<T> current, Vertex<T> target, Set<Vertex<T>> visited){
  //   if(current==null || visited.contains(current)) return -1;
  //   visited.add(current);
  // }

  /**
   * Returns the number of distinct vertices that can be reached from the starting vertex
   * by following at most the given number of edges.
   * The starting vertex is reachable in 0 edges, so it is always counted when starting is
   * not null and steps is not negative.
   * If the starting vertex is null or steps is negative, returns 0.
   *
   * Example:
   * Consider a graph where:
   *   1 --> 2 --> 3 --> 4
   *   |
   *   v
   *   5
   * With steps = 0, the result is 1 (just vertex 1).
   * With steps = 1, the result is 3 (vertices 1, 2, and 5).
   * With steps = 2, the result is 4 (vertices 1, 2, 5, and 3).
   * With steps = 3 or more, the result is 5.
   *
   * @param <T> the type of data stored in the vertex
   * @param starting the starting vertex (may be null)
   * @param steps the maximum number of edges that may be followed
   * @return the number of vertices reachable within the given number of steps
   */
  public static <T> int countWithinSteps(Vertex<T> starting, int steps) {
    return countWithinSteps(starting, steps, new HashSet<>());
  }

  private static <T> int countWithinSteps(Vertex<T> current, int steps, Set<Vertex<T>> visited){
    if(current==null || steps < 0 || visited.contains(current)) return 0;
    visited.add(current);

    int vertices = 0;
    vertices++;

    for(Vertex<T> neighbor : current.neighbors){
      int moves = 0;
      if(moves != steps) vertices += countWithinSteps(neighbor, steps, visited);
      moves++;
    }

    return vertices;
  }

  /**
   * Returns true if and only if every vertex in the targets list can be reached from
   * the starting vertex. A vertex is always reachable from itself.
   * If targets is empty, returns true (as long as starting is not null).
   * If the starting vertex is null, returns false.
   * You may assume targets itself is never null and contains no null elements.
   *
   * Example:
   * Consider a graph where:
   *   1 --> 2 --> 3
   *   |
   *   v
   *   4          5
   * Starting from 1 with targets [3, 4], the result is true.
   * Starting from 1 with targets [3, 5], the result is false because 5 cannot be reached.
   *
   * @param <T> the type of data stored in the vertex
   * @param starting the starting vertex (may be null)
   * @param targets the vertices that must all be reachable
   * @return true if every target is reachable from starting, false otherwise
   */
  public static <T> boolean canReachAll(Vertex<T> starting, List<Vertex<T>> targets) {
    // TODO
    throw new UnsupportedOperationException("not implemented");
  }
}
