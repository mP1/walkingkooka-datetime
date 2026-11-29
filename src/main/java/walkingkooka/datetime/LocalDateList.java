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

import walkingkooka.collect.list.ImmutableListDefaults;
import walkingkooka.collect.list.Lists;

import java.time.LocalDate;
import java.util.AbstractList;
import java.util.Collection;
import java.util.List;

/**
 * An immutable list of {@link LocalDate}, which allows null elements.
 */
public final class LocalDateList extends AbstractList<LocalDate>
    implements ImmutableListDefaults<LocalDateList, LocalDate> {

    /**
     * An empty {@link LocalDateList}.
     */
    public final static LocalDateList EMPTY = new LocalDateList(
        Lists.empty()
    );

    // @VisibleForTesting
    LocalDateList(final List<LocalDate> dates) {
        this.dates = dates;
    }

    @Override
    public LocalDate get(int index) {
        return this.dates.get(index);
    }

    @Override
    public int size() {
        return this.dates.size();
    }

    private final List<LocalDate> dates;

    @Override
    public LocalDateList setElements(final Collection<LocalDate> elements) {
        return (LocalDateList)
            this.setElementsMaybeCreate(
                elements,
                (Collection<LocalDate> collection) -> collection instanceof LocalDateList,
                this::elementCheck,
                this::replaceDates
            );
    }

    @Override
    public void elementCheck(final LocalDate date) {
        // allow nulls
    }

    @Override
    public LocalDateList subList(final int from,
                                 final int to) {
        return (LocalDateList)
            this.subListMaybeSame(
                from,
                to,
                () -> this.replaceDates(
                    this.dates.subList(
                        from,
                        to
                    )
                )
            );
    }

    private LocalDateList replaceDates(final List<LocalDate> dates) {
        return dates.isEmpty() ?
            EMPTY :
            new LocalDateList(dates);
    }
}
