name := "nats-effect-metrics"

libraryDependencies ++= Seq(
  "com.evolutiongaming" %% "smetrics"               % "3.0.0",
  "com.evolutiongaming" %% "smetrics-prometheus-v1" % "3.0.0"  % Test,
  "org.typelevel"       %% "weaver-cats"            % "0.13.0" % Test
)
