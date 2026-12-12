package repository;

import model.Arquero;
import model.Clerigo;
import model.Guerrero;
import model.Mago;
import model.Personaje;
import model.Personaje.TipoClase;
import model.Picaro;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PersonajeRepository {

    private static final String SQL_INSERT_PERSONAJE =
            "INSERT INTO personajes (nombre, tipo_clase, nivel, hp_base, atk_base, def_base) VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_SELECT_TODOS = """
            SELECT p.id, p.nombre, p.tipo_clase, p.nivel, p.hp_base, p.atk_base, p.def_base,
                   g.fuerza, g.armadura,
                   m.mana_max, m.poder_magico,
                   pi.agilidad, pi.prob_critico,
                   a.precision_stat, a.alcance,
                   c.fe, c.poder_curacion
            FROM personajes p
            LEFT JOIN guerreros g ON p.id = g.personaje_id
            LEFT JOIN magos m ON p.id = m.personaje_id
            LEFT JOIN picaros pi ON p.id = pi.personaje_id
            LEFT JOIN arqueros a ON p.id = a.personaje_id
            LEFT JOIN clerigos c ON p.id = c.personaje_id
            ORDER BY p.id ASC
            """;

    private static final String SQL_DELETE_POR_ID =
            "DELETE FROM personajes WHERE id = ?";

    public boolean guardar(Personaje personaje) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psPadre = conn.prepareStatement(
                    SQL_INSERT_PERSONAJE, Statement.RETURN_GENERATED_KEYS)) {

                psPadre.setString(1, personaje.getNombre());
                psPadre.setString(2, personaje.getTipoClase().name());
                psPadre.setInt(3, personaje.getNivel());
                psPadre.setInt(4, personaje.getHpBase());
                psPadre.setInt(5, personaje.getAtkBase());
                psPadre.setInt(6, personaje.getDefBase());
                psPadre.executeUpdate();

                int idGenerado;
                try (ResultSet keys = psPadre.getGeneratedKeys()) {
                    if (!keys.next()) {
                        throw new SQLException("No se obtuvo el ID generado para el personaje.");
                    }
                    idGenerado = keys.getInt(1);
                }

                insertarDetalleHija(conn, idGenerado, personaje);
                conn.commit();
                personaje.setId(idGenerado);
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    private void insertarDetalleHija(Connection conn, int personajeId, Personaje personaje) throws SQLException {
        switch (personaje.getTipoClase()) {
            case GUERRERO -> {
                Guerrero g = (Guerrero) personaje;
                String sql = "INSERT INTO guerreros (personaje_id, fuerza, armadura) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, personajeId);
                    ps.setInt(2, g.getFuerza());
                    ps.setInt(3, g.getArmadura());
                    ps.executeUpdate();
                }
            }
            case MAGO -> {
                Mago m = (Mago) personaje;
                String sql = "INSERT INTO magos (personaje_id, mana_max, poder_magico) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, personajeId);
                    ps.setInt(2, m.getManaMax());
                    ps.setInt(3, m.getPoderMagico());
                    ps.executeUpdate();
                }
            }
            case PICARO -> {
                Picaro p = (Picaro) personaje;
                String sql = "INSERT INTO picaros (personaje_id, agilidad, prob_critico) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, personajeId);
                    ps.setInt(2, p.getAgilidad());
                    ps.setBigDecimal(3, p.getProbCritico());
                    ps.executeUpdate();
                }
            }
            case ARQUERO -> {
                Arquero a = (Arquero) personaje;
                String sql = "INSERT INTO arqueros (personaje_id, precision_stat, alcance) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, personajeId);
                    ps.setInt(2, a.getPrecisionStat());
                    ps.setInt(3, a.getAlcance());
                    ps.executeUpdate();
                }
            }
            case CLERIGO -> {
                Clerigo c = (Clerigo) personaje;
                String sql = "INSERT INTO clerigos (personaje_id, fe, poder_curacion) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, personajeId);
                    ps.setInt(2, c.getFe());
                    ps.setInt(3, c.getPoderCuracion());
                    ps.executeUpdate();
                }
            }
        }
    }

    public List<Personaje> listarTodos() throws SQLException {
        List<Personaje> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_TODOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearFila(rs));
            }
        }
        return lista;
    }

    public boolean eliminarPorId(int id) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE_POR_ID)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Personaje mapearFila(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        TipoClase tipo = TipoClase.valueOf(rs.getString("tipo_clase"));
        int nivel = rs.getInt("nivel");
        int hpBase = rs.getInt("hp_base");
        int atkBase = rs.getInt("atk_base");
        int defBase = rs.getInt("def_base");

        return switch (tipo) {
            case GUERRERO -> new Guerrero(
                    id, nombre, nivel, hpBase, atkBase, defBase,
                    rs.getInt("fuerza"),
                    rs.getInt("armadura")
            );
            case MAGO -> new Mago(
                    id, nombre, nivel, hpBase, atkBase, defBase,
                    rs.getInt("mana_max"),
                    rs.getInt("poder_magico")
            );
            case PICARO -> {
                BigDecimal crit = rs.getBigDecimal("prob_critico");
                yield new Picaro(
                        id, nombre, nivel, hpBase, atkBase, defBase,
                        rs.getInt("agilidad"),
                        crit != null ? crit : BigDecimal.ZERO
                );
            }
            case ARQUERO -> new Arquero(
                    id, nombre, nivel, hpBase, atkBase, defBase,
                    rs.getInt("precision_stat"),
                    rs.getInt("alcance")
            );
            case CLERIGO -> new Clerigo(
                    id, nombre, nivel, hpBase, atkBase, defBase,
                    rs.getInt("fe"),
                    rs.getInt("poder_curacion")
            );
        };
    }

    public boolean actualizar(Personaje personaje) throws SQLException {
        String sql = """
                UPDATE personajes
                SET nivel = ?, hp_base = ?, atk_base = ?, def_base = ?
                WHERE id = ?
                """;

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, personaje.getNivel());
                    ps.setInt(2, personaje.getHpBase());
                    ps.setInt(3, personaje.getAtkBase());
                    ps.setInt(4, personaje.getDefBase());
                    ps.setInt(5, personaje.getId());

                    if (ps.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                }

                actualizarDetalleHija(conn, personaje);

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    private void actualizarDetalleHija(Connection conn, Personaje personaje) throws SQLException {
        switch (personaje.getTipoClase()) {
            case GUERRERO -> {
                Guerrero g = (Guerrero) personaje;
                String sql = """
                        UPDATE guerreros
                        SET fuerza = ?, armadura = ?
                        WHERE personaje_id = ?
                        """;

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, g.getFuerza());
                    ps.setInt(2, g.getArmadura());
                    ps.setInt(3, g.getId());
                    ps.executeUpdate();
                }
            }

            case MAGO -> {
                Mago m = (Mago) personaje;
                String sql = """
                        UPDATE magos
                        SET mana_max = ?, poder_magico = ?
                        WHERE personaje_id = ?
                        """;

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, m.getManaMax());
                    ps.setInt(2, m.getPoderMagico());
                    ps.setInt(3, m.getId());
                    ps.executeUpdate();
                }
            }

            case PICARO -> {
                Picaro p = (Picaro) personaje;
                String sql = """
                        UPDATE picaros
                        SET agilidad = ?, prob_critico = ?
                        WHERE personaje_id = ?
                        """;

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, p.getAgilidad());
                    ps.setBigDecimal(2, p.getProbCritico());
                    ps.setInt(3, p.getId());
                    ps.executeUpdate();
                }
            }

            case ARQUERO -> {
                Arquero a = (Arquero) personaje;
                String sql = """
                        UPDATE arqueros
                        SET precision_stat = ?, alcance = ?
                        WHERE personaje_id = ?
                        """;

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, a.getPrecisionStat());
                    ps.setInt(2, a.getAlcance());
                    ps.setInt(3, a.getId());
                    ps.executeUpdate();
                }
            }

            case CLERIGO -> {
                Clerigo c = (Clerigo) personaje;
                String sql = """
                        UPDATE clerigos
                        SET fe = ?, poder_curacion = ?
                        WHERE personaje_id = ?
                        """;

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, c.getFe());
                    ps.setInt(2, c.getPoderCuracion());
                    ps.setInt(3, c.getId());
                    ps.executeUpdate();
                }
            }
        }
    }
}

