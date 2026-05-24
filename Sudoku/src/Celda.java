public class Celda {
private int fila,columna;
    private int Ele;
    public Celda() {
       fila=columna=0;
       Ele=0;
    }
    public Celda(int f,int c, int e) {
       fila=f;
       columna=c;
       Ele=e;
    }
    public void setFila(int fila) {
        this.fila = fila;
    }
    public int getFila() {
        return fila;
    }
    public void setColumna(int columna) {
        this.columna = columna;
    }
    public int getColumna() {
        return columna;
    }
    public void setEle(int ele) {
        this.Ele = ele;
    }
    public int getEle() {
        return Ele;
    }
}