package dao;

import model.Livre;

import java.util.ArrayList;
import java.util.List;

import java.sql.*;


public class LivreDAO {

    // Ajouter un livre
    public void ajouterLivre(Livre livre) {
        String sql = "INSERT INTO livres(titre, auteur, categorie, nombre_exemplaires) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, livre.getTitre());
            pst.setString(2, livre.getAuteur());
            pst.setString(3, livre.getCategorie());
            pst.setInt(4, livre.getNombreExemplaires());

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                livre.setId(rs.getInt("id")); // récupère l'ID généré
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Rechercher par titre
    public List<Livre> rechercherParTitre(String motCle) {
        List<Livre> resultats = new ArrayList<>();
        String sql = "SELECT * FROM livres WHERE titre ILIKE ?"; // ILIKE = insensible à la casse
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, "%" + motCle + "%");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Livre l = new Livre(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getString("categorie"),
                        rs.getInt("nombre_exemplaires")
                );
                resultats.add(l);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultats;
    }
}

