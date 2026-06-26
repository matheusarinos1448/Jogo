package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Set;

public class SaveDAO {

    public static boolean existeSave(int slot) {
        String sql = "SELECT 1 FROM saves WHERE slot = ?";
        try (Connection conn = Database.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, slot);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao verificar save: " + e.getMessage());
            return false;
        }
    }

    public static boolean testarConexao() {
        try (Connection conn = Database.conectar()) {
            System.out.println("Conectado ao PostgreSQL com sucesso!");
            return true;
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
            return false;
        }
    }

    public static SaveData carregarSlot(int slot) {
        String sql = "SELECT * FROM saves WHERE slot = ?";
        try (Connection conn = Database.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, slot);
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) return null;

                SaveData save = new SaveData();
                save.slot = rs.getInt("slot");
                save.nomeJogador = rs.getString("nome_jogador");
                save.areaAtual = rs.getInt("area_atual");
                save.playerX = rs.getDouble("player_x");
                save.playerY = rs.getDouble("player_y");
                save.vida = rs.getInt("vida");
                save.moedas = rs.getInt("moedas");

                save.madeira = rs.getInt("madeira");
                save.pedra = rs.getInt("pedra");
                save.metal = rs.getInt("metal");
                save.couro = rs.getInt("couro");
                save.carne = rs.getInt("carne");
                save.casco = rs.getInt("casco");
                save.asa = rs.getInt("asa");
                save.couroGrosso = rs.getInt("couro_grosso");
                save.veneno = rs.getInt("veneno");
                save.glandulaAcida = rs.getInt("glandula_acida");
                save.chifreColossal = rs.getInt("chifre_colossal");
                save.coracaoRubro = rs.getInt("coracao_rubro");
                save.pocoesVida = rs.getInt("pocoes_vida");
                save.fragmentosBleyed = rs.getInt("fragmentos_bleyed");

                save.ratosMortos = rs.getInt("ratos_mortos");
                save.caranguejosMortos = rs.getInt("caranguejos_mortos");
                save.morcegosMortos = rs.getInt("morcegos_mortos");
                save.javalisMortos = rs.getInt("javalis_mortos");
                save.cobrasMortas = rs.getInt("cobras_mortas");
                save.escorpioesMortos = rs.getInt("escorpioes_mortos");
                save.lobosMortos = rs.getInt("lobos_mortos");
                save.raizesMortas = rs.getInt("raizes_mortas");
                save.avesRubrasMortas = rs.getInt("aves_rubras_mortas");
                save.experimentosMortos = rs.getInt("experimentos_mortos");
                save.soldadosMortos = rs.getInt("soldados_mortos");
                save.hibridosMortos = rs.getInt("hibridos_mortos");

                Timestamp data = rs.getTimestamp("data_save");
                save.dataSave = data != null ? new SimpleDateFormat("dd/MM/yyyy HH:mm").format(data) : "Sem data";

                save.missaoAceita = rs.getBoolean("missao_aceita");
                save.missaoConcluida = rs.getBoolean("missao_concluida");
                save.missaoEntregue = rs.getBoolean("missao_entregue");
                save.missaoFlorestaAceita = rs.getBoolean("missao_floresta_aceita");
                save.missaoFlorestaConcluida = rs.getBoolean("missao_floresta_concluida");
                save.missaoFlorestaEntregue = rs.getBoolean("missao_floresta_entregue");
                save.missaoValeAceita = rs.getBoolean("missao_vale_aceita");
                save.missaoValeConcluida = rs.getBoolean("missao_vale_concluida");
                save.missaoValeEntregue = rs.getBoolean("missao_vale_entregue");
                save.missaoRubraAceita = rs.getBoolean("missao_rubra_aceita");
                save.missaoRubraConcluida = rs.getBoolean("missao_rubra_concluida");
                save.missaoRubraEntregue = rs.getBoolean("missao_rubra_entregue");
                save.missaoLaboratorioAceita = rs.getBoolean("missao_laboratorio_aceita");
                save.missaoLaboratorioConcluida = rs.getBoolean("missao_laboratorio_concluida");
                save.missaoLaboratorioEntregue = rs.getBoolean("missao_laboratorio_entregue");

                save.bossLiberado = rs.getBoolean("boss_liberado");
                save.bossDerrotado = rs.getBoolean("boss_derrotado");
                save.bossDropColetado = rs.getBoolean("boss_drop_coletado");
                save.bossValeLiberado = rs.getBoolean("boss_vale_liberado");
                save.bossValeDerrotado = rs.getBoolean("boss_vale_derrotado");
                save.bossValeDropColetado = rs.getBoolean("boss_vale_drop_coletado");
                save.bossRubraLiberado = rs.getBoolean("boss_rubra_liberado");
                save.bossRubraDerrotado = rs.getBoolean("boss_rubra_derrotado");
                save.bossRubraDropColetado = rs.getBoolean("boss_rubra_drop_coletado");
                save.bossFinalLiberado = rs.getBoolean("boss_final_liberado");
                save.bossFinalDerrotado = rs.getBoolean("boss_final_derrotado");

                save.armaBleyedRecebida = rs.getBoolean("arma_bleyed_recebida");
                save.valeLiberado = rs.getBoolean("vale_liberado");
                save.armaBleyedNivel = rs.getInt("arma_bleyed_nivel");
                save.corrupcaoBleyed = rs.getInt("corrupcao_bleyed");
                save.florestaRubraLiberada = rs.getBoolean("floresta_rubra_liberada");
                save.laboratorioLiberado = rs.getBoolean("laboratorio_liberado");

                save.temLancaMadeira = rs.getBoolean("tem_lanca_madeira");
                save.temEspadaEnferrujada = rs.getBoolean("tem_espada_enferrujada");
                save.temCapaceteCouro = rs.getBoolean("tem_capacete_couro");
                save.temPeitoralSimples = rs.getBoolean("tem_peitoral_simples");
                save.temBotasCacador = rs.getBoolean("tem_botas_cacador");

                save.jogoFinalizado = rs.getBoolean("jogo_finalizado");
                save.finalEscolhido = rs.getString("final_escolhido");
                return save;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao carregar slot: " + e.getMessage());
            return null;
        }
    }

    public static void salvarJogo(SaveData save) {
        String insert = "INSERT INTO saves(slot) VALUES (?) ON CONFLICT (slot) DO NOTHING";
        String update =
                "UPDATE saves SET " +
                "nome_jogador=?, area_atual=?, player_x=?, player_y=?, vida=?, moedas=?, " +
                "madeira=?, pedra=?, metal=?, couro=?, carne=?, casco=?, asa=?, couro_grosso=?, veneno=?, glandula_acida=?, chifre_colossal=?, coracao_rubro=?, pocoes_vida=?, fragmentos_bleyed=?, " +
                "ratos_mortos=?, caranguejos_mortos=?, morcegos_mortos=?, javalis_mortos=?, cobras_mortas=?, escorpioes_mortos=?, lobos_mortos=?, raizes_mortas=?, aves_rubras_mortas=?, experimentos_mortos=?, soldados_mortos=?, hibridos_mortos=?, " +
                "missao_aceita=?, missao_concluida=?, missao_entregue=?, missao_floresta_aceita=?, missao_floresta_concluida=?, missao_floresta_entregue=?, missao_vale_aceita=?, missao_vale_concluida=?, missao_vale_entregue=?, missao_rubra_aceita=?, missao_rubra_concluida=?, missao_rubra_entregue=?, missao_laboratorio_aceita=?, missao_laboratorio_concluida=?, missao_laboratorio_entregue=?, " +
                "boss_liberado=?, boss_derrotado=?, boss_drop_coletado=?, boss_vale_liberado=?, boss_vale_derrotado=?, boss_vale_drop_coletado=?, boss_rubra_liberado=?, boss_rubra_derrotado=?, boss_rubra_drop_coletado=?, boss_final_liberado=?, boss_final_derrotado=?, " +
                "arma_bleyed_recebida=?, vale_liberado=?, arma_bleyed_nivel=?, corrupcao_bleyed=?, floresta_rubra_liberada=?, laboratorio_liberado=?, " +
                "tem_lanca_madeira=?, tem_espada_enferrujada=?, tem_capacete_couro=?, tem_peitoral_simples=?, tem_botas_cacador=?, jogo_finalizado=?, final_escolhido=?, data_save=CURRENT_TIMESTAMP " +
                "WHERE slot=?";
        try (Connection conn = Database.conectar()) {
            try (PreparedStatement stmt = conn.prepareStatement(insert)) {
                stmt.setInt(1, save.slot);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement(update)) {
                int i = 1;
                stmt.setString(i++, save.nomeJogador);
                stmt.setInt(i++, save.areaAtual);
                stmt.setDouble(i++, save.playerX);
                stmt.setDouble(i++, save.playerY);
                stmt.setInt(i++, save.vida);
                stmt.setInt(i++, save.moedas);
                stmt.setInt(i++, save.madeira);
                stmt.setInt(i++, save.pedra);
                stmt.setInt(i++, save.metal);
                stmt.setInt(i++, save.couro);
                stmt.setInt(i++, save.carne);
                stmt.setInt(i++, save.casco);
                stmt.setInt(i++, save.asa);
                stmt.setInt(i++, save.couroGrosso);
                stmt.setInt(i++, save.veneno);
                stmt.setInt(i++, save.glandulaAcida);
                stmt.setInt(i++, save.chifreColossal);
                stmt.setInt(i++, save.coracaoRubro);
                stmt.setInt(i++, save.pocoesVida);
                stmt.setInt(i++, save.fragmentosBleyed);
                stmt.setInt(i++, save.ratosMortos);
                stmt.setInt(i++, save.caranguejosMortos);
                stmt.setInt(i++, save.morcegosMortos);
                stmt.setInt(i++, save.javalisMortos);
                stmt.setInt(i++, save.cobrasMortas);
                stmt.setInt(i++, save.escorpioesMortos);
                stmt.setInt(i++, save.lobosMortos);
                stmt.setInt(i++, save.raizesMortas);
                stmt.setInt(i++, save.avesRubrasMortas);
                stmt.setInt(i++, save.experimentosMortos);
                stmt.setInt(i++, save.soldadosMortos);
                stmt.setInt(i++, save.hibridosMortos);
                stmt.setBoolean(i++, save.missaoAceita);
                stmt.setBoolean(i++, save.missaoConcluida);
                stmt.setBoolean(i++, save.missaoEntregue);
                stmt.setBoolean(i++, save.missaoFlorestaAceita);
                stmt.setBoolean(i++, save.missaoFlorestaConcluida);
                stmt.setBoolean(i++, save.missaoFlorestaEntregue);
                stmt.setBoolean(i++, save.missaoValeAceita);
                stmt.setBoolean(i++, save.missaoValeConcluida);
                stmt.setBoolean(i++, save.missaoValeEntregue);
                stmt.setBoolean(i++, save.missaoRubraAceita);
                stmt.setBoolean(i++, save.missaoRubraConcluida);
                stmt.setBoolean(i++, save.missaoRubraEntregue);
                stmt.setBoolean(i++, save.missaoLaboratorioAceita);
                stmt.setBoolean(i++, save.missaoLaboratorioConcluida);
                stmt.setBoolean(i++, save.missaoLaboratorioEntregue);
                stmt.setBoolean(i++, save.bossLiberado);
                stmt.setBoolean(i++, save.bossDerrotado);
                stmt.setBoolean(i++, save.bossDropColetado);
                stmt.setBoolean(i++, save.bossValeLiberado);
                stmt.setBoolean(i++, save.bossValeDerrotado);
                stmt.setBoolean(i++, save.bossValeDropColetado);
                stmt.setBoolean(i++, save.bossRubraLiberado);
                stmt.setBoolean(i++, save.bossRubraDerrotado);
                stmt.setBoolean(i++, save.bossRubraDropColetado);
                stmt.setBoolean(i++, save.bossFinalLiberado);
                stmt.setBoolean(i++, save.bossFinalDerrotado);
                stmt.setBoolean(i++, save.armaBleyedRecebida);
                stmt.setBoolean(i++, save.valeLiberado);
                stmt.setInt(i++, save.armaBleyedNivel);
                stmt.setInt(i++, save.corrupcaoBleyed);
                stmt.setBoolean(i++, save.florestaRubraLiberada);
                stmt.setBoolean(i++, save.laboratorioLiberado);
                stmt.setBoolean(i++, save.temLancaMadeira);
                stmt.setBoolean(i++, save.temEspadaEnferrujada);
                stmt.setBoolean(i++, save.temCapaceteCouro);
                stmt.setBoolean(i++, save.temPeitoralSimples);
                stmt.setBoolean(i++, save.temBotasCacador);
                stmt.setBoolean(i++, save.jogoFinalizado);
                stmt.setString(i++, save.finalEscolhido == null ? "" : save.finalEscolhido);
                stmt.setInt(i++, save.slot);
                stmt.executeUpdate();
            }
            System.out.println("Jogo salvo com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar jogo: " + e.getMessage());
        }
    }

    public static void salvarRecursoColetado(int slot, String recursoId) {
        String sql = "INSERT INTO save_recursos(slot, recurso_id, coletado) VALUES (?, ?, TRUE) ON CONFLICT (slot, recurso_id) DO UPDATE SET coletado = TRUE";
        try (Connection conn = Database.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, slot);
            stmt.setString(2, recursoId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao salvar recurso coletado: " + e.getMessage());
        }
    }

    public static Set<String> carregarRecursosColetados(int slot) {
        Set<String> coletados = new HashSet<>();
        String sql = "SELECT recurso_id FROM save_recursos WHERE slot = ? AND coletado = TRUE";
        try (Connection conn = Database.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, slot);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) coletados.add(rs.getString("recurso_id"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao carregar recursos coletados: " + e.getMessage());
        }
        return coletados;
    }

    public static void deletarSave(int slot) {
        try (Connection conn = Database.conectar()) {
            try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM save_recursos WHERE slot = ?")) {
                stmt.setInt(1, slot);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM save_inimigos WHERE slot = ?")) {
                stmt.setInt(1, slot);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM saves WHERE slot = ?")) {
                stmt.setInt(1, slot);
                stmt.executeUpdate();
            }
            System.out.println("Save deletado: slot " + slot);
        } catch (SQLException e) {
            System.out.println("Erro ao deletar save: " + e.getMessage());
        }
    }
}
