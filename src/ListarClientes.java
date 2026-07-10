
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ListarClientes extends JDialog {
    private JPanel contentPane;
    private JTextArea textArea1;
    public ListarClientes() {
        setContentPane(contentPane);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        cargarClientes();
    }
    private void cargarClientes(){
        Controller controlador = Controller.obtenerInstancia();
        ArrayList<Cliente>  clientes =  controlador.obtenerClientes();
        textArea1.setText(clientes.toString());
    }



    public static void main(String[] args) {
        ListarClientes dialog = new ListarClientes();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
