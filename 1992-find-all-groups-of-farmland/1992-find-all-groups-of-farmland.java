class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r2 = i;
                    int c2 = j;
                    while (c2 < n && land[i][c2] == 1) {
                        c2++;
                    }
                    while (r2 < m && land[r2][j] == 1) {
                        r2++;
                    }
                    list.add(new int[]{i, j, r2 - 1, c2 - 1});
                    for (int x = i; x < r2; x++) {
                        for (int y = j; y < c2; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}
