# eoconfig

Lightweight, immutable and composable configuration library for Java.

`eoconfig` helps you read and compose configuration in a clean and testable way.

[![Build Status](https://github.com/RoRoche/eoconfig/actions/workflows/build-java.yml/badge.svg)](https://github.com/RoRoche/eoconfig/actions)
[![Python CI](https://github.com/RoRoche/eoconfig/actions/workflows/python.yml/badge.svg)](https://github.com/RoRoche/eoconfig/actions/workflows/python.yml)
![Nodes.js CI](https://github.com/RoRoche/eoconfig/actions/workflows/build-npm.yml/badge.svg)

![EO principles respected here](https://www.elegantobjects.org/badge.svg)
[![DevOps By Rultor.com](https://www.rultor.com/b/RoRoche/eoconfig)](https://www.rultor.com/p/RoRoche/eoconfig)
![We recommend IntelliJ IDEA](https://www.elegantobjects.org/intellij-idea.svg)

[![PDD status](https://www.0pdd.com/svg?name=RoRoche/eoconfig)](https://www.0pdd.com/p?name=RoRoche/eoconfig)

[![codecov](https://codecov.io/github/RoRoche/eoconfig/graph/badge.svg?branch=main)](https://app.codecov.io/github/RoRoche/eoconfig)
[![Mutation testing badge](https://img.shields.io/endpoint?style=flat&url=https%3A%2F%2Fbadge-api.stryker-mutator.io%2Fgithub.com%2FRoRoche%2Feoconfig%2Fmain)](https://dashboard.stryker-mutator.io/reports/github.com/RoRoche/eoconfig/main)

[![Hits-of-Code](https://hitsofcode.com/github/RoRoche/eoconfig?branch=main)](https://hitsofcode.com/github/RoRoche/eoconfig/view?branch=main)

[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=bugs)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Duplicated Lines (%)](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Lines of Code](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Technical Debt](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)
[![Vulnerabilities](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eoconfig&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=RoRoche_eoconfig)

![nullfree status](https://youshallnotpass.dev/nullfree/RoRoche/eoconfig)
![staticfree status](https://youshallnotpass.dev/staticfree/RoRoche/eoconfig)
![allfinal status](https://youshallnotpass.dev/allfinal/RoRoche/eoconfig)
![allpublic status](https://youshallnotpass.dev/allpublic/RoRoche/eoconfig)
![setterfree status](https://youshallnotpass.dev/setterfree/RoRoche/eoconfig)
![nomultiplereturn status](https://youshallnotpass.dev/nomultiplereturn/RoRoche/eoconfig)

[![Maven Central](https://img.shields.io/maven-central/v/com.github.roroche/eoconfig.svg?label=Maven%20Central)](https://search.maven.org/artifact/com.github.roroche/eoconfig)
[![Javadoc](https://javadoc.io/badge2/com.github.roroche/eoconfig/javadoc.svg)](https://javadoc.io/doc/com.github.roroche/eoconfig)

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](https://github.com/RoRoche/eoconfig/blob/main/LICENSE)

## ✨ Features

- Immutable configuration objects
- Clear and discoverable API
- Type-safe accessors
- Composable configuration sources
- Easy unit testing

## 📥 Installation

Add the dependency to your project:

```xml
<dependency>
    <groupId>com.github.roroche</groupId>
    <artifactId>eoconfig</artifactId>
    <version>${latest.version}</version>
</dependency>
```

## 🚀 Usage

- [`Configuration`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/Configuration.html) is the main interface for accessing configuration values.
- [`ConfigurationOf`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/ConfigurationOf.html) is for creating `Configuration` instances from `Properties`.
- [`EnvironmentConfiguration`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/EnvironmentConfiguration.html) reads configuration from environment variables.
- [`FileConfiguration`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/FileConfiguration.html) reads configuration from a file.
- [`HoconConfiguration`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/HoconConfiguration.html) reads configuration from a HOCON file.
- [`MapConfiguration`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/EnvironmentConfiguration.html) reads configuration from a `Map`.
- [`OverlayConfiguration`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/OverlayConfiguration.html) composes two `Configuration` instances, giving precedence to the first one.
- [`YamlConfiguration`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/YamlConfiguration.html) reads configuration from a YAML file.
- [`ConfigurationInspectorOf`](https://javadoc.io/doc/com.github.roroche/eoconfig/latest/com/github/roroche/eoconfig/ConfigurationInspectorOf.html) traces effective property values and overridden origins across composed sources.

### Configuration Inspector (prod-ready examples)

Use the inspector to debug effective values in layered setups.

```java
Configuration cfg = new OverlayConfiguration(
    new OverlayConfiguration(
        new NamedConfiguration(
            "defaults.properties",
            new FileConfiguration("defaults.properties")
        ),
        new NamedConfiguration(
            "application.yaml",
            new YamlConfiguration("application.yml")
        )
    ),
    new NamedConfiguration(
        "Environment variables",
        new EnvironmentConfiguration("bootstrap.servers", "client.id")
    )
);

PropertyTrace trace = new ConfigurationInspectorOf(cfg).trace("bootstrap.servers");
```

`trace` gives:

- effective source and value (`trace.effective().source()`, `trace.effective().value()`)
- overridden sources in priority order (`trace.overridden()`)

Typical output in production troubleshooting:

```text
Configuration Inspector
bootstrap.servers=localhost:9092

Effective source: Environment variables
Overridden sources:
- kafka.prod:9092 in application.yaml
- localhost:29092 in defaults.properties
```

You can inspect all keys at once:

```java
Map<String, PropertyTrace> traces = new ConfigurationInspectorOf(cfg).traces();
```

## 🤝 Contributing

Contributions are welcome!

If you'd like to report a bug, suggest a feature, or submit a pull request, please read our
👉 **[Contributing Guide](CONTRIBUTING.md)**

It contains everything you need to know about:

- Development setup
- Coding standards
- Commit conventions
- Pull request process
- Quality requirements

Thank you for helping improve `eoconfig` 🚀

## ⭐ Star History

<a href="https://www.star-history.com/?repos=RoRoche%2Feoconfig&type=date&legend=top-left">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/chart?repos=RoRoche/eoconfig&type=date&theme=dark&legend=top-left&sealed_token=8q5jf5UxK836SbTbH28DK_5QuycZLiQl9QEoMZNRoghooVDS6r7I_V36D1CY_RFsWZsvnq4zXebG7GLM89s1EdiJcQiWIT3I2-OhHjwSqAyvzbwgz0nBkw" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/chart?repos=RoRoche/eoconfig&type=date&legend=top-left&sealed_token=8q5jf5UxK836SbTbH28DK_5QuycZLiQl9QEoMZNRoghooVDS6r7I_V36D1CY_RFsWZsvnq4zXebG7GLM89s1EdiJcQiWIT3I2-OhHjwSqAyvzbwgz0nBkw" />
   <img alt="Star History Chart" src="https://api.star-history.com/chart?repos=RoRoche/eoconfig&type=date&legend=top-left&sealed_token=8q5jf5UxK836SbTbH28DK_5QuycZLiQl9QEoMZNRoghooVDS6r7I_V36D1CY_RFsWZsvnq4zXebG7GLM89s1EdiJcQiWIT3I2-OhHjwSqAyvzbwgz0nBkw" />
 </picture>
</a>

## 📄 License

Distributed under the MIT License. See [LICENSE](LICENSE) for more information.
