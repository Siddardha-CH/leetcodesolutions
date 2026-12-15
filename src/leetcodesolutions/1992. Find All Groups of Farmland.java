You are given a 0-indexed m x n binary matrix land where a 0 represents a hectare of forested land and a 1 represents a hectare of farmland.

To keep the land organized, there are designated rectangular areas of hectares that consist entirely of farmland. These rectangular areas are called groups. No two groups are adjacent, meaning farmland in one group is not four-directionally adjacent to another farmland in a different group.

land can be represented by a coordinate system where the top left corner of land is (0, 0) and the bottom right corner of land is (m-1, n-1). Find the coordinates of the top left and bottom right corner of each group of farmland. A group of farmland with a top left corner at (r1, c1) and a bottom right corner at (r2, c2) is represented by the 4-length array [r1, c1, r2, c2].

Return a 2D array containing the 4-length arrays described above for each group of farmland in land. If there are no groups of farmland, return an empty array. You may return the answer in any order.







class Solution {
        /*
        #########################################################################
        #                                                                       #
        #  =============================================                      #
        #                  SIDDARDHA CHILUVERU                                  #
        #  =============================================                      #
        #                                                                       #
        #  Author      : Siddardha Chiluveru                                     #
        #  Description : Solution / Code / Project                                #
        #  Date        : 2026-15-12                                               #
        #                                                                       #
        #########################################################################
        */
    int k1 = 0;
    int k2 = 0;
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        int[][] seen = new int[n][m];
        ArrayList<int[]> arr = new ArrayList<>();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (land[i][j] == 1 && seen[i][j] == 0) {
                    k1 = 0;
                    k2 = 0;
                    dfs(land, seen, i, j, n, m);
                    arr.add(new int[]{i, j, k1, k2});
                }
        int[][] ans = new int[arr.size()][4];
        for (int i = 0; i < ans.length; i++)
            ans[i] = arr.get(i);
        return ans;
    }
    void dfs(int[][] land, int[][] seen, int i, int j, int n, int m) {
        seen[i][j] = 1;
        k1 = Math.max(k1, i);
        k2 = Math.max(k2, j);
        //move right
        int newi = i + 0;
        int newj = j + 1;
        if (newj < m && newi < n && seen[newi][newj] == 0 && land[newi][newj] == 1)
            dfs(land, seen, newi, newj, n, m);
        newi = i + 1;
        newj = j;
        if (newj < m && newi < n && seen[newi][newj] == 0 && land[newi][newj] == 1)
            dfs(land, seen, newi, newj, n, m);
    }
}
