import java.util.Random;
public class SUDOKU {
    private Matriz Tabla;
    private int nivel;
    private int NroVueltas=0;
    private Lista AleatoCellS=new Lista();
    //******auxiliares********
    private int fsol=0,csol=0,esol=0;
    private Matriz aux=new Matriz();

    //************************
    public SUDOKU(){
        Tabla =new Matriz();
        NroVueltas=0;
        esol=Tabla.getColumna();
        nivel=(6*Tabla.getDimCuadrante()-Tabla.getDimCuadrante())/2;
    }
    public SUDOKU(int c)
    {
       Tabla =new Matriz(c,c);
       aux =new Matriz(c,c);
       esol=Tabla.getColumna();
       NroVueltas=0;
       nivel=(6*Tabla.getDimCuadrante()-Tabla.getDimCuadrante())/2;
    }

    private boolean BackTrack(Matriz Dato){
    // Dato.imprimir();
     if(Terminacion(Dato)){
        return true;
        }

       Lista ListaReglas=reglasAplicables(Dato);

       while(!ListaReglas.Vacia()){
          NroVueltas++;
          Celda r=ElegirMejorRegla(Dato,ListaReglas);
          aplicarRegla(r,Dato);


       if(BackTrack(Dato))
          return true;
       else
          desaplicarRegla(r,Dato);

      }
     return false;
    }

 public void LlenadoAleatorio() {

  esol=Tabla.getColumna();
  csol=fsol=0;
  BacktrackSolucion();
  Random a=new Random();

  AleatoCellS=new Lista();
  //for(int i=0;i<nivel;i++){
       for(int i=0;i<80;i++){
      int f=a.nextInt(Tabla.getFila());
      int c=a.nextInt(Tabla.getColumna());
      Celda cel=new Celda(f,c,Tabla.Consultar(f,c));
      AleatoCellS.Insertar(cel);
  }

  VaciarTablero();

  int i=0;
  while(i<AleatoCellS.getN()){
    Celda ce=(Celda)AleatoCellS.Consultar(i);
    Tabla.Insertar(ce.getFila(),ce.getColumna(),ce.getEle());
    i++;
  }
  aux=Trasferir(aux,Tabla);
 }


  public boolean BacktrackSolucion()
  {
      NroVueltas=0;
      Tabla=Trasferir(Tabla,aux);

    if(Tabla.Consultar(fsol,csol)==0)
       Tabla.Insertar(fsol,csol,esol);

       return BackTrack(Tabla);
}


    private Matriz Trasferir(Matriz res,Matriz a){

    for(int i=0;i<Tabla.getFila();i++)
         for(int j=0;j<Tabla.getColumna();j++)
         res.Insertar(i,j,a.Consultar(i,j));
        return res;
    }

    public void desaplicarRegla(Celda r, Matriz dato) {
        dato.limpiar(r.getFila(),r.getColumna());
    }

    private Lista ListaPosibilidades(Matriz dato,int f,int c){

       Lista a=new Lista();
       for(int i=1;i<=dato.getColumna();i++){
           if(dato.VerificarColumna(c,i)&&dato.VerificarFila(f,i)&& dato.VerificarSubMatriz(f,c,i)){
               a.Insertar(new Celda(f,c,i));
           }
       }
      return a;
    }
    private Lista reglasAplicables(Matriz Dato){

       Lista aux=new Lista();
       aux.setN(Tabla.getColumna()+5);

        for(int i=0;i<Dato.getFila();i++)
          for(int j=0;j<Dato.getColumna();j++)
             if(Dato.Consultar(i,j)==0){
                 Lista a=ListaPosibilidades(Dato,i,j);
                 if(aux.getN()>a.getN())
                   aux=a;
             }
      return aux;
    }

    private Celda ElegirMejorRegla(Matriz dato, Lista reglas){
      //---La-euristica-esta-en-cargar-las-reglas-aplicables---
      return(Celda)reglas.ConsultarP();
    }
    private void aplicarRegla(Celda c, Matriz dato) {
        dato.Insertar(c.getFila(),c.getColumna(),c.getEle());
    }

    public Matriz getTabla() {
        return Tabla;
    }


    private boolean Terminacion(Matriz m){

      for(int i=0;i<m.getFila();i++){
         for(int j=0;j<m.getColumna();j++)
            if(m.Consultar(i,j)==0)
               return false;
      }
      return true;
    }

    public void VaciarTablero()
    {
      for ( byte i=0;i < Tabla.getFila() ;i++ )
          for ( byte j=0;j < Tabla.getColumna() ;j++ )
           Tabla.limpiar(i,j);
      NroVueltas=0;
   }

    public int getNroVueltas() {
        return NroVueltas;
    }

    public void setNroVueltas(int nroVueltas) {
        this.NroVueltas = nroVueltas;
    }
    public Lista Posibilidades(int i,int j){
        if(Tabla.Consultar(i,j)!=0)
          return  new Lista();
      return ListaPosibilidades(Tabla,i,j);
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public Lista getAleatoCellS() {
        return AleatoCellS;
    }

    public int getNivel() {
        return nivel;
    }

    public Matriz getAux() {
        return aux;
    }

    public void setTabla(Matriz tabla) {
        VaciarTablero();
        this.Tabla =Trasferir(Tabla,tabla);

    }

    public void acualizarFilColEleSol(boolean sw){

    if(sw){
      if(esol==0||Tabla.Consultar(fsol,csol)!=0){
      if(csol<Tabla.getColumna()-1){
         csol++;
         esol=Tabla.getColumna();
      }
      else{
         if(fsol<Tabla.getFila()-1){
           fsol++;
           csol=0;
           esol=Tabla.getColumna();
         }
         }
     }
     else
       esol--;
    }
    else{
        if(esol==Tabla.getColumna()||Tabla.Consultar(fsol,csol)!=0){
        if(csol>0){
           csol--;
           esol=0;
        }
        else{
           if(fsol>0){
             fsol--;
             csol=0;
             esol=0;
           }
           }
        }
        else
         esol++;
     }
    }
}
