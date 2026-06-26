package controller;

import Database.SaveDAO;
import Database.SaveData;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import com.mycompany.tfi.App;
import java.io.IOException;
import java.util.Optional;

import Database.SaveSession;

public class SaveSlotsController {

    @FXML private Button slot1Btn;
    @FXML private Button slot2Btn;
    @FXML private Button slot3Btn;
    @FXML private Button slot4Btn;

    @FXML private Button deleteSlot1Btn;
    @FXML private Button deleteSlot2Btn;
    @FXML private Button deleteSlot3Btn;
    @FXML private Button deleteSlot4Btn;

    @FXML
    public void initialize() {
        carregarVisualDosSlots();

        slot1Btn.setOnAction(e -> selecionarSlot(1));
        slot2Btn.setOnAction(e -> selecionarSlot(2));
        slot3Btn.setOnAction(e -> selecionarSlot(3));
        slot4Btn.setOnAction(e -> selecionarSlot(4));

        deleteSlot1Btn.setOnAction(e -> confirmarDeletarSlot(1));
        deleteSlot2Btn.setOnAction(e -> confirmarDeletarSlot(2));
        deleteSlot3Btn.setOnAction(e -> confirmarDeletarSlot(3));
        deleteSlot4Btn.setOnAction(e -> confirmarDeletarSlot(4));

        System.out.println("Tela de Saves carregada.");
    }

    private void selecionarSlot(int slot) {
        SaveData save = SaveDAO.carregarSlot(slot);

        if (save == null) {
            System.out.println("Novo jogo no slot " + slot);
        } else {
            System.out.println("Carregando save de " + save.nomeJogador);
        }

        SaveSession.setSlotAtual(slot);

        try {
            App.setRoot("Game");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void carregarVisualDosSlots() {
        atualizarBotaoSlot(slot1Btn, deleteSlot1Btn, 1);
        atualizarBotaoSlot(slot2Btn, deleteSlot2Btn, 2);
        atualizarBotaoSlot(slot3Btn, deleteSlot3Btn, 3);
        atualizarBotaoSlot(slot4Btn, deleteSlot4Btn, 4);
    }

    private void atualizarBotaoSlot(Button botao, Button botaoExcluir, int slot) {
        SaveData save = SaveDAO.carregarSlot(slot);

        if (save == null) {
            botao.setText(
                    "SLOT " + slot + "\n\n" +
                    "NOVO JOGO\n\n" +
                    "Clique para iniciar\n" +
                    "uma nova jornada."
            );
            botao.setStyle(estiloSlotVazio());
            botaoExcluir.setDisable(true);
            botaoExcluir.setOpacity(0.35);
            return;
        }

        botao.setText(
                "SLOT " + slot + "\n\n" +
                save.nomeJogador + "\n" +
                nomeArea(save.areaAtual) + "\n\n" +
                "Progresso: " + calcularProgresso(save) + "%\n" +
                "HP: " + save.vida + "\n" +
                "Moedas: " + save.moedas + "\n" +
                "Bleyed: " + save.fragmentosBleyed + "\n" +
                "Ratos: " + save.ratosMortos + "/3\n\n" +
                statusHistoria(save) + "\n\n" +
                "Salvo em:\n" + textoData(save.dataSave)
        );

        botao.setStyle(estiloSlotComSave());
        botaoExcluir.setDisable(false);
        botaoExcluir.setOpacity(1.0);
    }

    private int calcularProgresso(SaveData save) {
        int progresso = 0;

        if (save.missaoEntregue) progresso += 12;
        if (save.missaoFlorestaEntregue) progresso += 12;
        if (save.bossDerrotado) progresso += 16;
        if (save.armaBleyedRecebida) progresso += 12;
        if (save.valeLiberado) progresso += 12;
        if (save.missaoValeEntregue) progresso += 16;
        if (save.bossValeDerrotado) progresso += 20;

        return progresso;
    }

    private String statusHistoria(SaveData save) {
        if (save.bossValeDerrotado) return "Besouro-Rinoceronte derrotado";
        if (save.bossValeLiberado) return "Boss do Vale liberado";
        if (save.missaoValeEntregue) return "Vale dos Colossos dominado";
        if (save.missaoValeAceita) return "Explorando o Vale dos Colossos";
        if (save.valeLiberado) return "Vale dos Colossos liberado";
        if (save.armaBleyedRecebida) return "Lâmina Bleyed obtida";
        if (save.bossDerrotado) return "Titã derrotado";
        if (save.bossLiberado) return "Titã localizado";
        if (save.missaoEntregue) return "Aldeia Akarum ajudada";
        return "Sobrevivendo na costa";
    }

    private String textoData(String data) {
        if (data == null || data.isBlank()) {
            return "Sem data";
        }
        return data;
    }

    private String nomeArea(int area) {
        switch (area) {
            case 0:
                return "Costa";
            case 1:
                return "Floresta";
            case 2:
                return "Clareira do Titã";
            case 3:
                return "Vale dos Colossos";
            case 4:
                return "Arena do Besouro";
            default:
                return "Desconhecido";
        }
    }

    private void confirmarDeletarSlot(int slot) {
        if (!SaveDAO.existeSave(slot)) {
            carregarVisualDosSlots();
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Excluir save");
        alerta.setHeaderText("Excluir o Slot " + slot + "?");
        alerta.setContentText("Essa ação apaga o progresso salvo nesse slot.");

        Optional<ButtonType> resposta = alerta.showAndWait();

        if (resposta.isPresent() && resposta.get() == ButtonType.OK) {
            SaveDAO.deletarSave(slot);
            carregarVisualDosSlots();
        }
    }

    private String estiloSlotComSave() {
        return "-fx-background-color: linear-gradient(to bottom, #101010, #1f1111);" +
               "-fx-border-color: #b31b1b;" +
               "-fx-border-width: 3;" +
               "-fx-border-radius: 10;" +
               "-fx-background-radius: 10;" +
               "-fx-text-fill: white;" +
               "-fx-font-size: 17px;" +
               "-fx-font-weight: bold;" +
               "-fx-alignment: TOP_LEFT;" +
               "-fx-padding: 22;";
    }

    private String estiloSlotVazio() {
        return "-fx-background-color: linear-gradient(to bottom, #080808, #151515);" +
               "-fx-border-color: #666666;" +
               "-fx-border-width: 2;" +
               "-fx-border-radius: 10;" +
               "-fx-background-radius: 10;" +
               "-fx-text-fill: #dddddd;" +
               "-fx-font-size: 18px;" +
               "-fx-font-weight: bold;" +
               "-fx-alignment: TOP_LEFT;" +
               "-fx-padding: 22;";
    }
}
