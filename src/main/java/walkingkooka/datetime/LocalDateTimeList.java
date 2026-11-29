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

import java.time.LocalDateTime;
import java.util.AbstractList;
import java.util.Collection;
import java.util.List;

/**
 * An immutable list of {@link LocalDateTime}, which allow null elements
 */
public final class LocalDateTimeList extends AbstractList<LocalDateTime>
    implements ImmutableListDefaults<LocalDateTimeList, LocalDateTime> {

    /**
     * An empty {@link LocalDateTimeList}.
     */
    public final static LocalDateTimeList EMPTY = new LocalDateTimeList(
        Lists.empty()
    );

    // @VisibleForTesting
    LocalDateTimeList(final List<LocalDateTime> dateTimes) {
        this.dateTimes = dateTimes;
    }

    @Override
    public LocalDateTime get(int index) {
        return this.dateTimes.get(index);
    }

    @Override
    public int size() {
        return this.dateTimes.size();
    }

    private final List<LocalDateTime> dateTimes;

    @Override
    public LocalDateTimeList setElements(final Collection<LocalDateTime> elements) {
        return (LocalDateTimeList)
            this.setElementsMaybeCreate(
                elements,
                (Collection<LocalDateTime> collection) -> collection instanceof LocalDateTimeList,
                this::elementCheck,
                this::replaceDateTimes
            );
    }

    @Override
    public void elementCheck(final LocalDateTime date) {
        // allow nulls
    }

    @Override
    public LocalDateTimeList subList(final int from,
                                     final int to) {
        return (LocalDateTimeList)
            this.subListMaybeSame(
                from,
                to,
                () -> this.replaceDateTimes(
                    this.dateTimes.subList(
                        from,
                        to
                    )
                )
            );
    }

    private LocalDateTimeList replaceDateTimes(final List<LocalDateTime> dateTimes) {
        return dateTimes.isEmpty() ?
            EMPTY :
            new LocalDateTimeList(dateTimes);
    }
}
