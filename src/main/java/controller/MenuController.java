package controller;

import com.mycompany.tfi.App;
import java.io.IOException;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class MenuController {

    @FXML
    private void novoJogo() throws IOException {
        App.setRoot("SaveSlots");
    }

    @FXML
    private void controles() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Controles");
        alert.setHeaderText("THE FORGOTTEN ISLAND - Controles");
        alert.setContentText(
                "WASD - mover\n"
                + "Mouse - atacar\n"
                + "E - interagir / coletar\n"
                + "I - abrir inventário\n"
                + "C - criar lança de madeira\n"
                + "F - poder Bleyed\n"
                + "ESC - pausar\n"
                + "R/ENTER - reviver no Game Over\n"
                + "M - voltar ao menu em telas finais"
        );
        alert.showAndWait();
    }

    @FXML
    private void creditos() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Créditos");
        alert.setHeaderText("THE FORGOTTEN ISLAND");
        alert.setContentText(
                "Criado por: Matheus Arinos\n"
                + "Desenvolvimento: Java + JavaFX\n"
                + "Banco de dados: PostgreSQL\n\n"
                + "Obrigado por jogar e testar a Ilha Dravenor."
        );
        alert.showAndWait();
    }

    @FXML
    private void sair() {
        Platform.exit();
    }
}
