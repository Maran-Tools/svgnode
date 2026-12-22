# SvgNode project

A lightweight, optimized JavaFX node for rendering SVG paths at any size. Fully supports FXML, property binding, and CSS
styling.

| Light                                                                              | Dark                                                                             |
|------------------------------------------------------------------------------------|----------------------------------------------------------------------------------|
| ![Sampler light](https://github.com/Maran-Tools/svgnode/blob/demo/docs/light.webp) | ![Sampler dark](https://github.com/Maran-Tools/svgnode/blob/demo/docs/dark.webp) |

The SVG libraries:

| Library         | Light                                                                                                     | Dark                                                                                                    |
|-----------------|-----------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------|
| Material Design | ![Material Design light](https://github.com/Maran-Tools/svgnode/blob/demo/docs/materialdesign-light.webp) | ![Material Design dark](https://github.com/Maran-Tools/svgnode/blob/demo/docs/materialdesign-dark.webp) |
| Bootstrap       | ![Bootstrap light](https://github.com/Maran-Tools/svgnode/blob/demo/docs/bootstrap-light.webp)            | ![Bootstrap dark](https://github.com/Maran-Tools/svgnode/blob/demo/docs/bootstrap-dark.webp)            |
| Font Awesome    | ![Font Awesome light](https://github.com/Maran-Tools/svgnode/blob/demo/docs/fontawesome-light.webp)       | ![Font Awesome dark](https://github.com/Maran-Tools/svgnode/blob/demo/docs/fontawesome-dark.webp)       |

## Table of Contents

- [Features](#features)
- [Installation](#installation)
    - [Requirements](#requirements)
    - [Maven](#maven)
    - [Gradle](#gradle)
- [Usage](#usage)
    - [Java](#java)
    - [FXML](#fxml)
    - [CSS](#css)
    - [Use with SVG Libraries](#use-with-svg-libraries)
- [Sampler](#sampler)
- [API and Motivation](#api-and-motivation)

---

## Features

- 🎨 Render any SVG path as a JavaFX node
- 🔗 No dependencies - will use your provided JavaFX runtime
- ⚡ Optimized to be efficient and have a tiny footprint, so you can render 1000 `SvgNode` instances without any problem.
- 📐 Uniform rasterization with a single `size` property, relative to the font size with `em` in CSS
- 📄 FXML-compatible with attribute and constant-based usage
- 🎭 CSS-stylable via `.svg-node` and `.svg` style classes. By default, the SVG automatically adjusts its color based on
  the background - just like text

### With SVG Libraries

Will work fine with SVG Libraries (see usage [below](#use-with-svg-libraries)) such as:

- [SVG-MaterialDesign](https://github.com/Maran-Tools/svg-materialdesign)
- [SVG-Bootstrap](https://github.com/Maran-Tools/svg-bootstrap)
- [SVG-FontAwesome](https://github.com/Maran-Tools/svg-fontawesome)

## Installation

### Requirements

| Dependency | Version |
|------------|---------|
| Java       | 25+     |
| JavaFX     | 25+     |

### Maven

```xml
<dependency>
    <groupId>tools.maran</groupId>
    <artifactId>svgnode</artifactId>
    <version>2.1.1</version>
</dependency>
```

### Gradle

```groovy
implementation 'tools.maran:svgnode:2.1.1'
```

## Usage

### Java

```java
import javafx.scene.paint.Color;
import tools.maran.svgnode.SvgNode;

// Default size (24px)
SvgNode defaultIcon = new SvgNode("M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z");

// Icon with a size and color
SvgNode icon32 = new SvgNode("M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z", 32);
icon32.setColor(Color.RED);

// Binding
SvgNode dynamic = new SvgNode();
dynamic.pathProperty().bind(viewModel.iconPathProperty());
dynamic.sizeProperty().bind(slider.valueProperty());
```

### FXML

```xml
<?import tools.maran.svgnode.SvgNode?>

<SvgNode path="M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z" size="32" color="RED"/>
```

#### Use String or Enum constants from an Icon Class:

```xml
<?import tools.maran.svgnode.SvgNode?>
<?import mypackage.MyIcons?>

<SvgNode size="32" color="RED">
    <path>
        <MyIcons fx:constant="HOME"/>
    </path>
</SvgNode>
```

### CSS

Without a color, the SVG follows the text color of the theme. This is the same mechanism used by JavaFX too.
Colors set in code, like `setTextFill(..)` or `setBackground(..)`, are not followed. Again, same as in JavaFX.

```css
.svg-node {
    -fx-path: "M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z";
    -fx-size: 32;
    -fx-color: red;
}
```

`-fx-size` supports relative units like `em`, so the SVG scales with the font size, e.g. next to text:

```css
.svg-node {
    -fx-size: 1em;
}
```

### Use with SVG Libraries

`SvgNode` works with any library that provides SVGs as a path. Below are some examples where the SVGs are located in an
Enum.

```java
import tools.maran.svgnode.SvgNode;
import tools.maran.svg.bootstrap.Bootstrap;
import tools.maran.svg.fontawesome.FASolid;
import tools.maran.svg.materialdesign.MDIInterface;

SvgNode iconMDI = new SvgNode(MDIInterface.HOME.path());
SvgNode iconBootstrap = new SvgNode(Bootstrap.HOUSE.path());
SvgNode iconFA = new SvgNode(FASolid.HOME.path());
```

```xml
<?import tools.maran.svgnode.SvgNode?>
<?import tools.maran.svg.bootstrap.Bootstrap?>
<?import tools.maran.svg.fontawesome.FASolid?>
<?import tools.maran.svg.materialdesign.MDIInterface?>

<SvgNode>
    <path>
        <MDIInterface fx:constant="HOME"/>
    </path>
</SvgNode>
<SvgNode>
    <path>
        <Bootstrap fx:constant="HOUSE"/>
    </path>
</SvgNode>
<SvgNode>
    <path>
        <FASolid fx:constant="HOME"/>
    </path>
</SvgNode>
```

## Sampler

The sampler is in the tests and can be used to show examples and manually test the `SvgNode`.

Launch the class `tools.maran.svgnode.manual.Sampler` located in the tests.

There are two categories in the sampler.

### SvgNode sampler

Shows the functionality of `SvgNode`.

- Using an `SvgNode` as `Label` and `Button` graphic, showing the automatic color switching based on the text color
- Changing the path, color, and size of the `SvgNode`
- Animations with CSS transitions and a `Timeline`
- Font relative size with `-fx-size: 1em`

### SVG library explorer

Shows all SVGs in a grid from supported SVG libraries, ready to be explored.

Contains all SVG libraries mentioned [above](#with-svg-libraries).

## API and Motivation

### Motivation

For a long time, the most common way to show icons in JavaFX was done by using Icon fonts. This works, but is not
perfect, e.g. sometimes Icons are blurry or the size is not what I would expect. It is also tricky to get theming right,
especially when supporting the light and dark color scheme.

`SvgNode` aims to take that approach to a new level: Showing SVGs instead.

While there is the `SVGPath` in JavaFX that does the heavy lifting of parsing the SVG path, rendering it pixel perfect
is actually not that straightforward.
In fact, even in JavaFX the SVGs (e.g. arrow) that are used rely on some weird CSS and sizing to get that done right.
For example, the arrow in the TitledPane required a Region in a Region and a hardcoded padding.

I think we can do better, and `SvgNode` encapsulates all that logic for you. It is always pixel perfect, works with most
SVG libraries out there and can easily change the color.

### API

Details about the API naming and changelog.

#### Naming

For Web-Applications, there are many SVG libraries for all the different frameworks and SVG icon sets.
They all have the following in common:

- There is either an `icon=` property or you can use the SVG directly, like `<Home />`
- There is a `size` property (default is often 24)
- There is a `color` property

So what you have is usually this:

```html
<Home size={48} color="red"/>

<SvgIcon icon={home} size={48} color="red"/>
```

The API of `SvgNode` matches what is the de-facto standard for SVG libraries, in a way that is compatible with JavaFX.

#### Changelog

##### Version 2.1.1

This is a documentation release.

- Fix typos and mistakes in the README and Javadoc
- Update dependencies

##### Version 2.1.0

This is a feature release.

- As a graphic, the SVG takes the text color of more controls by default, like `CheckBox`, `RadioButton`, `Hyperlink`,
  `MenuItem`, `MenuButton`, `ComboBox`, `TitledPane`, `Tab`, `Tooltip` and controls inside a cell
- Setting `color` to `null` restores the default color of the stylesheet instead of making the SVG transparent.
  This also fixes the SVG becoming invisible when a CSS rule setting `-fx-color` no longer matches, e.g. on `:hover`
- Document the font relative size with `em` in CSS

##### Version 2.0.1

This is a minor release.

- Minor performance improvements for uniform SVGs
- Improve handling of null path
- Add GraalVM `reachability-metadata.json`

##### Version 2.0.0

This release contains breaking changes. See below.

- Made all properties CSS styleable. This is especially interesting together with CSS transitions.
- Renamed `svgColor` to `color`. This is a breaking change. See the naming above why this was done.
- Extend from `Region`. Initially, `SvgNode` extended from `Parent` but unfortunately the JavaFX API will be against
  you.
  You can't influence the layout bounds calculation, it simply is not public. JavaFX will then try to derive the layout
  bounds from the children, which is not what we want.
  This will lead to a wrong positioning in some cases where the SVG is more rectangular. It also results in a weird
  double layout, which is not the case with `Region`
    - Advantage: We can set a background and border. Performance is the same.

Example:

```text
+-------------------------------+
|            SvgNode            |
|             24x24             |
+-------------------------------+
|              SVG              |
|             24x12             |
+-------------------------------+
|            SvgNode            |
|             24x24             |
+-------------------------------+
```

Here, the layout bounds should be 24x24, but will be calculated as 24x12 because of the inner SVG.

The idea is that the `SvgNode` has always the same width and height and will adjust the inner SVG to be centered.
This works fine, but as soon as other nodes use the layout bounds for the calculation (which is done sometimes), it will
be wrong, not honoring the pref size.

##### Version 1.0.0

- Initial release
