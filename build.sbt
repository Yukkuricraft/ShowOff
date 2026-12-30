ThisBuild / scalaVersion := "3.9.0"

lazy val root = (project in file("."))
  .settings(
    name := "ShowOff",
    organization := "net.lunapixu",
    version := "0.6.0-SNAPSHOT",
    versionScheme := Some("early-semver"),
    crossPaths := false
  )

libraryDependencies += "io.papermc.paper" % "paper-api" % "1.21.4-R0.1-SNAPSHOT" % Provided
libraryDependencies += "com.discordsrv" % "discordsrv" % "1.30.1" % Provided
libraryDependencies += "net.lunapixu" % "LuneCore" % "0.3.0" % Provided

resolvers += Resolver.sonatypeCentralSnapshots
resolvers += "jitpack" at "https://jitpack.io"
resolvers += "papermc" at "https://repo.papermc.io/repository/maven-public"
resolvers += "discordsrv" at "https://nexus.scarsz.me/content/groups/public/"