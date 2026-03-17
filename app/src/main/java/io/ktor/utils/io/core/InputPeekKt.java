package io.ktor.utils.io.core;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.errors.ErrorsKt;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\n"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/core/Buffer;", FirebaseAnalytics.Param.DESTINATION, "", "offset", "min", "max", "peekTo", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/Buffer;III)I", "Lio/ktor/utils/io/core/IoBuffer;", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/IoBuffer;III)I"}, k = 2, mv = {1, 4, 1})
public final class InputPeekKt {
    public static /* synthetic */ int peekTo$default(Input input, IoBuffer ioBuffer, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return peekTo(input, ioBuffer, i, i2, i3);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int peekTo(Input input, IoBuffer ioBuffer, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return peekTo(input, (Buffer) ioBuffer, i, i2, i3);
    }

    public static /* synthetic */ int peekTo$default(Input input, Buffer buffer, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return peekTo(input, buffer, i, i2, i3);
    }

    @Deprecated(message = "Use peekTo(Memory) instead.")
    public static final int peekTo(Input input, Buffer buffer, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        ErrorsKt.checkPeekTo(buffer, i, i2, i3);
        int iMo1740peekTo1dgeIsk = (int) input.mo1740peekTo1dgeIsk(buffer.getMemory(), buffer.getWritePosition(), i, i2, RangesKt.coerceAtMost(i3, buffer.getLimit() - buffer.getWritePosition()));
        buffer.commitWritten(iMo1740peekTo1dgeIsk);
        return iMo1740peekTo1dgeIsk;
    }
}
