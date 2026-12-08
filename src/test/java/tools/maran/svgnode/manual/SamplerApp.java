package tools.maran.svgnode.manual;

import java.util.List;

import javafx.application.Application;
import javafx.application.ColorScheme;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import tools.maran.shadfx.Palette;
import tools.maran.shadfx.Styles;
import tools.maran.shadfx.Theme;
import tools.maran.svgnode.SvgNode;

/// Manual test application for [SvgNode] and SVG libraries.
/// Provides a visual playground (sampler), styled by ShadFX or Modena in light or dark.
///
/// @author Marius Hanl
public class SamplerApp extends Application {

    public static void main() {
        launch();
    }

    @Override
    public void start(Stage stage) {
        Tab samplerTab = new Tab("SvgNode Sampler");
        samplerTab.setContent(new SvgNodeSampler().getView());
        samplerTab.setClosable(false);

        Tab explorerTab = new Tab("SVG Library Explorer");
        explorerTab.setContent(new SvgLibraryExplorer().getView());
        explorerTab.setClosable(false);

        TabPane tabPane = new TabPane();
        tabPane.getSelectionModel().selectedItemProperty().addListener(_ -> setTitle(stage, tabPane));
        tabPane.getTabs().setAll(samplerTab, explorerTab);

        BorderPane root = new BorderPane(tabPane);
        Scene scene = new Scene(root, 800, 600);
        root.setTop(themeBar(scene));
        stage.setScene(scene);
        stage.show();
    }

    /// Switches the scene between ShadFX, the default, and Modena.
    private static ToolBar themeBar(Scene scene) {
        ToggleButton shadFx = new ToggleButton("ShadFX");
        ToggleButton modena = new ToggleButton("Modena");
        ToggleGroup group = new ToggleGroup();
        group.getToggles().setAll(shadFx, modena);
        group.selectedToggleProperty().addListener((_, old, toggle) -> {
            if (toggle == null) {
                group.selectToggle(old);
                return;
            }
            List<String> stylesheets = toggle == shadFx ? Theme.of(Palette.of()).stylesheets() : List.of();
            scene.getStylesheets().setAll(stylesheets);
        });

        HBox themes = new HBox(shadFx, modena);
        themes.getStyleClass().add(Styles.BUTTON_GROUP);
        group.selectToggle(shadFx);
        return new ToolBar(new Label("Theme"), themes, colorSchemes(scene));
    }

    /// Switches the color scheme of the scene, initially the one of the OS.
    private static HBox colorSchemes(Scene scene) {
        ToggleButton light = new ToggleButton("Light");
        ToggleButton dark = new ToggleButton("Dark");
        ToggleGroup group = new ToggleGroup();
        group.getToggles().setAll(light, dark);
        group.selectToggle(scene.getPreferences().getColorScheme() == ColorScheme.DARK ? dark : light);
        group.selectedToggleProperty().addListener((_, old, toggle) -> {
            if (toggle == null) {
                group.selectToggle(old);
                return;
            }
            scene.getPreferences().setColorScheme(toggle == dark ? ColorScheme.DARK : ColorScheme.LIGHT);
        });

        HBox schemes = new HBox(light, dark);
        schemes.getStyleClass().add(Styles.BUTTON_GROUP);
        return schemes;
    }

    private void setTitle(Stage stage, TabPane tabPane) {
        stage.setTitle(tabPane.getSelectionModel().getSelectedItem().getText());
    }
}
