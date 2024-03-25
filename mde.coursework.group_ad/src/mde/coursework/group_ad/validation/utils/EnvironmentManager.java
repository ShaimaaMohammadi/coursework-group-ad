package mde.coursework.group_ad.validation.utils;

import java.util.Arrays;

public class EnvironmentManager {
	
	    public static int[][] createEnv2D(int[] gridSizes) {
	        int[][] grid = new int[gridSizes[0]][gridSizes[1]];
	        for (int[] row : grid) {
	            Arrays.fill(row, 1);
	        }
	        
	        return grid;
	    }
	    
	    public static int[][][] createEnv3D(int[] gridSizes) {
	    	int[][][] grid = new int[gridSizes[0]][gridSizes[1]][gridSizes[2]];
	        for (int[][] slice : grid) {
	            for (int[] row : slice) {
	                Arrays.fill(row, 1);
	            }        
	        }
	        
	        return grid;
	    }
	    
	    public static void setObstacles2D(int[][] env, int[][] obstacles) {
	        for (int[] obstacle : obstacles) {
	            int x = obstacle[0];
	            int y = obstacle[1];
	            if (0 <= x && x < env.length && 0 <= y && y < env[0].length) {
	                env[x][y] = 0;
	            }
	        }
	    }
	    
	    public static void setObstacles3D(int[][][] env, int[][] obstacles) {
	        for (int[] obstacle : obstacles) {
	            int x = obstacle[0];
	            int y = obstacle[1];
	            int z = obstacle[2];
	            if (0 <= x && x < env.length && 0 <= y && y < env[0].length && 0 <= z && z < env[0][0].length) {
	                env[x][y][z] = 0;
	            }
	        }
	    }
	    
	    public static Object setEnvironment(int[] gridSizes, int[][] obstacles) {
	        int shapes = gridSizes.length;
	
	        if (shapes == 2) {
	        	int[][] env = createEnv2D(gridSizes);
	            setObstacles2D(env, obstacles);            return env;
	        }
	        else if (shapes == 3) {
	        	int[][][] env = createEnv3D(gridSizes);
	            setObstacles3D(env, obstacles);            return env;
	        }
	        
	        return null;
	    }
	
	}