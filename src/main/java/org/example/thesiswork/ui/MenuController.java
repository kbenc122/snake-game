package org.example.thesiswork.ui;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.example.thesiswork.Main;
import org.example.thesiswork.game.Sounds.Sounds;
import org.example.thesiswork.game.snake.Skins;
import org.example.thesiswork.util.GameMode;

import javafx.event.ActionEvent;
import org.example.thesiswork.util.GameSettings;
import org.kordamp.ikonli.javafx.FontIcon;

public class MenuController
{
    public Button backToMainMenuButton;
    public Button backToModeSelectionButton;
    public HBox obstacleHbox;
    public HBox cannonHbox;
    @FXML private Button startButton;
    @FXML private Button randomButton;
    @FXML private Button originalButton;
    @FXML private Button map1Button;
    @FXML private Button map2Button;
    @FXML private Button blueButton;
    @FXML private Button yellowButton;
    @FXML private Button redButton;
    @FXML private FontIcon yellowCheck;
    @FXML private FontIcon blueCheck;
    @FXML private FontIcon redCheck;
    @FXML private Button selectMapButton;
    @FXML private ComboBox<Integer> cannonBox;
    @FXML private ComboBox<Integer> obstacleBox;
    @FXML private Button randomSettings;

    public void startRandomized(ActionEvent event)
    {
        GameSettings.gamemode = GameMode.RANDOMIZED;
        GameSettings.cannonCount = cannonBox.getValue();
        GameSettings.obstacleCount = obstacleBox.getValue();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Sounds.playClickSound();
        StartGame.startG(stage);
    }
    public void startOriginal(ActionEvent event)
    {
        GameSettings.gamemode = GameMode.ORIGINAL;
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Sounds.playClickSound();
        StartGame.startG(stage);
    }
    public void startMap1(ActionEvent event)
    {
        GameSettings.gamemode = GameMode.MAP1;
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Sounds.playClickSound();
        StartGame.startG(stage);
    }
    public void startMap2(ActionEvent event)
    {
        GameSettings.gamemode = GameMode.MAP2;
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Sounds.playClickSound();
        StartGame.startG(stage);
    }

    @FXML
    public void selectYellowSkin() {
        GameSettings.skin = Skins.YELLOW;
        Sounds.playClickSound();
        updateSkinSelection();
    }

    @FXML
    public void selectBlueSkin() {
        GameSettings.skin = Skins.BLUE;
        Sounds.playClickSound();
        updateSkinSelection();
    }

    @FXML
    public void selectRedSkin() {
        GameSettings.skin = Skins.RED;
        Sounds.playClickSound();
        updateSkinSelection();
    }

