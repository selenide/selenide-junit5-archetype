package $package;

import ${package}.pagewidgets.*;

import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.CollectionCondition.*;
import static com.codeborne.selenide.Selenide.*;

/**
 * Simple Selenide Test with PageObjects
 */
public class DropdownTest {
    @Test
    public void selectFavoriteHero() {
        // Arrange
        open("https://selenide.org/test-page/");
        TestPages testPages = new TestPages();
        testPages.links.shouldHave(sizeGreaterThan(1));
        testPages.openPage("Dropdown");

        // Act
        HeroSelection heroSelection = new HeroSelection();
        heroSelection.select("Ellen Ripley");

        // Assert
        heroSelection.summary.shouldHave(text("Your hero is: Ellen Ripley (id: ellen-ripley)"));
    }
}
