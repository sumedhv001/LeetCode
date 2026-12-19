class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int lastP = -1;
        int lastM = -1;
        int lastG = -1;
        List<int[]> freq = new ArrayList<>();
        for (int i = 0; i < garbage.length; i++) {
            int countG = 0;
            int countM = 0;
            int countP = 0;
            for (char c : garbage[i].toCharArray()) {
                if (c == 'G') {
                    countG++;
                }
                if (c == 'M') {
                    countM++;
                }
                if (c == 'P') {
                    countP++;
                }
            }
            freq.add(new int[] { countG, countM, countP });
        }
        for (int i = garbage.length - 1; i >= 0; i--) {
            if (lastP != -1 && lastG != -1 && lastM != -1) {
                break;
            }
            if (lastG == -1 && freq.get(i)[0] != 0) {
                lastG = i;
            }
            if (lastM == -1 && freq.get(i)[1] != 0) {
                lastM = i;
            }
            if (lastP == -1 && freq.get(i)[2] != 0) {
                lastP = i;
            }
        }
        int costP = 0;
        int costM = 0;
        int costG = 0;
        for (int i = 0; i <= lastG; i++) {
            costG += freq.get(i)[0];
            if (i < lastG) {
                costG += travel[i];
            }
        }
        for (int i = 0; i <= lastM; i++) {
            costM += freq.get(i)[1];
            if (i < lastM) {
                costM += travel[i];
            }

        }
        for (int i = 0; i <= lastP; i++) {
            costP += freq.get(i)[2];
            if (i < lastP) {
                costP += travel[i];
            }
        }
        return costG + costM + costP;
    }
}