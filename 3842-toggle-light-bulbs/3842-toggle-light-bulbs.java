class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];          // line 1
        for (int b : bulbs) {                        // line 2
            isOn[b] = !isOn[b];                      // line 3
        }                                            // line 4
        List<Integer> result = new ArrayList<>();    // line 5
        for (int i = 1; i <= 100; i++) {             // line 6
            if (isOn[i]) result.add(i);              // line 7
        }                                            // line 8
        return result;                               // line 9
    }
}