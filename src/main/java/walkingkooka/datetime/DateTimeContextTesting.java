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

import walkingkooka.util.HasLocaleTesting;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Mixing interface that provides methods to test a {@link DateTimeContext}
 */
public interface DateTimeContextTesting extends HasLocaleTesting,
    HasDateTimeSymbolsTesting,
    HasNowTesting {

    int DEFAULT_YEAR = 1900;

    int TWO_DIGIT_YEAR = 50;

    DateTimeContext DATE_TIME_CONTEXT = DateTimeContexts.basic(
        DATE_TIME_SYMBOLS,
        LOCALE,
        DEFAULT_YEAR,
        TWO_DIGIT_YEAR,
        HAS_NOW
    );

    default void amPmAndCheck(final DateTimeContext context,
                              final int hourOfDay,
                              final String ampm) {
        this.checkEquals(
            ampm,
            context.ampm(hourOfDay),
            () -> "ampm hourOfDay=" + hourOfDay
        );
    }

    default void defaultYearAndCheck(final DateTimeContext context,
                                     final int defaultYear) {
        this.checkEquals(
            defaultYear,
            context.defaultYear(),
            () -> "defaultYear=" + defaultYear
        );
    }

    default void monthNameAndCheck(final DateTimeContext context,
                                   final int month,
                                   final String monthName) {
        this.checkEquals(
            monthName,
            context.monthName(month),
            () -> "monthName month=" + month
        );
    }

    default void monthNamesCheck(final DateTimeContext context) {
        final List<String> names = context.monthNames();
        IntStream.range(0, names.size())
            .forEach(i -> this.monthNameAndCheck(context, i, names.get(i)));
    }

    default void monthNameAbbreviationAndCheck(final DateTimeContext context,
                                               final int month,
                                               final String monthName) {
        this.checkEquals(
            monthName,
            context.monthNameAbbreviation(month),
            () -> "monthNameAbbreviation month=" + month
        );
    }

    default void monthNameAbbreviationsCheck(final DateTimeContext context) {
        final List<String> names = context.monthNameAbbreviations();
        IntStream.range(0, names.size())
            .forEach(i -> this.monthNameAbbreviationAndCheck(context, i, names.get(i)));
    }

    default void twoDigitYearAndCheck(final DateTimeContext context,
                                      final int twoDigitYear) {
        final int actual = context.twoDigitYear();
        this.checkEquals(
            twoDigitYear,
            actual,
            () -> "twoDigitYear " + context
        );
        this.checkEquals(
            true,
            actual >= 0 && actual < 100,
            () -> "twoDigitYear " + actual + " " + context
        );
    }

    default void weekDayNameAndCheck(final DateTimeContext context,
                                     final int day,
                                     final String dayName) {
        this.checkEquals(
            dayName,
            context.weekDayName(day),
            () -> "weekDayName day=" + day
        );
    }

    default void weekDayNamesCheck(final DateTimeContext context) {
        final List<String> names = context.weekDayNames();
        IntStream.range(0, names.size())
            .forEach(i -> this.weekDayNameAndCheck(context, i, names.get(i)));
    }

    default void weekDayNameAbbreviationAndCheck(final DateTimeContext context,
                                                 final int day,
                                                 final String dayName) {
        this.checkEquals(
            dayName,
            context.weekDayNameAbbreviation(day),
            () -> "weekDayNameAbbreviation day=" + day
        );
    }

    default void weekDayNameAbbreviationCheck(final DateTimeContext context) {
        final List<String> names = context.weekDayNameAbbreviations();
        IntStream.range(0, names.size())
            .forEach(i -> this.weekDayNameAbbreviationAndCheck(context, i, names.get(i)));
    }
}
