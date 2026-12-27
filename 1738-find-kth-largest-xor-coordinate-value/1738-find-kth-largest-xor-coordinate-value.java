class Solution {
    public int kthLargestValue(int[][] matrix, int k) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] pref=new int[m][n];
        for(int i=0;i<m;i++){
            pref[i][0]=matrix[i][0];
        }
        for(int i=0;i<m;i++){
            for(int j=1;j<n;j++){
                pref[i][j]=pref[i][j-1]^matrix[i][j];
            }
        }
        for(int i=0;i<n;i++){
            for(int j=1;j<m;j++){
                pref[j][i]=pref[j-1][i]^matrix[j][i];
            }
        }
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                list.add(pref[i][j]);
            }
        }
        Collections.sort(list,Collections.reverseOrder());
        return list.get(k-1);
    }
}