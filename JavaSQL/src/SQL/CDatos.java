package SQL;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.Statement;
import java.sql.CallableStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import javax.swing.JTextField;

public class CDatos {
    
    public void mostrarDatos(JTable paramTableDatos){
       ConexionSQL_2 objetoConexion = new ConexionSQL_2();
       DefaultTableModel modelo = new DefaultTableModel();
       
       String Sql = "";
       
       modelo.addColumn("Nombre");
       modelo.addColumn("Cedula");
       modelo.addColumn("Edad");
       
       paramTableDatos.setModel(modelo);
       
       Sql="SELECT * FROM [Java].[dbo].[CLIENTES]";
       
       String[] datos = new String[3];
       
       Statement st;
       
        try {
            
            st = objetoConexion.Conectarse().createStatement();
            ResultSet rs = st.executeQuery(Sql);
            
            while (rs.next()){
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                
                modelo.addRow(datos);
                
            }
            
            paramTableDatos.setModel(modelo);
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "No Se Mostraron Registros"+e.toString());
        }
       
    }
    
    public void SeleccionarDatos(JTable paramTableDatos ,JTextField paramNombre ,JTextField paramCedula ,JTextField paramEdad){
        
        try {
            int fila = paramTableDatos.getSelectedRow();
            
            if(fila>=0){
                
                paramNombre.setText(paramTableDatos.getValueAt(fila, 0).toString());
                paramCedula.setText(paramTableDatos.getValueAt(fila, 1).toString());
                paramEdad.setText(paramTableDatos.getValueAt(fila, 2).toString());
                
            } else {
                JOptionPane.showMessageDialog(null, "No Se Selecciono Registros");
            }
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de Seleccion"+e.toString());
        }
        
    }
    
    public void InsertarDatos(JTextField paramNombre,JTextField paramCedula,JTextField paramEdad){
        
        ConexionSQL_2 objetoConexion = new ConexionSQL_2();
        
        String colsulta = "INSERT INTO [Java].[dbo].[CLIENTES]([Nombre],[Cedula],[Edad])VALUES(?,?,?)";
        
        try {
            
            CallableStatement cs = objetoConexion.Conectarse().prepareCall(colsulta);
            
            cs.setString(1, paramNombre.getText());
            cs.setInt(2, Integer.parseInt(paramCedula.getText()));
            cs.setInt(3, Integer.parseInt(paramEdad.getText()));
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Registros insertados");
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de inserción "+e.toString());
        }
        
    }
    
    public void ModificarDatos(JTextField paramNombre,JTextField paramCedula,JTextField paramEdad){
        
        ConexionSQL_2 objetoConexion = new ConexionSQL_2();
        
        String colsulta = "UPDATE [Java].[dbo].[CLIENTES] SET [Nombre] = ?,[Cedula] = ?,[Edad] = ? WHERE [Nombre]=?";
        
        try {
            
            CallableStatement cs = objetoConexion.Conectarse().prepareCall(colsulta);
            
            cs.setString(1, paramNombre.getText());
            cs.setInt(2, Integer.parseInt(paramCedula.getText()));
            cs.setInt(3, Integer.parseInt(paramEdad.getText()));
            cs.setString(4, paramNombre.getText());
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Datos Modificados");
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de Modificacion "+e.toString());
        }
        
    }
    
    public void EliminarDatos(JTextField paramNombre){
        
        ConexionSQL_2 objetoConexion = new ConexionSQL_2();
        
        String colsulta = "DELETE FROM [Java].[dbo].[CLIENTES] WHERE Nombre=?";
        
        try {
            
            CallableStatement cs = objetoConexion.Conectarse().prepareCall(colsulta);
            
            cs.setString(1, paramNombre.getText());
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Datos Eliminados");
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de Eliminarcion"+e.toString());
        }
        
    }
    
}
