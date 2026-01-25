package p2;

public class P2_main {
	public static int[][] grid = { { 0, 0, 0 }, { 0, 0, -1 }, { 0, 0, 0 } };

	public static void main(String[] args) {
		calculateMines(grid);
		printGrid(grid);
	}

	public static int[][] calculateMines(int[][] grid) {
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[i].length; j++) {
				if (grid[i][j] == -1) // skip all mines
					continue;

				int surroundingMines = 0;

				for (int k = i - 1; k <= i + 1; k++) {
					for (int l = j - 1; l <= j + 1; l++) {
						if (k < 0 | k > grid.length - 1 | l < 0 | l > grid[0].length - 1)
							continue;

						if (grid[k][l] == -1)
							surroundingMines++;
					}
				}
				grid[i][j] = surroundingMines;
			}
		}

		return grid;
	}

	public static void printGrid(int[][] grid) {
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[i].length; j++) {
				System.out.print(grid[i][j] + "  ");
			}
			System.out.println("");
		}
	}
}
