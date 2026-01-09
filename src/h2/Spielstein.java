package h2;

public class Spielstein {
    private int currentRow;
    private int currentCol;
    private Spielbrett brett;
    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }
    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }
    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }
    public int getCurrentRow() {
        return currentRow;
    }
    public int getCurrentCol() {
        return currentCol;
    }
    public Spielbrett getBrett() {
        return brett;
    }
    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        currentRow = indexRow;
        currentCol = indexCol;
        this.brett = brett;
    }
    private boolean movesOut() {
        Feld x = brett.getBrett()[currentRow][currentCol];
        if (currentRow == 0 && x.getDirection() == 'U') {
            return true;
        }
        if (currentRow == brett.getDim() - 1 && x.getDirection() == 'D') {
            return true;
        }
        if (currentCol == 0 && x.getDirection() == 'L') {
            return true;
        }
        if (currentCol == brett.getDim() - 1 && x.getDirection() == 'R') {
            return true;
        }
        return false;
    }
    public void go(int n) {
        for (int i = 0; i < n; i++) {
            Feld x = brett.getBrett()[currentRow][currentCol];
            if (x.getBoese() == false && movesOut() == false) {
                if (x.getDirection() == 'U') {
                    currentRow--;
                }
                if (x.getDirection() == 'D') {
                    currentRow++;
                }
                if (x.getDirection() == 'L') {
                    currentCol--;
                }
                if (x.getDirection() == 'R') {
                    currentCol++;
                }
            }
            else {
                return;
            }
        }
    }
}