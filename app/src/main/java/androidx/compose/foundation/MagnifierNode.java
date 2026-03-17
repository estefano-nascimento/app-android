package androidx.compose.foundation;

import android.view.View;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u009b\u0001\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u0012\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010\u001eJ\u000f\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\u001eJ\u0013\u0010(\u001a\u00020\u000e*\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0013\u0010(\u001a\u00020\u000e*\u00020*H\u0016¢\u0006\u0004\b(\u0010+R.\u00101\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t8C@CX\u0082\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b(\u00100R\u0016\u0010(\u001a\u00020\u00128\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b!\u00102R\u0019\u00104\u001a\u00020\u00158\u0006@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b$\u00103R\u0018\u0010$\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0019\u0010!\u001a\u00020\u00158\u0006@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b4\u00103R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u00108R)\u0010\u001f\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b1\u0010:R$\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00078\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b%\u0010:R\u0016\u0010%\u001a\u00020\u00198\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b&\u0010;R\u001b\u0010.\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b=\u0010>R\u0019\u0010=\u001a\u00020\r8\u0006@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b9\u0010?R'\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b.\u0010:R\u0019\u00105\u001a\u00020\t8\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b@\u0010?R\u0016\u0010A\u001a\u00020\u00128\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001f\u00102R\u0018\u0010@\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00108\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\bA\u00103\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/MagnifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "p0", "p1", "Landroidx/compose/ui/unit/DpSize;", "", "p2", "", "p3", "", "p4", "p5", "Landroidx/compose/ui/unit/Dp;", "p6", "p7", "p8", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "p9", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "n_", "()V", "ToggleMessage", "Landroidx/compose/ui/layout/LayoutCoordinates;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "j_", "ColorUtils", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "ArtificialStackFrames", "Landroidx/compose/runtime/MutableState;", "WakelockPlusApi", "()J", "(J)V", "ColorUtilsCompanion", "Z", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/foundation/PlatformMagnifier;", "Landroidx/compose/foundation/PlatformMagnifier;", "Messages_gKt", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "Landroidx/compose/ui/unit/IntSize;", "WakelockPlusApiCodec", "Landroidx/compose/ui/unit/IntSize;", "J", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/view/View;", "_BOUNDARY", "Landroid/view/View;", "ICustomTabsCallbackDefault"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MagnifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, GlobalPositionAwareModifierNode, DrawModifierNode, SemanticsModifierNode, ObserverModifierNode {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public float FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Function1<? super Density, Offset> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    PlatformMagnifier Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public long WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public PlatformMagnifierFactory WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public Function1<? super Density, Offset> ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private IntSize WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public Function1<? super DpSize, Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private Density ColorUtils;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private View WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MagnifierNode(Function1 function1, Function1 function12, Function1 function13, float f, boolean z, long j, float f2, float f3, boolean z2, PlatformMagnifierFactory platformMagnifierFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long jIsEnabledMessage;
        float fColorUtils;
        float fColorUtils2;
        PlatformMagnifierFactory platformMagnifierFactoryFlutterError;
        Function1 function14 = (i & 2) != 0 ? null : function12;
        Function1 function15 = (i & 4) != 0 ? null : function13;
        float f4 = (i & 8) != 0 ? Float.NaN : f;
        boolean z3 = (i & 16) != 0 ? false : z;
        if ((i & 32) != 0) {
            DpSize.Companion companion = DpSize.INSTANCE;
            jIsEnabledMessage = DpSize.Companion.IsEnabledMessage();
        } else {
            jIsEnabledMessage = j;
        }
        if ((i & 64) != 0) {
            Dp.Companion companion2 = Dp.INSTANCE;
            fColorUtils = Dp.Companion.ColorUtils();
        } else {
            fColorUtils = f2;
        }
        if ((i & 128) != 0) {
            Dp.Companion companion3 = Dp.INSTANCE;
            fColorUtils2 = Dp.Companion.ColorUtils();
        } else {
            fColorUtils2 = f3;
        }
        boolean z4 = (i & 256) != 0 ? true : z2;
        if ((i & 512) != 0) {
            PlatformMagnifierFactory.Companion companion4 = PlatformMagnifierFactory.INSTANCE;
            platformMagnifierFactoryFlutterError = PlatformMagnifierFactory.Companion.FlutterError();
        } else {
            platformMagnifierFactoryFlutterError = platformMagnifierFactory;
        }
        this(function1, function14, function15, f4, z3, jIsEnabledMessage, fColorUtils, fColorUtils2, z4, platformMagnifierFactoryFlutterError, null);
    }

    private MagnifierNode(Function1<? super Density, Offset> function1, Function1<? super Density, Offset> function12, Function1<? super DpSize, Unit> function13, float f, boolean z, long j, float f2, float f3, boolean z2, PlatformMagnifierFactory platformMagnifierFactory) {
        this.ArtificialStackFrames = function1;
        this.ToggleMessage = function12;
        this.ToggleMessageCompanion = function13;
        this.ICustomTabsCallbackDefault = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
        this.WakelockPlusApiCodec = j;
        this.FlutterError = f2;
        this.IsEnabledMessage = f3;
        this.IsEnabledMessageCompanion = z2;
        this.WakelockPlusApiCompanion = platformMagnifierFactory;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Offset.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion()), null, 2, null);
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        this.WakelockPlusApiCompanioncodec2 = Offset.Companion.ColorUtilsCompanion();
    }

    private final void IsEnabledMessageCompanion(long j) {
        this.ColorUtilsCompanion.IsEnabledMessage(Offset.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long WakelockPlusApi() {
        return ((Offset) this.ColorUtilsCompanion.getIsEnabledMessage()).ColorUtils;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        PlatformMagnifier platformMagnifier = this.Messages_gKt;
        if (platformMagnifier != null) {
            platformMagnifier.FlutterError();
        }
        this.Messages_gKt = null;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void j_() {
        ObserverModifierNodeKt.ColorUtils(this, new MagnifierNode$onObservedReadsChanged$1(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ColorUtils() {
        Density density;
        PlatformMagnifier platformMagnifier = this.Messages_gKt;
        if (platformMagnifier != null) {
            platformMagnifier.FlutterError();
        }
        View view = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (view == null || (density = this.ColorUtils) == null) {
            return;
        }
        this.Messages_gKt = this.WakelockPlusApiCompanion.ColorUtilsCompanion(view, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCodec, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, density, this.ICustomTabsCallbackDefault);
        ToggleMessageCompanion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void WakelockPlusApiCompanion() {
        /*
            r6 = this;
            androidx.compose.foundation.PlatformMagnifier r0 = r6.Messages_gKt
            if (r0 != 0) goto L5
            return
        L5:
            androidx.compose.ui.unit.Density r1 = r6.ColorUtils
            if (r1 != 0) goto La
            return
        La:
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2 = r6.ArtificialStackFrames
            java.lang.Object r2 = r2.invoke(r1)
            androidx.compose.ui.geometry.Offset r2 = (androidx.compose.ui.geometry.Offset) r2
            long r2 = r2.ColorUtils
            long r4 = r6.WakelockPlusApi()
            boolean r4 = androidx.compose.ui.geometry.OffsetKt.IsEnabledMessage(r4)
            if (r4 == 0) goto L2d
            boolean r4 = androidx.compose.ui.geometry.OffsetKt.IsEnabledMessage(r2)
            if (r4 == 0) goto L2d
            long r4 = r6.WakelockPlusApi()
            long r2 = androidx.compose.ui.geometry.Offset.ColorUtils(r4, r2)
            goto L33
        L2d:
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion
            long r2 = androidx.compose.ui.geometry.Offset.Companion.ColorUtilsCompanion()
        L33:
            r6.WakelockPlusApiCompanioncodec2 = r2
            boolean r2 = androidx.compose.ui.geometry.OffsetKt.IsEnabledMessage(r2)
            if (r2 == 0) goto L73
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2 = r6.ToggleMessage
            if (r2 == 0) goto L61
            java.lang.Object r1 = r2.invoke(r1)
            androidx.compose.ui.geometry.Offset r1 = (androidx.compose.ui.geometry.Offset) r1
            long r1 = r1.ColorUtils
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r1)
            long r2 = r1.ColorUtils
            boolean r2 = androidx.compose.ui.geometry.OffsetKt.IsEnabledMessage(r2)
            if (r2 != 0) goto L54
            r1 = 0
        L54:
            if (r1 == 0) goto L61
            long r1 = r1.ColorUtils
            long r3 = r6.WakelockPlusApi()
            long r1 = androidx.compose.ui.geometry.Offset.ColorUtils(r3, r1)
            goto L67
        L61:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion
            long r1 = androidx.compose.ui.geometry.Offset.Companion.ColorUtilsCompanion()
        L67:
            r3 = r1
            long r1 = r6.WakelockPlusApiCompanioncodec2
            float r5 = r6.ICustomTabsCallbackDefault
            r0.IsEnabledMessage(r1, r3, r5)
            r6.ToggleMessageCompanion()
            return
        L73:
            r0.FlutterError()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.MagnifierNode.WakelockPlusApiCompanion():void");
    }

    private final void ToggleMessageCompanion() {
        Density density;
        PlatformMagnifier platformMagnifier = this.Messages_gKt;
        if (platformMagnifier == null || (density = this.ColorUtils) == null || IntSize.ColorUtilsCompanion(platformMagnifier.IsEnabledMessage(), this.WakelockPlusApi)) {
            return;
        }
        Function1<? super DpSize, Unit> function1 = this.ToggleMessageCompanion;
        if (function1 != null) {
            function1.invoke(DpSize.IsEnabledMessageCompanion(density.c_(IntSizeKt.IsEnabledMessageCompanion(platformMagnifier.IsEnabledMessage()))));
        }
        this.WakelockPlusApi = IntSize.IsEnabledMessage(platformMagnifier.IsEnabledMessage());
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        contentDrawScope.FlutterError();
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new MagnifierNode$draw$1(this, null), 3, null);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void IsEnabledMessage(LayoutCoordinates p0) {
        IsEnabledMessageCompanion(LayoutCoordinatesKt.ColorUtilsCompanion(p0));
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.ColorUtilsCompanion(Magnifier_androidKt.FlutterError(), new Function0<Offset>() { // from class: androidx.compose.foundation.MagnifierNode$applySemantics$1
            public final long IsEnabledMessage() {
                return this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Offset invoke() {
                return Offset.ColorUtilsCompanion(IsEnabledMessage());
            }

            {
                super(0);
            }
        });
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        ObserverModifierNodeKt.ColorUtils(this, new MagnifierNode$onObservedReadsChanged$1(this));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrawModifierNode.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final /* synthetic */ boolean getFlutterError() {
        return SemanticsModifierNode.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: o_ */
    public final /* synthetic */ boolean getColorUtils() {
        return SemanticsModifierNode.CC.ColorUtilsCompanion();
    }

    public /* synthetic */ MagnifierNode(Function1 function1, Function1 function12, Function1 function13, float f, boolean z, long j, float f2, float f3, boolean z2, PlatformMagnifierFactory platformMagnifierFactory, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function12, function13, f, z, j, f2, f3, z2, platformMagnifierFactory);
    }
}
