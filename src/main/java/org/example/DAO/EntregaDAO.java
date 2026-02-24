package org.example.DAO;

import org.example.db.ConexionBD;
import org.example.model.Entrega;

import java.sql.Connection;
import java.sql.PreparedStatement;

// Registra entrega (relación pedido-repartidor) en la tabla entrega

public class EntregaDAO {

    public void guardar(Entrega entrega) {
        String sql = "INSERT INTO entrega (id_pedido, id_repartidor, fecha, hora) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, entrega.getIdPedido());
            stmt.setInt(2, entrega.getIdRepartidor());
            stmt.setDate(3, java.sql.Date.valueOf(entrega.getFecha()));
            stmt.setTime(4, java.sql.Time.valueOf(entrega.getHora()));

            stmt.executeUpdate();
            System.out.println("✅ Entrega registrada");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}