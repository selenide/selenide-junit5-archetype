# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

A Maven archetype (`org.selenide:selenide-junit5-archetype`, packaging `maven-archetype`) that generates a starter Selenide + JUnit 5 UI-test project. The repo has no Java code of its own: everything under `src/main/resources/archetype-resources/` is a **template** copied into the generated project, not code compiled by this build.

## Commands

- `mvn package` — build the archetype jar (this is what CI runs, on JDK 17).
- `mvn clean install -Dgpg.skip` — install locally. Always include `clean`: template files deleted from `archetype-resources/` otherwise survive in `target/` and still end up in generated projects. Plain `mvn install`/`mvn deploy` run `maven-gpg-plugin` in the `verify` phase and need a GPG key; `deploy` to Maven Central (OSSRH) also needs `settings.xml` credentials.
- There are no archetype integration tests (`src/test/resources/projects` does not exist), so the build never generates a project. To check a template change, install locally and generate into a scratch directory, then build it:
  ```
  mvn clean install -Dgpg.skip
  cd <scratch dir>
  mvn archetype:generate -B -DarchetypeCatalog=local \
    -DarchetypeGroupId=org.selenide -DarchetypeArtifactId=selenide-junit5-archetype -DarchetypeVersion=<version from pom.xml> \
    -DgroupId=com.example -DartifactId=ui-tests
  cd ui-tests && mvn test-compile
  ```
  (`mvn test -Dselenide.headless=true` in the generated project runs the sample `DropdownTest` in Chrome against https://selenide.org/test-page/.)

## How the template works

- `src/main/resources/META-INF/maven/archetype-metadata.xml` is the archetype descriptor. It declares the `requiredProperties` (currently `selenide_version` and `java_version`, both with defaults) and the `fileSets` that get copied.
- All fileSets are `filtered="true"`, so files are processed by Velocity: `${groupId}`, `${artifactId}`, `${version}`, `${package}` and any declared required property are substituted. Any new `${...}` placeholder used in a template file must be declared as a `requiredProperty` (with a `defaultValue` if users shouldn't be prompted), otherwise it is left unresolved in the generated project. Literal `$`/`#` in templates may need Velocity escaping.
- The `src/test/java` fileSet is `packaged="true"`: files there are placed under the user's `package` directory, and Java sources start with `package $package;` / `import ${package}...`.
- `archetype-resources/pom.xml` is the generated project's pom. Default Selenide settings (browser, timeout, etc.) are passed as surefire `systemPropertyVariables`; users override them with `-Dselenide.*` on the command line (see README).

## Versioning notes

- The archetype's own version is in the root `pom.xml`; dependency versions for generated projects are in `archetype-resources/pom.xml`; the default Selenide version is in `archetype-metadata.xml` (and is also quoted in `README.md` examples — keep them in sync when bumping).
- Dependabot PRs are auto-merged by CI (minor updates, rebase) after the build passes.
