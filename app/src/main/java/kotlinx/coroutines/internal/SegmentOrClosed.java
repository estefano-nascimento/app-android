package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0014\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00028\u00008G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0088\u0001\u000f\u0092\u0001\u0004\u0018\u00010\u0003ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/internal/SegmentOrClosed;", "Lkotlinx/coroutines/internal/Segment;", "S", "", "p0", "FlutterError", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "ColorUtilsCompanion", "(Ljava/lang/Object;)Z", "IsEnabledMessage", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/Segment;", "ColorUtils", "Ljava/lang/Object;", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class SegmentOrClosed<S extends Segment<S>> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Object IsEnabledMessageCompanion;

    public static <S extends Segment<S>> Object FlutterError(Object obj) {
        return obj;
    }

    public static final boolean ColorUtilsCompanion(Object obj) {
        return obj == ConcurrentLinkedListKt.IsEnabledMessageCompanion;
    }

    public static final S IsEnabledMessageCompanion(Object obj) {
        if (obj == ConcurrentLinkedListKt.IsEnabledMessageCompanion) {
            throw new IllegalStateException("Does not contain segment".toString());
        }
        Intrinsics.checkNotNull(obj, "");
        return (S) obj;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SegmentOrClosed) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((SegmentOrClosed) obj).IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        Object obj = this.IsEnabledMessageCompanion;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("SegmentOrClosed(value=");
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
