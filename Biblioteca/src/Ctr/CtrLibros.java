package Ctr;

import Modelo.ConsultaLibros;
import Modelo.Libros;
import Vista.Menu;
import Vista.frmAdministrador;
import Vista.frmLibros;
import Vista.frmPrestamo;
import Vista.frmUsuario;
import javax.swing.JOptionPane;

public class CtrLibros {
    private Libros libro;
    private ConsultaLibros consulta;
    private frmLibros vLibros;
    private frmAdministrador vAdmin;
    private frmPrestamo vPrestamo;
    private frmUsuario vUsuario;
    private Menu menu;

    public CtrLibros(Libros libro, ConsultaLibros consulta, frmLibros vLibros, frmAdministrador vAdmin, frmPrestamo vPrestamo, frmUsuario vUsuario, Menu menu) {
        this.libro = libro;
        this.consulta = consulta;
        this.vLibros = vLibros;
        this.vAdmin = vAdmin;
        this.vPrestamo = vPrestamo;
        this.vUsuario = vUsuario;
        this.menu = menu;
        this.vLibros.getBtnRegistro().addActionListener(e->registrarLibros());
        this.vAdmin.getBtnRegistro().addActionListener(e->registrarAdmin());
        this.vPrestamo.getBtnRegistro().addActionListener(e->registrarPrestamo());
        this.vUsuario.getBtnRegistro().addActionListener(e->registrarUsuario());
        this.vLibros.getBtnMenu().addActionListener(e->regresarMenu());
        this.vAdmin.getBtnMenu().addActionListener(e->regresarMenu());
        this.vPrestamo.getBtnMenu().addActionListener(e->regresarMenu());
        this.vUsuario.getBtnMenu().addActionListener(e->regresarMenu());
        this.menu.getBtnAdmin().addActionListener(e->abrirAdmin());
        this.menu.getBtnLibros().addActionListener(e->abrirLibros());
        this.menu.getBtnPrestamo().addActionListener(e->abrirPrestamo());
        this.menu.getBtnUsuarios().addActionListener(e->abrirUsuarios());
        this.vLibros.getBtnBuscar().addActionListener(e -> consulta());
        this.vLibros.getBtnModificar().addActionListener(e -> modificar());
        this.vLibros.getBtnEliminar().addActionListener(e -> eliminar());
        this.vLibros.getBtnLimpiar().addActionListener(e -> limpiar());
    }

    public void iniciar(){
        menu.setTitle("Biblioteca");
        menu.setLocationRelativeTo(null);
    }
    
    public void abrirAdmin(){
        this.menu.setVisible(false);
        this.vAdmin.setVisible(true);
        this.vAdmin.setTitle("Admin");
        this.vAdmin.setLocationRelativeTo(null);
    }
    
    public void abrirLibros(){
        this.menu.setVisible(false);
        this.vLibros.setVisible(true);
        this.vLibros.setTitle("Libros");
        this.vLibros.setLocationRelativeTo(null);
    }
    
    public void abrirUsuarios(){
        this.menu.setVisible(false);
        this.vUsuario.setVisible(true);
        this.vUsuario.setTitle("Usuario");
        this.vUsuario.setLocationRelativeTo(null);
    }
    
    public void abrirPrestamo(){
        this.menu.setVisible(false);
        this.vPrestamo.setVisible(true);
        this.vPrestamo.setTitle("Prestamo");
        this.vPrestamo.setLocationRelativeTo(null);
    }
    
    public void regresarMenu(){
        this.vAdmin.setVisible(false);
        this.vUsuario.setVisible(false);
        this.vLibros.setVisible(false);
        this.vPrestamo.setVisible(false);
        this.menu.setVisible(true);
        menu.setTitle("Biblioteca");
        menu.setLocationRelativeTo(null);
    }
    
