public class Nodo {
private Object Ele;
    private Nodo RS;
    public Nodo() {
      Ele=null;
      RS=null;
    }
    
    public Nodo(Object e) {
      RS=null;
      Ele=e;
    }
    public void setEle(Object ele) {
        this.Ele = ele;
    }
    public Object getEle() {
        return Ele;
    }
    public void setRS(Nodo rS) {
        this.RS = rS;
    }
    public Nodo getRS() {
        return RS;
    }
}