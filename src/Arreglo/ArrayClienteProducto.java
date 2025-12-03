package Arreglo;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import Clase.ClienteProducto;
import Clase.Producto;
import Clase.Cliente;
import conexión.ConexiónMySQL;

public class ArrayClienteProducto {
    
    /**
     * Lista todas las relaciones Cliente-Producto
     */
    public ArrayList<ClienteProducto> listarTodasRelaciones() {
        ArrayList<ClienteProducto> lista = new ArrayList<ClienteProducto>();
        try {
            CallableStatement csta = ConexiónMySQL.getConexión()
                .prepareCall("{call sp_ListarTodasRelacionesCP()}");
            ResultSet rs = csta.executeQuery();
            ClienteProducto cp;
            while (rs.next()) {
                cp = new ClienteProducto(
                    rs.getInt(1),           // id_relacion
                    rs.getString(2),        // cod_cliente
                    rs.getString(3),        // nombre_completo
                    rs.getString(4),        // cod_prod
                    rs.getString(5),        // nom_prod
                    rs.getBoolean(6),       // producto_favorito
                    rs.getInt(7),           // total_comprado
                    rs.getDate(8),          // fecha_primera_compra
                    rs.getString(9),        // observaciones
                    rs.getString(10)        // estado
                );
                lista.add(cp);
            }
        } catch (Exception e) {
            System.out.println("Error al listar relaciones Cliente-Producto: " + e);
            e.printStackTrace();
        }
        return lista;
    }
    
