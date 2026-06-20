package com.jonathan;

import com.jonathan.controller.PessoaController;
import com.jonathan.view.PessoaView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        PessoaView view = new PessoaView();
        
        PessoaController controller = new PessoaController(view);

        primaryStage.setTitle("Cadastro de Pessoas - Arquitetura MVC");
        primaryStage.setScene(view.getScene());
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}