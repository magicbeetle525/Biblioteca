package biblioteca;

import Ctr.CtrLibros;
import Modelo.ConsultaLibros;
import Modelo.Libros;
import Vista.Menu;
import Vista.frmAdministrador;
import Vista.frmLibros;
import Vista.frmPrestamo;
import Vista.frmUsuario;

public class Biblioteca {
public static void main(String[] args) {
        frmLibros libros = new frmLibros();
        Libros libro = new Libros();
        ConsultaLibros consulta = new ConsultaLibros();
        Menu menu = new Menu();
        frmAdministrador admin = new frmAdministrador();
        frmPrestamo prestamo = new frmPrestamo();
        frmUsuario usuario = new frmUsuario();
        CtrLibros ctr = new CtrLibros(libro,consulta,libros,admin,prestamo,usuario,menu);
        
        ctr.iniciar();
        menu.setVisible(true);
    }
    
}
