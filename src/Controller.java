

import java.io.*;
import java.util.ArrayList;

public class Controller implements Serializable {

    private static Controller miInstancia;
    private ArrayList<Cliente> misClientes;
    private Controller(){
        misClientes =  new ArrayList<>();
    }

    public static Controller obtenerInstancia(){
        if(miInstancia ==null){
            miInstancia= new Controller();
        }
        return miInstancia;
    }

    public void guardarCliente(String nombre, String apellido){
        //creo el cliente
        Cliente clientito =  new Cliente();
        clientito.setNombre(nombre);
        clientito.setApellido(apellido);
        //lo guardo en mi arreglo
        misClientes.add(clientito);
    }

    public boolean saveData() {
        //Este metodo permite guardar los cambios en un archivo (serialización)
        ObjectOutputStream archivo = null;
        try {
            archivo = new ObjectOutputStream(new FileOutputStream("sistemita.obj"));
            archivo.writeObject(this);
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            return false;
        } finally {
            try {
                archivo.close();
            } catch (IOException ex) {
                return false;
            }
        }
        return true;
    }
    public boolean loadData(){
        //Deserialización: levanta la data del archivo y la deja en RAM
        ObjectInputStream archivo = null;
        try {
            archivo = new ObjectInputStream(new FileInputStream("sistemita.obj"));
            Controller cargado = (Controller) archivo.readObject();
            // Restauro el estado en la instancia actual (el singleton)
            this.misClientes = cargado.misClientes;
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            return false;
        } catch (ClassNotFoundException e) {
            return false;
        } finally {
            try {
                if (archivo != null) archivo.close();
            } catch (IOException ex) {
                return false;
            }
        }
        return true;
    }

    public ArrayList<Cliente> obtenerClientes(){
        return misClientes;
    }

}
