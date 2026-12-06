package ipap.finalproject;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.util.Arrays;

public class KayakController {
    @FXML private TextField fieldN;
    @FXML private TextField fieldD;
    @FXML private TextField fieldMass;
    @FXML private Label countLabel;

    @FXML
    private void onRun() {
        try {
            int D = Integer.parseInt(fieldD.getText().trim());

            String[] parts = fieldMass.getText().trim().split(" ");
            int[] massa = new int[parts.length];

            Arrays.sort(massa);
            int k = KayakLogic.countKayaks(massa, D);
            countLabel.setText("Нужно байдарок: " + k);
        } catch (NumberFormatException e) {
            countLabel.setText("Ошибка: вводите только целые числа");
        }
    }
}