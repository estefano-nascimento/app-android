package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u00068\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060#8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010!R\u001a\u0010 \u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b)\u0010!R\u0016\u0010(\u001a\u00020\u000e8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\"\u0010+R\u001c\u0010-\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\u00138\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b)\u0010/R\u001c\u0010%\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b1\u0010.R\u0016\u0010*\u001a\u00020\u00068\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010\u001e\u001a\u00020\u00068\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b2\u0010!R\u001a\u00101\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b'\u00104R\u001a\u00105\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b2\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\u001c\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b5\u0010\u001f\u001a\u0004\b*\u0010!R\u0014\u00106\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010+R\u0014\u00102\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b1\u0010+R\u001a\u00107\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b6\u0010!R\u0017\u0010:\u001a\u0002088WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b0\u00109R\u001a\u0010;\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b6\u0010\u001f\u001a\u0004\b;\u0010!R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b:\u0010<\u001a\u0004\b\u001e\u0010=R\u0014\u0010?\u001a\u00020\u00068\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u0010!\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/pager/PagerMeasureResult;", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "", "Landroidx/compose/foundation/pager/MeasuredPage;", "p0", "", "p1", "p2", "p3", "Landroidx/compose/foundation/gestures/Orientation;", "p4", "p5", "p6", "", "p7", "p8", "p9", "p10", "", "p11", "p12", "p13", "p14", "p15", "<init>", "(Ljava/util/List;IIILandroidx/compose/foundation/gestures/Orientation;IIZILandroidx/compose/foundation/pager/MeasuredPage;Landroidx/compose/foundation/pager/MeasuredPage;FIZLandroidx/compose/ui/layout/MeasureResult;Z)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "WakelockPlusApi", "I", "IsEnabledMessage", "()I", "FlutterError", "", "Landroidx/compose/ui/layout/AlignmentLine;", "Messages_gKt", "()Ljava/util/Map;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils", "ToggleMessageCompanion", "Z", "Landroidx/compose/foundation/pager/MeasuredPage;", "ToggleMessage", "()Landroidx/compose/foundation/pager/MeasuredPage;", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "Landroidx/compose/foundation/gestures/Orientation;", "()Landroidx/compose/foundation/gestures/Orientation;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/unit/IntSize;", "()J", "ICustomTabsCallback", "CoroutineDebuggingKt", "Ljava/util/List;", "()Ljava/util/List;", "_BOUNDARY", "_CREATION"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PagerMeasureResult implements PagerLayoutInfo, MeasureResult {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final MeasuredPage ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final List<MeasuredPage> _BOUNDARY;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final MeasuredPage Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final boolean WakelockPlusApiCodec;
    private final /* synthetic */ MeasureResult ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Orientation WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;

    public PagerMeasureResult(List<MeasuredPage> list, int i, int i2, int i3, Orientation orientation, int i4, int i5, boolean z, int i6, MeasuredPage measuredPage, MeasuredPage measuredPage2, float f, int i7, boolean z2, MeasureResult measureResult, boolean z3) {
        this._BOUNDARY = list;
        this.WakelockPlusApiCompanioncodec2 = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
        this.FlutterError = i3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = orientation;
        this.CoroutineDebuggingKt = i4;
        this.ICustomTabsCallbackDefault = i5;
        this.ArtificialStackFrames = z;
        this.IsEnabledMessage = i6;
        this.Messages_gKt = measuredPage;
        this.ToggleMessage = measuredPage2;
        this.WakelockPlusApiCompanion = f;
        this.ToggleMessageCompanion = i7;
        this.ColorUtilsCompanion = z2;
        this.WakelockPlusApiCodec = z3;
        this.ToggleMessage = measureResult;
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public final long WakelockPlusApiCompanion() {
        return IntSizeKt.FlutterError(WakelockPlusApiCompanioncodec2(), ArtificialStackFrames());
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public final int ColorUtilsCompanion() {
        return -getCoroutineDebuggingKt();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.ToggleMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int WakelockPlusApiCompanioncodec2() {
        return this.ToggleMessage.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public final List<MeasuredPage> WakelockPlusApi() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from getter */
    public final int getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final int getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Orientation getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int ArtificialStackFrames() {
        return this.ToggleMessage.ArtificialStackFrames();
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final MeasuredPage getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final MeasuredPage getToggleMessage() {
        return this.ToggleMessage;
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map<AlignmentLine, Integer> Messages_gKt() {
        return this.ToggleMessage.Messages_gKt();
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
