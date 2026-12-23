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

import com.github.roroche.eoconfig.SourcedConfiguration;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;
import org.hamcrest.core.IsEqual;

/**
 * A matcher for {@link SourcedConfiguration} source labels.
 *
 * @since 0.0.5
 */
public final class HasSource extends TypeSafeMatcher<SourcedConfiguration> {

    /**
     * Delegate matcher on the source value.
     */
    private final Matcher<String> delegate;

    /**
     * Secondary constructor with an expected source label.
     *
     * @param source Expected source label
     */
    public HasSource(final String source) {
        this(new IsEqual<>(source));
    }

    /**
     * Primary constructor with a delegated matcher.
     *
     * @param delegate Delegate matcher for the source label
     */
    public HasSource(final Matcher<String> delegate) {
        this.delegate = delegate;
    }

    @Override
    public boolean matchesSafely(final SourcedConfiguration item) {
        return this.delegate.matches(item.source());
    }

    @Override
    public void describeTo(final Description description) {
        description.appendText("configuration source matching ");
        this.delegate.describeTo(description);
    }

    @Override
    public void describeMismatchSafely(
        final SourcedConfiguration item,
        final Description description
    ) {
        description.appendText("source ");
        this.delegate.describeMismatch(item.source(), description);
    }
}
