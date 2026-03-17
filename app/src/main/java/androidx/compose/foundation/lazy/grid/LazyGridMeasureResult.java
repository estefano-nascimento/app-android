package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u007f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\u00020\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00050\"8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010\u001f\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010 R\u0016\u0010'\u001a\u00020\u00078\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010(\u001a\u00020\t8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u001c\u0010-\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b\u001d\u0010,R\u0016\u0010.\u001a\u00020\u00058\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\u001d\u001a\u00020\u00058\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u0010 R\u001a\u0010$\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u00100\u001a\u00020\u00148\u0017X\u0097\u0004¢\u0006\f\n\u0004\b-\u00101\u001a\u0004\b&\u00102R\u0014\u0010\u001b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010)R\u0014\u00103\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b$\u0010)R\u001a\u0010/\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b3\u0010\u001e\u001a\u0004\b(\u0010 R\u001a\u00104\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b4\u0010\u001e\u001a\u0004\b-\u0010 R\u0017\u00107\u001a\u0002058WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b.\u00106R\u001a\u00108\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b7\u0010\u001e\u001a\u0004\b3\u0010 R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001b\u00109\u001a\u0004\b0\u0010:R\u0014\u0010<\u001a\u00020\u00058\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u0010 \u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "p0", "", "p1", "", "p2", "", "p3", "p4", "p5", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "p6", "p7", "p8", "p9", "p10", "Landroidx/compose/foundation/gestures/Orientation;", "p11", "p12", "p13", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;IZFLandroidx/compose/ui/layout/MeasureResult;ZLjava/util/List;IIIZLandroidx/compose/foundation/gestures/Orientation;II)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "ToggleMessage", "I", "IsEnabledMessage", "()I", "ColorUtilsCompanion", "", "Landroidx/compose/ui/layout/AlignmentLine;", "Messages_gKt", "()Ljava/util/Map;", "ColorUtils", "IsEnabledMessageCompanion", "FlutterError", "Z", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "()Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ArtificialStackFrames", "WakelockPlusApi", "Landroidx/compose/foundation/gestures/Orientation;", "()Landroidx/compose/foundation/gestures/Orientation;", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/unit/IntSize;", "()J", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallback", "Ljava/util/List;", "()Ljava/util/List;", "_BOUNDARY", "_CREATION"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridMeasureResult implements LazyGridLayoutInfo, MeasureResult {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final LazyGridMeasuredLine WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    private final /* synthetic */ MeasureResult ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Orientation WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final int ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final List<LazyGridMeasuredItem> _BOUNDARY;
    private final int WakelockPlusApiCompanioncodec2;

    public LazyGridMeasureResult(LazyGridMeasuredLine lazyGridMeasuredLine, int i, boolean z, float f, MeasureResult measureResult, boolean z2, List<LazyGridMeasuredItem> list, int i2, int i3, int i4, boolean z3, Orientation orientation, int i5, int i6) {
        this.WakelockPlusApiCompanion = lazyGridMeasuredLine;
        this.ToggleMessageCompanion = i;
        this.IsEnabledMessageCompanion = z;
        this.FlutterError = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z2;
        this._BOUNDARY = list;
        this.ICustomTabsCallback = i2;
        this.WakelockPlusApiCompanioncodec2 = i3;
        this.ArtificialStackFrames = i4;
        this.WakelockPlusApiCodec = z3;
        this.WakelockPlusApi = orientation;
        this.ColorUtilsCompanion = i5;
        this.Messages_gKt = i6;
        this.ToggleMessageCompanion = measureResult;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public final long ToggleMessageCompanion() {
        return IntSizeKt.FlutterError(WakelockPlusApiCompanioncodec2(), ArtificialStackFrames());
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public final int IsEnabledMessageCompanion() {
        return -getICustomTabsCallback();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int WakelockPlusApiCompanioncodec2() {
        return this.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public final List<LazyGridMeasuredItem> WakelockPlusApi() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final int getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Orientation getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int ArtificialStackFrames() {
        return this.ToggleMessageCompanion.ArtificialStackFrames();
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final LazyGridMeasuredLine getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map<AlignmentLine, Integer> Messages_gKt() {
        return this.ToggleMessageCompanion.Messages_gKt();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
