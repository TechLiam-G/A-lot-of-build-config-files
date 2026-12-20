ThisBuild / scalaVersion := "3.3.3"
ThisBuild / organization := "com.example"

lazy val root = (project in file("."))
  .settings(
    name := "my-own-app",
    version := "0.1.0"
  )