module org.example.thesiswork {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires java.desktop;
    requires javafx.media;
    requires org.kordamp.ikonli.fontawesome5;
    requires java.prefs;

    opens org.example.thesiswork to javafx.fxml;
    exports org.example.thesiswork;
    exports org.example.thesiswork.ui;
    opens org.example.thesiswork.ui to javafx.fxml;
    exports org.example.thesiswork.game;
    opens org.example.thesiswork.game to javafx.fxml;
    exports org.example.thesiswork.util;
    opens org.example.thesiswork.util to javafx.fxml;
    exports org.example.thesiswork.game.snake;
    opens org.example.thesiswork.game.snake to javafx.fxml;
    exports org.example.thesiswork.game.GameLoop;
    opens org.example.thesiswork.game.GameLoop to javafx.fxml;
    exports org.example.thesiswork.game.Items;
    opens org.example.thesiswork.game.Items to javafx.fxml;
}