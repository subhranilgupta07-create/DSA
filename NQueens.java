import java.util.*;
public class NQueens
{
    public static void main(String[] args)
    {
        System.out.println("Enter the number of queens: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.close();
        NQueens obj = new NQueens();
        System.out.println(obj.solveNQueens(n));
    }
    public List<List<String>> solveNQueens(int n)
    {
        List<List<String>> allBoards = new ArrayList<>();
        char board[][] = new char[n][n];
        BT (board, allBoards, 0);
        return allBoards;
    }
    public void BT (char board[][], List<List<String>> allBoards, int col)
    {
        if (col == board.length)
        {
            saveBoard(board, allBoards);
            return;
        }
        for (int row = 0; row < board.length; row++)
        {
            if (isSafe(board, row, col))
            {
                board[row][col] = 'Q';
                BT(board, allBoards, col + 1);
                board[row][col] = '.';
            }
        }
    }
    public boolean isSafe(char board[][], int row, int col)
    {
        for (int i = 0; i < board.length; i++)
        {
            if (board[row][i] == 'Q')
            {
                return false;
            }
        }
        for (int i = 0; i < board.length; i++)
        {
            if (board[i][col] == 'Q')
            {
                return false;
            }
        }
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
        {
            if (board[i][j] == 'Q')
            {
                return false;
            }
        }
        for (int i = row, j = col; i < board.length && j >= 0; i++, j--)
        {
            if (board[i][j] == 'Q')
            {
                return false;
            }
        }
        for (int i = row, j = col; i >= 0 && j < board.length; i--, j++)
        {
            if (board[i][j] == 'Q')
            {
                return false;
            }
        }
        return true;
    }
    public void saveBoard(char board[][], List<List<String>> allBoards)
    {
        String row = "";
        List<String> newBoard = new ArrayList<>();
        for (int i = 0; i < board.length; i++)
        {
            row = "";
            for (int j = 0; j < board.length; j++)
            {
                if (board[i][j] == 'Q')
                {
                    row += 'Q';
                }
                else
                {
                    row += '.';
                }
            }
            newBoard.add(row);
        }
        allBoards.add(newBoard);
    }
}