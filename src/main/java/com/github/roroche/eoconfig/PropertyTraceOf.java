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

import java.util.List;

/**
 * Simple {@link PropertyTrace} implementation.
 *
 * @since 0.0.6
 */
public final class PropertyTraceOf implements PropertyTrace {

    /**
     * Property key.
     */
    private final String property;

    /**
     * Effective origin.
     */
    private final PropertyOrigin winner;

    /**
     * Overridden origins.
     */
    private final List<PropertyOrigin> replaced;

    /**
     * Primary constructor.
     *
     * @param property Property key
     * @param winner Effective origin
     * @param replaced Overridden origins
     */
    public PropertyTraceOf(
        final String property,
        final PropertyOrigin winner,
        final List<PropertyOrigin> replaced
    ) {
        this.property = property;
        this.winner = winner;
        this.replaced = new PropertyOrigins(replaced);
    }

    @Override
    public String key() {
        return this.property;
    }

    @Override
    public PropertyOrigin effective() {
        return this.winner;
    }

    @Override
    public List<PropertyOrigin> overridden() {
        return new PropertyOrigins(this.replaced);
    }
}