    public void registrarLibros(){
        this.libro.setIsbn(this.vLibros.getTxtISBN().getText());
        this.libro.setTitulo(this.vLibros.getTxtTitulo().getText());
        this.libro.setAutor(this.vLibros.getTxtAutor().getText());
        this.libro.setEditorial(this.vLibros.getTxtEditorial().getText());
        this.libro.setStock(Integer.parseInt(this.vLibros.getTxtStock().getText()));
        if(this.consulta.registrarLibros(libro)){
            JOptionPane.showMessageDialog(null, "Registro Guardado");
        }else{
            JOptionPane.showMessageDialog(null, "Error al registrar");
        }
    }
    public void registrarAdmin(){
        this.libro.setNomAdmin(this.vAdmin.getTxtNombre().getText());
        this.libro.setContrasenia(this.vAdmin.getTxtContra().getText());
        if(this.consulta.registrarAdmin(libro)){
            JOptionPane.showMessageDialog(null, "Registro Guardado");
            this.vAdmin.setVisible(false);
            this.menu.getBtnAdmin().setVisible(false);
            this.menu.setVisible(true);
            menu.setTitle("Biblioteca");
            menu.setLocationRelativeTo(null);
        }else{
            JOptionPane.showMessageDialog(null, "Error al registrar");
        }
    }
    
    public void registrarUsuario(){
        this.libro.setNomUsuario(this.vUsuario.getTxtNombre().getText());
        this.libro.setDireccion(this.vUsuario.getTxtDireccion().getText());
        this.libro.setTelefono(this.vUsuario.getTxtTelefono().getText());
        if(this.consulta.registrarUsuario(libro)){
            JOptionPane.showMessageDialog(null, "Registro Guardado");
        }else{
            JOptionPane.showMessageDialog(null, "Error al registrar");
        }
    }
    public void registrarPrestamo(){
        this.libro.setCantidad(Integer.parseInt(this.vPrestamo.getTxtCantidad().getText()));
        if(this.consulta.registrarPrestamo(libro)){
            JOptionPane.showMessageDialog(null, "Registro Guardado");
        }else{
            JOptionPane.showMessageDialog(null, "Error al registrar");
        }
    }
    
    public void consulta(){
        this.libro.setIsbn(this.vLibros.getTxtISBN().getText());
        
        if(this.consulta.consulta(libro)){
            this.vLibros.setTxtISBN(this.libro.getIsbn());
            this.vLibros.setTxtTitulo(this.libro.getTitulo());
            this.vLibros.setTxtAutor(this.libro.getAutor());
            this.vLibros.setTxtEditorial(this.libro.getEditorial());
            this.vLibros.setTxtStock(Integer.toString(this.libro.getStock()));
        }else{
            JOptionPane.showMessageDialog(null,"No se encontro el producto");
        }
    }
    
    public void modificar(){
        this.libro.setIsbn(this.vLibros.getTxtISBN().getText());
        this.libro.setTitulo(this.vLibros.getTxtTitulo().getText());
        this.libro.setAutor(this.vLibros.getTxtAutor().getText());
        this.libro.setEditorial(this.vLibros.getTxtEditorial().getText());
        this.libro.setStock(Integer.parseInt(this.vLibros.getTxtStock().getText()));
        if(this.consulta.modificar(libro)){
            JOptionPane.showMessageDialog(null, "Registro Modificado");
        }else{
            JOptionPane.showMessageDialog(null, "Error al modificar");
        }
    }
    
    public void eliminar(){
        this.libro.setIsbn(this.vLibros.getTxtISBN().getText());
        
        if(this.consulta.eliminar(libro)){
            this.libro.setIsbn(null);
            this.libro.setTitulo(null);
            this.libro.setAutor(null);
            this.libro.setEditorial(null);
            this.libro.setStock(0);
            this.limpiar();
            JOptionPane.showMessageDialog(null, "Registro eliminado con exito");
        }else{
            JOptionPane.showMessageDialog(null, "Error al eliminar");
        }
    }
    
    public void limpiar(){
        this.vLibros.getTxtISBN().setText(null);
        this.vLibros.getTxtTitulo().setText(null);
        this.vLibros.getTxtAutor().setText(null);
        this.vLibros.getTxtEditorial().setText(null);
        this.vLibros.getTxtStock().setText(null);
    }
}
