/*
 * MIT License
 *
 * Copyright (c) 2026 Romain Rochegude
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.github.roroche.eoconfig;

import com.github.roroche.eoconfig.matchers.HasKeys;
import com.github.roroche.eoconfig.matchers.HasPropertyTrace;
import com.github.roroche.eoconfig.matchers.ThrowsException;
import java.util.Properties;
import org.cactoos.list.ListOf;
import org.cactoos.map.MapEntry;
import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

/**
 * Test case for {@link ConfigurationInspectorOf}.
 *
 * @since 0.0.6
 */
@SuppressWarnings("allpublic")
final class ConfigurationInspectorOfTest {

    @Test
    void tracesOverriddenOrigins() {
        MatcherAssert.assertThat(
            "The trace should keep effective and overridden origins in order",
            new ConfigurationInspectorOf(
                new OverlayConfiguration(
                    new OverlayConfiguration(
                        new NamedConfiguration(
                            "defaults.properties",
                            new MapConfiguration(
                                new MapEntry<>("bootstrap.servers", "localhost:29092")
                            )
                        ),
                        new NamedConfiguration(
                            "application.yaml",
                            new MapConfiguration(
                                new MapEntry<>("bootstrap.servers", "kafka.prod:9092")
                            )
                        )
                    ),
                    new NamedConfiguration(
                        "Environment variables",
                        new MapConfiguration(
                            new MapEntry<>("bootstrap.servers", "localhost:9092")
                        )
                    )
                )
            ).trace("bootstrap.servers"),
            new HasPropertyTrace(
                "bootstrap.servers",
                new PropertyOriginOf("Environment variables", "localhost:9092"),
                new ListOf<>(
                    new PropertyOriginOf("application.yaml", "kafka.prod:9092"),
                    new PropertyOriginOf("defaults.properties", "localhost:29092")
                )
            )
        );
    }

    @Test
    void tracesAllKnownProperties() {
        MatcherAssert.assertThat(
            "Known properties should include both keys",
            new ConfigurationInspectorOf(
                new OverlayConfiguration(
                    new NamedConfiguration(
                        "defaults.properties",
                        new MapConfiguration(
                            new MapEntry<>("bootstrap.servers", "localhost:29092")
                        )
                    ),
                    new NamedConfiguration(
                        "Environment variables",
                        new MapConfiguration(
                            new MapEntry<>("bootstrap.servers", "localhost:9092"),
                            new MapEntry<>("client.id", "prod-client")
                        )
                    )
                )
            ).traces(),
            new HasKeys<>(new ListOf<>("bootstrap.servers", "client.id"))
        );
    }

    @Test
    void throwsWhenPropertyIsMissing() {
        MatcherAssert.assertThat(
            "Inspecting a missing property should fail explicitly",
            () -> new ConfigurationInspectorOf(
                new MapConfiguration(
                    new MapEntry<>("bootstrap.servers", "localhost:9092")
                )
            ).trace("missing.key"),
            new ThrowsException(
                IllegalArgumentException.class,
                "Property 'missing.key' was not found"
            )
        );
    }

    @Test
    void tracesDefaultSourceForUnsourcedConfigurations() {
        MatcherAssert.assertThat(
            "The inspector should fall back to class simple name",
            new ConfigurationInspectorOf(
                new ConfigurationOf(
                    () -> {
                        final Properties props = new Properties();
                        props.setProperty("bootstrap.servers", "localhost:9092");
                        return props;
                    }
                )
            ).trace("bootstrap.servers"),
            new HasPropertyTrace(
                "bootstrap.servers",
                new PropertyOriginOf("ConfigurationOf", "localhost:9092"),
                new ListOf<>()
            )
        );
    }
}
