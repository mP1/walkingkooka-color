/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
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

package walkingkooka.color;

import org.junit.jupiter.api.Test;
import walkingkooka.HasValueTesting;
import walkingkooka.HashCodeEqualsDefinedTesting2;
import walkingkooka.ToStringTesting;
import walkingkooka.reflect.ClassTesting2;
import walkingkooka.text.HasTextTesting;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallableTesting2;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshaller;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;

import static org.junit.jupiter.api.Assertions.assertSame;

public abstract class ColorTestCase<C extends Color> implements ClassTesting2<C>,
    HashCodeEqualsDefinedTesting2<C>,
    HasColorTesting,
    HasWebColorNameTesting,
    JsonNodeMarshallableTesting2<C, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<JsonNodeUnmarshaller<C, JsonNodeUnmarshallContext>, C, JsonNodeUnmarshallContext>,
    JsonNodeMarshallerUnmarshallerTesting<C, JsonNodeMarshallUnmarshallContext>,
    HasTextTesting,
    ToStringTesting,
    HasValueTesting {

    ColorTestCase() {
        super();
    }

    @Test
    public final void testIsColorClass() {
        this.checkEquals(
            Color.isColorClass(this.createColor().getClass()),
            true
        );
    }

    @Test
    public final void testIsHsl() {
        final C color = this.createColor();
        this.checkEquals(color instanceof HslColor,
            color.isHsl(),
            () -> "isHsl " + color);
    }

    @Test
    public final void testIsHsv() {
        final C color = this.createColor();
        this.checkEquals(color instanceof HsvColor,
            color.isHsv(),
            () -> "isHsv " + color);
    }

    @Test
    public final void testIsIndexed() {
        final C color = this.createColor();
        this.checkEquals(
            color instanceof IndexedColor,
            color.isIndexed(),
            () -> "isIndexed " + color
        );
    }

    @Test
    public final void testIsRgb() {
        final C color = this.createColor();
        this.checkEquals(color instanceof RgbColor,
            color.isRgb(),
            () -> "isRgb " + color);
    }

    final void withoutAlphaAndCheck(final C color) {
        this.withoutAlphaAndCheck(
            color,
            color
        );
    }

    final void withoutAlphaAndCheck(final C color,
                                    final Color expected) {
        final Color actual = color.withoutAlpha();
        if (color.equals(expected)) {
            assertSame(
                color,
                actual
            );
        } else {
            this.checkEquals(
                expected,
                actual,
                color::toString
            );
        }
    }

    // factory..........................................................................................................

    abstract C createColor();

    @Override
    public final C createObject() {
        return this.createColor();
    }

    // Json.............................................................................................................

    @Override
    public C createJsonNodeMarshallable() {
        return this.createColor();
    }

    @Override
    public final C createJsonNodeMarshallingValue() {
        return this.createColor();
    }

    @Override
    public final Class<C> jsonNodeMarshallingValueType() {
        return this.type();
    }

    @Override
    public final JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    // HasColor.........................................................................................................

    @Test
    public final void testColor() {
        final Color color = this.createColor();

        this.colorAndCheck(
            color,
            color
        );
    }
}
