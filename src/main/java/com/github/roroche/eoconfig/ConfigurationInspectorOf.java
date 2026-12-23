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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.cactoos.map.MapEntry;

/**
 * Default {@link ConfigurationInspector} implementation.
 *
 * @since 0.0.6
 */
public final class ConfigurationInspectorOf implements ConfigurationInspector {

    /**
     * Configuration to inspect.
     */
    private final Configuration conf;

    /**
     * Primary constructor.
     *
     * @param conf Configuration to inspect
     */
    public ConfigurationInspectorOf(final Configuration conf) {
        this.conf = conf;
    }

    @Override
    public PropertyTrace trace(final String key) {
        final List<Map.Entry<String, Properties>> lays = this.layers(this.conf);
        final List<PropertyOrigin> origins = new ArrayList<>(lays.size());
        for (final Map.Entry<String, Properties> layer : lays) {
            if (layer.getValue().containsKey(key)) {
                origins.add(
                    new PropertyOriginOf(
                        layer.getKey(),
                        layer.getValue().getProperty(key)
                    )
                );
            }
        }
        if (origins.isEmpty()) {
            throw new IllegalArgumentException(
                String.format("Property '%s' was not found", key)
            );
        }
        final List<PropertyOrigin> overridden = new ArrayList<>(
            origins.subList(0, origins.size() - 1)
        );
        Collections.reverse(overridden);
        return new PropertyTraceOf(
            key,
            origins.get(origins.size() - 1),
            overridden
        );
    }

    @Override
    public Map<String, PropertyTrace> traces() {
        final Set<String> keys = new LinkedHashSet<>();
        for (final Map.Entry<String, Properties> layer : this.layers(this.conf)) {
            keys.addAll(layer.getValue().stringPropertyNames());
        }
        final Map<String, PropertyTrace> traces = new LinkedHashMap<>();
        for (final String key : keys) {
            traces.put(key, this.trace(key));
        }
        return traces;
    }

    List<Map.Entry<String, Properties>> layers(final Configuration inspected) {
        final List<Map.Entry<String, Properties>> layers = new ArrayList<>(1);
        if (inspected instanceof CompositeConfiguration composite) {
            layers.addAll(this.layers(composite.base()));
            layers.addAll(this.layers(composite.override()));
        } else {
            final String source;
            if (inspected instanceof SourcedConfiguration sourced) {
                source = sourced.source();
            } else {
                source = inspected.getClass().getSimpleName();
            }
            layers.add(
                new MapEntry<>(
                    source,
                    inspected.properties()
                )
            );
        }
        return layers;
    }
}
