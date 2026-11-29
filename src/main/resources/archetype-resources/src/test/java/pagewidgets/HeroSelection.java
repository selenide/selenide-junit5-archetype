package ${package}.pagewidgets;

import com.codeborne.selenide.*;

import static com.codeborne.selenide.Selenide.*;

public class HeroSelection {
  private final SelenideElement hero = $("#hero");
  public final SelenideElement summary = $("#hero-summary");

  public void select(String heroName) {
    hero.selectOption(heroName);
  }
}
