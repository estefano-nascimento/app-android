package androidx.compose.animation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001:\u0001\"B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012&\b\u0002\u0010\b\u001a \u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0011\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R/\u0010\u0011\u001a\u0004\u0018\u00010\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00138G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0014\u0010\u0017R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R4\u0010\u0018\u001a \u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001a\u001a\u00020\u000f8\u0002@CX\u0083\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0019\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierNode;", "Landroidx/compose/animation/LayoutModifierNodeWithPassThroughIntrinsics;", "Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/ui/unit/IntSize;", "p0", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "", "p1", "<init>", "(Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;)V", "n_", "()V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "(Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;)V", "FlutterError", "Landroidx/compose/animation/core/AnimationSpec;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function2;", "J", "", "ColorUtilsCompanion", "Z", "WakelockPlusApi", "ToggleMessageCompanion", "AnimData"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SizeAnimationModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    AnimationSpec<IntSize> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Function2<? super IntSize, ? super IntSize, Unit> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private long ToggleMessageCompanion = AnimationModifierKt.ColorUtilsCompanion();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private long IsEnabledMessageCompanion = ConstraintsKt.IsEnabledMessage(0, 0, 15);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);

    public SizeAnimationModifierNode(AnimationSpec<IntSize> animationSpec, Function2<? super IntSize, ? super IntSize, Unit> function2) {
        this.ColorUtils = animationSpec;
        this.FlutterError = function2;
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0018\u001a\u00020\u00038\u0007@\u0007X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "p0", "p1", "<init>", "(Landroidx/compose/animation/core/Animatable;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/Animatable;", "FlutterError", "()Landroidx/compose/animation/core/Animatable;", "IsEnabledMessage", "J", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class AnimData {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        long ColorUtilsCompanion;
        private final Animatable<IntSize, AnimationVector2D> IsEnabledMessageCompanion;

        private AnimData(Animatable<IntSize, AnimationVector2D> animatable, long j) {
            this.IsEnabledMessageCompanion = animatable;
            this.ColorUtilsCompanion = j;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AnimData(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtilsCompanion=");
            sb.append((Object) IntSize.ToggleMessageCompanion(this.ColorUtilsCompanion));
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (this.IsEnabledMessageCompanion.hashCode() * 31) + IntSize.ColorUtils(this.ColorUtilsCompanion);
        }

        public final Animatable<IntSize, AnimationVector2D> FlutterError() {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) p0;
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, animData.IsEnabledMessageCompanion) && IntSize.IsEnabledMessageCompanion(this.ColorUtilsCompanion, animData.ColorUtilsCompanion);
        }

        public /* synthetic */ AnimData(Animatable animatable, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(animatable, j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnimData ColorUtils() {
        return (AnimData) this.IsEnabledMessage.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        super.n_();
        this.ToggleMessageCompanion = AnimationModifierKt.ColorUtilsCompanion();
        this.ColorUtilsCompanion = false;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        Measurable measurable2;
        long j2;
        Placeable placeableColorUtilsCompanion;
        if (measureScope.q_()) {
            this.IsEnabledMessageCompanion = j;
            this.ColorUtilsCompanion = true;
            placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
        } else {
            if (this.ColorUtilsCompanion) {
                j2 = this.IsEnabledMessageCompanion;
                measurable2 = measurable;
            } else {
                measurable2 = measurable;
                j2 = j;
            }
            placeableColorUtilsCompanion = measurable2.ColorUtilsCompanion(j2);
        }
        final Placeable placeable = placeableColorUtilsCompanion;
        long jFlutterError = IntSizeKt.FlutterError(placeable.Messages_gKt, placeable.IsEnabledMessage);
        if (measureScope.q_()) {
            this.ToggleMessageCompanion = jFlutterError;
        } else {
            if (AnimationModifierKt.FlutterError(this.ToggleMessageCompanion)) {
                jFlutterError = this.ToggleMessageCompanion;
            }
            AnimData animDataColorUtils = ColorUtils();
            if (animDataColorUtils != null) {
                if (!IntSize.IsEnabledMessageCompanion(jFlutterError, animDataColorUtils.FlutterError().ColorUtils().ColorUtils)) {
                    animDataColorUtils.ColorUtilsCompanion = ((IntSize) animDataColorUtils.FlutterError().ColorUtils.getIsEnabledMessage()).ColorUtils;
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new SizeAnimationModifierNode$animateTo$data$1$1(animDataColorUtils, jFlutterError, this, null), 3, null);
                }
            } else {
                IntSize intSizeIsEnabledMessage = IntSize.IsEnabledMessage(jFlutterError);
                IntSize.Companion companion = IntSize.INSTANCE;
                animDataColorUtils = new AnimData(new Animatable(intSizeIsEnabledMessage, VectorConvertersKt.WakelockPlusApiCompanion(), IntSize.IsEnabledMessage(IntSizeKt.FlutterError(1, 1)), null, 8, null), jFlutterError, null);
            }
            ColorUtils(animDataColorUtils);
            jFlutterError = ConstraintsKt.FlutterError(j, ((IntSize) animDataColorUtils.FlutterError().ColorUtils.getIsEnabledMessage()).ColorUtils);
        }
        return measureScope.IsEnabledMessage(IntSize.ColorUtilsCompanion(jFlutterError), IntSize.IsEnabledMessageCompanion(jFlutterError), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.SizeAnimationModifierNode$measure$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtils(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable, 0, 0);
            }

            {
                super(1);
            }
        });
    }

    public final void ColorUtils(AnimData animData) {
        this.IsEnabledMessage.IsEnabledMessage(animData);
    }
}
