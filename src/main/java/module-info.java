module com.train.java.Choochoo {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.train.java.Choochoo to javafx.fxml;
    exports com.train.java.Choochoo;
}
