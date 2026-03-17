package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bR$\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8\u0007@GX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\f\"\u0004\b\t\u0010\rR$\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0010\"\u0004\b\u0007\u0010\u0011R$\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\u0010\"\u0004\b\u0012\u0010\u0011R\u001e\u0010\n\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0014\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00188\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u001e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R*\u0010\u001e\u001a\b\u0018\u00010\u001dR\u00020\u00002\f\u0010\u0003\u001a\b\u0018\u00010\u001dR\u00020\u00008\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010#\u001a\u00060 R\u00020\u00008\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u0012\u0010\"R\u001e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0010R\u0016\u0010$\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010\fR\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010\fR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010(R\u0019\u0010,\u001a\u00020*8\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010+\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "ColorUtils", "()V", "IsEnabledMessage", "FlutterError", "", "I", "(I)V", "ColorUtilsCompanion", "", "Z", "(Z)V", "IsEnabledMessageCompanion", "Landroidx/compose/ui/node/LayoutNode;", "Messages_gKt", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessage", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "ToggleMessageCompanion", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "WakelockPlusApiCodec", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "_BOUNDARY", "CoroutineDebuggingKt", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/unit/Constraints;", "J", "_CREATION", "LookaheadPassDelegate", "MeasurePassDelegate"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutNodeLayoutDelegate {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final LayoutNode IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    boolean WakelockPlusApiCompanion;
    public LookaheadPassDelegate WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    boolean ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    public boolean ArtificialStackFrames;
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public LayoutNode.LayoutState Messages_gKt = LayoutNode.LayoutState.Idle;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public final MeasurePassDelegate WakelockPlusApiCompanionExternalSyntheticLambda1 = new MeasurePassDelegate();

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private long _CREATION = ConstraintsKt.IsEnabledMessage(0, 0, 15);

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Function0<Unit> ICustomTabsCallbackDefault = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performMeasureBlock$1
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            FlutterError();
            return Unit.INSTANCE;
        }

        public final void FlutterError() {
            this.ColorUtilsCompanion.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.ColorUtilsCompanion(this.ColorUtilsCompanion._CREATION);
        }

        {
            super(0);
        }
    };

    public LayoutNodeLayoutDelegate(LayoutNode layoutNode) {
        this.IsEnabledMessage = layoutNode;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate, long j) {
        if (layoutNodeLayoutDelegate.Messages_gKt != LayoutNode.LayoutState.Idle) {
            throw new IllegalStateException("layout state is not idle before measure starts".toString());
        }
        layoutNodeLayoutDelegate.Messages_gKt = LayoutNode.LayoutState.Measuring;
        layoutNodeLayoutDelegate.ArtificialStackFrames = false;
        layoutNodeLayoutDelegate._CREATION = j;
        LayoutNodeKt.IsEnabledMessage(layoutNodeLayoutDelegate.IsEnabledMessage).getWrite().ColorUtils(layoutNodeLayoutDelegate.IsEnabledMessage, false, layoutNodeLayoutDelegate.ICustomTabsCallbackDefault);
        if (layoutNodeLayoutDelegate.Messages_gKt == LayoutNode.LayoutState.Measuring) {
            layoutNodeLayoutDelegate.WakelockPlusApi = true;
            layoutNodeLayoutDelegate.ToggleMessage = true;
            layoutNodeLayoutDelegate.Messages_gKt = LayoutNode.LayoutState.Idle;
        }
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        if (this.ColorUtils != z) {
            this.ColorUtils = z;
            if (z && !this.IsEnabledMessageCompanion) {
                IsEnabledMessage(this.ColorUtilsCompanion + 1);
            } else {
                if (z || this.IsEnabledMessageCompanion) {
                    return;
                }
                IsEnabledMessage(this.ColorUtilsCompanion - 1);
            }
        }
    }

    public final void ColorUtils(boolean z) {
        if (this.IsEnabledMessageCompanion != z) {
            this.IsEnabledMessageCompanion = z;
            if (z && !this.ColorUtils) {
                IsEnabledMessage(this.ColorUtilsCompanion + 1);
            } else {
                if (z || this.ColorUtils) {
                    return;
                }
                IsEnabledMessage(this.ColorUtilsCompanion - 1);
            }
        }
    }

    public final void IsEnabledMessage(int i) {
        LayoutNodeLayoutDelegate iCustomTabsCallback = this;
        while (true) {
            int i2 = iCustomTabsCallback.ColorUtilsCompanion;
            iCustomTabsCallback.ColorUtilsCompanion = i;
            if ((i2 == 0) == (i == 0)) {
                return;
            }
            LayoutNode layoutNode = iCustomTabsCallback.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            iCustomTabsCallback = layoutNode != null ? layoutNode.getICustomTabsCallback() : null;
            if (iCustomTabsCallback == null) {
                return;
            }
            if (i == 0) {
                i = iCustomTabsCallback.ColorUtilsCompanion - 1;
            } else {
                i = iCustomTabsCallback.ColorUtilsCompanion + 1;
            }
        }
    }

    public final void ColorUtils() {
        LayoutNode.LayoutState layoutState = this.IsEnabledMessage.ICustomTabsCallback.Messages_gKt;
        if (layoutState == LayoutNode.LayoutState.LayingOut || layoutState == LayoutNode.LayoutState.LookaheadLayingOut) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                IsEnabledMessageCompanion(true);
            } else {
                ColorUtils(true);
            }
        }
        if (layoutState == LayoutNode.LayoutState.LookaheadLayingOut) {
            LookaheadPassDelegate lookaheadPassDelegate = this.WakelockPlusApiCodec;
            if (lookaheadPassDelegate != null && lookaheadPassDelegate.WakelockPlusApiCompanioncodec2) {
                IsEnabledMessageCompanion(true);
            } else {
                ColorUtils(true);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\u0010J\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001a\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0017J\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001f\u0010\u0014J=\u0010&\u001a\u00020\f2\u0006\u0010\r\u001a\u00020 2\u0006\u0010\"\u001a\u00020!2\u0019\u0010%\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b$H\u0014ø\u0001\u0000¢\u0006\u0004\b&\u0010'J=\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020 2\u0006\u0010\"\u001a\u00020!2\u0019\u0010%\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b$H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010'J\u0018\u0010&\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b&\u0010(J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u0014J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u0014J\r\u0010+\u001a\u00020\u0011¢\u0006\u0004\b+\u0010,R\u001e\u0010&\u001a\f\u0012\b\u0012\u00060\u0000R\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u000e\u001a\u0002018\u0017X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u001b\u00104R\u001e\u0010\t\u001a\f\u0012\b\u0012\u00060\u0000R\u00020.058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010\u0018\u001a\u00020\u00118\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b&\u00108R\u0016\u0010\u001b\u001a\u00020\u00118\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u000e\u00108R\u0014\u0010)\u001a\u0002098WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010:R\u001c\u0010<\u001a\u00020\u00118\u0017@QX\u0097\f¢\u0006\f\n\u0004\b\u001b\u00108\u001a\u0004\b;\u0010,R\u0016\u0010*\u001a\u00020\u00118\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010;\u001a\u0004\u0018\u00010\u00198Gø\u0001\u0001¢\u0006\u0006\u001a\u0004\b=\u0010>R)\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010?R\u0019\u0010A\u001a\u00020 8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b)\u0010@R\u0016\u0010=\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010BR\u001e\u00106\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00118\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b;\u00108R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\f0C8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010DR\u0016\u0010H\u001a\u00020F8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b6\u0010GR\u0014\u0010\u0016\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010IR\u0016\u0010\u0015\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u00108R\u0014\u0010\u001c\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010IR\u0016\u0010+\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bH\u00108R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010KR(\u0010J\u001a\u0004\u0018\u00010L2\b\u0010\r\u001a\u0004\u0018\u00010L8\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\bA\u0010M\u001a\u0004\b&\u0010NR\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u00108R\u001e\u0010\u001e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b=\u0010OR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0C8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010DR)\u0010/\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bP\u0010?R\u0019\u0010P\u001a\u00020 8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\bQ\u0010@R\u0016\u0010S\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bR\u0010BR\u0016\u0010R\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u00108R\u001e\u0010T\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b8\u0000@BX\u0081\u000e¢\u0006\u0006\n\u0004\b+\u0010OR\u0016\u0010Q\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u001e\u0010U\u001a\u00020!2\u0006\u0010\r\u001a\u00020!8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010B\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "<init>", "(Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;)V", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessageCompanion", "()Ljava/util/Map;", "Lkotlin/Function1;", "", "p0", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)V", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "", "(Z)V", "ToggleMessageCompanion", "()V", "_BOUNDARY", "_CREATION", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessage", "CoroutineDebuggingKt", "ICustomTabsService", "ICustomTabsCallbackStubProxy", "ICustomTabsCallback", "Landroidx/compose/ui/unit/IntOffset;", "", "p1", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "p2", "FlutterError", "(JFLkotlin/jvm/functions/Function1;)V", "(J)Z", "Messages_gKt", "WakelockPlusApiCompanion", "ICustomTabsCallbackDefault", "()Z", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "ICustomTabsCallback_Parcel", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/AlignmentLines;", "ICustomTabsCallbackStub", "Landroidx/compose/ui/node/AlignmentLines;", "()Landroidx/compose/ui/node/AlignmentLines;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/util/List;", "Z", "Landroidx/compose/ui/node/NodeCoordinator;", "()Landroidx/compose/ui/node/NodeCoordinator;", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCodec", "()Landroidx/compose/ui/unit/Constraints;", "Lkotlin/jvm/functions/Function1;", "J", "WakelockPlusApiCompanioncodec2", CoreConstants.Wrapper.Type.FLUTTER, "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "ArtificialStackFrames", "()I", "ICustomTabsServiceDefault", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "", "Ljava/lang/Object;", "()Ljava/lang/Object;", "I", "ICustomTabsServiceStubProxy", "ICustomTabsService_Parcel", "IEngagementSignalsCallbackDefault", "IEngagementSignalsCallback", "ICustomTabsServiceStub", "IEngagementSignalsCallback_Parcel"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class MeasurePassDelegate extends Placeable implements Measurable, AlignmentLinesOwner {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        boolean ICustomTabsCallbackDefault;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public boolean IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        boolean ColorUtils;

        /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
        boolean ICustomTabsService_Parcel;

        /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
        private final AlignmentLines ColorUtilsCompanion;

        /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
        private final Function0<Unit> ICustomTabsService;

        /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
        private final MutableVector<MeasurePassDelegate> FlutterError;

        /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
        private final Function0<Unit> WakelockPlusApiCompanionExternalSyntheticLambda0;

        /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
        private boolean _BOUNDARY;

        /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
        private Function1<? super GraphicsLayerScope, Unit> ICustomTabsCallback_Parcel;

        /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
        private long ICustomTabsServiceStubProxy;

        /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault */
        private float IEngagementSignalsCallback;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public boolean ToggleMessage;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        long WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        boolean WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ToggleMessageCompanion */
        float WakelockPlusApiCodec;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        Function1<? super GraphicsLayerScope, Unit> ToggleMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
        boolean ICustomTabsCallbackStub;

        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
        Object ICustomTabsServiceDefault;

        /* JADX INFO: renamed from: _BOUNDARY */
        float IEngagementSignalsCallback_Parcel;

        /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
        boolean IEngagementSignalsCallbackDefault;

        /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
        public int ICustomTabsServiceStub = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        public int ICustomTabsCallbackStubProxy = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
        public LayoutNode.UsageByParent ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;

        public MeasurePassDelegate() {
            IntOffset.Companion companion = IntOffset.INSTANCE;
            this.WakelockPlusApiCompanioncodec2 = IntOffset.Companion.FlutterError();
            this.ICustomTabsCallbackStub = true;
            this.ColorUtilsCompanion = new LayoutNodeAlignmentLines(this);
            this.FlutterError = new MutableVector<>(new MeasurePassDelegate[16]);
            this.ColorUtils = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion() {
                    LayoutNodeLayoutDelegate.MeasurePassDelegate.ColorUtilsCompanion(this.IsEnabledMessage);
                    this.IsEnabledMessage.ColorUtilsCompanion(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(AlignmentLinesOwner alignmentLinesOwner) {
                            ColorUtils(alignmentLinesOwner);
                            return Unit.INSTANCE;
                        }

                        public final void ColorUtils(AlignmentLinesOwner alignmentLinesOwner) {
                            alignmentLinesOwner.getColorUtilsCompanion().ToggleMessageCompanion = false;
                        }
                    });
                    MeasureResult measureResult = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage().ToggleMessage;
                    if (measureResult != null) {
                        measureResult.WakelockPlusApiCompanionExternalSyntheticLambda1();
                        LayoutNodeLayoutDelegate.MeasurePassDelegate.FlutterError(this.IsEnabledMessage);
                        this.IsEnabledMessage.ColorUtilsCompanion(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(AlignmentLinesOwner alignmentLinesOwner) {
                                ColorUtilsCompanion(alignmentLinesOwner);
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtilsCompanion(AlignmentLinesOwner alignmentLinesOwner) {
                                alignmentLinesOwner.getColorUtilsCompanion().IsEnabledMessageCompanion = alignmentLinesOwner.getColorUtilsCompanion().ToggleMessageCompanion;
                            }
                        });
                        return;
                    }
                    throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
                }

                {
                    super(0);
                }
            };
            IntOffset.Companion companion2 = IntOffset.INSTANCE;
            this.ICustomTabsServiceStubProxy = IntOffset.Companion.FlutterError();
            this.ICustomTabsService = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$placeOuterCoordinatorBlock$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    NodeCoordinator nodeCoordinator = layoutNodeLayoutDelegate.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.WakelockPlusApiCodec;
                    if (nodeCoordinator == null || nodeCoordinator.getMessages_gKt() == null) {
                        LayoutNodeKt.IsEnabledMessage(layoutNodeLayoutDelegate.IsEnabledMessage).WakelockPlusApiCompanionExternalSyntheticLambda0();
                    }
                    LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNodeLayoutDelegate;
                    Function1 function1 = measurePassDelegate.ICustomTabsCallback_Parcel;
                    if (function1 == null) {
                        Placeable.PlacementScope.IsEnabledMessage(layoutNodeLayoutDelegate.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion, measurePassDelegate.ICustomTabsServiceStubProxy, measurePassDelegate.IEngagementSignalsCallback);
                    } else {
                        Placeable.PlacementScope.FlutterError(layoutNodeLayoutDelegate.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion, measurePassDelegate.ICustomTabsServiceStubProxy, measurePassDelegate.IEngagementSignalsCallback, function1);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
        }

        public static final /* synthetic */ void ColorUtilsCompanion(MeasurePassDelegate measurePassDelegate) {
            LayoutNodeLayoutDelegate.this.CoroutineDebuggingKt = 0;
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    MeasurePassDelegate wakelockPlusApiCompanionExternalSyntheticLambda1 = layoutNodeArr[i2].ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1();
                    wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsServiceStub = wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsCallbackStubProxy;
                    wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsCallbackStubProxy = Integer.MAX_VALUE;
                    wakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanion = false;
                    if (wakelockPlusApiCompanionExternalSyntheticLambda1.ArtificialStackFrames == LayoutNode.UsageByParent.InLayoutBlock) {
                        wakelockPlusApiCompanionExternalSyntheticLambda1.ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        public static final /* synthetic */ void FlutterError(MeasurePassDelegate measurePassDelegate) {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArr[i2];
                    if (layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsServiceStub != layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy) {
                        layoutNode.ICustomTabsCallbackStub();
                        layoutNode.ICustomTabsService();
                        if (layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy == Integer.MAX_VALUE) {
                            layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1()._CREATION();
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        public final Constraints WakelockPlusApiCodec() {
            if (this._BOUNDARY) {
                return Constraints.IsEnabledMessageCompanion(getToggleMessage());
            }
            return null;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final NodeCoordinator ColorUtils() {
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage();
        }

        public final List<MeasurePassDelegate> WakelockPlusApiCompanionExternalSyntheticLambda1() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            if (layoutNode.ICustomTabsServiceStubProxy > 0) {
                layoutNode.ToggleMessageCompanion();
            }
            if (this.ColorUtils) {
                LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
                MutableVector<MeasurePassDelegate> mutableVector = this.FlutterError;
                MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode2.ICustomTabsCallback();
                int i = mutableVectorICustomTabsCallback.ColorUtils;
                if (i > 0) {
                    LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                    int i2 = 0;
                    do {
                        LayoutNode layoutNode3 = layoutNodeArr[i2];
                        if (mutableVector.ColorUtils > i2) {
                            MeasurePassDelegate wakelockPlusApiCompanionExternalSyntheticLambda1 = layoutNode3.getICustomTabsCallback().getWakelockPlusApiCompanionExternalSyntheticLambda1();
                            MeasurePassDelegate[] measurePassDelegateArr = mutableVector.IsEnabledMessage;
                            MeasurePassDelegate measurePassDelegate = measurePassDelegateArr[i2];
                            measurePassDelegateArr[i2] = wakelockPlusApiCompanionExternalSyntheticLambda1;
                        } else {
                            mutableVector.FlutterError(layoutNode3.getICustomTabsCallback().getWakelockPlusApiCompanionExternalSyntheticLambda1());
                        }
                        i2++;
                    } while (i2 < i);
                }
                mutableVector.IsEnabledMessageCompanion(layoutNode2.WakelockPlusApiCompanionExternalSyntheticLambda1().size(), mutableVector.ColorUtils);
                this.ColorUtils = false;
                MutableVector<MeasurePassDelegate> mutableVector2 = this.FlutterError;
                List<MeasurePassDelegate> list = mutableVector2.ColorUtilsCompanion;
                if (list != null) {
                    return list;
                }
                MutableVector.MutableVectorList mutableVectorList = new MutableVector.MutableVectorList(mutableVector2);
                mutableVector2.ColorUtilsCompanion = mutableVectorList;
                return mutableVectorList;
            }
            MutableVector<MeasurePassDelegate> mutableVector3 = this.FlutterError;
            List<MeasurePassDelegate> list2 = mutableVector3.ColorUtilsCompanion;
            if (list2 != null) {
                return list2;
            }
            MutableVector.MutableVectorList mutableVectorList2 = new MutableVector.MutableVectorList(mutableVector3);
            mutableVector3.ColorUtilsCompanion = mutableVectorList2;
            return mutableVectorList2;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void ToggleMessageCompanion() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            getColorUtilsCompanion().ColorUtilsCompanion();
            if (LayoutNodeLayoutDelegate.this.WakelockPlusApi) {
                ICustomTabsService();
            }
            if (LayoutNodeLayoutDelegate.this.ToggleMessage || (!this.IsEnabledMessage && !((LookaheadCapablePlaceable) LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage()).ColorUtils && LayoutNodeLayoutDelegate.this.WakelockPlusApi)) {
                LayoutNodeLayoutDelegate.this.WakelockPlusApi = false;
                LayoutNode.LayoutState layoutState = LayoutNodeLayoutDelegate.this.Messages_gKt;
                LayoutNodeLayoutDelegate.this.Messages_gKt = LayoutNode.LayoutState.LayingOut;
                LayoutNodeLayoutDelegate.this.IsEnabledMessageCompanion(false);
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
                LayoutNodeKt.IsEnabledMessage(layoutNode).getWrite().ColorUtilsCompanion(layoutNode, false, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                LayoutNodeLayoutDelegate.this.Messages_gKt = layoutState;
                if (((LookaheadCapablePlaceable) LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage()).ColorUtils && LayoutNodeLayoutDelegate.this.ColorUtils) {
                    LayoutNode.ColorUtils(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
                }
                LayoutNodeLayoutDelegate.this.ToggleMessage = false;
            }
            if (getColorUtilsCompanion().ToggleMessageCompanion) {
                getColorUtilsCompanion().IsEnabledMessageCompanion = true;
            }
            if (getColorUtilsCompanion().ColorUtilsCompanion) {
                AlignmentLines colorUtilsCompanion = getColorUtilsCompanion();
                colorUtilsCompanion.ColorUtilsCompanion();
                if (colorUtilsCompanion.WakelockPlusApiCompanion != null) {
                    getColorUtilsCompanion().ColorUtils();
                }
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        }

        public final void ICustomTabsCallback() {
            this.ICustomTabsCallbackDefault = true;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            float f = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda0;
            LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            NodeCoordinator nodeCoordinator = layoutNode2.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
            InnerNodeCoordinator isEnabledMessage = layoutNode2.ICustomTabsCallback_Parcel.getIsEnabledMessage();
            while (nodeCoordinator != isEnabledMessage) {
                Intrinsics.checkNotNull(nodeCoordinator, "");
                LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinator;
                f += layoutModifierNodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda0;
                nodeCoordinator = layoutModifierNodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            if (f != this.IEngagementSignalsCallback_Parcel) {
                this.IEngagementSignalsCallback_Parcel = f;
                if (layoutNode != null) {
                    layoutNode.ICustomTabsCallbackStub();
                }
                if (layoutNode != null) {
                    layoutNode.ICustomTabsService();
                }
            }
            if (!this.ToggleMessage) {
                if (layoutNode != null) {
                    layoutNode.ICustomTabsService();
                }
                _BOUNDARY();
                if (this.ICustomTabsService_Parcel && layoutNode != null) {
                    LayoutNode.ColorUtils(layoutNode);
                }
            }
            if (layoutNode == null) {
                this.ICustomTabsCallbackStubProxy = 0;
            } else if (!this.ICustomTabsService_Parcel && layoutNode.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.LayingOut) {
                if (this.ICustomTabsCallbackStubProxy == Integer.MAX_VALUE) {
                    this.ICustomTabsCallbackStubProxy = layoutNode.getICustomTabsCallback().CoroutineDebuggingKt;
                    layoutNode.getICustomTabsCallback().CoroutineDebuggingKt++;
                } else {
                    throw new IllegalStateException("Place was called on a node which was placed already".toString());
                }
            }
            ToggleMessageCompanion();
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable ColorUtilsCompanion(long p0) {
            LayoutNode.UsageByParent usageByParent;
            if (LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 == LayoutNode.UsageByParent.NotUsed) {
                LayoutNodeLayoutDelegate.this.IsEnabledMessage.ArtificialStackFrames();
            }
            if (LayoutNodeLayoutDelegateKt.ColorUtils(LayoutNodeLayoutDelegate.this.IsEnabledMessage)) {
                LookaheadPassDelegate lookaheadPassDelegate = LayoutNodeLayoutDelegate.this.WakelockPlusApiCodec;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                lookaheadPassDelegate.ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                lookaheadPassDelegate.ColorUtilsCompanion(p0);
            }
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
            if (layoutNode2 != null) {
                if (this.ArtificialStackFrames == LayoutNode.UsageByParent.NotUsed || layoutNode.WakelockPlusApiCompanion) {
                    int i = WhenMappings.$EnumSwitchMapping$0[layoutNode2.ICustomTabsCallback.Messages_gKt.ordinal()];
                    if (i == 1) {
                        usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
                    } else if (i == 2) {
                        usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
                    } else {
                        StringBuilder sb = new StringBuilder("Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                        sb.append(layoutNode2.ICustomTabsCallback.Messages_gKt);
                        throw new IllegalStateException(sb.toString());
                    }
                    this.ArtificialStackFrames = usageByParent;
                } else {
                    throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()".toString());
                }
            } else {
                this.ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
            }
            FlutterError(p0);
            return this;
        }

        public final boolean FlutterError(long p0) {
            boolean z = true;
            if (!LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCodec) {
                Owner ownerIsEnabledMessage = LayoutNodeKt.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
                while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                    layoutNode = layoutNode.ToggleMessageCompanion;
                }
                LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanion = LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanion || (layoutNode != null && layoutNode.WakelockPlusApiCompanion);
                if (!LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback.ArtificialStackFrames && Constraints.IsEnabledMessage(getToggleMessage(), p0)) {
                    ownerIsEnabledMessage.IsEnabledMessageCompanion(LayoutNodeLayoutDelegate.this.IsEnabledMessage, false);
                    LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsServiceStubProxy();
                    return false;
                }
                getColorUtilsCompanion().ToggleMessage = false;
                ColorUtilsCompanion(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$remeasure$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(AlignmentLinesOwner alignmentLinesOwner) {
                        ColorUtilsCompanion(alignmentLinesOwner);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(AlignmentLinesOwner alignmentLinesOwner) {
                        alignmentLinesOwner.getColorUtilsCompanion().Messages_gKt = false;
                    }
                });
                this._BOUNDARY = true;
                long jToggleMessageCompanion = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.ToggleMessageCompanion();
                Messages_gKt(p0);
                LayoutNodeLayoutDelegate.IsEnabledMessageCompanion(LayoutNodeLayoutDelegate.this, p0);
                if (IntSize.IsEnabledMessageCompanion(LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.ToggleMessageCompanion(), jToggleMessageCompanion) && LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.Messages_gKt == this.Messages_gKt && LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.IsEnabledMessage == this.IsEnabledMessage) {
                    z = false;
                }
                WakelockPlusApiCompanion(IntSizeKt.FlutterError(LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.Messages_gKt, LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.IsEnabledMessage));
                return z;
            }
            throw new IllegalArgumentException("measure is called on a deactivated node".toString());
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int WakelockPlusApiCompanioncodec2() {
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int ToggleMessage() {
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.ToggleMessage();
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int IsEnabledMessageCompanion(AlignmentLine p0) {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if ((layoutNode != null ? layoutNode.ICustomTabsCallback.Messages_gKt : null) != LayoutNode.LayoutState.Measuring) {
                LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
                while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                    layoutNode2 = layoutNode2.ToggleMessageCompanion;
                }
                if ((layoutNode2 != null ? layoutNode2.ICustomTabsCallback.Messages_gKt : null) == LayoutNode.LayoutState.LayingOut) {
                    getColorUtilsCompanion().ToggleMessageCompanion = true;
                }
            } else {
                getColorUtilsCompanion().Messages_gKt = true;
            }
            this.IsEnabledMessage = true;
            int iIsEnabledMessageCompanion = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.IsEnabledMessageCompanion(p0);
            this.IsEnabledMessage = false;
            return iIsEnabledMessageCompanion;
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final void FlutterError(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
            this.WakelockPlusApiCompanion = true;
            if (!IntOffset.IsEnabledMessageCompanion(p0, this.WakelockPlusApiCompanioncodec2)) {
                if (LayoutNodeLayoutDelegate.this.IsEnabledMessageCompanion || LayoutNodeLayoutDelegate.this.ColorUtils) {
                    LayoutNodeLayoutDelegate.this.WakelockPlusApi = true;
                }
                CoroutineDebuggingKt();
            }
            boolean z = false;
            if (LayoutNodeLayoutDelegateKt.ColorUtils(LayoutNodeLayoutDelegate.this.IsEnabledMessage)) {
                NodeCoordinator nodeCoordinator = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.WakelockPlusApiCodec;
                if (nodeCoordinator == null || nodeCoordinator.getMessages_gKt() == null) {
                    LayoutNodeKt.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage).WakelockPlusApiCompanionExternalSyntheticLambda0();
                }
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.WakelockPlusApiCodec;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                LayoutNode layoutNode = layoutNodeLayoutDelegate.IsEnabledMessage.ToggleMessageCompanion;
                while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                    layoutNode = layoutNode.ToggleMessageCompanion;
                }
                if (layoutNode != null) {
                    layoutNode.getICustomTabsCallback().WakelockPlusApiCompanioncodec2 = 0;
                }
                lookaheadPassDelegate.ICustomTabsCallback_Parcel = Integer.MAX_VALUE;
                Placeable.PlacementScope.IsEnabledMessage(lookaheadPassDelegate, IntOffset.ColorUtilsCompanion(p0), IntOffset.ToggleMessageCompanion(p0), 0.0f);
            }
            LookaheadPassDelegate lookaheadPassDelegate2 = LayoutNodeLayoutDelegate.this.WakelockPlusApiCodec;
            if (lookaheadPassDelegate2 != null && !lookaheadPassDelegate2.ICustomTabsService) {
                z = true;
            }
            if (!(true ^ z)) {
                throw new IllegalArgumentException("Error: Placement happened before lookahead.".toString());
            }
            ColorUtils(p0, p1, p2);
        }

        final void ColorUtils(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
            if (!LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCodec) {
                LayoutNodeLayoutDelegate.this.Messages_gKt = LayoutNode.LayoutState.LayingOut;
                this.WakelockPlusApiCompanioncodec2 = p0;
                this.WakelockPlusApiCodec = p1;
                this.ToggleMessageCompanion = p2;
                this.IEngagementSignalsCallbackDefault = true;
                this.ICustomTabsCallbackDefault = false;
                Owner ownerIsEnabledMessage = LayoutNodeKt.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
                if (!LayoutNodeLayoutDelegate.this.WakelockPlusApi && this.ToggleMessage) {
                    LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.IsEnabledMessage(p0, p1, p2);
                    ICustomTabsCallback();
                } else {
                    getColorUtilsCompanion().WakelockPlusApi = false;
                    LayoutNodeLayoutDelegate.this.ColorUtils(false);
                    this.ICustomTabsCallback_Parcel = p2;
                    this.ICustomTabsServiceStubProxy = p0;
                    this.IEngagementSignalsCallback = p1;
                    ownerIsEnabledMessage.getWrite().FlutterError(LayoutNodeLayoutDelegate.this.IsEnabledMessage, false, this.ICustomTabsService);
                    this.ICustomTabsCallback_Parcel = null;
                }
                LayoutNodeLayoutDelegate.this.Messages_gKt = LayoutNode.LayoutState.Idle;
                return;
            }
            throw new IllegalArgumentException("place is called on a deactivated node".toString());
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessageCompanion(int p0) {
            ICustomTabsCallbackStubProxy();
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtils(int p0) {
            ICustomTabsCallbackStubProxy();
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.ColorUtils(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessage(int p0) {
            ICustomTabsCallbackStubProxy();
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.IsEnabledMessage(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtilsCompanion(int p0) {
            ICustomTabsCallbackStubProxy();
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.ColorUtilsCompanion(p0);
        }

        private final void ICustomTabsCallbackStubProxy() {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage, false, false, 3);
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (layoutNode == null || LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 != LayoutNode.UsageByParent.NotUsed) {
                return;
            }
            LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            int i = WhenMappings.$EnumSwitchMapping$0[layoutNode.ICustomTabsCallback.Messages_gKt.ordinal()];
            if (i == 1) {
                usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
            } else if (i == 2) {
                usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
            } else {
                usageByParent = layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            layoutNode2.WakelockPlusApiCompanionExternalSyntheticLambda0 = usageByParent;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLinesOwner ColorUtilsCompanion() {
            LayoutNodeLayoutDelegate iCustomTabsCallback;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (layoutNode == null || (iCustomTabsCallback = layoutNode.getICustomTabsCallback()) == null) {
                return null;
            }
            return iCustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void ColorUtilsCompanion(Function1<? super AlignmentLinesOwner, Unit> p0) {
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    p0.invoke(layoutNodeArr[i2].getICustomTabsCallback().WakelockPlusApiCompanionExternalSyntheticLambda1);
                    i2++;
                } while (i2 < i);
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void Messages_gKt() {
            LayoutNode.ColorUtils(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void WakelockPlusApiCompanion() {
            LayoutNode.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage, false, false, 3);
        }

        private final void ICustomTabsService() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArr[i2];
                    if (layoutNode2.ICustomTabsCallback.ArtificialStackFrames && layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames == LayoutNode.UsageByParent.InMeasureBlock && LayoutNode.FlutterError(layoutNode2)) {
                        LayoutNode.IsEnabledMessage(layoutNodeLayoutDelegate.IsEnabledMessage, false, false, 3);
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        public final void ColorUtilsCompanion(boolean p0) {
            Owner owner;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            LayoutNode.UsageByParent usageByParent = LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (layoutNode == null || usageByParent == LayoutNode.UsageByParent.NotUsed) {
                return;
            }
            while (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0 == usageByParent) {
                LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
                while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                    layoutNode2 = layoutNode2.ToggleMessageCompanion;
                }
                if (layoutNode2 == null) {
                    break;
                } else {
                    layoutNode = layoutNode2;
                }
            }
            int i = WhenMappings.$EnumSwitchMapping$1[usageByParent.ordinal()];
            if (i == 1) {
                LayoutNode.IsEnabledMessage(layoutNode, p0, false, 2);
            } else {
                if (i == 2) {
                    if (layoutNode.CoroutineDebuggingKt || (owner = layoutNode.IEngagementSignalsCallback) == null) {
                        return;
                    }
                    owner.ColorUtils(layoutNode, false, p0);
                    return;
                }
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
        }

        private final void _BOUNDARY() {
            boolean z = this.ToggleMessage;
            this.ToggleMessage = true;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            int i = 0;
            if (!z) {
                if (layoutNode.ICustomTabsCallback.ArtificialStackFrames) {
                    LayoutNode.IsEnabledMessage(layoutNode, true, false, 2);
                } else if (layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    LayoutNode.FlutterError(layoutNode, true, false, 2);
                }
            }
            NodeCoordinator nodeCoordinator = layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda1;
            for (NodeCoordinator nodeCoordinator2 = layoutNode.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion; !Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                if (nodeCoordinator2.WakelockPlusApi) {
                    OwnedLayer ownedLayer = nodeCoordinator2.Messages_gKt;
                    if (ownedLayer != null) {
                        ownedLayer.invalidate();
                    } else {
                        NodeCoordinator nodeCoordinator3 = nodeCoordinator2.WakelockPlusApiCodec;
                        if (nodeCoordinator3 != null) {
                            while (true) {
                                OwnedLayer ownedLayer2 = nodeCoordinator3.Messages_gKt;
                                if (ownedLayer2 != null) {
                                    ownedLayer2.invalidate();
                                    break;
                                } else {
                                    nodeCoordinator3 = nodeCoordinator3.WakelockPlusApiCodec;
                                    if (nodeCoordinator3 != null) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode.ICustomTabsCallback();
            int i2 = mutableVectorICustomTabsCallback.ColorUtils;
            if (i2 > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                do {
                    LayoutNode layoutNode2 = layoutNodeArr[i];
                    if (layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy != Integer.MAX_VALUE) {
                        layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1()._BOUNDARY();
                        LayoutNode.ColorUtilsCompanion(layoutNode2);
                    }
                    i++;
                } while (i < i2);
            }
        }

        private final void _CREATION() {
            if (this.ToggleMessage) {
                int i = 0;
                this.ToggleMessage = false;
                MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
                int i2 = mutableVectorICustomTabsCallback.ColorUtils;
                if (i2 > 0) {
                    LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                    do {
                        layoutNodeArr[i].ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1()._CREATION();
                        i++;
                    } while (i < i2);
                }
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final Map<AlignmentLine, Integer> IsEnabledMessageCompanion() {
            if (!this.IsEnabledMessage) {
                if (LayoutNodeLayoutDelegate.this.Messages_gKt == LayoutNode.LayoutState.Measuring) {
                    getColorUtilsCompanion().ToggleMessage = true;
                    if (getColorUtilsCompanion().ColorUtilsCompanion) {
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                        layoutNodeLayoutDelegate.WakelockPlusApi = true;
                        layoutNodeLayoutDelegate.ToggleMessage = true;
                    }
                } else {
                    getColorUtilsCompanion().WakelockPlusApi = true;
                }
            }
            ((LookaheadCapablePlaceable) LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage()).ColorUtils = true;
            ToggleMessageCompanion();
            ((LookaheadCapablePlaceable) LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage()).ColorUtils = false;
            return getColorUtilsCompanion().ColorUtils;
        }

        public final void CoroutineDebuggingKt() {
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback;
            int i;
            if (LayoutNodeLayoutDelegate.this.ColorUtilsCompanion <= 0 || (i = (mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback()).ColorUtils) <= 0) {
                return;
            }
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                LayoutNodeLayoutDelegate iCustomTabsCallback = layoutNode.getICustomTabsCallback();
                if ((iCustomTabsCallback.ColorUtils || iCustomTabsCallback.IsEnabledMessageCompanion) && !iCustomTabsCallback.WakelockPlusApi) {
                    LayoutNode.ColorUtils(layoutNode);
                }
                iCustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().CoroutineDebuggingKt();
                i2++;
            } while (i2 < i);
        }

        public final boolean ICustomTabsCallbackDefault() {
            if ((this.ICustomTabsServiceDefault == null && LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getICustomTabsServiceDefault() == null) || !this.ICustomTabsCallbackStub) {
                return false;
            }
            this.ICustomTabsCallbackStub = false;
            this.ICustomTabsServiceDefault = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getICustomTabsServiceDefault();
            return true;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final boolean getToggleMessage() {
            return this.ToggleMessage;
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[LayoutNode.LayoutState.values().length];
                try {
                    iArr[LayoutNode.LayoutState.Measuring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[LayoutNode.UsageByParent.values().length];
                try {
                    iArr2[LayoutNode.UsageByParent.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[LayoutNode.UsageByParent.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final Object getICustomTabsServiceDefault() {
            return this.ICustomTabsServiceDefault;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final AlignmentLines getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u001a\u0010\u000e\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0015J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001d\u0010\u0012J=\u0010$\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0019\u0010#\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\"H\u0014ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0018\u0010$\u001a\u00020&2\u0006\u0010\r\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b$\u0010'J\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u0012J\r\u0010*\u001a\u00020&¢\u0006\u0004\b*\u0010+R\u001e\u0010\u0016\u001a\f\u0012\b\u0012\u00060\u0000R\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u001a\u0010\u000e\u001a\u00020/8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u00100\u001a\u0004\b\u0019\u00101R\u001e\u0010\u0019\u001a\f\u0012\b\u0012\u00060\u0000R\u00020-028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u0010$\u001a\u00020&8\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0019\u00105R\u0016\u0010\t\u001a\u00020&8\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0014\u00108\u001a\u0002068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u00107R\u001c\u00109\u001a\u00020&8\u0017@\u0017X\u0097\f¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b9\u0010+R?\u0010(\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\"2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0000@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010:R!\u0010)\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u001e8\u0000@BX\u0081\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b9\u0010;R\u001e\u0010\u0011\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u001f8\u0000@BX\u0081\u000e¢\u0006\u0006\n\u0004\b)\u0010<R\u001e\u0010=\u001a\u00020&2\u0006\u0010\r\u001a\u00020&8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b(\u00105R\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b8\u0010>R\u0016\u0010@\u001a\u00020?8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u00103\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010BR\u0016\u0010D\u001a\u00020&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u00105R\u0014\u0010\u001b\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010BR\u0016\u0010\u0013\u001a\u00020&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u00105R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010ER(\u0010*\u001a\u0004\u0018\u00010F2\b\u0010\r\u001a\u0004\u0018\u00010F8\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b$\u0010IR\u0016\u0010\u001d\u001a\u00020&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u00105R\u0016\u0010K\u001a\u00020\b8\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b3\u0010JR\u0016\u0010L\u001a\u00020&8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b=\u00105R\u001e\u0010G\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b8\u0002@BX\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010JR\u0016\u0010C\u001a\u00020&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "<init>", "(Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;)V", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessageCompanion", "()Ljava/util/Map;", "Lkotlin/Function1;", "", "p0", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)V", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "ToggleMessageCompanion", "()V", "_BOUNDARY", "CoroutineDebuggingKt", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessage", "WakelockPlusApiCodec", "ICustomTabsCallbackDefault", "ICustomTabsServiceDefault", "ICustomTabsCallback", "Landroidx/compose/ui/unit/IntOffset;", "", "p1", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "p2", "FlutterError", "(JFLkotlin/jvm/functions/Function1;)V", "", "(J)Z", "Messages_gKt", "WakelockPlusApiCompanion", "_CREATION", "()Z", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/AlignmentLines;", "Landroidx/compose/ui/node/AlignmentLines;", "()Landroidx/compose/ui/node/AlignmentLines;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/util/List;", "Z", "Landroidx/compose/ui/node/NodeCoordinator;", "()Landroidx/compose/ui/node/NodeCoordinator;", "ToggleMessage", "WakelockPlusApi", "Lkotlin/jvm/functions/Function1;", "J", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "ArtificialStackFrames", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "()I", "ICustomTabsCallbackStub", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "", "ICustomTabsCallbackStubProxy", "Ljava/lang/Object;", "()Ljava/lang/Object;", "I", "ICustomTabsCallback_Parcel", "ICustomTabsService"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class LookaheadPassDelegate extends Placeable implements Measurable, AlignmentLinesOwner {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public boolean IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
        private final MutableVector<LookaheadPassDelegate> ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public boolean WakelockPlusApi;

        /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
        private final AlignmentLines ColorUtilsCompanion;

        /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
        private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

        /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
        private Object _CREATION;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        boolean FlutterError;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        boolean WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        Constraints WakelockPlusApiCodec;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        public Function1<? super GraphicsLayerScope, Unit> Messages_gKt;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        public long WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        boolean ICustomTabsCallback;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion */
        public float ToggleMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
        boolean _BOUNDARY;

        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
        boolean ICustomTabsService;

        /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
        boolean ICustomTabsCallbackStub;

        /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
        int ICustomTabsCallbackStubProxy = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
        int ICustomTabsCallback_Parcel = Integer.MAX_VALUE;
        public LayoutNode.UsageByParent ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;

        public LookaheadPassDelegate() {
            IntOffset.Companion companion = IntOffset.INSTANCE;
            this.WakelockPlusApiCompanion = IntOffset.Companion.FlutterError();
            this.ColorUtilsCompanion = new LookaheadAlignmentLines(this);
            this.ColorUtils = new MutableVector<>(new LookaheadPassDelegate[16]);
            this.FlutterError = true;
            this.ICustomTabsCallback = true;
            this._CREATION = LayoutNodeLayoutDelegate.this.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsServiceDefault;
        }

        public static final /* synthetic */ void ColorUtils(LookaheadPassDelegate lookaheadPassDelegate) {
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeArr[i2].getICustomTabsCallback().WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(lookaheadPassDelegate2);
                    int i3 = lookaheadPassDelegate2.ICustomTabsCallbackStubProxy;
                    int i4 = lookaheadPassDelegate2.ICustomTabsCallback_Parcel;
                    if (i3 != i4 && i4 == Integer.MAX_VALUE) {
                        lookaheadPassDelegate2.CoroutineDebuggingKt();
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        public static final /* synthetic */ void IsEnabledMessageCompanion(LookaheadPassDelegate lookaheadPassDelegate) {
            int i = 0;
            LayoutNodeLayoutDelegate.this.WakelockPlusApiCompanioncodec2 = 0;
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
            int i2 = mutableVectorICustomTabsCallback.ColorUtils;
            if (i2 > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                do {
                    LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeArr[i].getICustomTabsCallback().WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(lookaheadPassDelegate2);
                    lookaheadPassDelegate2.ICustomTabsCallbackStubProxy = lookaheadPassDelegate2.ICustomTabsCallback_Parcel;
                    lookaheadPassDelegate2.ICustomTabsCallback_Parcel = Integer.MAX_VALUE;
                    if (lookaheadPassDelegate2.ArtificialStackFrames == LayoutNode.UsageByParent.InLayoutBlock) {
                        lookaheadPassDelegate2.ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                    }
                    i++;
                } while (i < i2);
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final NodeCoordinator ColorUtils() {
            return LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage();
        }

        public final List<LookaheadPassDelegate> WakelockPlusApiCompanionExternalSyntheticLambda1() {
            LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
            if (!this.FlutterError) {
                MutableVector<LookaheadPassDelegate> mutableVector = this.ColorUtils;
                List<LookaheadPassDelegate> list = mutableVector.ColorUtilsCompanion;
                if (list != null) {
                    return list;
                }
                MutableVector.MutableVectorList mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
                mutableVector.ColorUtilsCompanion = mutableVectorList;
                return mutableVectorList;
            }
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            MutableVector<LookaheadPassDelegate> mutableVector2 = this.ColorUtils;
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArr[i2];
                    if (mutableVector2.ColorUtils <= i2) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode2.getICustomTabsCallback().WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(lookaheadPassDelegate);
                        mutableVector2.FlutterError(lookaheadPassDelegate);
                    } else {
                        LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode2.getICustomTabsCallback().WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(lookaheadPassDelegate2);
                        LookaheadPassDelegate[] lookaheadPassDelegateArr = mutableVector2.IsEnabledMessage;
                        LookaheadPassDelegate lookaheadPassDelegate3 = lookaheadPassDelegateArr[i2];
                        lookaheadPassDelegateArr[i2] = lookaheadPassDelegate2;
                    }
                    i2++;
                } while (i2 < i);
            }
            mutableVector2.IsEnabledMessageCompanion(layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda1().size(), mutableVector2.ColorUtils);
            this.FlutterError = false;
            MutableVector<LookaheadPassDelegate> mutableVector3 = this.ColorUtils;
            List<LookaheadPassDelegate> list2 = mutableVector3.ColorUtilsCompanion;
            if (list2 != null) {
                return list2;
            }
            MutableVector.MutableVectorList mutableVectorList2 = new MutableVector.MutableVectorList(mutableVector3);
            mutableVector3.ColorUtilsCompanion = mutableVectorList2;
            return mutableVectorList2;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void ToggleMessageCompanion() {
            this.WakelockPlusApiCompanioncodec2 = true;
            getColorUtilsCompanion().ColorUtilsCompanion();
            if (LayoutNodeLayoutDelegate.this.ToggleMessageCompanion) {
                ICustomTabsCallbackDefault();
            }
            final LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage().getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            if (LayoutNodeLayoutDelegate.this.WakelockPlusApiCompanion || (!this.IsEnabledMessageCompanion && !((LookaheadCapablePlaceable) flutterError).ColorUtils && LayoutNodeLayoutDelegate.this.ToggleMessageCompanion)) {
                LayoutNodeLayoutDelegate.this.ToggleMessageCompanion = false;
                LayoutNode.LayoutState layoutState = LayoutNodeLayoutDelegate.this.Messages_gKt;
                LayoutNodeLayoutDelegate.this.Messages_gKt = LayoutNode.LayoutState.LookaheadLayingOut;
                Owner ownerIsEnabledMessage = LayoutNodeKt.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
                LayoutNodeLayoutDelegate.this.IsEnabledMessageCompanion(false);
                OwnerSnapshotObserver write = ownerIsEnabledMessage.getWrite();
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
                final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                write.ColorUtilsCompanion(layoutNode, true, (Function0<Unit>) new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessageCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion() {
                        LayoutNodeLayoutDelegate.LookaheadPassDelegate.IsEnabledMessageCompanion(this.FlutterError);
                        this.FlutterError.ColorUtilsCompanion(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(AlignmentLinesOwner alignmentLinesOwner) {
                                IsEnabledMessageCompanion(alignmentLinesOwner);
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessageCompanion(AlignmentLinesOwner alignmentLinesOwner) {
                                alignmentLinesOwner.getColorUtilsCompanion().ToggleMessageCompanion = false;
                            }
                        });
                        LookaheadDelegate flutterError2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage().getFlutterError();
                        if (flutterError2 != null) {
                            boolean z = ((LookaheadCapablePlaceable) flutterError2).ColorUtils;
                            List<LayoutNode> listWakelockPlusApiCompanionExternalSyntheticLambda1 = layoutNodeLayoutDelegate.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
                            int size = listWakelockPlusApiCompanionExternalSyntheticLambda1.size();
                            for (int i = 0; i < size; i++) {
                                LookaheadDelegate flutterError3 = listWakelockPlusApiCompanionExternalSyntheticLambda1.get(i).ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.getFlutterError();
                                if (flutterError3 != null) {
                                    ((LookaheadCapablePlaceable) flutterError3).ColorUtils = z;
                                }
                            }
                        }
                        MeasureResult measureResult = flutterError.IsEnabledMessageCompanion;
                        if (measureResult != null) {
                            measureResult.WakelockPlusApiCompanionExternalSyntheticLambda1();
                            LookaheadDelegate flutterError4 = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage().getFlutterError();
                            if (flutterError4 != null) {
                                boolean z2 = ((LookaheadCapablePlaceable) flutterError4).ColorUtils;
                                List<LayoutNode> listWakelockPlusApiCompanionExternalSyntheticLambda12 = layoutNodeLayoutDelegate.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
                                int size2 = listWakelockPlusApiCompanionExternalSyntheticLambda12.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    LookaheadDelegate flutterError5 = listWakelockPlusApiCompanionExternalSyntheticLambda12.get(i2).ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.getFlutterError();
                                    if (flutterError5 != null) {
                                        ((LookaheadCapablePlaceable) flutterError5).ColorUtils = false;
                                    }
                                }
                            }
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate.ColorUtils(this.FlutterError);
                            this.FlutterError.ColorUtilsCompanion(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1.4
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(AlignmentLinesOwner alignmentLinesOwner) {
                                    ColorUtils(alignmentLinesOwner);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtils(AlignmentLinesOwner alignmentLinesOwner) {
                                    alignmentLinesOwner.getColorUtilsCompanion().IsEnabledMessageCompanion = alignmentLinesOwner.getColorUtilsCompanion().ToggleMessageCompanion;
                                }
                            });
                            return;
                        }
                        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                LayoutNodeLayoutDelegate.this.Messages_gKt = layoutState;
                if (LayoutNodeLayoutDelegate.this.ColorUtils && ((LookaheadCapablePlaceable) flutterError).ColorUtils) {
                    LayoutNode.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
                }
                LayoutNodeLayoutDelegate.this.WakelockPlusApiCompanion = false;
            }
            if (getColorUtilsCompanion().ToggleMessageCompanion) {
                getColorUtilsCompanion().IsEnabledMessageCompanion = true;
            }
            if (getColorUtilsCompanion().ColorUtilsCompanion) {
                AlignmentLines colorUtilsCompanion = getColorUtilsCompanion();
                colorUtilsCompanion.ColorUtilsCompanion();
                if (colorUtilsCompanion.WakelockPlusApiCompanion != null) {
                    getColorUtilsCompanion().ColorUtils();
                }
            }
            this.WakelockPlusApiCompanioncodec2 = false;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLinesOwner ColorUtilsCompanion() {
            LayoutNodeLayoutDelegate iCustomTabsCallback;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (layoutNode == null || (iCustomTabsCallback = layoutNode.getICustomTabsCallback()) == null) {
                return null;
            }
            return iCustomTabsCallback.WakelockPlusApiCodec;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void ColorUtilsCompanion(Function1<? super AlignmentLinesOwner, Unit> p0) {
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    LookaheadPassDelegate lookaheadPassDelegate = layoutNodeArr[i2].getICustomTabsCallback().WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(lookaheadPassDelegate);
                    p0.invoke(lookaheadPassDelegate);
                    i2++;
                } while (i2 < i);
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void Messages_gKt() {
            LayoutNode.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void WakelockPlusApiCompanion() {
            LayoutNode.FlutterError(LayoutNodeLayoutDelegate.this.IsEnabledMessage, false, false, 3);
        }

        /* JADX WARN: Removed duplicated region for block: B:86:0x003a  */
        @Override // androidx.compose.ui.layout.Measurable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.compose.ui.layout.Placeable ColorUtilsCompanion(long r6) {
            /*
                r5 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.FlutterError(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.ToggleMessageCompanion
            L8:
                r1 = 1
                if (r0 == 0) goto L12
                boolean r2 = r0.CoroutineDebuggingKt
                if (r2 != r1) goto L12
                androidx.compose.ui.node.LayoutNode r0 = r0.ToggleMessageCompanion
                goto L8
            L12:
                r2 = 0
                if (r0 == 0) goto L1a
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.ICustomTabsCallback
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.Messages_gKt
                goto L1b
            L1a:
                r0 = r2
            L1b:
                androidx.compose.ui.node.LayoutNode$LayoutState r3 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
                if (r0 == r3) goto L3a
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.FlutterError(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.ToggleMessageCompanion
            L27:
                if (r0 == 0) goto L30
                boolean r3 = r0.CoroutineDebuggingKt
                if (r3 != r1) goto L30
                androidx.compose.ui.node.LayoutNode r0 = r0.ToggleMessageCompanion
                goto L27
            L30:
                if (r0 == 0) goto L36
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.ICustomTabsCallback
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r0.Messages_gKt
            L36:
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                if (r2 != r0) goto L40
            L3a:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                r2 = 0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.ColorUtils(r0, r2)
            L40:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.FlutterError(r0)
                androidx.compose.ui.node.LayoutNode r2 = r0.ToggleMessageCompanion
            L48:
                if (r2 == 0) goto L51
                boolean r3 = r2.CoroutineDebuggingKt
                if (r3 != r1) goto L51
                androidx.compose.ui.node.LayoutNode r2 = r2.ToggleMessageCompanion
                goto L48
            L51:
                if (r2 == 0) goto La2
                androidx.compose.ui.node.LayoutNode$UsageByParent r3 = r5.ArtificialStackFrames
                androidx.compose.ui.node.LayoutNode$UsageByParent r4 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r3 == r4) goto L6a
                boolean r0 = r0.WakelockPlusApiCompanion
                if (r0 == 0) goto L5e
                goto L6a
            L5e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            L6a:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.ICustomTabsCallback
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.Messages_gKt
                int[] r3 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.WhenMappings.$EnumSwitchMapping$0
                int r0 = r0.ordinal()
                r0 = r3[r0]
                if (r0 == r1) goto L9d
                r1 = 2
                if (r0 == r1) goto L9d
                r1 = 3
                if (r0 == r1) goto L9a
                r1 = 4
                if (r0 != r1) goto L82
                goto L9a
            L82:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
                r6.<init>(r7)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r2.ICustomTabsCallback
                androidx.compose.ui.node.LayoutNode$LayoutState r7 = r7.Messages_gKt
                r6.append(r7)
                java.lang.String r6 = r6.toString()
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                r7.<init>(r6)
                throw r7
            L9a:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                goto L9f
            L9d:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            L9f:
                r5.ArtificialStackFrames = r0
                goto La6
            La2:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r5.ArtificialStackFrames = r0
            La6:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.FlutterError(r0)
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r0 != r1) goto Lbb
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.FlutterError(r0)
                r0.ArtificialStackFrames()
            Lbb:
                r5.FlutterError(r6)
                r6 = r5
                androidx.compose.ui.layout.Placeable r6 = (androidx.compose.ui.layout.Placeable) r6
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.ColorUtilsCompanion(long):androidx.compose.ui.layout.Placeable");
        }

        public final boolean FlutterError(long p0) {
            long jFlutterError;
            Constraints constraints;
            if (!LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCodec) {
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
                while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                    layoutNode = layoutNode.ToggleMessageCompanion;
                }
                LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanion = LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanion || (layoutNode != null && layoutNode.WakelockPlusApiCompanion);
                if (LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0 || (constraints = this.WakelockPlusApiCodec) == null || !Constraints.IsEnabledMessage(constraints.IsEnabledMessage, p0)) {
                    this.WakelockPlusApiCodec = Constraints.IsEnabledMessageCompanion(p0);
                    Messages_gKt(p0);
                    getColorUtilsCompanion().ToggleMessage = false;
                    ColorUtilsCompanion(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$remeasure$2
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(AlignmentLinesOwner alignmentLinesOwner) {
                            ColorUtils(alignmentLinesOwner);
                            return Unit.INSTANCE;
                        }

                        public final void ColorUtils(AlignmentLinesOwner alignmentLinesOwner) {
                            alignmentLinesOwner.getColorUtilsCompanion().Messages_gKt = false;
                        }
                    });
                    if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                        jFlutterError = getColorUtilsCompanion();
                    } else {
                        jFlutterError = IntSizeKt.FlutterError(Integer.MIN_VALUE, Integer.MIN_VALUE);
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                    LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
                    if (flutterError == null) {
                        throw new IllegalStateException("Lookahead result from lookaheadRemeasure cannot be null".toString());
                    }
                    LayoutNodeLayoutDelegate.ColorUtils(LayoutNodeLayoutDelegate.this, p0);
                    WakelockPlusApiCompanion(IntSizeKt.FlutterError(flutterError.Messages_gKt, flutterError.IsEnabledMessage));
                    return (IntSize.ColorUtilsCompanion(jFlutterError) == flutterError.Messages_gKt && IntSize.IsEnabledMessageCompanion(jFlutterError) == flutterError.IsEnabledMessage) ? false : true;
                }
                Owner owner = LayoutNodeLayoutDelegate.this.IsEnabledMessage.IEngagementSignalsCallback;
                if (owner != null) {
                    owner.IsEnabledMessageCompanion(LayoutNodeLayoutDelegate.this.IsEnabledMessage, true);
                }
                LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsServiceStubProxy();
                return false;
            }
            throw new IllegalArgumentException("measure is called on a deactivated node".toString());
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final void FlutterError(final long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
            if (!LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCodec) {
                LayoutNodeLayoutDelegate.this.Messages_gKt = LayoutNode.LayoutState.LookaheadLayingOut;
                this.ICustomTabsService = true;
                this._BOUNDARY = false;
                if (!IntOffset.IsEnabledMessageCompanion(p0, this.WakelockPlusApiCompanion)) {
                    if (LayoutNodeLayoutDelegate.this.IsEnabledMessageCompanion || LayoutNodeLayoutDelegate.this.ColorUtils) {
                        LayoutNodeLayoutDelegate.this.ToggleMessageCompanion = true;
                    }
                    WakelockPlusApiCodec();
                }
                final Owner ownerIsEnabledMessage = LayoutNodeKt.IsEnabledMessage(LayoutNodeLayoutDelegate.this.IsEnabledMessage);
                if (!LayoutNodeLayoutDelegate.this.ToggleMessageCompanion && this.WakelockPlusApi) {
                    LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
                    Intrinsics.checkNotNull(flutterError);
                    flutterError.ToggleMessage(p0);
                    ICustomTabsCallback();
                } else {
                    LayoutNodeLayoutDelegate.this.ColorUtils(false);
                    getColorUtilsCompanion().WakelockPlusApi = false;
                    OwnerSnapshotObserver write = ownerIsEnabledMessage.getWrite();
                    LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
                    final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                    write.FlutterError(layoutNode, true, (Function0<Unit>) new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$placeAt$2
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Unit invoke() {
                            ColorUtilsCompanion();
                            return Unit.INSTANCE;
                        }

                        public final void ColorUtilsCompanion() {
                            LookaheadDelegate flutterError2;
                            Placeable.PlacementScope messages_gKt = null;
                            if (LayoutNodeLayoutDelegateKt.ColorUtils(layoutNodeLayoutDelegate.IsEnabledMessage)) {
                                NodeCoordinator nodeCoordinator = layoutNodeLayoutDelegate.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.WakelockPlusApiCodec;
                                if (nodeCoordinator != null) {
                                    messages_gKt = nodeCoordinator.getMessages_gKt();
                                }
                            } else {
                                NodeCoordinator nodeCoordinator2 = layoutNodeLayoutDelegate.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.WakelockPlusApiCodec;
                                if (nodeCoordinator2 != null && (flutterError2 = nodeCoordinator2.getFlutterError()) != null) {
                                    messages_gKt = flutterError2.getMessages_gKt();
                                }
                            }
                            if (messages_gKt == null) {
                                ownerIsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
                            }
                            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNodeLayoutDelegate;
                            long j = p0;
                            LookaheadDelegate flutterError3 = layoutNodeLayoutDelegate2.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
                            Intrinsics.checkNotNull(flutterError3);
                            Placeable.PlacementScope.IsEnabledMessage(flutterError3, j, 0.0f);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }
                    });
                }
                this.WakelockPlusApiCompanion = p0;
                this.ToggleMessageCompanion = p1;
                this.Messages_gKt = p2;
                LayoutNodeLayoutDelegate.this.Messages_gKt = LayoutNode.LayoutState.Idle;
                return;
            }
            throw new IllegalArgumentException("place is called on a deactivated node".toString());
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int WakelockPlusApiCompanioncodec2() {
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return flutterError.WakelockPlusApiCompanioncodec2();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int ToggleMessage() {
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return flutterError.ToggleMessage();
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int IsEnabledMessageCompanion(AlignmentLine p0) {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if ((layoutNode != null ? layoutNode.ICustomTabsCallback.Messages_gKt : null) != LayoutNode.LayoutState.LookaheadMeasuring) {
                LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
                while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                    layoutNode2 = layoutNode2.ToggleMessageCompanion;
                }
                if ((layoutNode2 != null ? layoutNode2.ICustomTabsCallback.Messages_gKt : null) == LayoutNode.LayoutState.LookaheadLayingOut) {
                    getColorUtilsCompanion().ToggleMessageCompanion = true;
                }
            } else {
                getColorUtilsCompanion().Messages_gKt = true;
            }
            this.IsEnabledMessageCompanion = true;
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            int iIsEnabledMessageCompanion = flutterError.IsEnabledMessageCompanion(p0);
            this.IsEnabledMessageCompanion = false;
            return iIsEnabledMessageCompanion;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessageCompanion(int p0) {
            ICustomTabsServiceDefault();
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return flutterError.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtils(int p0) {
            ICustomTabsServiceDefault();
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return flutterError.ColorUtils(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessage(int p0) {
            ICustomTabsServiceDefault();
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return flutterError.IsEnabledMessage(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtilsCompanion(int p0) {
            ICustomTabsServiceDefault();
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return flutterError.ColorUtilsCompanion(p0);
        }

        private final void ICustomTabsServiceDefault() {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode.FlutterError(LayoutNodeLayoutDelegate.this.IsEnabledMessage, false, false, 3);
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (layoutNode == null || LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 != LayoutNode.UsageByParent.NotUsed) {
                return;
            }
            LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            int i = WhenMappings.$EnumSwitchMapping$0[layoutNode.ICustomTabsCallback.Messages_gKt.ordinal()];
            if (i == 2) {
                usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
            } else if (i == 3) {
                usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
            } else {
                usageByParent = layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            layoutNode2.WakelockPlusApiCompanionExternalSyntheticLambda0 = usageByParent;
        }

        public final void ICustomTabsCallback() {
            this._BOUNDARY = true;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (!this.WakelockPlusApi) {
                _BOUNDARY();
                if (this.ICustomTabsCallbackStub && layoutNode != null) {
                    LayoutNode.IsEnabledMessage(layoutNode);
                }
            }
            if (layoutNode == null) {
                this.ICustomTabsCallback_Parcel = 0;
            } else if (!this.ICustomTabsCallbackStub && (layoutNode.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.LayingOut || layoutNode.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.LookaheadLayingOut)) {
                if (this.ICustomTabsCallback_Parcel == Integer.MAX_VALUE) {
                    this.ICustomTabsCallback_Parcel = layoutNode.getICustomTabsCallback().WakelockPlusApiCompanioncodec2;
                    layoutNode.getICustomTabsCallback().WakelockPlusApiCompanioncodec2++;
                } else {
                    throw new IllegalStateException("Place was called on a node which was placed already".toString());
                }
            }
            ToggleMessageCompanion();
        }

        private final void ICustomTabsCallbackDefault() {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode.ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArr[i2];
                    if (layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode2.ICustomTabsCallback.WakelockPlusApiCodec;
                        if (lookaheadPassDelegate == null || (usageByParent = lookaheadPassDelegate.ArtificialStackFrames) == null) {
                            usageByParent = LayoutNode.UsageByParent.NotUsed;
                        }
                        if (usageByParent == LayoutNode.UsageByParent.InMeasureBlock) {
                            LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode2.getICustomTabsCallback().WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(lookaheadPassDelegate2);
                            LookaheadPassDelegate lookaheadPassDelegate3 = layoutNode2.getICustomTabsCallback().WakelockPlusApiCodec;
                            Constraints constraints = lookaheadPassDelegate3 != null ? lookaheadPassDelegate3.WakelockPlusApiCodec : null;
                            Intrinsics.checkNotNull(constraints);
                            if (lookaheadPassDelegate2.FlutterError(constraints.IsEnabledMessage)) {
                                LayoutNode.FlutterError(layoutNodeLayoutDelegate.IsEnabledMessage, false, false, 3);
                            }
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        private final void _BOUNDARY() {
            boolean z = this.WakelockPlusApi;
            this.WakelockPlusApi = true;
            int i = 0;
            if (!z && LayoutNodeLayoutDelegate.this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                LayoutNode.FlutterError(LayoutNodeLayoutDelegate.this.IsEnabledMessage, true, false, 2);
            }
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
            int i2 = mutableVectorICustomTabsCallback.ColorUtils;
            if (i2 > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i];
                    if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy != Integer.MAX_VALUE) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(lookaheadPassDelegate);
                        lookaheadPassDelegate._BOUNDARY();
                        LayoutNode.ColorUtilsCompanion(layoutNode);
                    }
                    i++;
                } while (i < i2);
            }
        }

        private final void CoroutineDebuggingKt() {
            if (this.WakelockPlusApi) {
                int i = 0;
                this.WakelockPlusApi = false;
                MutableVector<LayoutNode> mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback();
                int i2 = mutableVectorICustomTabsCallback.ColorUtils;
                if (i2 > 0) {
                    LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                    do {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNodeArr[i].getICustomTabsCallback().WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(lookaheadPassDelegate);
                        lookaheadPassDelegate.CoroutineDebuggingKt();
                        i++;
                    } while (i < i2);
                }
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final Map<AlignmentLine, Integer> IsEnabledMessageCompanion() {
            if (!this.IsEnabledMessageCompanion) {
                if (LayoutNodeLayoutDelegate.this.Messages_gKt == LayoutNode.LayoutState.LookaheadMeasuring) {
                    getColorUtilsCompanion().ToggleMessage = true;
                    if (getColorUtilsCompanion().ColorUtilsCompanion) {
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                        layoutNodeLayoutDelegate.ToggleMessageCompanion = true;
                        layoutNodeLayoutDelegate.WakelockPlusApiCompanion = true;
                    }
                } else {
                    getColorUtilsCompanion().WakelockPlusApi = true;
                }
            }
            LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage().getFlutterError();
            if (flutterError != null) {
                ((LookaheadCapablePlaceable) flutterError).ColorUtils = true;
            }
            ToggleMessageCompanion();
            LookaheadDelegate flutterError2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback_Parcel.getIsEnabledMessage().getFlutterError();
            if (flutterError2 != null) {
                ((LookaheadCapablePlaceable) flutterError2).ColorUtils = false;
            }
            return getColorUtilsCompanion().ColorUtils;
        }

        public final void WakelockPlusApiCodec() {
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback;
            int i;
            if (LayoutNodeLayoutDelegate.this.ColorUtilsCompanion <= 0 || (i = (mutableVectorICustomTabsCallback = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ICustomTabsCallback()).ColorUtils) <= 0) {
                return;
            }
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                LayoutNodeLayoutDelegate iCustomTabsCallback = layoutNode.getICustomTabsCallback();
                if ((iCustomTabsCallback.ColorUtils || iCustomTabsCallback.IsEnabledMessageCompanion) && !iCustomTabsCallback.WakelockPlusApi) {
                    LayoutNode.IsEnabledMessage(layoutNode);
                }
                LookaheadPassDelegate lookaheadPassDelegate = iCustomTabsCallback.WakelockPlusApiCodec;
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.WakelockPlusApiCodec();
                }
                i2++;
            } while (i2 < i);
        }

        public final boolean _CREATION() {
            if (this._CREATION == null) {
                LookaheadDelegate flutterError = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
                Intrinsics.checkNotNull(flutterError);
                if (flutterError.ColorUtils.getICustomTabsServiceDefault() == null) {
                    return false;
                }
            }
            if (!this.ICustomTabsCallback) {
                return false;
            }
            this.ICustomTabsCallback = false;
            LookaheadDelegate flutterError2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
            Intrinsics.checkNotNull(flutterError2);
            this._CREATION = flutterError2.ColorUtils.getICustomTabsServiceDefault();
            return true;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final boolean getToggleMessage() {
            return this.WakelockPlusApi;
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[LayoutNode.LayoutState.values().length];
                try {
                    iArr[LayoutNode.LayoutState.LookaheadMeasuring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LayoutNode.LayoutState.Measuring.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[LayoutNode.UsageByParent.values().length];
                try {
                    iArr2[LayoutNode.UsageByParent.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[LayoutNode.UsageByParent.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final Object getICustomTabsServiceDefault() {
            return this._CREATION;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final AlignmentLines getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public final void FlutterError() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsCallbackDefault()) {
            LayoutNode layoutNode = this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (layoutNode != null) {
                LayoutNode.IsEnabledMessage(layoutNode, false, false, 3);
            }
        }
        LookaheadPassDelegate lookaheadPassDelegate = this.WakelockPlusApiCodec;
        if (lookaheadPassDelegate == null || !lookaheadPassDelegate._CREATION()) {
            return;
        }
        if (LayoutNodeLayoutDelegateKt.ColorUtils(this.IsEnabledMessage)) {
            LayoutNode layoutNode2 = this.IsEnabledMessage.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
            if (layoutNode2 != null) {
                LayoutNode.IsEnabledMessage(layoutNode2, false, false, 3);
                return;
            }
            return;
        }
        LayoutNode layoutNode3 = this.IsEnabledMessage.ToggleMessageCompanion;
        while (layoutNode3 != null && layoutNode3.CoroutineDebuggingKt) {
            layoutNode3 = layoutNode3.ToggleMessageCompanion;
        }
        if (layoutNode3 != null) {
            LayoutNode.FlutterError(layoutNode3, false, false, 3);
        }
    }

    public final void IsEnabledMessage() {
        AlignmentLines colorUtilsCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtilsCompanion().FlutterError();
        LookaheadPassDelegate lookaheadPassDelegate = this.WakelockPlusApiCodec;
        if (lookaheadPassDelegate == null || (colorUtilsCompanion = lookaheadPassDelegate.getColorUtilsCompanion()) == null) {
            return;
        }
        colorUtilsCompanion.FlutterError();
    }

    public static final /* synthetic */ void ColorUtils(final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate, final long j) {
        layoutNodeLayoutDelegate.Messages_gKt = LayoutNode.LayoutState.LookaheadMeasuring;
        layoutNodeLayoutDelegate.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        LayoutNodeKt.IsEnabledMessage(layoutNodeLayoutDelegate.IsEnabledMessage).getWrite().ColorUtils(layoutNodeLayoutDelegate.IsEnabledMessage, true, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performLookaheadMeasure$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtils();
                return Unit.INSTANCE;
            }

            public final void ColorUtils() {
                LookaheadDelegate flutterError = this.FlutterError.IsEnabledMessage.getICustomTabsCallback_Parcel().WakelockPlusApiCompanion.getFlutterError();
                Intrinsics.checkNotNull(flutterError);
                flutterError.ColorUtilsCompanion(j);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        layoutNodeLayoutDelegate.ToggleMessageCompanion = true;
        layoutNodeLayoutDelegate.WakelockPlusApiCompanion = true;
        if (LayoutNodeLayoutDelegateKt.ColorUtils(layoutNodeLayoutDelegate.IsEnabledMessage)) {
            layoutNodeLayoutDelegate.WakelockPlusApi = true;
            layoutNodeLayoutDelegate.ToggleMessage = true;
        } else {
            layoutNodeLayoutDelegate.ArtificialStackFrames = true;
        }
        layoutNodeLayoutDelegate.Messages_gKt = LayoutNode.LayoutState.Idle;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final MeasurePassDelegate getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }
}
