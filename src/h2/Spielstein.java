package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;



    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }




    private boolean movesOut() {
        Feld f = brett.getBrett()[currentRow][currentCol];
        char d = f.getDirection();
        int dim = brett.getDim();


        if (d == 'U' && currentRow == 0) return true;
        if (d == 'D' && currentRow == dim - 1) return true;
        if (d == 'L' && currentCol == 0) return true;
        if (d == 'R' && currentCol == dim - 1) return true;
        return false;
    }


    public void go(int n) {
        int i = 0;

        while (i < n) {
            Feld f = brett.getBrett()[currentRow][currentCol];

            if (f.isBoese()) {
                i++;
                continue;
            }

            if (movesOut()) {
                i++;
                continue;
            }


            char d = f.getDirection();

            if (d == 'U') {
                currentRow--;
            }
            if (d == 'D') {
                currentRow++;
            }
            if (d == 'L') {
                currentCol--;
            }
            if (d == 'R') {
                currentCol++;
            }
// !!!!!!!
            i++;
        }

    }

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }


}