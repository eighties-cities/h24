ThisBuild / organization := "eighties"
ThisBuild / version := "1.0-SNAPSHOT"
ThisBuild / scalaVersion := "3.9.0"

val monocleVersion = "3.3.0"
val geotoolsVersion = "24.0"
val breezeVersion = "2.0"

lazy val generation =
  Project(id = "generation", base = file("generation")) settings(
    resolvers ++= Seq(
      "osgeo" at "https://repo.osgeo.org/repository/release/",
      "geosolutions" at "https://maven.geo-solutions.it/",
      "geotoolkit" at "https://maven.geotoolkit.org/",
      "Boundless" at "https://repo.boundlessgeo.com/main",
      "Altassian" at "https://maven.artifacts.atlassian.com/",
      "jitpack" at "https://jitpack.io",
    ),
  libraryDependencies ++= Seq (
    "org.mapdb" % "mapdb" % "3.1.0",
    "com.github.scopt" %% "scopt" % "4.0.1",
    "dev.optics"  %%  "monocle-core"    % monocleVersion,
    "dev.optics"  %%  "monocle-macro"   % monocleVersion,
    "org.geotools" % "gt-referencing" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-shapefile" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-epsg-wkt" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-cql" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-geotiff" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-image" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-coverage" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-geojson" % geotoolsVersion exclude("javax.media", "jai_core"),
    "org.geotools" % "gt-geopkg" % geotoolsVersion exclude("javax.media", "jai_core"),
    "com.github.tototoshi" %% "scala-csv" % "1.4.1",
    "org.apache.commons" % "commons-compress" % "1.28.0",
    "org.apache.commons" % "commons-math3" % "3.6.1",
    "org.tukaani" % "xz" % "1.12",
    "com.github.pathikrit" %% "better-files" % "3.9.2",
    "org.scalaz" %% "scalaz-core" % "7.3.9",
    "org.scalanlp" %% "breeze" % breezeVersion,
    "org.scalanlp" %% "breeze-natives" % breezeVersion,
    "org.typelevel"  %% "squants"  % "1.8.3",
    "joda-time" % "joda-time" % "2.15.1",
    "io.suzaku" %% "boopickle" % "1.5.0",

    "javax.media" % "jai-core" % "1.1.3", // from "https://github.com/jai-imageio/jai-imageio-core/releases/download/jai-imageio-core-1.4.0/jai-imageio-core-1.4.0.jar", //https://repo.osgeo.org/repository/release/javax/media/jai_core/1.1.3/jai_core-1.1.3.jar",
    "javax.media" % "jai_codec" % "1.1.3",
    "javax.media" % "jai_imageio" % "1.1",
    "org.apache.poi" % "poi-ooxml"  % "4.1.1",
    "javax.media" % "jai-core" % "1.1.3", // from "https://github.com/jai-imageio/jai-imageio-core/releases/download/jai-imageio-core-1.4.0/jai-imageio-core-1.4.0.jar", //https://repo.osgeo.org/repository/release/javax/media/jai_core/1.1.3/jai_core-1.1.3.jar",
    "javax.media" % "jai_codec" % "1.1.3",
    "javax.media" % "jai_imageio" % "1.1",
    "org.apache.poi" % "poi-ooxml"  % "4.1.1"),
  excludeDependencies += ExclusionRule("org.typelevel", "cats-kernel_2.13")) dependsOn(types, store)

lazy val store =
  Project(id = "store", base = file("store")) settings(
    libraryDependencies ++= Seq ("org.mapdb" % "mapdb" % "3.1.0")
  ) dependsOn(types)

lazy val types = Project(id = "types", base = file("types"))