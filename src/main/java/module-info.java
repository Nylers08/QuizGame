module nylers.quizgame {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
//    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires static lombok;
    requires org.yaml.snakeyaml;
    requires javafx.media;


    exports nylers.quizgame;

    exports nylers.quizgame.app;
    opens nylers.quizgame.app to javafx.fxml;

    exports nylers.quizgame.controllers;
    opens nylers.quizgame.controllers to javafx.fxml;
}