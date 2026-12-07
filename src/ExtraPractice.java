import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ExtraPractice {

  /**
   * Returns the sum of all positive values in vertices reachable from starting.
   * Includes starting if positive. Nonpositive vertices may still be traversed.
   * Each distinct vertex contributes at most once, even if reachable by multiple paths.
   * Distinct vertices with equal data contribute separately.
   * If starting is null, returns 0.
   *
   * Example: 5 -> -2 -> 7 returns 12 when starting from 5.
   * @param starting the starting vertex (may be null)
   * @return the sum of reachable positive values
   */
  public static int sumPositiveVertices(Vertex<Integer> starting) {
    return sumPositiveVertices(starting, new HashSet<>());
  }

  private static int sumPositiveVertices(Vertex<Integer> current, Set<Vertex<Integer>> visited){
    if(current == null || visited.contains(current)) return 0;
    visited.add(current);
    int total = 0;

    if(current.data > 0) total += current.data;

    for(Vertex<Integer> neighbor : current.neighbors){
      total += sumPositiveVertices(neighbor, visited);
    }

    return total;
  }

  /**
   * Returns a sorted list of all even values reachable from starting.
   * Includes starting if even. Odd vertices may still be traversed.
   * Zero and negative even values count. Distinct vertices with equal data
   * appear separately, but each vertex is counted only once.
   * If starting is null, returns an empty list.
   *
   * Example: 4 -> 3 -> -2 -> 4 (distinct vertices) returns [-2, 4, 4].
   * @param starting the starting vertex (may be null)
   * @return the even values in ascending order
   */
  public static List<Integer> sortedEvenReachable(Vertex<Integer> starting) {
    return sortedEvenReachable(starting, new HashSet<>(), new ArrayList<>());
  }

  private static List<Integer> sortedEvenReachable(Vertex<Integer> current, Set<Vertex<Integer>> visited, List<Integer> nums){
    if(current==null || visited.contains(current)) return new ArrayList<>();
    visited.add(current);

    if(current.data%2 == 0) nums.add(current.data);

    for(Vertex<Integer> neighbor : current.neighbors){
      sortedEvenReachable(neighbor, visited, nums);
    }

    Collections.sort(nums);
    return nums;
  }

  /**
   * Returns true if a directed cycle is reachable from starting.
   * A cycle exists when a path of one or more edges leads back to a vertex
   * on that path. A self-loop counts as a cycle. Two paths reaching the same
   * vertex do not necessarily form a cycle.
   * If starting is null, returns false.
   *
   * Example: 1 -> 2 -> 3 -> 2 returns true when starting from 1.
   * @param <T> the type of vertex data
   * @param starting the starting vertex (may be null)
   * @return whether a directed cycle is reachable
   */
  public static <T> boolean hasReachableCycle(Vertex<T> starting) {
    return hasReachableCycle(starting, new HashSet<>());
  }

  private static <T> boolean hasReachableCycle(Vertex<T> current, Set<Vertex<T>> visited){
    if(current==null) return false;
    if(visited.contains(current)) return true;
    visited.add(current);

    for(Vertex<T> neighbor : current.neighbors){
      if(hasReachableCycle(neighbor, visited)) return true;
    }

    visited.remove(current); 
    return false;
  }

  /**
   * Returns true if any vertex reachable from the starting vertex
   * has a self-loop.
   *
   * A self-loop occurs when a vertex has an edge that points
   * directly back to itself.
   *
   * The starting vertex is included in the search.
   * Indirect cycles (e.g. A -> B -> A) do not count as self-loops.
   * If the starting vertex is null, returns false.
   *
   * Example:
   *
   *   5 --> 4 --> 3 --+
   *   |     |     ^   |
   *   |     |     +---+
   *   v     v
   *   8 --> 7
   *
   * Starting from 5 returns true because vertex 3 is reachable
   * and has a self-loop.
   *
   * Starting from 8 returns false because neither 8 nor 7
   * has a self-loop.
   *
   * @param <T> the type of data stored in each vertex
   * @param starting the starting vertex (may be null)
   * @return true if any reachable vertex has a self-loop,
   *         false otherwise
   */
  public static <T> boolean hasReachableSelfLoop(Vertex<T> starting) {
      return hasReachableSelfLoop(starting, new HashSet<>());
  }

  private static <T> boolean hasReachableSelfLoop(Vertex<T> current, Set<Vertex<T>> visited){
    if(current==null || visited.contains(current)) return false;
    visited.add(current);

    for(Vertex<T> neighbor : current.neighbors){
      if(current==neighbor) return true;
      if(hasReachableSelfLoop(neighbor, visited)) return true;
    }

    return false;
  }

  /**
   * Returns whether a path from starting to ending contains only strictly
   * negative vertices, including both endpoints. A vertex is reachable from
   * itself. Only vertices present as keys in graph may be traversed.
   * Returns false if either endpoint is missing or nonnegative, or no path exists.
   *
   * Example: -1 -> -2 -> -3 is valid; -1 -> 0 -> -3 is not.
   * @param graph a map of vertices to their outgoing neighbors
   * @param starting the starting vertex value
   * @param ending the target vertex value
   * @return whether a valid negative path exists
   */
  public static boolean negativePathExists(Map<Integer, Set<Integer>> graph, int starting, int ending) {
    return negativePathExists(graph, starting, ending, new HashSet<>());
  }

  private static boolean negativePathExists(Map<Integer, Set<Integer>> graph, int current, int target, Set<Integer> visited){
    if(visited.contains(current) || !graph.containsKey(current)) return false;
    visited.add(current);

    if(current >= 0 || target >= 0) return false;
    if(current == target) return true;

    for(int neighbor : graph.get(current)){
      if(negativePathExists(graph, neighbor, target, visited)) return true;
    }

    return false;
  }

}
