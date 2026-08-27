# Setup

This project pins its toolchain (Java and Gradle) with [mise](https://mise.jdx.dev/). Install mise, then from this
directory run:

```shell
mise trust
mise install
```

Tasks are run through [Task](https://taskfile.dev), which is also pinned in `.mise.toml` and installed by the
command above.

# Running the Tests

```shell
task test
```

# Building the Project

```shell
task build
```

# Checking Code Formatting

```shell
task lint
```
