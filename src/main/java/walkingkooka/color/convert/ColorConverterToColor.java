/*
 * Copyright 2020 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.color.convert;

import walkingkooka.Cast;
import walkingkooka.Either;
import walkingkooka.color.Color;
import walkingkooka.color.HasColor;
import walkingkooka.color.HasWebColorName;
import walkingkooka.color.IndexedColor;
import walkingkooka.color.NamedColor;
import walkingkooka.convert.Converter;
import walkingkooka.convert.ShortCircuitingConverter;

import java.util.Locale;

/**
 * A {@link Converter} that converts a {@link Color}, {@link walkingkooka.color.WebColorName} but not a {@link String} such as
 * <pre>#123456</pre> to another {@link Color}.
 */
final class ColorConverterToColor<C extends ColorConverterContext> extends ColorConverter<C>
    implements ShortCircuitingConverter<C> {

    /**
     * Type safe singleton getter.
     */
    static <C extends ColorConverterContext> ColorConverterToColor<C> instance() {
        return Cast.to(INSTANCE);
    }

    /**
     * Singleton
     */
    private final static ColorConverterToColor INSTANCE = new ColorConverterToColor<>();

    /**
     * Private ctor use {@link #INSTANCE}.
     */
    private ColorConverterToColor() {
        super();
    }

    @Override
    public boolean canConvert(final Object value,
                              final Class<?> type,
                              final C context) {
        return Color.isColorClass(type) &&
            value instanceof HasColor;
    }

    @Override
    public <T> Either<T, String> doConvert(final Object value,
                                           final Class<T> type,
                                           final C context) {
        final Color color = ((HasColor) value)
            .color();
        final Color result;

        if (Color.isRgbColorClass(type)) {
            result = color.toRgb();
        } else {
            if (Color.isHslColorClass(type)) {
                result = color.toHsl();
            } else {
                if (Color.isHsvColorClass(type)) {
                    result = color.toHsv();
                } else {
                    if (IndexedColor.class == type) {
                        result = value instanceof IndexedColor ?
                            color :
                            null;
                    } else {
                        if (NamedColor.class == type) {
                            result = toNamedColor(
                                value,
                                color,
                                context
                            );
                        } else {
                            // any Color subclass to Color.class gives color
                            if (type == Color.class) {
                                result = color;
                            } else {
                                result = null;
                            }
                        }
                    }
                }
            }
        }

        return null != result ?
            this.successfulConversion(
                result,
                type
            ) :
            this.failConversion(
                result,
                type
            );
    }

    private static NamedColor toNamedColor(final Object value,
                                           final Color color,
                                           final ColorConverterContext context) {
        if (value instanceof NamedColor) {
            return (NamedColor) value;
        }

        // Preserve an explicit name when several names share the same RGB, e.g. aqua and cyan.
        final HasWebColorName source = value instanceof HasWebColorName ?
            (HasWebColorName) value :
            color;

        return source.webColorName()
            .map(name -> context.namedColor(name.value().toUpperCase(Locale.ROOT)))
            .orElse(null);
    }

    // Object...........................................................................................................

    @Override
    public String toString() {
        return "to Color";
    }
}
