package io.ktor.util;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001e\u0010\n\u001a\u00020\u0005*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/ranges/LongRange;", "other", "", "contains", "(Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;)Z", "", "getLength", "(Lkotlin/ranges/LongRange;)J", "getLength$annotations", "(Lkotlin/ranges/LongRange;)V", "length"}, k = 2, mv = {1, 4, 1})
public final class RangesKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "Not supported anymore.")
    public static /* synthetic */ void getLength$annotations(LongRange longRange) {
    }

    public static final long getLength(LongRange longRange) {
        Intrinsics.checkNotNullParameter(longRange, "");
        return kotlin.ranges.RangesKt.coerceAtLeast((longRange.getEndInclusive().longValue() - longRange.getStart().longValue()) + 1, 0L);
    }

    @InternalAPI
    public static final boolean contains(LongRange longRange, LongRange longRange2) {
        Intrinsics.checkNotNullParameter(longRange, "");
        Intrinsics.checkNotNullParameter(longRange2, "");
        return longRange2.getStart().longValue() >= longRange.getStart().longValue() && longRange2.getEndInclusive().longValue() <= longRange.getEndInclusive().longValue();
    }
}
