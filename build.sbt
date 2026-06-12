ThisBuild / scalaVersion := "2.13.16"

lazy val root = (project in file("."))
  .enablePlugins(PlayScala)
  .settings(
    name := "corpus-dev-container-scala-play",
    libraryDependencies += guice
  )
