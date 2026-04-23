import java.util.Scanner;

public class TicTacToe {
    private static final int BOARD_SIZE = 3;
    private static final char EMPTY = ' ';
    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';
    
    private char[][] board;
    private char currentPlayer;
    private boolean gameOver;
    
    public TicTacToe() {
        initializeBoard();
        currentPlayer = PLAYER_X;
        gameOver = false;
    }
    
    private void initializeBoard() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }
    
    public void displayBoard() {
        System.out.println("\n     0   1   2");
        System.out.println("   +---+---+---+");
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.out.print(" " + i + " | ");
            for (int j = 0; j < BOARD_SIZE; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("   +---+---+---+");
        }
        System.out.println();
    }
    
    public void play() {
        Scanner scanner = new Scanner(System.in);
        
        while (!gameOver) {
            displayBoard();
            System.out.println("Player " + currentPlayer + "'s turn");
            
            boolean validMove = false;
            while (!validMove) {
                try {
                    System.out.print("Enter row (0-2): ");
                    int row = scanner.nextInt();
                    
                    System.out.print("Enter column (0-2): ");
                    int col = scanner.nextInt();
                    
                    if (isValidMove(row, col)) {
                        makeMove(row, col);
                        validMove = true;
                    } else {
                        System.out.println("Invalid move. Try again.");
                    }
                } catch (Exception e) {
                    scanner.nextLine();
                    System.out.println("Invalid input. Please enter numbers 0-2.");
                }
            }
            
            if (checkWin()) {
                gameOver = true;
                displayBoard();
                System.out.println("Player " + currentPlayer + " wins!");
            } else if (isBoardFull()) {
                gameOver = true;
                displayBoard();
                System.out.println("It's a draw!");
            } else {
                switchPlayer();
            }
        }
        
        scanner.close();
    }
    
    private boolean isValidMove(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        return board[row][col] == EMPTY;
    }
    
    private void makeMove(int row, int col) {
        board[row][col] = currentPlayer;
    }
    
    private void switchPlayer() {
        currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
    }
    
    private boolean checkWin() {
        return checkRows() || checkColumns() || checkDiagonals();
    }
    
    private boolean checkRows() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] != EMPTY && 
                board[i][0] == board[i][1] && 
                board[i][1] == board[i][2]) {
                return true;
            }
        }
        return false;
    }
    
    private boolean checkColumns() {
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] != EMPTY && 
                board[0][j] == board[1][j] && 
                board[1][j] == board[2][j]) {
                return true;
            }
        }
        return false;
    }
    
    private boolean checkDiagonals() {
        if (board[0][0] != EMPTY && 
            board[0][0] == board[1][1] && 
            board[1][1] == board[2][2]) {
            return true;
        }
        
        if (board[0][2] != EMPTY && 
            board[0][2] == board[1][1] && 
            board[1][1] == board[2][0]) {
            return true;
        }
        
        return false;
    }
    
    private boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.play();
    }
}