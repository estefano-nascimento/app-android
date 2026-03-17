package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\"\u0010\b\u001a\u001e\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R0\u0010\u000b\u001a\u001e\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\r\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019\"\u0004\b\u0010\u0010\u001aR+\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\r\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010\u001e\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u001a\u0010%\u001a\u00020\"8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b\u001e\u0010$R+\u0010'\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019\"\u0004\b\u0013\u0010\u001aR+\u0010&\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u001c\u001a\u0004\b\u000b\u0010\u001d\"\u0004\b\u0013\u0010\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "", "p0", "p1", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "p2", "<init>", "([I[ILkotlin/jvm/functions/Function2;)V", "FlutterError", "([I)I", "IsEnabledMessage", "([I[I)I", "", "ColorUtilsCompanion", "(II)V", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "ColorUtils", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;)V", "Lkotlin/jvm/functions/Function2;", "", "Z", "Landroidx/compose/runtime/MutableIntState;", "()I", "(I)V", "WakelockPlusApi", "Landroidx/compose/runtime/MutableState;", "()[I", "IsEnabledMessageCompanion", "([I)V", "", "Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Messages_gKt", "ToggleMessage", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridScrollPosition implements SnapshotMutationPolicy<int[]> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final LazyLayoutNearestRangeState Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableIntState ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final Function2<Integer, Integer, int[]> FlutterError;
    Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableState ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableIntState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableState ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    public LazyStaggeredGridScrollPosition(int[] iArr, int[] iArr2, Function2<? super Integer, ? super Integer, int[]> function2) {
        this.FlutterError = function2;
        LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = this;
        this.ColorUtils = SnapshotStateKt.IsEnabledMessageCompanion(iArr, lazyStaggeredGridScrollPosition);
        this.ColorUtilsCompanion = SnapshotIntStateKt.ColorUtils(FlutterError(iArr));
        this.ToggleMessage = SnapshotStateKt.IsEnabledMessageCompanion(iArr2, lazyStaggeredGridScrollPosition);
        this.WakelockPlusApiCompanion = SnapshotIntStateKt.ColorUtils(IsEnabledMessage(iArr, iArr2));
        Integer numMinOrNull = ArraysKt.minOrNull(iArr);
        this.Messages_gKt = new LazyLayoutNearestRangeState(numMinOrNull != null ? numMinOrNull.intValue() : 0, 90, 200);
    }

    @Override // androidx.compose.runtime.SnapshotMutationPolicy
    public final /* synthetic */ boolean ColorUtilsCompanion(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int[] IsEnabledMessage() {
        return (int[]) this.ColorUtils.getIsEnabledMessage();
    }

    public final int ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int[] FlutterError() {
        return (int[]) this.ToggleMessage.getIsEnabledMessage();
    }

    public final int ColorUtils() {
        return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
    }

    static int IsEnabledMessage(int[] p0, int[] p1) {
        int iFlutterError = FlutterError(p0);
        int length = p1.length;
        int iMin = Integer.MAX_VALUE;
        for (int i = 0; i < length; i++) {
            if (p0[i] == iFlutterError) {
                iMin = Math.min(iMin, p1[i]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    public final void ColorUtils(LazyStaggeredGridMeasureResult p0) {
        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem;
        int iFlutterError = FlutterError(p0.getToggleMessageCompanion());
        List<LazyStaggeredGridMeasuredItem> listColorUtilsCompanion = p0.ColorUtilsCompanion();
        int size = listColorUtilsCompanion.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                lazyStaggeredGridMeasuredItem = null;
                break;
            }
            lazyStaggeredGridMeasuredItem = listColorUtilsCompanion.get(i);
            if (lazyStaggeredGridMeasuredItem.getWakelockPlusApiCompanion() == iFlutterError) {
                break;
            } else {
                i++;
            }
        }
        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = lazyStaggeredGridMeasuredItem;
        this.IsEnabledMessageCompanion = lazyStaggeredGridMeasuredItem2 != null ? lazyStaggeredGridMeasuredItem2.getToggleMessageCompanion() : null;
        this.Messages_gKt.IsEnabledMessage(iFlutterError);
        if (this.IsEnabledMessage || p0.getWakelockPlusApiCompanionExternalSyntheticLambda1() > 0) {
            this.IsEnabledMessage = true;
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
            try {
                Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
                try {
                    int[] toggleMessageCompanion = p0.getToggleMessageCompanion();
                    int[] wakelockPlusApi = p0.getWakelockPlusApi();
                    IsEnabledMessageCompanion(toggleMessageCompanion);
                    ColorUtilsCompanion(FlutterError(toggleMessageCompanion));
                    ColorUtils(wakelockPlusApi);
                    ColorUtils(IsEnabledMessage(toggleMessageCompanion, wakelockPlusApi));
                    Unit unit = Unit.INSTANCE;
                } finally {
                    Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                }
            } finally {
                snapshotFlutterError.ColorUtilsCompanion();
            }
        }
    }

    public final void ColorUtilsCompanion(int p0, int p1) {
        int[] iArrInvoke = this.FlutterError.invoke(Integer.valueOf(p0), Integer.valueOf(IsEnabledMessage().length));
        int length = iArrInvoke.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = p1;
        }
        IsEnabledMessageCompanion(iArrInvoke);
        ColorUtilsCompanion(FlutterError(iArrInvoke));
        ColorUtils(iArr);
        ColorUtils(IsEnabledMessage(iArrInvoke, iArr));
        this.Messages_gKt.IsEnabledMessage(p0);
        this.IsEnabledMessageCompanion = null;
    }

    final void IsEnabledMessageCompanion(int[] iArr) {
        this.ColorUtils.IsEnabledMessage(iArr);
    }

    final void ColorUtilsCompanion(int i) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(i);
    }

    final void ColorUtils(int[] iArr) {
        this.ToggleMessage.IsEnabledMessage(iArr);
    }

    final void ColorUtils(int i) {
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(i);
    }

    static int FlutterError(int[] p0) {
        int i = Integer.MAX_VALUE;
        for (int i2 : p0) {
            if (i2 <= 0) {
                return 0;
            }
            if (i > i2) {
                i = i2;
            }
        }
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int[], java.lang.Object] */
    @Override // androidx.compose.runtime.SnapshotMutationPolicy
    public final /* synthetic */ int[] ToggleMessageCompanion() {
        return SnapshotMutationPolicy.CC.IsEnabledMessage();
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final LazyLayoutNearestRangeState getMessages_gKt() {
        return this.Messages_gKt;
    }
}
