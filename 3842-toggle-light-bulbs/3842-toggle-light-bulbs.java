import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> onBulbs = new HashSet<>();

        for (int b : bulbs) {
            if (!onBulbs.add(b)) {
                onBulbs.remove(b);
            }
        }

        List<Integer> result = new ArrayList<>(onBulbs);
        Collections.sort(result);
        return result;
    }
}
