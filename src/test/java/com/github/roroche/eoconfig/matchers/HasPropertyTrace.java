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
package com.github.roroche.eoconfig.matchers;

import com.github.roroche.eoconfig.PropertyOrigin;
import com.github.roroche.eoconfig.PropertyTrace;
import java.util.List;
import org.cactoos.iterable.Mapped;
import org.cactoos.list.ListOf;
import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;
import org.hamcrest.core.IsEqual;

/**
 * A matcher for {@link PropertyTrace}.
 *
 * @since 0.0.5
 */
public final class HasPropertyTrace extends TypeSafeMatcher<PropertyTrace> {

    /**
     * Expected key.
     */
    private final String key;

    /**
     * Expected effective origin.
     */
    private final PropertyOrigin effective;

    /**
     * Expected overridden origins.
     */
    private final List<PropertyOrigin> overridden;

    /**
     * Primary constructor.
     *
     * @param key Expected key
     * @param effective Expected effective origin
     * @param overridden Expected overridden origins
     */
    public HasPropertyTrace(
        final String key,
        final PropertyOrigin effective,
        final List<PropertyOrigin> overridden
    ) {
        this.key = key;
        this.effective = effective;
        this.overridden = overridden;
    }

    @Override
    public boolean matchesSafely(final PropertyTrace item) {
        return new IsEqual<>(this.key).matches(item.key())
            && new IsEqual<>(this.effective.source()).matches(item.effective().source())
            && new IsEqual<>(this.effective.value()).matches(item.effective().value())
            && new IsEqual<>(
                new ListOf<>(
                    new Mapped<>(
                        (final PropertyOrigin origin) ->
                            "%s=%s".formatted(origin.source(), origin.value()),
                        this.overridden
                    )
                )
            ).matches(
                new ListOf<>(
                    new Mapped<>(
                        (final PropertyOrigin origin) ->
                            "%s=%s".formatted(origin.source(), origin.value()),
                        item.overridden()
                    )
                )
            );
    }

    @Override
    public void describeTo(final Description description) {
        description.appendText("trace for key ").appendValue(this.key);
    }
}
