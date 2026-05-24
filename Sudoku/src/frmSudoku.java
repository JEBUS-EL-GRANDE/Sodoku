import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import javax.swing.*;
import javax.swing.JLabel;
import javax.swing.JTextField;
public final class frmSudoku extends javax.swing.JFrame {
    private SUDOKU p=new SUDOKU();
    private JTextField[][] tex=new JTextField[p.getTabla().getFila()][p.getTabla().getColumna()];
     private JLabel fondo = new JLabel();
    private int x=50,y=50,f=0,c=0,alto=60;
    private Font fon=new Font("Dialog",1,50);
      /** Creates new form frmSudoku */

    public frmSudoku() {
        initComponents();
        iniciarJuego();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnSolucion = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnJugar = new javax.swing.JButton();
        LVueltas = new javax.swing.JLabel();
        btnSolDircta = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnSolucion.setText("Mostrar Solucion");
        btnSolucion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSolucionActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setText("S U D O K U");

        btnJugar.setText("Nuevo Juego");
        btnJugar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnJugarActionPerformed(evt);
            }
        });

        LVueltas.setText("Nro Vueltas : 0");

        btnSolDircta.setText("Solucion directa");
        btnSolDircta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSolDirctaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jLabel1)
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSolDircta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnJugar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addComponent(btnSolucion)
                .addGap(18, 18, 18)
                .addComponent(LVueltas)
                .addContainerGap(33, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnJugar)
                        .addComponent(LVueltas)
                        .addComponent(btnSolucion))
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSolDircta)
                .addContainerGap(534, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    public void CargarMatriz()
    {
        for ( byte i=0 ;i<p.getTabla().getFila() ;i++ )
            for ( byte j=0 ;j<p.getTabla().getColumna() ;j++ ){
            
                if(tex[i][j].getText().compareTo("")!=0)   
                 p.getTabla().Insertar(i,j,Integer.parseInt(tex[i][j].getText()));   
                else 
                    p.getTabla().Insertar(i,j,0);
            }
       p.setNroVueltas(0);  
    }
    
   public void Llenartext()
   {
       for ( byte i=0 ;i<p.getTabla().getFila() ;i++ )
          for ( byte j=0 ;j<p.getTabla().getColumna() ;j++ ){
            if(p.getTabla().Consultar(i,j)!=0)
              tex[i][j].setText("" + p.getTabla().Consultar(i,j));
             else 
                 tex[i][j].setText("");
           }    
   }
   public void ColorText(){
       Color co1=Color.RED;
       Color co2=new Color(0,0,255);
       boolean sw=true;
       
       int n=p.getTabla().getDimCuadrante();
       for(int i=0;i<n;i++){
           for(int j=0;j<n;j++){
               for(int i1=i*n;i1<(n+i*n);i1++)
                   for(int j1=j*n;j1<(n+j*n);j1++){
                      if(sw)
                        tex[i1][j1].setBackground(co1);
                      else   
                        tex[i1][j1].setBackground(co2);
                   }
                   
                 sw=!sw;
             }
             if(n%2==0)
              sw=!sw;    
        }
                   
   }
    private void crearTextField(){
    
    int n=p.getTabla().getColumna();
    tex=new JTextField[n][n];
         for(int i=0;i < n;i++)
           for(int j=0;j<n;j++){
             tex[i][j]=new  JTextField(""); 
             tex[i][j].setFont(fon);
             tex[i][j].setHorizontalAlignment(JTextField.CENTER);
             tex[i][j].setForeground(Color.BLACK);
             tex[i][j].setBounds(x+j*alto,y+i*alto,alto,alto);   
             this.getContentPane().add(tex[i][j]);
          }
        ColorText();
        this.getContentPane().add(fondo, null);  
    }

     public void actualizarTx(){
        for ( byte i=0 ;i<p.getTabla().getFila() ;i++ )
           for ( byte j=0 ;j<p.getTabla().getColumna() ;j++ )
                    tex[i][j].setEnabled(true);
        for ( byte i=0 ;i<p.getAleatoCellS().getN() ;i++ )
        {
          Celda c=(Celda)p.getAleatoCellS().Consultar(i);
            tex[c.getFila()][c.getColumna()].setEnabled(false);
        }
    }
      public void nuevoJuego(int n){
        repaint();
        for(int i=0;i <p.getTabla().getFila();i++)
          for(int j=0;j<p.getTabla().getColumna();j++)
              remove(tex[i][j]);
        p=new SUDOKU(n);
        tex=new JTextField[n][n];
        crearTextField();
    }
    public void iniciarJuego(){
        p=new SUDOKU();
        int ni=p.getNivel();
        crearTextField();
        ColorText();
        p.setNivel(ni);
        CargarMatriz();
        p.LlenadoAleatorio();
        Llenartext();
        actualizarTx();
        LVueltas.setText("Nro Vueltas : 0");
    }
    private void btnSolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSolucionActionPerformed
        //02 Mostrar solucion
        crearTextField();
        ColorText();
        p.VaciarTablero();
        CargarMatriz();
        if(p.BacktrackSolucion()){
            Llenartext();
            LVueltas.setText("Nro Vueltas : " + p.getNroVueltas()) ;
        } else
            LVueltas.setText("No tiene Solucion");
    }//GEN-LAST:event_btnSolucionActionPerformed
    private void btnJugarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJugarActionPerformed
        //01 Nuevo juego
        p=new SUDOKU();
        int ni=p.getNivel();
        crearTextField();
        ColorText();
        p.setNivel(ni);
        CargarMatriz();
        p.LlenadoAleatorio();
        Llenartext();
        actualizarTx();
        LVueltas.setText("Nro Vueltas : 0");
}//GEN-LAST:event_btnJugarActionPerformed

    private void btnSolDirctaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSolDirctaActionPerformed
        //03 solucion directa
        crearTextField();
        p.VaciarTablero();
        CargarMatriz();
        if(p.BacktrackSolucion()){
            Llenartext();
           LVueltas.setText("Nro Vueltas : " + p.getNroVueltas());
        }
    }//GEN-LAST:event_btnSolDirctaActionPerformed

    /**
    * @param args the command line arguments
    ******************************************/
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmSudoku().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LVueltas;
    private javax.swing.JButton btnJugar;
    private javax.swing.JButton btnSolDircta;
    private javax.swing.JButton btnSolucion;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables

}
