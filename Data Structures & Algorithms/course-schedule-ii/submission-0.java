class Solution {
    HashMap<Integer, List<Integer>> prereqMap = new HashMap<>();
    HashSet<Integer> visiting = new HashSet<>();
    HashSet<Integer> visited = new HashSet<>();
    List<Integer> result = new ArrayList<>();

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        for (int i = 0; i < numCourses; i++) {
            prereqMap.put(i, new ArrayList<>());
        }

        for (int[] prereq : prerequisites) {
            prereqMap.get(prereq[0]).add(prereq[1]);
        }

        for (int course = 0; course < numCourses; course++) {
            if (!canFinish(course)) return new int[]{};
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private boolean canFinish(int course) {
        if (visiting.contains(course)) return false;
        if (visited.contains(course)) return true;

        visiting.add(course);
        for (int prereq : prereqMap.get(course)) {
            if (!canFinish(prereq)) return false;
        }

        visiting.remove(course);
        visited.add(course);
        result.add(course);
        return true;
    }
}
