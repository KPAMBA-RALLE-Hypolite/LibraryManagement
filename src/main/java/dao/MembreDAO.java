package dao;

import model.Membre;
import java.sql.*;
import java.time.LocalDate;

public class MembreDAO {

    // Inscrire un membre
    public void inscrireMembre(Membre membre) {
        String sql = "INSERT INTO membres(nom, prenom, email, date_adhesion) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, membre.getNom());
            pst.setString(2, membre.getPrenom());
            pst.setString(3, membre.getEmail());
            pst.setDate(4, Date.valueOf(membre.getAdhesionDate()));

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                membre.setId(rs.getInt("id")); // récupère l'ID généré
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
