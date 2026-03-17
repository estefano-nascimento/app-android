package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\n\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR+\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00028W@SX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u0011\u001a\u0004\b\f\u0010\u0012\"\u0004\b\u000e\u0010\u0013"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/runtime/State;", "Lkotlin/ranges/IntRange;", "", "p0", "p1", "p2", "<init>", "(III)V", "", "IsEnabledMessage", "(I)V", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "()Lkotlin/ranges/IntRange;", "(Lkotlin/ranges/IntRange;)V", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutNearestRangeState implements State<IntRange> {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableState ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    public LazyLayoutNearestRangeState(int i, int i2, int i3) {
        this.FlutterError = i2;
        this.ColorUtilsCompanion = i3;
        this.ColorUtils = SnapshotStateKt.IsEnabledMessageCompanion(Companion.ColorUtils(i, i2, i3), (SnapshotMutationPolicy<IntRange>) SnapshotStateKt.WakelockPlusApiCompanion());
        this.IsEnabledMessage = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.State
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final IntRange getIsEnabledMessage() {
        return (IntRange) this.ColorUtils.getIsEnabledMessage();
    }

    public final void IsEnabledMessage(int p0) {
        if (p0 != this.IsEnabledMessage) {
            this.IsEnabledMessage = p0;
            ColorUtilsCompanion(Companion.ColorUtils(p0, this.FlutterError, this.ColorUtilsCompanion));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public static final /* synthetic */ IntRange ColorUtils(int i, int i2, int i3) {
            int i4 = (i / i2) * i2;
            return RangesKt.until(Math.max(i4 - i3, 0), i4 + i2 + i3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private void ColorUtilsCompanion(IntRange intRange) {
        this.ColorUtils.IsEnabledMessage(intRange);
    }
}
