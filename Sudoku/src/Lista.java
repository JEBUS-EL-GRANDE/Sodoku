public class Lista {
    private Nodo Tope=null;
    private int n=0;
    public Lista() {
    }

    public void Insertar(Object e){
     if(Tope==null){
       Tope=new Nodo(e);
       n=1;
       }
     else{
      Nodo a=new Nodo(e);
      a.setRS(Tope);
      Tope=a;
      n++;
     }

    }

    public boolean Vacia(){
     return Tope==null;
    }
    public Object ConsultarP(){

     if(!Vacia()){
     Nodo a=Tope;
     Tope=Tope.getRS();
     n--;
     return a.getEle();
     }
     return null;
    }

  /*  public Object ConsultarC(){
      Object a=Consultar(getN()-1);
      Eliminar(getN()-1);
      return a;
    
    }*/
    public Object Consultar(int i){
    Nodo a=Tope;
     while(i!=0){
         a=a.getRS();
       i--;
     }
    return a.getEle();
    }
     public int getN() {
        return n;
    }

    public void Eliminar(int i){

        Nodo a=null;

         while(Tope!=null){

             if(i!=0){
             //-----------
              if(a==null)
                a=new Nodo(Tope.getEle());

              else{
               Nodo f=new Nodo(Tope.getEle());
               f.setRS(a);
               a=f;
              }
             //------------
             }
              Tope=Tope.getRS();
           i--;
         }


       while(a!=null){
         Insertar(a.getEle());
         a=a.getRS();
       }

    }
    public void setN(int n) {
        this.n = n;
    }
}
