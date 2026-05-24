public class Matriz {
   private int Fila,Columna;
    private int matriz[][];
    private int cantidad;
    private int DimCuadrante;
    public Matriz(){
        Fila=Columna=9;
        DimCuadrante =(int) Math.sqrt(Fila);
        matriz=new int[Columna][Fila];
        cantidad=0;
    }

    public Matriz(int fi,int col) //fi 16,col 16
    {
      Fila=fi; Columna=col;
      DimCuadrante =(int) Math.sqrt(Fila);
      matriz = new int[Columna][Fila];

    }

     public void limpiar(int i, int j)
     {
        matriz[i][j]=0;
     }

    public boolean Insertar(int i,int j,int e){

     if(VerificarColumna(j,e)&&VerificarFila(i,e))
        if(VerificarSubMatriz(i,j,e)){
          if(e < Fila + 1 && e > 0)
           matriz[i][j] = e;
          return true;
         }

    return false;
   }
    public int Consultar(int i,int j){
      return matriz[i][j];
    }

    public boolean VerificarFila(int f,int e){
     int c=0; boolean sw=true;
     while(c<Fila&&sw)
     { if (matriz[f][c]==e)
         sw=false;
       c++;
     }
    return sw;
    }

    public boolean VerificarColumna(int c,int e){
     int f=0; boolean sw=true;
     while(f<Fila&&sw)
     {
       if (matriz[f][c]==e)
         sw=false;
       f++;
     }
    return sw;
    }



    public boolean VerificarSubMatriz(int f,int c,int e){
    int i=0, j=0;
    i = (f/DimCuadrante)*DimCuadrante;
    j = (c/DimCuadrante)*DimCuadrante;

    int nf= i + DimCuadrante ;
    int nc= j + DimCuadrante;

       boolean sw=true;
       while(i<nf && sw){
         j=+nc-DimCuadrante;
         while(j<nc && sw){
           if(matriz[i][j]==e)
              sw=false;
         j++;
        }
        i++;
       }
     return sw;
    }

    public boolean Diagonales(int e){
        int i=0,j=Columna-1;
        boolean sw=true;
        while(i<Fila&& sw ){
            if(matriz[i][i]==e ||matriz[i][j]==e)
                sw=false;
        i++;
        j--;
        }
        return sw;
    }
     public int getFila() {
        return Fila;
    }
    public int getColumna() {
        return Columna;
    }
    public int getDimCuadrante() {
        return DimCuadrante;
    }
}