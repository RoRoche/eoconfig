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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.cactoos.Scalar;
import org.cactoos.map.MapEntry;
import org.cactoos.scalar.Unchecked;

/**
 * Resolved configuration layers for diagnostics.
 *
 * @since 0.0.5
 */
final class ConfigurationLayers implements Scalar<List<Map.Entry<String, Properties>>> {

    /**
     * Configuration to flatten.
     */
    private final Configuration conf;

    /**
     * Primary constructor.
     *
     * @param conf Configuration to flatten
     */
    ConfigurationLayers(final Configuration conf) {
        this.conf = conf;
    }

    @Override
    public List<Map.Entry<String, Properties>> value() {
        final List<Map.Entry<String, Properties>> layers = new ArrayList<>(1);
        if (this.conf instanceof CompositeConfiguration composite) {
            layers.addAll(
                new Unchecked<>(
                    new ConfigurationLayers(composite.base())
                ).value()
            );
            layers.addAll(
                new Unchecked<>(
                    new ConfigurationLayers(composite.override())
                ).value()
            );
        } else {
            final String source;
            if (this.conf instanceof SourcedConfiguration sourced) {
                source = sourced.source();
            } else {
                source = this.conf.getClass().getSimpleName();
            }
            layers.add(
                new MapEntry<>(
                    source,
                    this.conf.properties()
                )
            );
        }
        return layers;
    }
}
