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

import walkingkooka.ToStringBuilder;
import walkingkooka.collect.list.CsvStringList;
import walkingkooka.collect.list.DelimiterStringList;
import walkingkooka.collect.list.HasCsvStringList;
import walkingkooka.collect.list.HasTsvStringList;
import walkingkooka.collect.list.Lists;
import walkingkooka.collect.list.StringLikeList;
import walkingkooka.collect.list.TsvStringList;
import walkingkooka.props.HasProperties;
import walkingkooka.props.Properties;
import walkingkooka.props.PropertiesPath;
import walkingkooka.text.CharSequences;
import walkingkooka.text.HasText;
import walkingkooka.text.printer.IndentingPrinter;
import walkingkooka.text.printer.TreePrintable;

import java.text.DateFormatSymbols;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

/**
 * Holds the Locale related data for dates and times.
 */
public final class DateTimeSymbols implements HasDateTimeSymbols,
    HasCsvStringList,
    HasProperties,
    HasText,
    HasTsvStringList,
    TreePrintable {

    public final static int AMPM_COUNT_MIN = 2;

    public final static int AMPM_COUNT_MAX = 2;

    /**
     * This constant will be used by a UI that allows entry of month names.
     */
    public final static int MONTH_COUNT_MIN = 12;

    public final static int MONTH_COUNT_MAX = 13;

    public final static int WEEK_DAY_COUNT_MIN = 7;

    public final static int WEEK_DAY_COUNT_MAX = 7;

    /**
     * Returns an {@link Optional#empty()} otherwise tries to parse the non empty text.
     */
    public static Optional<DateTimeSymbols> tryParse(final String text) {
        return Optional.ofNullable(
            CharSequences.isNullOrEmpty(text) ?
                null :
                parse(text)
        );
    }

    /**
     * Parses the {@link String csv text} with each token interpreted as a character or string for each
     * of the {@link DateTimeSymbols} properties. This is the inverse of {@link #text()}.
     */
    public static DateTimeSymbols parse(final String text) {
        return fromCsvStringList(
            CsvStringList.parse(text)
        );
    }

    public static DateTimeSymbols fromCsvStringList(final CsvStringList csvStringList) {
        Objects.requireNonNull(csvStringList, "csvStringList");

        return fromStringLikeList(
            csvStringList,
            CsvStringList::parse
        );
    }

    public static DateTimeSymbols fromTsvStringList(final TsvStringList tsvStringList) {
        Objects.requireNonNull(tsvStringList, "tsvStringList");

        return fromStringLikeList(
            tsvStringList,
            TsvStringList::parse
        );
    }

    private static <T extends StringLikeList> DateTimeSymbols fromStringLikeList(final T list,
                                                                                 final Function<String, T> componentParser) {
        final int tokenCount = list.size();
        if (5 != tokenCount) {
            throw new IllegalArgumentException("Expected 5 tokens but got " + tokenCount);
        }

        return with(
            componentParser.apply(list.get(0)),
            componentParser.apply(list.get(1)),
            componentParser.apply(list.get(2)),
            componentParser.apply(list.get(3)),
            componentParser.apply(list.get(4))
        );
    }

    /**
     * Creates a {@link DateTimeSymbols} from the given {@link DateFormatSymbols}.
     */
    public static DateTimeSymbols fromDateFormatSymbols(final DateFormatSymbols symbols) {
        Objects.requireNonNull(symbols, "symbols");

        return with(
            Lists.of(symbols.getAmPmStrings()),
            monthNames(symbols.getMonths()),
            monthNames(symbols.getShortMonths()),
            dayNames(symbols.getWeekdays()),
            dayNames(symbols.getShortWeekdays())
        );
    }

    /**
     * {@link DateFormatSymbols} returns arrays of 13 with null occupying the 13th slot for month systems with only 12.
     */
    private static List<String> monthNames(final String[] names) {
        final int last = names.length - 1;

        return CharSequences.isNullOrEmpty(names[last]) ?
            Lists.of(
                Arrays.copyOfRange(
                    names,
                    0,
                    last
                )
            ) :
            Lists.of(names);
    }

    /**
     * {@link DateFormatSymbols} removes the initial empty string lot in a list of day names, so 0 = Sunday.
     */
    private static List<String> dayNames(final String[] names) {
        return Lists.of(
            Arrays.copyOfRange(
                names,
                1,
                names.length
            )
        );
    }

    public static DateTimeSymbols with(final List<String> ampms,
                                       final List<String> monthNames,
                                       final List<String> monthNameAbbreviations,
                                       final List<String> weekDayNames,
                                       final List<String> weekDayNameAbbreviations) {
        return new DateTimeSymbols(
            Lists.immutable(Objects.requireNonNull(ampms, "ampms")),
            Lists.immutable(Objects.requireNonNull(monthNames, "monthNames")),
            Lists.immutable(Objects.requireNonNull(monthNameAbbreviations, "monthNameAbbreviations")),
            Lists.immutable(Objects.requireNonNull(weekDayNames, "weekDayNames")),
            Lists.immutable(Objects.requireNonNull(weekDayNameAbbreviations, "weekDayNameAbbreviations"))
        );
    }

    private DateTimeSymbols(final List<String> ampms,
                            final List<String> monthNames,
                            final List<String> monthNameAbbreviations,
                            final List<String> weekDayNames,
                            final List<String> weekDayNameAbbreviations) {
        this.ampms = ampms;

        this.monthNames = monthNames;
        this.monthNameAbbreviations = monthNameAbbreviations;

        this.weekDayNames = weekDayNames;
        this.weekDayNameAbbreviations = weekDayNameAbbreviations;
    }

    public List<String> ampms() {
        return this.ampms;
    }

    public DateTimeSymbols setAmpms(final List<String> ampms) {
        final List<String> copy = Lists.immutable(ampms);
        return this.ampms.equals(copy) ?
            this :
            new DateTimeSymbols(
                ampms,
                this.monthNames,
                this.monthNameAbbreviations,
                this.weekDayNames,
                this.weekDayNameAbbreviations
            );
    }

    private final List<String> ampms;

    public List<String> monthNames() {
        return this.monthNames;
    }

    public DateTimeSymbols setMonthNames(final List<String> monthNames) {
        final List<String> copy = Lists.immutable(monthNames);
        return this.monthNames.equals(copy) ?
            this :
            new DateTimeSymbols(
                this.ampms,
                copy,
                this.monthNameAbbreviations,
                this.weekDayNames,
                this.weekDayNameAbbreviations
            );
    }

    private final List<String> monthNames;

    public List<String> monthNameAbbreviations() {
        return this.monthNameAbbreviations;
    }

    public DateTimeSymbols setMonthNameAbbreviations(final List<String> monthNameAbbreviations) {
        final List<String> copy = Lists.immutable(monthNameAbbreviations);
        return this.monthNameAbbreviations.equals(copy) ?
            this :
            new DateTimeSymbols(
                this.ampms,
                this.monthNames,
                copy,
                this.weekDayNames,
                this.weekDayNameAbbreviations
            );
    }

    private final List<String> monthNameAbbreviations;

    public List<String> weekDayNames() {
        return this.weekDayNames;
    }

    public DateTimeSymbols setWeekDayNames(final List<String> weekDayNames) {
        final List<String> copy = Lists.immutable(weekDayNames);
        return this.weekDayNames.equals(copy) ?
            this :
            new DateTimeSymbols(
                this.ampms,
                this.monthNames,
                this.monthNameAbbreviations,
                copy,
                this.weekDayNameAbbreviations
            );
    }

    private final List<String> weekDayNames;

    public List<String> weekDayNameAbbreviations() {
        return this.weekDayNameAbbreviations;
    }

    public DateTimeSymbols setWeekDayNameAbbreviations(final List<String> weekDayNameAbbreviations) {
        final List<String> copy = Lists.immutable(weekDayNameAbbreviations);
        return this.weekDayNameAbbreviations.equals(copy) ?
            this :
            new DateTimeSymbols(
                this.ampms,
                this.monthNames,
                this.monthNameAbbreviations,
                this.weekDayNames,
                copy
            );
    }

    private final List<String> weekDayNameAbbreviations;

    // Object...........................................................................................................

    @Override
    public int hashCode() {
        return Objects.hash(
            this.ampms,
            this.monthNames,
            this.monthNameAbbreviations,
            this.weekDayNames,
            this.weekDayNameAbbreviations
        );
    }

    @Override
    public boolean equals(final Object other) {
        return this == other || other instanceof DateTimeSymbols && this.equals0((DateTimeSymbols) other);
    }

    private boolean equals0(final DateTimeSymbols other) {
        return this.ampms.equals(other.ampms) &&
            this.monthNames.equals(other.monthNames) &&
            this.monthNameAbbreviations.equals(other.monthNameAbbreviations) &&
            this.weekDayNames.equals(other.weekDayNames) &&
            this.weekDayNameAbbreviations.equals(other.weekDayNameAbbreviations);
    }

    @Override
    public String toString() {
        return ToStringBuilder.empty()
            .label("ampms").value(this.ampms)
            .label("monthNames").value(this.monthNames)
            .label("monthNameAbbreviations").value(this.monthNameAbbreviations)
            .label("weekDayNames").value(this.weekDayNames)
            .label("weekDayNameAbbreviations").value(this.weekDayNameAbbreviations)
            .build();
    }

    // TreePrintable....................................................................................................

    @Override
    public void printTree(final IndentingPrinter printer) {
        printer.println(this.getClass().getSimpleName());

        printer.indent();
        {
            this.printLabelAndValues(
                "ampms",
                this.ampms,
                printer
            );
            this.printLabelAndValues(
                "monthNames",
                this.monthNames,
                printer
            );
            this.printLabelAndValues(
                "monthNameAbbreviations",
                this.monthNameAbbreviations,
                printer
            );
            this.printLabelAndValues(
                "weekDayNames",
                this.weekDayNames,
                printer
            );
            this.printLabelAndValues(
                "weekDayNameAbbreviations",
                this.weekDayNameAbbreviations,
                printer
            );
        }
        printer.outdent();
    }

    private void printLabelAndValues(final String label,
                                     final Collection<String> values,
                                     final IndentingPrinter printer) {
        printer.println(label);

        printer.indent();
        {
            for (final String value : values) {
                printer.println(value);
            }
        }
        printer.outdent();
    }

    // HasText..........................................................................................................

    /**
     * Returns a CSV string with each of the lists encoded as their own quoted strings holding their elements.
     */
    @Override
    public String text() {
        return this.csvStringList()
            .text();
    }

    // HasCsvStringList.................................................................................................

    @Override
    public CsvStringList csvStringList() {
        return this.toDelimiterStringList(CsvStringList.EMPTY);
    }

    // HasTsvStringList.................................................................................................

    @Override
    public TsvStringList tsvStringList() {
        return this.toDelimiterStringList(TsvStringList.EMPTY);
    }

    private <T extends DelimiterStringList> T toDelimiterStringList(final T empty) {
        return (T) (
            empty.concat(
                toDelimiterStringList(
                    this.ampms,
                    empty
                )
            ).concat(
                toDelimiterStringList(
                    this.monthNames,
                    empty
                )
            ).concat(
                toDelimiterStringList(
                    this.monthNameAbbreviations,
                    empty
                )
            ).concat(
                toDelimiterStringList(
                    this.weekDayNames,
                    empty
                )
            ).concat(
                toDelimiterStringList(
                    this.weekDayNameAbbreviations,
                    empty
                )
            )
        );
    }

    private static String toDelimiterStringList(final List<String> strings,
                                                final DelimiterStringList empty) {
        return (
            (HasText) (
                empty.setElements(strings)
            )
        ).text();
    }

    // fromProperties...................................................................................................

    public static DateTimeSymbols fromProperties(final Properties properties) {
        Objects.requireNonNull(properties, "properties");

        return DateTimeSymbols.with(
            parseCsv(
                properties,
                AMPM_PROPERTIES_KEY
            ),
            parseCsv(
                properties,
                MONTH_NAMES_PROPERTIES_KEY
            ),
            parseCsv(
                properties,
                MONTH_NAME_ABBREVIATIONS_PROPERTIES_KEY
            ),
            parseCsv(
                properties,
                WEEK_DAY_NAMES_PROPERTIES_KEY
            ),
            parseCsv(
                properties,
                WEEK_DAY_NAME_ABBREVIATIONS_PROPERTIES_KEY
            )
        );
    }

    private static List<String> parseCsv(final Properties properties,
                                         final PropertiesPath path) {
        return CsvStringList.parse(
            properties.getOrFail(path)
        );
    }

    // HasDateTimeSymbols...............................................................................................

    @Override
    public DateTimeSymbols dateTimeSymbols() {
        return this;
    }

    // HasProperties....................................................................................................

    @Override
    public Properties properties() {
        return Properties.EMPTY.set(
            AMPM_PROPERTIES_KEY,
            toCsvString(this.ampms)
        ).set(
            MONTH_NAMES_PROPERTIES_KEY,
            toCsvString(this.monthNames)
        ).set(
            MONTH_NAME_ABBREVIATIONS_PROPERTIES_KEY,
            toCsvString(this.monthNameAbbreviations)
        ).set(
            WEEK_DAY_NAMES_PROPERTIES_KEY,
            toCsvString(this.weekDayNames)
        ).set(
            WEEK_DAY_NAME_ABBREVIATIONS_PROPERTIES_KEY,
            toCsvString(this.weekDayNameAbbreviations)
        );
    }

    private final static PropertiesPath AMPM_PROPERTIES_KEY = PropertiesPath.parse("ampms");
    private final static PropertiesPath MONTH_NAMES_PROPERTIES_KEY = PropertiesPath.parse("monthNames");
    private final static PropertiesPath MONTH_NAME_ABBREVIATIONS_PROPERTIES_KEY = PropertiesPath.parse("monthNameAbbreviations");
    private final static PropertiesPath WEEK_DAY_NAMES_PROPERTIES_KEY = PropertiesPath.parse("weekDayNames");
    private final static PropertiesPath WEEK_DAY_NAME_ABBREVIATIONS_PROPERTIES_KEY = PropertiesPath.parse("weekDayNameAbbreviations");

    private static String toCsvString(final List<String> strings) {
        return CsvStringList.EMPTY.concatAll(strings)
            .text();
    }
}