    /**
     * Lista todos los productos que ha comprado un cliente específico
     */
    public ArrayList<Producto> listarProductosDeCliente(String codCliente) {
        ArrayList<Producto> lista = new ArrayList<Producto>();
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_ListarProductosDeCliente(?)}");
            csta.setString(1, codCliente);
            ResultSet rs = csta.executeQuery();
            Producto prod;
            while (rs.next()) {
                prod = new Producto(
                    rs.getString(1),    // cod_prod
                    rs.getString(2),    // nom_prod
                    rs.getString(3),    // marca_prod
                    rs.getDouble(4),    // precio_prod
                    rs.getInt(5)        // stock_prod
                );
                lista.add(prod);
            }
        } catch (Exception e) {
            System.out.println("Error al listar productos del cliente: " + e);
            e.printStackTrace();
        }
        return lista;
    }
    
    /**
     * Lista todos los clientes que han comprado un producto específico
     */
    public ArrayList<Cliente> listarClientesDeProducto(String codProducto) {
        ArrayList<Cliente> lista = new ArrayList<Cliente>();
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_ListarClientesDeProducto(?)}");
            csta.setString(1, codProducto);
            ResultSet rs = csta.executeQuery();
            Cliente cli;
            while (rs.next()) {
                cli = new Cliente(
                    rs.getString(1),    // cod_cliente
                    rs.getString(2),    // nombre_cliente
                    rs.getString(3),    // apellido_cliente
                    rs.getString(4),    // dni_cliente
                    rs.getString(5),    // telefono_cliente
                    rs.getString(6),    // email_cliente
                    ""                  // direccion (no incluida en SP)
                );
                lista.add(cli);
            }
        } catch (Exception e) {
            System.out.println("Error al listar clientes del producto: " + e);
            e.printStackTrace();
        }
        return lista;
    }
    
    /**
     * Cuenta cuántos productos ha comprado un cliente
     */
    public int contarProductosPorCliente(String codCliente) {
        int total = 0;
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_ContarProductosPorCliente(?)}");
            csta.setString(1, codCliente);
            ResultSet rs = csta.executeQuery();
            if (rs.next()) {
                total = rs.getInt("total_productos");
            }
        } catch (Exception e) {
            System.out.println("Error al contar productos: " + e);
            e.printStackTrace();
        }
        return total;
    }
    
    /**
     * Cuenta cuántos clientes han comprado un producto
     */
    public int contarClientesPorProducto(String codProducto) {
        int total = 0;
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_ContarClientesPorProducto(?)}");
            csta.setString(1, codProducto);
            ResultSet rs = csta.executeQuery();
            if (rs.next()) {
                total = rs.getInt("total_clientes");
            }
        } catch (Exception e) {
            System.out.println("Error al contar clientes: " + e);
            e.printStackTrace();
        }
        return total;
    }
    
    /**
     * Inserta una nueva relación Cliente-Producto
     */
    public void insertar(ClienteProducto cp) {
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_InsertarClienteProducto(?,?,?,?)}");
            csta.setString(1, cp.getCodCliente());
            csta.setString(2, cp.getCodProducto());
            csta.setBoolean(3, cp.isProductoFavorito());
            csta.setInt(4, cp.getTotalComprado());
            csta.executeUpdate();
            System.out.println("Relación Cliente-Producto insertada correctamente");
        } catch (Exception e) {
            System.out.println("ERROR al insertar relación: " + e);
            e.printStackTrace();
        }
    }
    
    /**
     * Elimina una relación Cliente-Producto
     */
    public void eliminar(String codCliente, String codProducto) {
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_EliminarClienteProducto(?,?)}");
            csta.setString(1, codCliente);
            csta.setString(2, codProducto);
            csta.executeUpdate();
            System.out.println("Relación Cliente-Producto eliminada correctamente");
        } catch (Exception e) {
            System.out.println("ERROR al eliminar relación: " + e);
            e.printStackTrace();
        }
    }
    
    /**
     * Actualiza el total comprado de un cliente para un producto
     */
    public void actualizarTotalComprado(String codCliente, String codProducto, int cantidad) {
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_ActualizarTotalComprado(?,?,?)}");
            csta.setString(1, codCliente);
            csta.setString(2, codProducto);
            csta.setInt(3, cantidad);
            csta.executeUpdate();
            System.out.println("Total comprado actualizado correctamente");
        } catch (Exception e) {
            System.out.println("ERROR al actualizar total: " + e);
            e.printStackTrace();
        }
    }
    
    /**
     * Marca o desmarca un producto como favorito de un cliente
     */
    public void marcarFavorito(String codCliente, String codProducto, boolean esFavorito) {
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_MarcarProductoFavorito(?,?,?)}");
            csta.setString(1, codCliente);
            csta.setString(2, codProducto);
            csta.setBoolean(3, esFavorito);
            csta.executeUpdate();
            System.out.println("Favorito actualizado correctamente");
        } catch (Exception e) {
            System.out.println("ERROR al marcar favorito: " + e);
            e.printStackTrace();
        }
    }
    
    /**
     * Lista los productos favoritos de un cliente
     */
    public ArrayList<Producto> listarProductosFavoritos(String codCliente) {
        ArrayList<Producto> lista = new ArrayList<Producto>();
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            CallableStatement csta = cnx.prepareCall("{call sp_ListarProductosFavoritos(?)}");
            csta.setString(1, codCliente);
            ResultSet rs = csta.executeQuery();
            Producto prod;
            while (rs.next()) {
                prod = new Producto(
                    rs.getString(1),    // cod_prod
                    rs.getString(2),    // nom_prod
                    rs.getString(3),    // marca_prod
                    rs.getDouble(4),    // precio_prod
                    0                   // stock (no relevante aquí)
                );
                lista.add(prod);
            }
        } catch (Exception e) {
            System.out.println("Error al listar favoritos: " + e);
            e.printStackTrace();
        }
        return lista;
    }
    
    /**
     * Verifica si existe una relación entre un cliente y un producto
     */
    public boolean existeRelacion(String codCliente, String codProducto) {
        try {
            Connection cnx = ConexiónMySQL.getConexión();
            java.sql.Statement sta = cnx.createStatement();
            ResultSet rs = sta.executeQuery(
                "SELECT COUNT(*) as total FROM Cliente_Producto " +
                "WHERE cod_cliente = '" + codCliente + "' " +
                "AND cod_prod = '" + codProducto + "' " +
                "AND estado = 'Activo'"
            );
            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (Exception e) {
            System.out.println("Error al verificar relación: " + e);
            e.printStackTrace();
        }
        return false;
    }
}