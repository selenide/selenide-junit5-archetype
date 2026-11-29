package ${package}.pagewidgets;

import com.codeborne.selenide.*;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class TestPages {
  public final ElementsCollection links = $$("ul li a");

  public void openPage(String name) {
    links.findBy(text(name)).click();
  }
}
