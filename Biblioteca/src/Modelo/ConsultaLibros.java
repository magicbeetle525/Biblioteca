package Modelo;

import java.sql.Connection;
import java.sql.*;
import java.sql.PreparedStatement;

public class ConsultaLibros extends Conexion{
    public boolean registrarLibros(Libros libro){
        Connection con = getConexion();
        
        String sql = "INSERT INTO libros(isbn,titulo,autor,editorial,stock) VALUES (?,?,?,?,?)";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getEditorial());
            ps.setInt(5, libro.getStock());
            ps.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
    
    public boolean registrarAdmin(Libros libro){
        Connection con = getConexion();
        
        String sql = "INSERT INTO administrador(nombre,contrasena) VALUES (?,?)";
        
        try{
            PreparedStatement ps1 = con.prepareStatement(sql);
            ps1.setString(1, libro.getNomAdmin());
            ps1.setString(2, libro.getContrasenia());
            ps1.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
    
    public boolean registrarPrestamo(Libros libro){
        Connection con = getConexion();
        
        String sql = "INSERT INTO prestamo(cantidad) VALUES (?)";
        
        try{
            PreparedStatement ps2 = con.prepareStatement(sql);
            ps2.setInt(1, libro.getCantidad());
            ps2.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
    
    public boolean registrarUsuario(Libros libro){
        Connection con = getConexion();
        
        String sql = "INSERT INTO usuarios(nombre,direccion,telefono) VALUES (?,?,?)";
        
        try{
            PreparedStatement ps3 = con.prepareStatement(sql);
            ps3.setString(1, libro.getNomUsuario());
            ps3.setString(2, libro.getDireccion());
            ps3.setString(3, libro.getTelefono());
            ps3.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
    
   public boolean consulta(Libros libro){
        Connection con = getConexion();
        ResultSet rs = null;
        
        String sql = "SELECT * FROM libros WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            rs = ps.executeQuery();
            
            if(rs.next()){
                libro.setIsbn(rs.getString("isbn"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setEditorial(rs.getString("editorial"));
                libro.setStock(Integer.parseInt(rs.getString("stock")));
            }
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch (SQLException e){
                System.err.println(e);
            }
        }
    }
   
   public boolean modificar(Libros libro){
        Connection con = getConexion();
        
        String sql = "UPDATE libros SET titulo = ?, autor = ?,editorial = ?, stock = ? WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getEditorial());
            ps.setInt(4, libro.getStock());
            ps.setString(5, libro.getIsbn());
            ps.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
   
   public boolean eliminar(Libros libro){
        Connection con = getConexion();
        
        String sql = "DELETE FROM libros WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            ps.execute();
            return true;
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
}
