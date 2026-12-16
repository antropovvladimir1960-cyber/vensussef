Run gradle build
Starting a Gradle Daemon (subsequent builds will be faster)

> Configure project :
Fabric Loom: 1.14.10

Cannot remap modifiers because it does not exists in any of the targets [] or their parents.

/home/runner/work/vensussef/vensussef/VenusFree-1.21.11/src/main/java/ru/venusfree/client/VenusFreeClient.java:14: error: cannot find symbol
            long window = client.getWindow().getHandle();
                                            ^
> Task :compileJava
  symbol:   method getHandle()
  location: class Window

1 error
> Task :compileJava FAILED
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run-1797434088046.json


[Incubating] Problems report is available at: file:///home/runner/work/vensussef/vensussef/VenusFree-1.21.11/build/reports/problems/problems-report.html
1 actionable task: 1 executed
FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':compileJava'.
> Compilation failed; see the compiler output below.
  /home/runner/work/vensussef/vensussef/VenusFree-1.21.11/src/main/java/ru/venusfree/client/VenusFreeClient.java:14: error: cannot find symbol
              long window = client.getWindow().getHandle();
                                              ^
    symbol:   method getHandle()
    location: class Window
  1 error

* Try:
> Check your code and dependencies to fix the compilation error(s)
> Run with --scan to generate a Build Scan (powered by Develocity).

BUILD FAILED in 16s
Error: Process completed with exit code 1.
