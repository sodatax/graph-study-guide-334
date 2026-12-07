import java.util.*;

public class GraphPractice {

  /**
   * Returns a *sorted* list of all strings reachable from the starting vertex
   * (including the starting vertex itself) that begin with the given character.
   * The comparison is case-sensitive ('a' does not match "Apple").
   * If duplicate strings exist on different vertices, duplicates should appear in the output.
   * The list should be sorted in ascending (alphabetical) order.
   * If the starting vertex is null, returns an empty list.
   * You may assume vertex data is never null.
   *
   * Example:
   * Consider a graph where:
   *   apple --> banana
   *     |          |
   *     v          v
   *   avocado --> apricot
   * Starting from "apple" with the character 'a', the output should be:
   *   [apple, apricot, avocado]
   *
   * @param starting the starting vertex (may be null)
   * @param c the character each returned string must start with
   * @return a sorted list of reachable strings starting with c
   */
  public static List<String> stringsStartingWith(Vertex<String> starting, char c) {
    return stringsStartingWith(starting, c, new HashSet<>(), new ArrayList<>());
  }

  private static List<String> stringsStartingWith(Vertex<String> current, char target, Set<Vertex<String>> visited, List<String> words){
    if(current==null || visited.contains(current)) return new ArrayList<>();
    visited.add(current);

    if(current.data.charAt(0)==target) words.add(current.data);

    for(Vertex<String> neighbor : current.neighbors){
      stringsStartingWith(neighbor, target, visited, words);
    }

    Collections.sort(words);
    return words;
  }

  /**
   * Returns true if and only if there is a self-loop among the vertices reachable
   * from the starting vertex (including the starting vertex itself).
   * A self-loop is a vertex that has itself as one of its own neighbors.
   * A self-loop on a vertex that cannot be reached from the starting vertex does not count.
   * If the starting vertex is null, returns false.
   *
   * Example:
   * Consider a graph where:
   *   A --> B --> C --+
   *               ^    |
   *               +----+   (C points back to itself)
   * Starting from A, the method should return true because C points to itself.
   * Starting from a vertex that cannot reach C, the method should return false.
   *
   * @param <T> the type of data stored in the vertex
   * @param starting the starting vertex (may be null)
   * @return true if a reachable vertex has a self-loop, false otherwise
   */
  public static <T> boolean hasSelfLoop(Vertex<T> starting) {
    return hasSelfLoop(starting, new HashSet<>());
  }

  private static <T> boolean hasSelfLoop(Vertex<T> current, Set<Vertex<T>> visited){
    if(visited.contains(current) || current==null) return false;
    visited.add(current);

    for(Vertex<T> neighbor : current.neighbors){
      if(current==neighbor) return true;
      if(hasSelfLoop(neighbor, visited)) return true;
    }

    return false;
  }

  /**
   * Returns the sum of the values of all vertices that can be reached from the given starting vertex.
   * The starting vertex is included in the sum.
   * Each vertex is counted only once, even if it can be reached by multiple paths or is part of a cycle.
   * If the starting vertex is null, returns 0.
   *
   * Example:
   * Consider a graph where:
   *   1 --> 2
   *   |     |
   *   v     v
   *   3 --> 4
   * Starting from 1, every vertex is reachable and 4 can be reached two ways,
   * but it is only counted once. The result is 1 + 2 + 3 + 4 = 10.
   *
   * @param starting the starting vertex (may be null)
   * @return the sum of all reachable vertex values
   */
  public static int sumReachable(Vertex<Integer> starting) {
    return sumReachable(starting, new HashSet<>());
  }

  private static int sumReachable(Vertex<Integer> current, Set<Vertex<Integer>> visited){
    if(current==null || visited.contains(current)) return 0;
    visited.add(current);

    int total = 0;
    total += current.data;

    for(Vertex<Integer> neighbor : current.neighbors){
      total += sumReachable(neighbor, visited);
    }

    return total;
  }

  /**
   * Returns whether there exists a path from the starting vertex to the ending vertex
   * in which every vertex on the path (including the starting and ending vertices)
   * has an even value.
   *
   * A vertex is always considered reachable from itself, so if starting and ending
   * are the same vertex, the answer is true only if its value is even.
   * If either vertex is null, or no valid path exists, returns false.
   *
   * Example:
   * Consider a graph where:
   *   2 --> 3 --> 6
   *   |           ^
   *   v           |
   *   8 ----------+
   * Starting from 2 and ending at 6, the path 2 -> 8 -> 6 is all even, so the result is true.
   * (The path 2 -> 3 -> 6 does not count because 3 is odd, but one valid path is enough.)
   *
   * @param starting the starting vertex (may be null)
   * @param ending the ending vertex (may be null)
   * @return whether an all-even path exists from starting to ending
   */
  public static boolean evenPathExists(Vertex<Integer> starting, Vertex<Integer> ending) {
    return evenPathExists(starting, ending, new HashSet<>());
  }

  private static boolean evenPathExists(Vertex<Integer> current, Vertex<Integer> target, Set<Vertex<Integer>> visited){
    if(visited.contains(current) || current==null) return false;
    visited.add(current);

    if(current.data%2 != 0) return false;
    if(current==target) return true;

    for(Vertex<Integer> neighbor: current.neighbors){
      if(evenPathExists(neighbor, target, visited)) return true;
    }

    return false;
  }

  /**
   * Returns the number of "sinks" reachable from the starting vertex.
   * A sink is a vertex with no outgoing neighbors.
   * The starting vertex is included in the count if it is a sink.
   * Each sink is counted only once, even if it can be reached by multiple paths.
   * A vertex that points to itself is NOT a sink, since it has a neighbor.
   * If the starting vertex is null, returns 0.
   *
   * Example:
   * Consider a graph where:
   *   1 --> 2 --> 4
   *   |
   *   v
   *   3 --> 4
   * Starting from 2, the only vertex with no outgoing edges is 4, so the result is 2.
   *
   * @param <T> the type of data stored in the vertex
   * @param starting the starting vertex (may be null)
   * @return the number of reachable sinks
   */
  public static <T> int countSinks(Vertex<T> starting) {
    return countSinks(starting, new HashSet<>());
  }

  private static <T> int countSinks(Vertex<T> current, Set<Vertex<T>> visited){
    if(current==null || visited.contains(current)) return 0;
    visited.add(current);

    int total = 0;
    // if(current.neighbors==null) total++; //what I did
    if(current.neighbors.isEmpty()) total++; // corrected version

    for(Vertex<T> neighbor : current.neighbors){
      total += countSinks(neighbor, visited);
    }

    return total;
  }
}
