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
import walkingkooka.collect.list.CsvStringList;
import walkingkooka.collect.list.DelimiterStringList;
import walkingkooka.collect.list.HasCsvStringListPipeStringListSemiColonStringListTsvStringListTesting2;
import walkingkooka.collect.list.ImmutableListTesting;
import walkingkooka.collect.list.Lists;
import walkingkooka.text.HasMultiLineTextTesting;

import java.text.DateFormatSymbols;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class DateTimeSymbolsListTest implements ImmutableListTesting<DateTimeSymbolsList, DateTimeSymbols>,
    HasDateTimeSymbolsTesting,
    HasCsvStringListPipeStringListSemiColonStringListTsvStringListTesting2<DateTimeSymbolsList>,
    HasMultiLineTextTesting {

    // fromDelimiterStringList..........................................................................................

    @Test
    public void testFromDelimiterStringListWithNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> DateTimeSymbolsList.fromDelimiterStringList(null)
        );
    }

    @Test
    public void testFromDelimiterStringListWithEmpty() {
        this.fromDelimiterStringListAndCheck(
            CsvStringList.EMPTY,
            DateTimeSymbolsList.EMPTY
        );
    }

    @Test
    public void testFromDelimiterStringListWithCsvStringList() {
        final DateTimeSymbolsList list = DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
            .concat(DIFFERENT_DATE_TIME_SYMBOLS);

        this.fromDelimiterStringListAndCheck(
            list.csvStringList(),
            list
        );
    }

    @Test
    public void testFromDelimiterStringListWithCsvStringListIncludesNull() {
        final DateTimeSymbolsList list = DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
            .concat(null)
            .concat(DIFFERENT_DATE_TIME_SYMBOLS);

        this.fromDelimiterStringListAndCheck(
            list.csvStringList(),
            list
        );
    }

    @Test
    public void testFromDelimiterStringListWithPipeStringListIncludesNull() {
        final DateTimeSymbolsList list = DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
            .concat(null)
            .concat(DIFFERENT_DATE_TIME_SYMBOLS);

        this.fromDelimiterStringListAndCheck(
            list.pipeStringList(),
            list
        );
    }

    @Test
    public void testFromDelimiterStringListWithSemiColonStringListIncludesNull() {
        final DateTimeSymbolsList list = DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
            .concat(null)
            .concat(DIFFERENT_DATE_TIME_SYMBOLS);

        this.fromDelimiterStringListAndCheck(
            list.semiColonStringList(),
            list
        );
    }

    @Test
    public void testFromDelimiterStringListWithTsvStringListIncludesNull() {
        final DateTimeSymbolsList list = DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
            .concat(null)
            .concat(DIFFERENT_DATE_TIME_SYMBOLS);

        this.fromDelimiterStringListAndCheck(
            list.tsvStringList(),
            list
        );
    }

    private void fromDelimiterStringListAndCheck(final DelimiterStringList<?> delimiterStringList,
                                                 final DateTimeSymbolsList expected) {
        this.checkEquals(
            expected,
            DateTimeSymbolsList.fromDelimiterStringList(delimiterStringList)
        );
    }

    // setElements......................................................................................................

    @Test
    public void testSetElementsWithDifferent() {
        this.setElementsAndCheck(
            new DateTimeSymbolsList(
                Lists.of(DATE_TIME_SYMBOLS)
            ),
            Lists.of(DIFFERENT_DATE_TIME_SYMBOLS),
            new DateTimeSymbolsList(
                Lists.of(DIFFERENT_DATE_TIME_SYMBOLS)
            )
        );
    }

    @Test
    public void testSetElementsWithDifferentEmpty() {
        this.setElementsAndCheck(
            new DateTimeSymbolsList(
                Lists.of(DATE_TIME_SYMBOLS)
            ),
            Lists.empty(),
            DateTimeSymbolsList.EMPTY
        );
    }


    @Test
    public void testSetElementsIncludesNull() {
        final List<DateTimeSymbols> list = Lists.of(
            DATE_TIME_SYMBOLS,
            null,
            DIFFERENT_DATE_TIME_SYMBOLS
        );

        this.setElementsAndCheck(
            DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS),
            list,
            new DateTimeSymbolsList(list)
        );
    }

    // subList..........................................................................................................

    private final static DateTimeSymbols DATE_TIME_SYMBOLS1 = DATE_TIME_SYMBOLS;
    private final static DateTimeSymbols DATE_TIME_SYMBOLS2 = DIFFERENT_DATE_TIME_SYMBOLS;
    private final static DateTimeSymbols DATE_TIME_SYMBOLS3 = DateTimeSymbols.fromDateFormatSymbols(
        new DateFormatSymbols(
            Locale.forLanguageTag("en-CA")
        )
    );
    private final static DateTimeSymbols DATE_TIME_SYMBOLS4 = DateTimeSymbols.fromDateFormatSymbols(
        new DateFormatSymbols(
            Locale.forLanguageTag("en-UK")
        )
    );
    private final static DateTimeSymbols DATE_TIME_SYMBOLS5 = DateTimeSymbols.fromDateFormatSymbols(
        new DateFormatSymbols(
            Locale.forLanguageTag("en-US")
        )
    );

    private final static List<DateTimeSymbols> ELEMENTS = Lists.of(
        DATE_TIME_SYMBOLS1,
        DATE_TIME_SYMBOLS2,
        DATE_TIME_SYMBOLS3,
        DATE_TIME_SYMBOLS4,
        DATE_TIME_SYMBOLS5
    );

    @Test
    public void testSubList() {
        this.subListAndCheck(
            new DateTimeSymbolsList(ELEMENTS),
            0,
            2,
            new DateTimeSymbolsList(
                Lists.of(
                    DATE_TIME_SYMBOLS1,
                    DATE_TIME_SYMBOLS2
                )
            )
        );
    }

    @Test
    public void testSubList2() {
        this.subListAndCheck(
            new DateTimeSymbolsList(ELEMENTS),
            2,
            4,
            new DateTimeSymbolsList(
                Lists.of(
                    DATE_TIME_SYMBOLS3,
                    DATE_TIME_SYMBOLS4
                )
            )
        );
    }

    @Test
    public void testSubListSubList() {
        this.subListAndCheck(
            new DateTimeSymbolsList(ELEMENTS)
                .subList(
                    1,
                    4
                ), // 2, 3, 4
            1,
            3,
            new DateTimeSymbolsList(
                Lists.of(
                    DATE_TIME_SYMBOLS3,
                    DATE_TIME_SYMBOLS4
                )
            )
        );
    }

    @Override
    public DateTimeSymbolsList createList() {
        return DateTimeSymbolsList.EMPTY;
    }

    // CsvStringList....................................................................................................

    @Test
    public void testCsvStringListWithEmpty() {
        this.csvStringListAndCheck(
            DateTimeSymbolsList.EMPTY,
            ""
        );
    }

    @Test
    public void testCsvStringListWithNotEmpty() {
        this.csvStringListAndCheck(
            DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
                .concat(DIFFERENT_DATE_TIME_SYMBOLS),
            "\"\"\"am,pm\"\",\"\"January,February,March,April,May,June,July,August,September,October,November,December\"\",\"\"Jan.,Feb.,Mar.,Apr.,May,Jun.,Jul.,Aug.,Sep.,Oct.,Nov.,Dec.\"\",\"\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\"\",\"\"Sun.,Mon.,Tue.,Wed.,Thu.,Fri.,Sat.\"\"\"\n" +
                "\"\"\"AM,PM\"\",\"\"January,February,March,April,May,June,July,August,September,October,November,December\"\",\"\"Jan,Feb,Mar,Apr,May,Jun,Jul,Aug,Sep,Oct,Nov,Dec\"\",\"\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\"\",\"\"Sun,Mon,Tue,Wed,Thu,Fri,Sat\"\"\"\n"
        );
    }

    @Test
    public void testCsvStringListWithNotEmptyIncludesNull() {
        this.csvStringListAndCheck(
            this.createHasCsvStringListPipeStringListSemiColonStringListTsvStringList(),
            "\"\"\"am,pm\"\",\"\"January,February,March,April,May,June,July,August,September,October,November,December\"\",\"\"Jan.,Feb.,Mar.,Apr.,May,Jun.,Jul.,Aug.,Sep.,Oct.,Nov.,Dec.\"\",\"\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\"\",\"\"Sun.,Mon.,Tue.,Wed.,Thu.,Fri.,Sat.\"\"\"\n" +
                "\n" +
                "\"\"\"AM,PM\"\",\"\"January,February,March,April,May,June,July,August,September,October,November,December\"\",\"\"Jan,Feb,Mar,Apr,May,Jun,Jul,Aug,Sep,Oct,Nov,Dec\"\",\"\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\"\",\"\"Sun,Mon,Tue,Wed,Thu,Fri,Sat\"\"\"\n"
        );
    }

    @Test
    public void testCsvStringListAndMultiLineText() {
        this.multiLineTextAndCheck(
            DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
                .concat(DIFFERENT_DATE_TIME_SYMBOLS),
            TEXT_CONTEXT,
            "\"am,pm\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan.,Feb.,Mar.,Apr.,May,Jun.,Jul.,Aug.,Sep.,Oct.,Nov.,Dec.\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun.,Mon.,Tue.,Wed.,Thu.,Fri.,Sat.\"\n" +
                "\"AM,PM\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan,Feb,Mar,Apr,May,Jun,Jul,Aug,Sep,Oct,Nov,Dec\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun,Mon,Tue,Wed,Thu,Fri,Sat\""
        );
    }

    // TsvStringList....................................................................................................

    @Test
    public void testTsvStringListWithEmpty() {
        this.tsvStringListAndCheck(
            DateTimeSymbolsList.EMPTY,
            ""
        );
    }

    @Test
    public void testTsvStringListWithNotEmpty() {
        this.tsvStringListAndCheck(
            DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
                .concat(DIFFERENT_DATE_TIME_SYMBOLS),
            "\"\"\"am\tpm\"\"\t\"\"January\tFebruary\tMarch\tApril\tMay\tJune\tJuly\tAugust\tSeptember\tOctober\tNovember\tDecember\"\"\t\"\"Jan.\tFeb.\tMar.\tApr.\tMay\tJun.\tJul.\tAug.\tSep.\tOct.\tNov.\tDec.\"\"\t\"\"Sunday\tMonday\tTuesday\tWednesday\tThursday\tFriday\tSaturday\"\"\t\"\"Sun.\tMon.\tTue.\tWed.\tThu.\tFri.\tSat.\"\"\"\n" +
                "\"\"\"AM\tPM\"\"\t\"\"January\tFebruary\tMarch\tApril\tMay\tJune\tJuly\tAugust\tSeptember\tOctober\tNovember\tDecember\"\"\t\"\"Jan\tFeb\tMar\tApr\tMay\tJun\tJul\tAug\tSep\tOct\tNov\tDec\"\"\t\"\"Sunday\tMonday\tTuesday\tWednesday\tThursday\tFriday\tSaturday\"\"\t\"\"Sun\tMon\tTue\tWed\tThu\tFri\tSat\"\"\"\n"
        );
    }

    @Test
    public void testTsvStringListWithNotEmptyIncludesNull() {
        this.tsvStringListAndCheck(
            this.createHasCsvStringListPipeStringListSemiColonStringListTsvStringList(),
            "\"\"\"am\tpm\"\"\t\"\"January\tFebruary\tMarch\tApril\tMay\tJune\tJuly\tAugust\tSeptember\tOctober\tNovember\tDecember\"\"\t\"\"Jan.\tFeb.\tMar.\tApr.\tMay\tJun.\tJul.\tAug.\tSep.\tOct.\tNov.\tDec.\"\"\t\"\"Sunday\tMonday\tTuesday\tWednesday\tThursday\tFriday\tSaturday\"\"\t\"\"Sun.\tMon.\tTue.\tWed.\tThu.\tFri.\tSat.\"\"\"\n" +
                "\n" +
                "\"\"\"AM\tPM\"\"\t\"\"January\tFebruary\tMarch\tApril\tMay\tJune\tJuly\tAugust\tSeptember\tOctober\tNovember\tDecember\"\"\t\"\"Jan\tFeb\tMar\tApr\tMay\tJun\tJul\tAug\tSep\tOct\tNov\tDec\"\"\t\"\"Sunday\tMonday\tTuesday\tWednesday\tThursday\tFriday\tSaturday\"\"\t\"\"Sun\tMon\tTue\tWed\tThu\tFri\tSat\"\"\"\n"
        );
    }

    @Test
    public void testTsvStringListAndMultiLineText() {
        this.multiLineTextAndCheck(
            DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
                .concat(DIFFERENT_DATE_TIME_SYMBOLS),
            TEXT_CONTEXT,
            "\"am,pm\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan.,Feb.,Mar.,Apr.,May,Jun.,Jul.,Aug.,Sep.,Oct.,Nov.,Dec.\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun.,Mon.,Tue.,Wed.,Thu.,Fri.,Sat.\"\n" +
                "\"AM,PM\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan,Feb,Mar,Apr,May,Jun,Jul,Aug,Sep,Oct,Nov,Dec\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun,Mon,Tue,Wed,Thu,Fri,Sat\""
        );
    }

    @Override
    public void testCsvStringListAndTsvStringListRoundtrip() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testPipeStringListAndTsvStringListRoundtrip() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testSemiColonStringListAndTsvStringListRoundtrip() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testTsvStringListAndCsvStringListRoundtrip() {
        throw new UnsupportedOperationException();
    }

    @Override
    public DateTimeSymbolsList createHasCsvStringListPipeStringListSemiColonStringListTsvStringList() {
        return DateTimeSymbolsList.EMPTY.concat(DATE_TIME_SYMBOLS)
            .concat(null)
            .concat(DIFFERENT_DATE_TIME_SYMBOLS);
    }

    // HasMultiLineText.................................................................................................

    @Test
    public void testMultiLineTextWithEmpty() {
        this.multiLineTextAndCheck(
            this.createList(),
            LINE_ENDING,
            ""
        );
    }

    @Test
    public void testMultiLineTextWithOne() {
        this.multiLineTextAndCheck(
            this.createList()
                .concat(DATE_TIME_SYMBOLS),
            LINE_ENDING,
            "\"am,pm\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan.,Feb.,Mar.,Apr.,May,Jun.,Jul.,Aug.,Sep.,Oct.,Nov.,Dec.\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun.,Mon.,Tue.,Wed.,Thu.,Fri.,Sat.\""
        );
    }

    @Test
    public void testMultiLineText() {
        this.multiLineTextAndCheck(
            this.createList()
                .concat(DATE_TIME_SYMBOLS)
                .concat(DIFFERENT_DATE_TIME_SYMBOLS),
            LINE_ENDING,
            "\"am,pm\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan.,Feb.,Mar.,Apr.,May,Jun.,Jul.,Aug.,Sep.,Oct.,Nov.,Dec.\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun.,Mon.,Tue.,Wed.,Thu.,Fri.,Sat.\"\n" +
                "\"AM,PM\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan,Feb,Mar,Apr,May,Jun,Jul,Aug,Sep,Oct,Nov,Dec\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun,Mon,Tue,Wed,Thu,Fri,Sat\""
        );
    }

    @Test
    public void testMultiLineTextWithDifferentLineEnding() {
        this.multiLineTextAndCheck(
            this.createList()
                .concat(DATE_TIME_SYMBOLS)
                .concat(DIFFERENT_DATE_TIME_SYMBOLS),
            DIFFERENT_LINE_ENDING,
            "\"am,pm\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan.,Feb.,Mar.,Apr.,May,Jun.,Jul.,Aug.,Sep.,Oct.,Nov.,Dec.\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun.,Mon.,Tue.,Wed.,Thu.,Fri.,Sat.\"\r\n" +
                "\"AM,PM\",\"January,February,March,April,May,June,July,August,September,October,November,December\",\"Jan,Feb,Mar,Apr,May,Jun,Jul,Aug,Sep,Oct,Nov,Dec\",\"Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday\",\"Sun,Mon,Tue,Wed,Thu,Fri,Sat\""
        );
    }

    // class............................................................................................................

    @Override
    public Class<DateTimeSymbolsList> type() {
        return DateTimeSymbolsList.class;
    }
}
