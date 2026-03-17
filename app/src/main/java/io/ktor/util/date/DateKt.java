package io.ktor.util.date;

import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\b\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/util/date/GMTDate;", "", Constants.MILLISECONDS, "minus", "(Lio/ktor/util/date/GMTDate;J)Lio/ktor/util/date/GMTDate;", "Lkotlin/time/Duration;", "duration", "minus-DXA3NOw", "(Lio/ktor/util/date/GMTDate;D)Lio/ktor/util/date/GMTDate;", "plus", "plus-DXA3NOw", "truncateToSeconds", "(Lio/ktor/util/date/GMTDate;)Lio/ktor/util/date/GMTDate;"}, k = 2, mv = {1, 4, 1})
public final class DateKt {
    public static final GMTDate plus(GMTDate gMTDate, long j) {
        Intrinsics.checkNotNullParameter(gMTDate, "");
        return DateJvmKt.GMTDate(Long.valueOf(gMTDate.getTimestamp() + j));
    }

    public static final GMTDate minus(GMTDate gMTDate, long j) {
        Intrinsics.checkNotNullParameter(gMTDate, "");
        return DateJvmKt.GMTDate(Long.valueOf(gMTDate.getTimestamp() - j));
    }

    /* JADX INFO: renamed from: plus-DXA3NOw, reason: not valid java name */
    public static final GMTDate m1577plusDXA3NOw(GMTDate gMTDate, double d) {
        Intrinsics.checkNotNullParameter(gMTDate, "");
        return DateJvmKt.GMTDate(Long.valueOf(gMTDate.getTimestamp() + Duration.toLongMilliseconds-impl(d)));
    }

    /* JADX INFO: renamed from: minus-DXA3NOw, reason: not valid java name */
    public static final GMTDate m1576minusDXA3NOw(GMTDate gMTDate, double d) {
        Intrinsics.checkNotNullParameter(gMTDate, "");
        return DateJvmKt.GMTDate(Long.valueOf(gMTDate.getTimestamp() - Duration.toLongMilliseconds-impl(d)));
    }

    public static final GMTDate truncateToSeconds(GMTDate gMTDate) {
        Intrinsics.checkNotNullParameter(gMTDate, "");
        return DateJvmKt.GMTDate(gMTDate.getSeconds(), gMTDate.getMinutes(), gMTDate.getHours(), gMTDate.getDayOfMonth(), gMTDate.getMonth(), gMTDate.getYear());
    }
}
