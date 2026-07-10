import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class ListarClienteV2 extends JDialog {
    private JPanel contentPane;
    private JTable table1;
    private JButton buttonOK;
    private JButton buttonCancel;

    public ListarClienteV2() {
        setContentPane(contentPane);
        setModal(true);
        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        cargarTabla();
    }
    public void cargarTabla(){
        Controller controlador = Controller.obtenerInstancia();
        ArrayList<Cliente> clientes=  controlador.obtenerClientes();

        // defino las columnas
        String[] columnas = {"Nombre", "Apellido"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        // recorro los clientes y agrego una fila por cada uno
        for (Cliente c : clientes) {
            Object[] fila = {c.getNombre(), c.getApellido()};
            modelo.addRow(fila);
        }

        // le asigno el modelo a la tabla
        table1.setModel(modelo);

    }


}