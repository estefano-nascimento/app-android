package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0011\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\t8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R$\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00078\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/TabIndicatorOffsetNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/material3/TabPosition;", "p0", "", "p1", "", "p2", "<init>", "(Landroidx/compose/runtime/State;IZ)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Z", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/Dp;", "ColorUtilsCompanion", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "ToggleMessageCompanion", "Landroidx/compose/animation/core/Animatable;", "FlutterError", "ColorUtils", "I", "Landroidx/compose/runtime/State;", "WakelockPlusApiCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TabIndicatorOffsetNode extends Modifier.Node implements LayoutModifierNode {
    int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Dp IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    State<? extends List<TabPosition>> ToggleMessageCompanion;
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Dp ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Animatable<Dp, AnimationVector1D> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Animatable<Dp, AnimationVector1D> Messages_gKt;

    public TabIndicatorOffsetNode(State<? extends List<TabPosition>> state, int i, boolean z) {
        this.ToggleMessageCompanion = state;
        this.ColorUtils = i;
        this.IsEnabledMessage = z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, Measurable measurable, final long j) {
        Measurable measurable2;
        long jIsEnabledMessageCompanion;
        if (this.ToggleMessageCompanion.getIsEnabledMessage().isEmpty()) {
            return measureScope.IsEnabledMessage(0, 0, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabIndicatorOffsetNode$measure$1
                public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    IsEnabledMessage(placementScope);
                    return Unit.INSTANCE;
                }
            });
        }
        float colorUtilsCompanion = this.ToggleMessageCompanion.getIsEnabledMessage().get(this.ColorUtils).getColorUtilsCompanion();
        if (this.IsEnabledMessage) {
            Dp dp = this.IsEnabledMessageCompanion;
            if (dp != null) {
                Animatable<Dp, AnimationVector1D> animatable = this.Messages_gKt;
                if (animatable == null) {
                    Intrinsics.checkNotNull(dp);
                    Dp.Companion companion = Dp.INSTANCE;
                    animatable = new Animatable<>(dp, VectorConvertersKt.ColorUtils(), null, null, 12, null);
                    this.Messages_gKt = animatable;
                }
                if (!Dp.ColorUtils(colorUtilsCompanion, animatable.ColorUtils().FlutterError)) {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new TabIndicatorOffsetNode$measure$2(animatable, colorUtilsCompanion, null), 3, null);
                }
            } else {
                this.IsEnabledMessageCompanion = Dp.IsEnabledMessageCompanion(colorUtilsCompanion);
            }
        }
        float colorUtils = this.ToggleMessageCompanion.getIsEnabledMessage().get(this.ColorUtils).getColorUtils();
        Dp dp2 = this.ColorUtilsCompanion;
        if (dp2 != null) {
            Animatable<Dp, AnimationVector1D> animatable2 = this.FlutterError;
            if (animatable2 == null) {
                Intrinsics.checkNotNull(dp2);
                Dp.Companion companion2 = Dp.INSTANCE;
                animatable2 = new Animatable<>(dp2, VectorConvertersKt.ColorUtils(), null, null, 12, null);
                this.FlutterError = animatable2;
            }
            if (!Dp.ColorUtils(colorUtils, animatable2.ColorUtils().FlutterError)) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new TabIndicatorOffsetNode$measure$3(animatable2, colorUtils, null), 3, null);
            }
        } else {
            this.ColorUtilsCompanion = Dp.IsEnabledMessageCompanion(colorUtils);
        }
        Animatable<Dp, AnimationVector1D> animatable3 = this.FlutterError;
        if (animatable3 != null) {
            colorUtils = ((Dp) animatable3.ColorUtils.getIsEnabledMessage()).FlutterError;
        }
        final float f = colorUtils;
        if (this.IsEnabledMessage) {
            Animatable<Dp, AnimationVector1D> animatable4 = this.Messages_gKt;
            if (animatable4 != null) {
                colorUtilsCompanion = ((Dp) animatable4.ColorUtils.getIsEnabledMessage()).FlutterError;
            }
            jIsEnabledMessageCompanion = Constraints.IsEnabledMessageCompanion(j, measureScope.ColorUtils(colorUtilsCompanion), measureScope.ColorUtils(colorUtilsCompanion), 0, 0, 12);
            measurable2 = measurable;
        } else {
            measurable2 = measurable;
            jIsEnabledMessageCompanion = j;
        }
        final Placeable placeableColorUtilsCompanion = measurable2.ColorUtilsCompanion(jIsEnabledMessageCompanion);
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, Constraints.Messages_gKt(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabIndicatorOffsetNode$measure$4
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtilsCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, measureScope.ColorUtils(f), Constraints.Messages_gKt(j) - placeableColorUtilsCompanion.IsEnabledMessage, 0.0f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtils(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessage(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }
}