    @FXML
    public void showModeSelection() {
        Sounds.playClickSound();

        yellowCheck.setVisible(false);
        blueCheck.setVisible(false);
        redCheck.setVisible(false);

        startButton.setVisible(false);
        startButton.setManaged(false);

        yellowButton.setManaged(true);

        blueButton.setManaged(true);

        redButton.setManaged(true);

        randomButton.setVisible(false);
        randomButton.setManaged(false);

        randomSettings.setManaged(true);
        randomSettings.setVisible(true);

        originalButton.setVisible(true);
        originalButton.setManaged(true);

        map1Button.setVisible(false);
        map1Button.setManaged(false);

        map2Button.setVisible(false);
        map2Button.setManaged(false);

        selectMapButton.setVisible(true);
        selectMapButton.setManaged(true);

        backToMainMenuButton.setVisible(true);
        backToMainMenuButton.setManaged(true);

        backToModeSelectionButton.setVisible(false);
        backToModeSelectionButton.setManaged(false);

        cannonBox.setVisible(false);
        cannonBox.setManaged(false);
        obstacleBox.setVisible(false);
        obstacleBox.setManaged(false);
        cannonHbox.setVisible(false);
        cannonHbox.setManaged(false);
        obstacleHbox.setVisible(false);
        obstacleHbox.setManaged(false);

        updateSkinSelection();
    }
    @FXML
    public void showMainMenu() {
        Sounds.playClickSound();
        startButton.setVisible(true);
        startButton.setManaged(true);

        yellowButton.setManaged(true);
        blueButton.setManaged(true);
        redButton.setManaged(true);

        randomButton.setVisible(false);
        randomButton.setManaged(false);

        randomSettings.setManaged(false);
        randomSettings.setVisible(false);

        originalButton.setVisible(false);
        originalButton.setManaged(false);

        map1Button.setVisible(false);
        map1Button.setManaged(false);

        map2Button.setVisible(false);
        map2Button.setManaged(false);

        backToMainMenuButton.setVisible(false);
        backToMainMenuButton.setManaged(false);

        backToModeSelectionButton.setVisible(false);
        backToModeSelectionButton.setManaged(false);

        selectMapButton.setVisible(false);
        selectMapButton.setManaged(false);

        cannonBox.setVisible(false);
        cannonBox.setManaged(false);
        obstacleBox.setVisible(false);
        obstacleBox.setManaged(false);
        cannonHbox.setVisible(false);
        cannonHbox.setManaged(false);
        obstacleHbox.setVisible(false);
        obstacleHbox.setManaged(false);

        updateSkinSelection();
    }
    @FXML
    public void showMapSelector()
    {
        Sounds.playClickSound();
        startButton.setVisible(false);
        startButton.setManaged(false);

        yellowButton.setManaged(true);
        blueButton.setManaged(true);
        redButton.setManaged(true);

        randomButton.setVisible(false);
        randomButton.setManaged(false);

        randomSettings.setManaged(false);
        randomSettings.setVisible(false);

        originalButton.setVisible(false);
        originalButton.setManaged(false);

        map1Button.setVisible(true);
        map1Button.setManaged(true);

        map2Button.setVisible(true);
        map2Button.setManaged(true);

        backToMainMenuButton.setVisible(false);
        backToMainMenuButton.setManaged(false);

        backToModeSelectionButton.setVisible(true);
        backToModeSelectionButton.setManaged(true);

        selectMapButton.setVisible(false);
        selectMapButton.setManaged(false);

        cannonBox.setVisible(false);
        cannonBox.setManaged(false);
        obstacleBox.setVisible(false);
        obstacleBox.setManaged(false);
        cannonHbox.setVisible(false);
        cannonHbox.setManaged(false);
        obstacleHbox.setVisible(false);
        obstacleHbox.setManaged(false);

        updateSkinSelection();
    }

    @FXML
    public void showRandomSettings() {
        Sounds.playClickSound();

        randomButton.setVisible(true);
        randomButton.setManaged(true);

        randomSettings.setManaged(false);
        randomSettings.setVisible(false);

        originalButton.setVisible(false);
        originalButton.setManaged(false);

        selectMapButton.setVisible(false);
        selectMapButton.setManaged(false);

        cannonBox.setVisible(true);
        cannonBox.setManaged(true);

        obstacleBox.setVisible(true);
        obstacleBox.setManaged(true);

        cannonHbox.setVisible(true);
        cannonHbox.setManaged(true);

        obstacleHbox.setVisible(true);
        obstacleHbox.setManaged(true);

        backToModeSelectionButton.setVisible(true);
        backToModeSelectionButton.setManaged(true);

        backToMainMenuButton.setVisible(false);
        backToMainMenuButton.setManaged(false);

        updateSkinSelection();
    }

    @FXML
    public void initialize() {
        cannonBox.getItems().addAll(0, 1, 3, 5);
        cannonBox.setValue(3);

        obstacleBox.getItems().addAll(0, 10, 20,30);
        obstacleBox.setValue(10);

        updateSkinSelection();
    }
    private void updateSkinSelection() {
        yellowCheck.setVisible(GameSettings.skin == Skins.YELLOW);
        blueCheck.setVisible(GameSettings.skin == Skins.BLUE);
        redCheck.setVisible(GameSettings.skin == Skins.RED);
    }
}
