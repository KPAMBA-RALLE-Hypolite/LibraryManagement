package dao;

import model.Emprunt;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {

    // Enregistrer un emprunt
    public void enregistrerEmprunt(Emprunt emprunt) {
        String sql = "INSERT INTO emprunts(membre_id, livre_id, date_emprunt, date_retour_prevue) " +
                "VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, emprunt.getMembreId());
            pst.setInt(2, emprunt.getLivreId());
            pst.setDate(3, Date.valueOf(emprunt.getDateEmprunt()));
            pst.setDate(4, Date.valueOf(emprunt.getDateRetourPrevue()));

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                emprunt.setIdEmprunt(rs.getInt("id")); // récupère l'ID généré
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Obtenir les emprunts en retard
    public List<Emprunt> getEmpruntsEnRetard() {
        List<Emprunt> retards = new ArrayList<>();
        String sql = "SELECT * FROM emprunts WHERE date_retour_prevue < CURRENT_DATE AND date_retour_effective IS NULL";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Emprunt e = new Emprunt(
                        rs.getInt("membre_id"),
                        rs.getInt("livre_id"),
                        rs.getDate("date_emprunt").toLocalDate(),
                        rs.getDate("date_retour_prevue").toLocalDate()
                );
                e.setIdEmprunt(rs.getInt("id"));
                retards.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return retards;
    }
}