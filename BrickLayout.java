import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class BrickLayout {

    private ArrayList<Brick> bricks;
    private int[][] grid;
    private long originalTime = System.currentTimeMillis();
    private int [][] brickArray;

    public BrickLayout(String inputFile) {
        ArrayList<String> fileData = getFileData(inputFile);
        bricks = new ArrayList<Brick>();
        for (String line : fileData) {
            String[] points = line.split(",");
            int start = Integer.parseInt(points[0]);
            int end = Integer.parseInt(points[1]);
            Brick b = new Brick(start, end);
            bricks.add(b);
        }
        grid = new int[30][40];
        brickArray = new int[30][40];
    }

    public int[][] getGrid() {
        return grid;
    }
    public int[][] getBrickArray() {return  brickArray;}

    public void dropOneBrick() {
        int lastRow = 0;
        for (int i = 0; i < bricks.size()-1; i++) {
            boolean[] taken = new boolean[bricks.get(i).getEnd() - bricks.get(i).getStart() + 1];
            boolean g = false;
            for (int k = 0; k <= 29; k++) {
                lastRow++;
                for (int j = bricks.get(i).getStart(); j <= bricks.get(i).getEnd(); j++) {
                    brickArray[i][j] = 1;
                    if (grid[k][j] == 0) {
                        taken[j - bricks.get(i).getStart()] = false;
                    } else if (grid[k][j] == 2) {
                        taken[j - bricks.get(i).getStart()] = true;
                    }
                }
                for (int j = 0; j < taken.length; j++) {
                    if (taken[j]) {
                        for (int c = bricks.get(i).getStart(); c <= bricks.get(i).getEnd(); c++) {
                            grid[k - 1][c] = 2;
                        }
                        j = taken.length;
                        k = 29;
                        System.out.println(grid);
                        g = true;
                    }
                }

            }
            if (lastRow == 30 && !g) {
                for (int c = bricks.get(i).getStart(); c <= bricks.get(i).getEnd(); c++) {
                    grid[29][c] = 2;
                }
            }
        }


        }
        public void animateBricks(){

            while (!bricks.isEmpty()) {
                dropOneBrick();
            }
            int[][] dummyGrid = new int[30][40];
            for (int r = 0; r < dummyGrid.length; r++) {
                for (int c = 0; c < dummyGrid[0].length; c++) {
                    dummyGrid[r][c] = grid[r][c];
                }
            }
            for (int r = 0; r < dummyGrid.length; r++) {
                for (int c = 0; c< dummyGrid[0].length; c++){
                    if (dummyGrid[r][c] == 2){
                        dummyGrid[r][c] = 1;
                    }
                }
            }
            for (int r = dummyGrid.length - 1; r > 0; r--) {
                for (int i = 0; i <= r; i++) {
                    long time = System.currentTimeMillis();
                        grid[i] = dummyGrid[r];
                    if(i > 0 && (time-originalTime) > 3000){
                        grid[i-1] = new int[40];
                    }
                    originalTime = System.currentTimeMillis();
                }
            }




        }



    public  ArrayList<String> getFileData(String fileName) {
        File f = new File(fileName);
        Scanner s = null;
        try {
            s = new Scanner(f);
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
            System.exit(1);
        }
        ArrayList<String> fileData = new ArrayList<String>();
        while (s.hasNextLine())
            fileData.add(s.nextLine());

        return fileData;
    }
}
