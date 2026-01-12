package org.example;

import java.io.*;
import java.util.*;

public class Board {
    private final char[][] grid;
    private final int rows, cols;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new char[rows][cols];
        for (char[] row : grid) Arrays.fill(row, '.');
    }

    public void placeInitial(char symbol) {
        grid[rows / 2][cols / 2] = symbol;
    }

    public boolean place(String move, char symbol) {
        try {
            int row = Integer.parseInt(move.substring(1)) - 1;
            int col = move.charAt(0) - 'a';
            if (isValid(row, col)) {
                grid[row][col] = symbol;
                return true;
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public String randomMove() {
        List<String> options = new ArrayList<>();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (isValid(r, c)) options.add("" + (char)('a' + c) + (r + 1));
        if (options.isEmpty()) return null;
        return options.get(new Random().nextInt(options.size()));
    }

    public boolean checkWin(char symbol) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (checkDirection(r, c, symbol, 0, 1) || // vizsintes
                        checkDirection(r, c, symbol, 1, 0) || // fuggleges
                        checkDirection(r, c, symbol, 1, 1) || // atlo jobbra le
                        checkDirection(r, c, symbol, 1, -1))  // atlo balra le
                    return true;
            }
        }
        return false;
    }

    private boolean checkDirection(int r, int c, char symbol, int dr, int dc) {
        for (int i = 0; i < 5; i++) {
            int nr = r + dr * i;
            int nc = c + dc * i;
            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || grid[nr][nc] != symbol)
                return false;
        }
        return true;
    }

    public boolean isGameOver() {
        if (checkWin('x') || checkWin('o')) return true;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == '.') return false;
        return true;
    }

    public void print() {
        System.out.print("  ");
        for (int c = 0; c < cols; c++) System.out.print((char)('a' + c) + " ");
        System.out.println();
        for (int r = 0; r < rows; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < cols; c++) System.out.print(grid[r][c] + " ");
            System.out.println();
        }
    }

    private boolean isValid(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols || grid[row][col] != '.') {
            return false;
        }
        // legalabb egy szomszedos mezo foglalt legyen
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                int nr = row + dr;
                int nc = col + dc;
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    if (grid[nr][nc] != '.') {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void loadFromFile(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            for (int r = 0; r < rows; r++) {
                String line = scanner.nextLine();
                for (int c = 0; c < cols; c++) {
                    grid[r][c] = line.charAt(c);
                }
            }
        } catch (IOException e) {
            System.out.println("Nem sikerult beolvasni a fajlt, ures palyarol indulunk.");
        }
    }

    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new File(filename))) {
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    writer.print(grid[r][c]);
                }
                writer.println();
            }
        } catch (IOException e) {
            System.out.println("Nem sikerult menteni a fajlt.");
        }
    }
}

