package androidx.compose.foundation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0013\u0010\u001a\u001a\u00020\u0011*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u0005*\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\u0018\u001a\u00020\u0005*\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ&\u0010\u0016\u001a\u00020#*\u00020 2\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\b\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010$J#\u0010\u001a\u001a\u00020\u0005*\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001fJ#\u0010%\u001a\u00020\u0005*\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u001fR\u0018\u0010\u001a\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010'R.\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078G@GX\u0086\u008e\u0002ø\u0001\u0001¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u001a\u0010*\"\u0004\b\u0018\u0010+R+\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00058C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b\u0016\u0010*\"\u0004\b%\u0010+R+\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00058C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010-\u001a\u0004\b,\u0010*\"\u0004\b\u0016\u0010+R\u0016\u0010%\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0014\u00100\u001a\u00020/8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R+\u0010(\u001a\u0002022\u0006\u0010\u0006\u001a\u0002028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010)\u001a\u0004\b3\u00104\"\u0004\b\u0016\u00105R\u0016\u0010\u0014\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0016\u0010,\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010.R \u00103\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u000207068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u00108R%\u00109\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b8F@GX\u0087\u008e\u0002¢\u0006\f\n\u0004\b9\u0010)\"\u0004\b\u001e\u0010:R\u001b\u0010;\u001a\u00020\u00058CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b(\u0010*R\u0019\u0010>\u001a\u00020\r8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010=\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/MarqueeModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "", "p0", "Landroidx/compose/foundation/MarqueeAnimationMode;", "p1", "p2", "p3", "Landroidx/compose/foundation/MarqueeSpacing;", "p4", "Landroidx/compose/ui/unit/Dp;", "p5", "<init>", "(IIIILandroidx/compose/foundation/MarqueeSpacing;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "n_", "()V", "ToggleMessage", "Landroidx/compose/ui/focus/FocusState;", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusState;)V", "ColorUtils", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "FlutterError", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "ColorUtilsCompanion", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "WakelockPlusApi", "Landroidx/compose/runtime/MutableState;", "()I", "(I)V", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/MutableIntState;", "I", "", "Messages_gKt", "()F", "", "ToggleMessageCompanion", "()Z", "(Z)V", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/Animatable;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Landroidx/compose/foundation/MarqueeSpacing;)V", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/runtime/State;", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MarqueeModifierNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, FocusEventModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Job IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableState WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableIntState ColorUtils;
    private final Animatable<Float, AnimationVector1D> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableIntState IsEnabledMessage;
    private final MutableState WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final State WakelockPlusApiCompanioncodec2;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return 0;
    }

    public static final /* synthetic */ Object IsEnabledMessageCompanion(MarqueeModifierNode marqueeModifierNode, Continuation continuation) {
        Object objIsEnabledMessageCompanion;
        return (marqueeModifierNode.WakelockPlusApiCompanion <= 0 || (objIsEnabledMessageCompanion = BuildersKt.IsEnabledMessageCompanion(FixedMotionDurationScale.INSTANCE, new MarqueeModifierNode$runAnimation$2(marqueeModifierNode, null), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objIsEnabledMessageCompanion;
    }

    private MarqueeModifierNode(int i, int i2, int i3, int i4, final MarqueeSpacing marqueeSpacing, float f) {
        this.WakelockPlusApiCompanion = i;
        this.ColorUtilsCompanion = i3;
        this.ToggleMessage = i4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
        this.ColorUtils = SnapshotIntStateKt.ColorUtils(0);
        this.IsEnabledMessage = SnapshotIntStateKt.ColorUtils(0);
        this.WakelockPlusApi = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(marqueeSpacing, null, 2, null);
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(MarqueeAnimationMode.IsEnabledMessageCompanion(i2), null, 2, null);
        this.ToggleMessageCompanion = AnimatableKt.FlutterError(0.0f);
        this.WakelockPlusApiCompanioncodec2 = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Integer>() { // from class: androidx.compose.foundation.MarqueeModifierNode$spacingPx$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                MarqueeSpacing marqueeSpacing2 = marqueeSpacing;
                MarqueeModifierNode marqueeModifierNode = this;
                return Integer.valueOf(marqueeSpacing2.ColorUtilsCompanion(DelegatableNodeKt.ColorUtils(marqueeModifierNode), marqueeModifierNode.WakelockPlusApiCompanion(), marqueeModifierNode.IsEnabledMessage()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int WakelockPlusApiCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int IsEnabledMessage() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ToggleMessageCompanion() {
        return ((Boolean) this.WakelockPlusApi.getIsEnabledMessage()).booleanValue();
    }

    public final void ColorUtils(int i) {
        this.FlutterError.IsEnabledMessage(MarqueeAnimationMode.IsEnabledMessageCompanion(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int IsEnabledMessageCompanion() {
        return ((MarqueeAnimationMode) this.FlutterError.getIsEnabledMessage()).IsEnabledMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float Messages_gKt() {
        float fSignum = Math.signum(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int i = WhenMappings.$EnumSwitchMapping$0[DelegatableNodeKt.ColorUtilsCompanion(this).ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = -1;
        }
        return fSignum * i2;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        ColorUtils();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        Job job = this.IsEnabledMessageCompanion;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        this.IsEnabledMessageCompanion = null;
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void IsEnabledMessage(FocusState p0) {
        IsEnabledMessage(p0.ColorUtilsCompanion());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        ColorUtilsCompanion(ConstraintsKt.ColorUtilsCompanion(j, placeableColorUtilsCompanion.Messages_gKt));
        IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt);
        return measureScope.IsEnabledMessage(IsEnabledMessage(), placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.MarqueeModifierNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                FlutterError(placementScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, MathKt.roundToInt((-((Number) this.ToggleMessageCompanion.ColorUtils.getIsEnabledMessage()).floatValue()) * this.Messages_gKt()), 0, null, 12);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.ColorUtils(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.IsEnabledMessage(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.ColorUtilsCompanion(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        int iWakelockPlusApi;
        float fFloatValue = ((Number) this.ToggleMessageCompanion.ColorUtils.getIsEnabledMessage()).floatValue() * Messages_gKt();
        boolean z = Messages_gKt() != 1.0f ? ((Number) this.ToggleMessageCompanion.ColorUtils.getIsEnabledMessage()).floatValue() < ((float) IsEnabledMessage()) : ((Number) this.ToggleMessageCompanion.ColorUtils.getIsEnabledMessage()).floatValue() < ((float) WakelockPlusApiCompanion());
        boolean z2 = Messages_gKt() != 1.0f ? ((Number) this.ToggleMessageCompanion.ColorUtils.getIsEnabledMessage()).floatValue() > ((float) WakelockPlusApi()) : ((Number) this.ToggleMessageCompanion.ColorUtils.getIsEnabledMessage()).floatValue() > ((float) ((WakelockPlusApiCompanion() + WakelockPlusApi()) - IsEnabledMessage()));
        if (Messages_gKt() == 1.0f) {
            iWakelockPlusApi = WakelockPlusApiCompanion() + WakelockPlusApi();
        } else {
            iWakelockPlusApi = (-WakelockPlusApiCompanion()) - WakelockPlusApi();
        }
        float f = iWakelockPlusApi;
        ContentDrawScope contentDrawScope2 = contentDrawScope;
        float fIsEnabledMessage = IsEnabledMessage();
        float fFlutterError = Size.FlutterError(contentDrawScope2.ToggleMessageCompanion());
        ClipOp.Companion companion = ClipOp.INSTANCE;
        int iColorUtilsCompanion = ClipOp.Companion.ColorUtilsCompanion();
        DrawContext flutterError = contentDrawScope2.getFlutterError();
        long jColorUtils = flutterError.ColorUtils();
        flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
        flutterError.getColorUtils().IsEnabledMessageCompanion(fFloatValue, 0.0f, fFloatValue + fIsEnabledMessage, fFlutterError, iColorUtilsCompanion);
        if (z) {
            contentDrawScope.FlutterError();
        }
        if (z2) {
            contentDrawScope2.getFlutterError().getColorUtils().IsEnabledMessage(f, 0.0f);
            contentDrawScope.FlutterError();
            contentDrawScope2.getFlutterError().getColorUtils().IsEnabledMessage(-f, 0.0f);
        }
        flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
        flutterError.FlutterError(jColorUtils);
    }

    final void ColorUtils() {
        Job job = this.IsEnabledMessageCompanion;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        if (getToggleMessage()) {
            this.IsEnabledMessageCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new MarqueeModifierNode$restartAnimation$1(job, this, null), 3, null);
        }
    }

    private final void IsEnabledMessage(int i) {
        this.ColorUtils.IsEnabledMessageCompanion(i);
    }

    private final void ColorUtilsCompanion(int i) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(i);
    }

    private final void IsEnabledMessage(boolean z) {
        this.WakelockPlusApi.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void FlutterError(MarqueeSpacing marqueeSpacing) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(marqueeSpacing);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int WakelockPlusApi() {
        return ((Number) this.WakelockPlusApiCompanioncodec2.getIsEnabledMessage()).intValue();
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrawModifierNode.CC.IsEnabledMessageCompanion();
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ MarqueeModifierNode(int i, int i2, int i3, int i4, MarqueeSpacing marqueeSpacing, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, marqueeSpacing, f);
    }
}
