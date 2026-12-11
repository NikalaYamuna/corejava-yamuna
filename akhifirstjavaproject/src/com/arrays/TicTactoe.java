
package com.arrays;

import java.util.Scanner;

public class TicTactoe {

    // Console Colors
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";
    static final String CYAN = "\u001B[36m";
    static final String BOLD = "\u001B[1m";

    static char[][] board = new char[3][3];

    static char player = 'X';

    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {

        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board.length; j++) {

                board[i][j] = ' ';

            }
        }

        System.out.println(GREEN + BOLD +
                "========== START GAME ==========" + RESET);

        while (true) {

            printBoard();

            System.out.println(YELLOW + BOLD +
                    player + "'s Turn!!!!!" + RESET);

            System.out.println(CYAN +
                    "Please choose row (0-2): " + RESET);

            int row = s.nextInt();

            System.out.println(CYAN +
                    "Please choose col (0-2): " + RESET);

            int col = s.nextInt();

            System.out.println(PURPLE +
                    "(" + row + "," + col + ")" + RESET);

            if (row < 0 || row > 2 || col < 0 || col > 2 ||
                    board[row][col] != ' ') {

                System.out.println(RED + BOLD +
                        "Invalid move! Please choose again!!" + RESET);

                continue;
            }

            board[row][col] = player;

            if (checkWinner()) {

                System.out.println(GREEN + BOLD +
                        player + " IS THE WINNER !!!!! 🎉" + RESET);

                printBoard();

                break;
            }

            if (isBoardFull()) {

                System.out.println(PURPLE + BOLD +
                        "BOARD IS FULL! DRAW MATCH WOWW!!!!" + RESET);

                printBoard();

                break;
            }

            player = (player == 'X') ? 'O' : 'X';

        }

    }

    private static boolean isBoardFull() {

        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board.length; j++) {

                if (board[i][j] == ' ') {

                    return false;

                }
            }
        }

        return true;

    }

    private static boolean checkWinner() {

        // Rows

        for (int i = 0; i < board.length; i++) {

            if (board[i][0] == player &&
                    board[i][1] == player &&
                    board[i][2] == player) {

                return true;

            }
        }

        // Columns

        for (int i = 0; i < board.length; i++) {

            if (board[0][i] == player &&
                    board[1][i] == player &&
                    board[2][i] == player) {

                return true;

            }
        }

        // Diagonal

        if (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) {

            return true;

        }

        if (board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player) {

            return true;

        }

        return false;

    }

    private static void printBoard() {

        System.out.println(CYAN + "-----------" + RESET);

        for (int i = 0; i < board.length; i++) {

            System.out.print(CYAN + "| " + RESET);

            for (int j = 0; j < board.length; j++) {

                if (board[i][j] == 'X') {

                    System.out.print(RED + BOLD + "X" + RESET);

                } else if (board[i][j] == 'O') {

                    System.out.print(BLUE + BOLD + "O" + RESET);

                } else {

                    System.out.print(" ");

                }

                System.out.print(CYAN + " |" + RESET);

            }

            System.out.println();

            System.out.println(CYAN + "-----------" + RESET);

        }

    }

}
