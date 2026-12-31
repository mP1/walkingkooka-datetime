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

package walkingkooka.datetime;

import org.junit.jupiter.api.Test;
import walkingkooka.reflect.PublicClassTesting;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class DateTimeContextTestingTest implements DateTimeContextTesting,
    PublicClassTesting<DateTimeContextTesting> {

    @Test
    public void testTwoDigitYearAndCheckMinimum() {
        this.twoDigitYearAndCheck(this.context(0), 0);
    }

    @Test
    public void testTwoDigitYearAndCheckMaximum() {
        this.twoDigitYearAndCheck(this.context(99), 99);
    }

    @Test
    public void testTwoDigitYearAndCheckDifferentYearFails() {
        assertThrows(
            AssertionError.class,
            () -> this.twoDigitYearAndCheck(this.context(49), 50)
        );
    }

    @Test
    public void testTwoDigitYearAndCheckNegativeFails() {
        assertThrows(
            AssertionError.class,
            () -> this.twoDigitYearAndCheck(this.context(-1), -1)
        );
    }

    @Test
    public void testTwoDigitYearAndCheckOneHundredFails() {
        assertThrows(
            AssertionError.class,
            () -> this.twoDigitYearAndCheck(this.context(100), 100)
        );
    }

    private DateTimeContext context(final int twoDigitYear) {
        return new FakeDateTimeContext() {
            @Override
            public int twoDigitYear() {
                return twoDigitYear;
            }
        };
    }

    @Override
    public Class<DateTimeContextTesting> type() {
        return DateTimeContextTesting.class;
    }
}
