package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0085\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r0!8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010'\u001a\u00020\t8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00068\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010-\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b'\u0010,R\u001a\u0010.\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b)\u0010,R\u0014\u00101\u001a\u00020\r8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u0010#\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010(R\u001a\u0010\u001e\u001a\u00020\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b&\u00100R\u0014\u0010/\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u00102R\u0014\u00106\u001a\u0002038\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010(R\u001a\u0010\u001c\u001a\u00020\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b/\u0010\u001f\u001a\u0004\b%\u00100R\u001a\u00104\u001a\u00020\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b6\u0010\u001f\u001a\u0004\b\u001e\u00100R\u0017\u00109\u001a\u00020\u00128\u0016X\u0097\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010:\u001a\u00020\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b.\u00100R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b \u0010=R\u0014\u0010>\u001a\u00020\r8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00100\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "", "p0", "p1", "", "p2", "p3", "", "p4", "p5", "p6", "", "p7", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "p8", "Landroidx/compose/ui/unit/IntSize;", "p9", "p10", "p11", "p12", "p13", "p14", "<init>", "([I[IFLandroidx/compose/ui/layout/MeasureResult;ZZZILjava/util/List;JIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "WakelockPlusApiCompanion", "I", "ColorUtilsCompanion", "", "Landroidx/compose/ui/layout/AlignmentLine;", "Messages_gKt", "()Ljava/util/Map;", "IsEnabledMessage", "FlutterError", "ColorUtils", "Z", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "[I", "()[I", "ToggleMessageCompanion", "WakelockPlusApi", "ArtificialStackFrames", "()I", "ToggleMessage", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/gestures/Orientation;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/foundation/gestures/Orientation;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "J", "CoroutineDebuggingKt", "_BOUNDARY", "ICustomTabsCallbackDefault", "Ljava/util/List;", "()Ljava/util/List;", "ICustomTabsCallback"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasureResult implements LazyStaggeredGridLayoutInfo, MeasureResult {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final int[] WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final boolean WakelockPlusApiCodec;
    private final List<LazyStaggeredGridMeasuredItem> ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final int[] ToggleMessageCompanion;
    float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final boolean Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MeasureResult ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final long CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Orientation WakelockPlusApiCompanionExternalSyntheticLambda0;

    private LazyStaggeredGridMeasureResult(int[] iArr, int[] iArr2, float f, MeasureResult measureResult, boolean z, boolean z2, boolean z3, int i, List<LazyStaggeredGridMeasuredItem> list, long j, int i2, int i3, int i4, int i5, int i6) {
        this.ToggleMessageCompanion = iArr;
        this.WakelockPlusApi = iArr2;
        this.IsEnabledMessageCompanion = f;
        this.ArtificialStackFrames = measureResult;
        this.ColorUtils = z;
        this.Messages_gKt = z2;
        this.WakelockPlusApiCodec = z3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
        this.ICustomTabsCallbackDefault = list;
        this.CoroutineDebuggingKt = j;
        this._BOUNDARY = i2;
        this.WakelockPlusApiCompanioncodec2 = i3;
        this.FlutterError = i4;
        this.ColorUtilsCompanion = i5;
        this.WakelockPlusApiCompanion = i6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z2 ? Orientation.Vertical : Orientation.Horizontal;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.ArtificialStackFrames.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int WakelockPlusApiCompanioncodec2() {
        return this.ArtificialStackFrames.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public final List<LazyStaggeredGridMeasuredItem> ColorUtilsCompanion() {
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final int get_BOUNDARY() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int ArtificialStackFrames() {
        return this.ArtificialStackFrames.ArtificialStackFrames();
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int[] getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int[] getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map<AlignmentLine, Integer> Messages_gKt() {
        return this.ArtificialStackFrames.Messages_gKt();
    }

    public /* synthetic */ LazyStaggeredGridMeasureResult(int[] iArr, int[] iArr2, float f, MeasureResult measureResult, boolean z, boolean z2, boolean z3, int i, List list, long j, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, iArr2, f, measureResult, z, z2, z3, i, list, j, i2, i3, i4, i5, i6);
    }
}
