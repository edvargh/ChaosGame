module edu.ntnu.idatt2003.mappevurderingprog2 {
  requires javafx.controls;
  requires javafx.fxml;


  opens edu.ntnu.idatt2003.mappevurderingprog2 to javafx.fxml;
  exports edu.ntnu.idatt2003.mappevurderingprog2;
}