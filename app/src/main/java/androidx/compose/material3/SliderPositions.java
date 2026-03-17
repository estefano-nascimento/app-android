package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Not necessary with the introduction of Slider state")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028G@@X\u0086\u008c\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0015\u001a\u00020\u00058G@@X\u0087\u008c\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u000f\u0010\u0014"}, d2 = {"Landroidx/compose/material3/SliderPositions;", "", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "p0", "", "p1", "<init>", "(Lkotlin/ranges/ClosedFloatingPointRange;[F)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "IsEnabledMessage", "()Lkotlin/ranges/ClosedFloatingPointRange;", "IsEnabledMessageCompanion", "()[F", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SliderPositions {
    private final MutableState ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    private SliderPositions(ClosedFloatingPointRange<Float> closedFloatingPointRange, float[] fArr) {
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(closedFloatingPointRange, null, 2, null);
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(fArr, null, 2, null);
    }

    public /* synthetic */ SliderPositions(ClosedFloatingPointRange closedFloatingPointRange, float[] fArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RangesKt.rangeTo(0.0f, 1.0f) : closedFloatingPointRange, (i & 2) != 0 ? new float[0] : fArr);
    }

    public final ClosedFloatingPointRange<Float> IsEnabledMessage() {
        return (ClosedFloatingPointRange) this.ColorUtils.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float[] ColorUtils() {
        return (float[]) this.ColorUtilsCompanion.getIsEnabledMessage();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SliderPositions)) {
            return false;
        }
        SliderPositions sliderPositions = (SliderPositions) p0;
        return Intrinsics.areEqual(IsEnabledMessage(), sliderPositions.IsEnabledMessage()) && Arrays.equals(ColorUtils(), sliderPositions.ColorUtils());
    }

    public final int hashCode() {
        return (IsEnabledMessage().hashCode() * 31) + Arrays.hashCode(ColorUtils());
    }

    public SliderPositions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
