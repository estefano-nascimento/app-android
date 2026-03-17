package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0087\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00050$8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010&R\u0014\u0010'\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\"R\u0016\u0010)\u001a\u00020\u00078\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b#\u0010(R\u0016\u0010!\u001a\u00020\t8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b!\u0010*R\u001c\u0010.\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010+\u001a\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00058\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u00101\u001a\u00020\u00058\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u0010\"R\u001a\u0010\u001f\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b'\u0010\"R\u001a\u0010,\u001a\u00020\u00148\u0017X\u0097\u0004¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b)\u00103R\u0014\u00104\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010(R\u0014\u00105\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b.\u0010(R\u001a\u0010\u001b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b5\u00106R\u001a\u00107\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b7\u0010 \u001a\u0004\b\u001d\u0010\"R\u001a\u00100\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b5\u0010 \u001a\u0004\b.\u0010\"R\u0017\u0010:\u001a\u0002088WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b/\u00109R\u001a\u0010;\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b4\u0010 \u001a\u0004\b7\u0010\"R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001b\u0010<\u001a\u0004\b1\u0010=R\u0014\u0010?\u001a\u00020\u00058\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u0010\"\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "p0", "", "p1", "", "p2", "", "p3", "p4", "p5", "p6", "", "p7", "p8", "p9", "p10", "p11", "Landroidx/compose/foundation/gestures/Orientation;", "p12", "p13", "p14", "<init>", "(Landroidx/compose/foundation/lazy/LazyListMeasuredItem;IZFLandroidx/compose/ui/layout/MeasureResult;FZLjava/util/List;IIIZLandroidx/compose/foundation/gestures/Orientation;II)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "ColorUtils", "(IZ)Z", "Messages_gKt", "I", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "", "Landroidx/compose/ui/layout/AlignmentLine;", "()Ljava/util/Map;", "IsEnabledMessage", "Z", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "WakelockPlusApi", "()Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "ArtificialStackFrames", "ToggleMessage", "Landroidx/compose/foundation/gestures/Orientation;", "()Landroidx/compose/foundation/gestures/Orientation;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()F", "WakelockPlusApiCodec", "Landroidx/compose/ui/unit/IntSize;", "()J", "ICustomTabsCallbackDefault", "_BOUNDARY", "Ljava/util/List;", "()Ljava/util/List;", "ICustomTabsCallback", "_CREATION"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListMeasureResult implements LazyListLayoutInfo, MeasureResult {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final LazyListMeasuredItem ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean FlutterError;
    private final /* synthetic */ MeasureResult FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int WakelockPlusApiCompanion;
    float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Orientation WakelockPlusApi;
    private final int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final List<LazyListMeasuredItem> ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final int _BOUNDARY;

    public LazyListMeasureResult(LazyListMeasuredItem lazyListMeasuredItem, int i, boolean z, float f, MeasureResult measureResult, float f2, boolean z2, List<LazyListMeasuredItem> list, int i2, int i3, int i4, boolean z3, Orientation orientation, int i5, int i6) {
        this.ToggleMessageCompanion = lazyListMeasuredItem;
        this.WakelockPlusApiCompanion = i;
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f2;
        this.WakelockPlusApiCompanioncodec2 = z2;
        this.ICustomTabsCallback = list;
        this._BOUNDARY = i2;
        this.ArtificialStackFrames = i3;
        this.WakelockPlusApiCodec = i4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z3;
        this.WakelockPlusApi = orientation;
        this.ColorUtilsCompanion = i5;
        this.Messages_gKt = i6;
        this.FlutterError = measureResult;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public final long WakelockPlusApiCompanion() {
        return IntSizeKt.FlutterError(getIsEnabledMessageCompanion(), getIsEnabledMessage());
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public final int ColorUtilsCompanion() {
        return -get_BOUNDARY();
    }

    public final boolean ColorUtils(int p0, boolean p1) {
        LazyListMeasuredItem lazyListMeasuredItem;
        if (this.WakelockPlusApiCompanioncodec2 || ToggleMessage().isEmpty() || (lazyListMeasuredItem = this.ToggleMessageCompanion) == null) {
            return false;
        }
        int iToggleMessage = lazyListMeasuredItem.getICustomTabsCallbackDefault();
        int i = this.WakelockPlusApiCompanion - p0;
        if (i < 0 || i >= iToggleMessage) {
            return false;
        }
        LazyListMeasuredItem lazyListMeasuredItem2 = (LazyListMeasuredItem) CollectionsKt.first((List) ToggleMessage());
        LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) CollectionsKt.last((List) ToggleMessage());
        if (lazyListMeasuredItem2.WakelockPlusApiCodec || lazyListMeasuredItem3.WakelockPlusApiCodec) {
            return false;
        }
        if (p0 < 0) {
            if (Math.min((lazyListMeasuredItem2.WakelockPlusApiCompanioncodec2 + lazyListMeasuredItem2.getICustomTabsCallbackDefault()) - get_BOUNDARY(), (lazyListMeasuredItem3.WakelockPlusApiCompanioncodec2 + lazyListMeasuredItem3.getICustomTabsCallbackDefault()) - getArtificialStackFrames()) <= (-p0)) {
                return false;
            }
        } else if (Math.min(get_BOUNDARY() - lazyListMeasuredItem2.WakelockPlusApiCompanioncodec2, getArtificialStackFrames() - lazyListMeasuredItem3.WakelockPlusApiCompanioncodec2) <= p0) {
            return false;
        }
        this.WakelockPlusApiCompanion -= p0;
        List<LazyListMeasuredItem> listToggleMessage = ToggleMessage();
        int size = listToggleMessage.size();
        for (int i2 = 0; i2 < size; i2++) {
            LazyListMeasuredItem lazyListMeasuredItem4 = listToggleMessage.get(i2);
            if (!lazyListMeasuredItem4.WakelockPlusApiCodec) {
                lazyListMeasuredItem4.WakelockPlusApiCompanioncodec2 += p0;
                int length = lazyListMeasuredItem4._CREATION.length;
                for (int i3 = 0; i3 < length; i3++) {
                    boolean z = lazyListMeasuredItem4.ToggleMessageCompanion;
                    if ((z && i3 % 2 == 1) || (!z && i3 % 2 == 0)) {
                        int[] iArr = lazyListMeasuredItem4._CREATION;
                        iArr[i3] = iArr[i3] + p0;
                    }
                }
                if (p1) {
                    int size2 = lazyListMeasuredItem4.ICustomTabsCallback.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        LazyLayoutAnimation lazyLayoutAnimationIsEnabledMessageCompanion = lazyListMeasuredItem4.IsEnabledMessageCompanion.IsEnabledMessageCompanion(lazyListMeasuredItem4.getMessages_gKt(), i4);
                        if (lazyLayoutAnimationIsEnabledMessageCompanion != null) {
                            long j = lazyLayoutAnimationIsEnabledMessageCompanion.WakelockPlusApiCompanion;
                            int iColorUtilsCompanion = lazyListMeasuredItem4.ToggleMessageCompanion ? IntOffset.ColorUtilsCompanion(j) : Integer.valueOf(IntOffset.ColorUtilsCompanion(j) + p0).intValue();
                            boolean z2 = lazyListMeasuredItem4.ToggleMessageCompanion;
                            int iToggleMessageCompanion = IntOffset.ToggleMessageCompanion(j);
                            if (z2) {
                                iToggleMessageCompanion += p0;
                            }
                            lazyLayoutAnimationIsEnabledMessageCompanion.WakelockPlusApiCompanion = IntOffsetKt.ColorUtilsCompanion(iColorUtilsCompanion, iToggleMessageCompanion);
                        }
                    }
                }
            }
        }
        this.IsEnabledMessageCompanion = p0;
        if (!this.FlutterError && p0 > 0) {
            this.FlutterError = true;
        }
        return true;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2 */
    public final int getIsEnabledMessageCompanion() {
        return this.FlutterError.getIsEnabledMessageCompanion();
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public final List<LazyListMeasuredItem> ToggleMessage() {
        return this.ICustomTabsCallback;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final int get_BOUNDARY() {
        return this._BOUNDARY;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final float getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Orientation getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: ArtificialStackFrames */
    public final int getIsEnabledMessage() {
        return this.FlutterError.getIsEnabledMessage();
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final LazyListMeasuredItem getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map<AlignmentLine, Integer> Messages_gKt() {
        return this.FlutterError.Messages_gKt();
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
