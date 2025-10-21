# [DAGP#1574](https://github.com/autonomousapps/dependency-analysis-gradle-plugin/issues/1574)

### `gradlew buildHealth`

```
Advice for :feature
These transitive dependencies should be declared directly:
  api(libs.dagger)

Existing dependencies which should be modified to be as indicated:
  api(project(":lib")) (was implementation)
```

### `gradlew :feature:reason --id ":lib"`

```
------------------------------------------------------------
You asked about the dependency ':lib'.
You have been advised to change this dependency to 'api' from 'implementation'.
------------------------------------------------------------

[...]

Source: main
------------
* Exposes 1 class: com.example.lib.Lib (implies api).
```