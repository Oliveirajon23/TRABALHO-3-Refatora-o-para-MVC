module Trabalho_2 {
    requires javafx.controls;

    exports com.jonathan;

    opens com.jonathan.model to javafx.base;
}