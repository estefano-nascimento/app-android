package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0016\u0010#\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010%\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u001a\u0010(\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b\u001d\u0010'R\u001a\u0010\u001b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b*\u0010+R\u0016\u0010*\u001a\u00020\t8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b#\u0010)R\u001a\u0010.\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b \u0010-R\u001a\u00100\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b#\u0010'R\u0016\u0010!\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u001a\u0010&\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b0\u0010'R\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0016\u0010,\u001a\u00020\t8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b*\u0010)R'\u00105\u001a\u0002022\u0006\u0010\u0003\u001a\u0002028\u0017@RX\u0097\u000eø\u0001\u0000¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b\u0016\u00104R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u00106R\u001d\u00108\u001a\u0002078\u0017X\u0097\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b%\u00104R\u001a\u0010/\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010\u001c\u001a\u0004\b\u001b\u0010'R\u001a\u00109\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u001c\u001a\u0004\b.\u0010'\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "", "p0", "", "p1", "", "Landroidx/compose/ui/layout/Placeable;", "p2", "", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;", "p10", "<init>", "(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;)V", "", "IsEnabledMessageCompanion", "(III)V", "", "toString", "()Ljava/lang/String;", "Messages_gKt", "I", "ColorUtilsCompanion", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;", "WakelockPlusApiCompanioncodec2", "ColorUtils", "WakelockPlusApiCodec", "Ljava/lang/Object;", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "FlutterError", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()I", "WakelockPlusApiCompanion", "Z", "ToggleMessage", "()Z", "ArtificialStackFrames", "()Ljava/lang/Object;", "ToggleMessageCompanion", "ICustomTabsCallbackDefault", "WakelockPlusApi", "CoroutineDebuggingKt", "Landroidx/compose/ui/unit/IntOffset;", "J", "()J", "_CREATION", "Ljava/util/List;", "Landroidx/compose/ui/unit/IntSize;", "ICustomTabsCallback", "_BOUNDARY"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasuredItem implements LazyStaggeredGridItemInfo {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Object ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final boolean Messages_gKt;
    final LazyStaggeredGridItemPlacementAnimator ColorUtilsCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final int _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ToggleMessage = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final List<Placeable> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    long _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Object IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final long ICustomTabsCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public LazyStaggeredGridMeasuredItem(int i, Object obj, List<? extends Placeable> list, boolean z, int i2, int i3, int i4, int i5, int i6, Object obj2, LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator) {
        int i7;
        Integer numValueOf;
        int i8;
        long jFlutterError;
        int i9;
        int i10;
        this.WakelockPlusApiCompanion = i;
        this.ToggleMessageCompanion = obj;
        this.CoroutineDebuggingKt = list;
        this.Messages_gKt = z;
        this.WakelockPlusApi = i3;
        this._BOUNDARY = i4;
        this.ColorUtils = i5;
        this.IsEnabledMessageCompanion = i6;
        this.IsEnabledMessage = obj2;
        this.ColorUtilsCompanion = lazyStaggeredGridItemPlacementAnimator;
        int i11 = 1;
        Integer num = null;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            Placeable placeable = (Placeable) list.get(0);
            if (z) {
                i7 = placeable.IsEnabledMessage;
            } else {
                i7 = placeable.Messages_gKt;
            }
            numValueOf = Integer.valueOf(i7);
            int lastIndex = CollectionsKt.getLastIndex(list);
            if (lastIndex > 0) {
                int i12 = 1;
                while (true) {
                    Placeable placeable2 = (Placeable) list.get(i12);
                    if (this.Messages_gKt) {
                        i8 = placeable2.IsEnabledMessage;
                    } else {
                        i8 = placeable2.Messages_gKt;
                    }
                    Integer numValueOf2 = Integer.valueOf(i8);
                    numValueOf = numValueOf2.compareTo(numValueOf) > 0 ? numValueOf2 : numValueOf;
                    if (i12 == lastIndex) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        }
        Integer num2 = numValueOf;
        int iIntValue = num2 != null ? num2.intValue() : 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIntValue;
        this.ICustomTabsCallbackDefault = RangesKt.coerceAtLeast(iIntValue + i2, 0);
        List<Placeable> list2 = this.CoroutineDebuggingKt;
        if (!list2.isEmpty()) {
            Placeable placeable3 = list2.get(0);
            if (this.Messages_gKt) {
                i9 = placeable3.Messages_gKt;
            } else {
                i9 = placeable3.IsEnabledMessage;
            }
            Integer numValueOf3 = Integer.valueOf(i9);
            int lastIndex2 = CollectionsKt.getLastIndex(list2);
            if (lastIndex2 > 0) {
                while (true) {
                    Placeable placeable4 = list2.get(i11);
                    if (this.Messages_gKt) {
                        i10 = placeable4.Messages_gKt;
                    } else {
                        i10 = placeable4.IsEnabledMessage;
                    }
                    Integer numValueOf4 = Integer.valueOf(i10);
                    numValueOf3 = numValueOf4.compareTo(numValueOf3) > 0 ? numValueOf4 : numValueOf3;
                    if (i11 == lastIndex2) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            num = numValueOf3;
        }
        Integer num3 = num;
        int iIntValue2 = num3 != null ? num3.intValue() : 0;
        this.FlutterError = iIntValue2;
        this.WakelockPlusApiCodec = -1;
        if (this.Messages_gKt) {
            jFlutterError = IntSizeKt.FlutterError(iIntValue2, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        } else {
            jFlutterError = IntSizeKt.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1, iIntValue2);
        }
        this.ICustomTabsCallback = jFlutterError;
        IntOffset.Companion companion = IntOffset.INSTANCE;
        this._CREATION = IntOffset.Companion.FlutterError();
    }

    public final void IsEnabledMessageCompanion(int p0, int p1, int p2) {
        long jColorUtilsCompanion;
        this.WakelockPlusApiCodec = p2;
        this.WakelockPlusApiCompanioncodec2 = -this.ColorUtils;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p2 + this.IsEnabledMessageCompanion;
        if (this.Messages_gKt) {
            jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(p1, p0);
        } else {
            jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(p0, p1);
        }
        this._CREATION = jColorUtilsCompanion;
    }

    public final String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final boolean getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int get_BOUNDARY() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final int getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long get_CREATION() {
        return this._CREATION;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Object getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }
}
