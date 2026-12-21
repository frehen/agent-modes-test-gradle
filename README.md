# agent-modes-test-gradle

A test repo for agent-modes (running OpenCode in sandboxes): a slim Spring Boot app (Flyway, JPA, a REST endpoint, a static page, Postgres in Testcontainers), built with Gradle, to try its sandbox modes and factory on, so real projects stay clean. [agent-modes-test-maven](https://github.com/frehen/agent-modes-test-maven) is the same app built with Maven.

**It may be reset at any time**: `main` is force-reset to the `baseline` tag, and issues, branches and PRs are deleted. Don't keep work here.

## Use

JDK 25 and Docker (the wrapper fetches Gradle).

```sh
./gradlew check        # compile and test; the tests start Postgres with Testcontainers
./gradlew bootTestRun  # the app with Postgres in a container, on http://localhost:8080
```

Turn on the commit hooks (`.githooks/`: `pre-commit` compiles the code and tests, `commit-msg` enforces Conventional Commits) once per clone:

```sh
git config core.hooksPath .githooks
```

## License

MIT
