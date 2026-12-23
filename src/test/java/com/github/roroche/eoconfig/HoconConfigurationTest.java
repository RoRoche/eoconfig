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

import com.github.roroche.eoconfig.matchers.HasConfiguration;
import com.github.roroche.eoconfig.matchers.HasProperty;
import com.github.roroche.eoconfig.matchers.IsEmptyProperties;
import com.github.roroche.eoconfig.matchers.ThrowsException;
import com.typesafe.config.ConfigException;
import com.typesafe.config.ConfigFactory;
import java.util.Properties;
import org.hamcrest.MatcherAssert;
import org.hamcrest.core.IsEqual;
import org.hamcrest.core.StringContains;
import org.junit.jupiter.api.Test;

/**
 * Test case for {@link HoconConfiguration}.
 *
 * @since 0.0.1
 */
@SuppressWarnings("allpublic")
final class HoconConfigurationTest {

    @Test
    void isFromHoconFromStringOk() {
        MatcherAssert.assertThat(
            "A Configuration from HOCON string contains value for key",
            new HoconConfiguration(
                "key.test = value.test"
            ),
            new HasConfiguration(
                new HasProperty("key.test", "value.test")
            )
        );
    }

    @Test
    void isFromHoconFromFileOk() {
        MatcherAssert.assertThat(
            "A Configuration from HOCON file contains value for key",
            new HoconConfiguration(
                ConfigFactory.parseResources("config/application-test.conf").resolve()
            ),
            new HasConfiguration(
                new HasProperty("app.kafka.application-id", "test-app")
            )
        );
    }

    @Test
    void isEmpty() {
        MatcherAssert.assertThat(
            "A HoconConfiguration can be created from empty Properties",
            new HoconConfiguration(
                ConfigFactory.parseResources("config/empty-application-test.conf").resolve()
            ),
            new HasConfiguration(
                new IsEmptyProperties()
            )
        );
    }

    @Test
    void doesNotExist() {
        MatcherAssert.assertThat(
            "A HoconConfiguration throws exception if file not found",
            new HoconConfiguration(
                ConfigFactory.parseResources("config/non-existing-file.conf").resolve()
            ),
            new HasConfiguration(
                new IsEmptyProperties()
            )
        );
    }

    @Test
    void throwsWhenContentIsInvalid() {
        MatcherAssert.assertThat(
            "A HoconConfiguration throws exception if content is invalid",
            () -> new HoconConfiguration(
                ConfigFactory.parseResources("config/invalid-application-test.conf").resolve()
            ),
            new ThrowsException(
                ConfigException.class,
                new StringContains("expecting a close parentheses ')' here, not: end of file")
            )
        );
    }

    @Test
    void exposesContentSourceLabel() {
        MatcherAssert.assertThat(
            "A hocon configuration from content should expose source label",
            new HoconConfiguration("app.name = test").source(),
            new IsEqual<>("HOCON content")
        );
    }

    @Test
    void exposesConfigSourceLabel() {
        MatcherAssert.assertThat(
            "A hocon configuration from config should expose source label",
            new HoconConfiguration(
                ConfigFactory.parseString("app.name = test").resolve()
            ).source(),
            new IsEqual<>("HOCON configuration")
        );
    }

    @Test
    void exposesDefaultSourceLabelWhenWrappingConfiguration() {
        MatcherAssert.assertThat(
            "A wrapped hocon configuration should expose source label",
            new HoconConfiguration(
                new ConfigurationOf(Properties::new)
            ).source(),
            new IsEqual<>("Hocon configuration")
        );
    }
}
