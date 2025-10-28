import org.jetbrains.sbtidea.Keys.*

ThisBuild / intellijPluginName := "My Awesome Framework"
//update `since-build` in plugin.xml if there are binary incompatible changes after update
ThisBuild / intellijBuild := "252.26830.84"
ThisBuild / intellijPlatform := IntelliJPlatform.IdeaCommunity

lazy val bazelMonorepoBuddy =
  project.in(file("."))
    .enablePlugins(SbtIdeaPlugin)
    .settings(
      version := "0.0.1-SNAPSHOT",
      scalaVersion := "2.13.16",
      Compile / javacOptions ++= Seq("--release", "17"),
      Compile / scalacOptions ++= Seq("--release", "17"),
      patchPluginXml := pluginXmlOptions { xml =>
        xml.version = version.value
        xml.sinceBuild = (ThisBuild/ intellijBuild).value
      },
      intellijPlugins += "com.intellij.properties".toPlugin,
      intellijPlugins += "com.intellij.java".toPlugin,
      intellijPlugins += "org.intellij.scala".toPlugin,
      intellijPlugins += "org.jetbrains.bazel::stable".toPlugin,
      libraryDependencies ++= Seq(
        "com.eclipsesource.minimal-json" % "minimal-json" % "0.9.5"
      ),
      buildIntellijOptionsIndex := {
        // for some reason the project is unable to build an index
        streams.value.log.info("Skipping buildIntellijOptionsIndex.")
      },
      Compile / unmanagedResourceDirectories += baseDirectory.value / "resources",
      Test / unmanagedResourceDirectories += baseDirectory.value / "testResources",
    )
