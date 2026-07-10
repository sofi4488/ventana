import Modelo.Controller;

import javax.swing.*;
import java.awt.event.*;

public class Menu extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JButton INGRESARCLIENTEButton;
    private JButton LISTARCLIENTESButton;
    private JButton LISTARCLIENTESV2Button;

    public Menu() {
        setContentPane(contentPane);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                boolean ok = Controller.obtenerInstancia().saveData();
                if (ok) {
                    JOptionPane.showMessageDialog(null,"DATOS GUARDADOS CORRECTAMENTE","DATOS",JOptionPane.INFORMATION_MESSAGE );
                } else {
                    JOptionPane.showMessageDialog(null,"DATOS NO GURADADOS CORRECTAMENTE","DATOS",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        INGRESARCLIENTEButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearCliente();
            }
        });
        LISTARCLIENTESButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarClientes();
            }
        });
        LISTARCLIENTESV2Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarClientesV2();
            }
        });
    }

    private void crearCliente(){
        IngresoCliente dialog = new IngresoCliente();
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
    public void listarClientes(){
        ListarClientes dialog =  new ListarClientes();
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
    public void listarClientesV2(){
        ListarClienteV2 dialog =  new ListarClienteV2();
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        Controller controlador = Controller.obtenerInstancia();
        boolean estatus = controlador.loadData();
        if(estatus){
            JOptionPane.showMessageDialog(null,"CARGO LA DATA","DATOS",JOptionPane.INFORMATION_MESSAGE );
        }  else{
            JOptionPane.showMessageDialog(null,"NO CARGO LA DATA","DATOS",JOptionPane.ERROR_MESSAGE);
        }

        Menu dialog = new Menu();
        dialog.setTitle("MENU DE OPCIONES");
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
        System.exit(0);
    }
}