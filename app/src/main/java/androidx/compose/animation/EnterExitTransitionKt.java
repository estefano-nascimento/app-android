package androidx.compose.animation;

import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010H\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010H\u0000\u001aQ\u0010\u0014\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001aQ\u0010!\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\b\b\u0002\u0010\u0017\u001a\u00020\"2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00060\u001cH\u0007\u001aQ\u0010%\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\b\b\u0002\u0010\u0017\u001a\u00020&2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2#\b\u0002\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001a\"\u0010)\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\b\b\u0002\u0010*\u001a\u00020\u0002H\u0007\u001a\"\u0010+\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0002H\u0007\u001a6\u0010-\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\b\b\u0002\u0010.\u001a\u00020\u00022\b\b\u0002\u0010/\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a6\u00102\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\b\b\u0002\u00103\u001a\u00020\u00022\b\b\u0002\u0010/\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001aQ\u00106\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\b\b\u0002\u00107\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2#\b\u0002\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001aQ\u00109\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\b\b\u0002\u00107\u001a\u00020\"2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2#\b\u0002\u0010:\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00060\u001cH\u0007\u001aQ\u0010;\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\b\b\u0002\u00107\u001a\u00020&2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2#\b\u0002\u0010<\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001a;\u0010=\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162!\u0010>\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00040\u001cH\u0007\u001a=\u0010?\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162#\b\u0002\u0010@\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001a=\u0010A\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162#\b\u0002\u0010B\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001a;\u0010C\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162!\u0010D\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00040\u001cH\u0007\u001a=\u0010E\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162#\b\u0002\u0010F\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001a=\u0010G\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162#\b\u0002\u0010H\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007\u001a/\u0010I\u001a\u00020J*\b\u0012\u0004\u0012\u00020L0K2\u0006\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020PH\u0003¢\u0006\u0002\u0010Q\u001a/\u0010R\u001a\u00020S*\b\u0012\u0004\u0012\u00020L0K2\u0006\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020PH\u0001¢\u0006\u0002\u0010T\u001a\u001f\u0010U\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u0010*\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0080\u0002\u001a\u001f\u0010U\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u0010*\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eH\u0080\u0002\u001a\f\u0010V\u001a\u00020\"*\u00020\u0018H\u0002\u001a\f\u0010V\u001a\u00020\"*\u00020&H\u0002\u001a\u001f\u0010W\u001a\u00020\f*\b\u0012\u0004\u0012\u00020L0K2\u0006\u0010M\u001a\u00020\fH\u0001¢\u0006\u0002\u0010X\u001a\u001f\u0010Y\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020L0K2\u0006\u0010N\u001a\u00020\u0013H\u0001¢\u0006\u0002\u0010Z\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006[²\u0006\n\u0010\\\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010]\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"DefaultAlphaAndScaleSpring", "Landroidx/compose/animation/core/SpringSpec;", "", "DefaultOffsetAnimationSpec", "Landroidx/compose/ui/unit/IntOffset;", "DefaultSizeAnimationSpec", "Landroidx/compose/ui/unit/IntSize;", "TransformOriginVectorConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/graphics/TransformOrigin;", "Landroidx/compose/animation/core/AnimationVector2D;", "EnterTransition", "Landroidx/compose/animation/EnterTransition;", Constants.KEY, "", "node", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/Modifier$Node;", "ExitTransition", "Landroidx/compose/animation/ExitTransition;", "expandHorizontally", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "expandFrom", "Landroidx/compose/ui/Alignment$Horizontal;", "clip", "", "initialWidth", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "fullWidth", "expandIn", "Landroidx/compose/ui/Alignment;", "initialSize", "fullSize", "expandVertically", "Landroidx/compose/ui/Alignment$Vertical;", "initialHeight", "fullHeight", "fadeIn", "initialAlpha", "fadeOut", "targetAlpha", "scaleIn", "initialScale", "transformOrigin", "scaleIn-L8ZKh-E", "(Landroidx/compose/animation/core/FiniteAnimationSpec;FJ)Landroidx/compose/animation/EnterTransition;", "scaleOut", "targetScale", "scaleOut-L8ZKh-E", "(Landroidx/compose/animation/core/FiniteAnimationSpec;FJ)Landroidx/compose/animation/ExitTransition;", "shrinkHorizontally", "shrinkTowards", "targetWidth", "shrinkOut", "targetSize", "shrinkVertically", "targetHeight", "slideIn", "initialOffset", "slideInHorizontally", "initialOffsetX", "slideInVertically", "initialOffsetY", "slideOut", "targetOffset", "slideOutHorizontally", "targetOffsetX", "slideOutVertically", "targetOffsetY", "createGraphicsLayerBlock", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "enter", "exit", "label", "", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "createModifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "get", "toAlignment", "trackActiveEnter", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/EnterTransition;", "trackActiveExit", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/ExitTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/ExitTransition;", "animation_release", "activeEnter", "activeExit"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EnterExitTransitionKt {
    private static final SpringSpec<IntOffset> IsEnabledMessage;
    private static final SpringSpec<IntSize> IsEnabledMessageCompanion;
    private static final TwoWayConverter<TransformOrigin, AnimationVector2D> FlutterError = VectorConvertersKt.ColorUtilsCompanion(new Function1<TransformOrigin, AnimationVector2D>() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector2D invoke(TransformOrigin transformOrigin) {
            return ColorUtilsCompanion(transformOrigin.ColorUtils);
        }

        public final AnimationVector2D ColorUtilsCompanion(long j) {
            return new AnimationVector2D(TransformOrigin.IsEnabledMessageCompanion(j), TransformOrigin.IsEnabledMessage(j));
        }
    }, new Function1<AnimationVector2D, TransformOrigin>() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ TransformOrigin invoke(AnimationVector2D animationVector2D) {
            return TransformOrigin.ColorUtilsCompanion(IsEnabledMessageCompanion(animationVector2D));
        }

        public final long IsEnabledMessageCompanion(AnimationVector2D animationVector2D) {
            return TransformOriginKt.IsEnabledMessageCompanion(animationVector2D.IsEnabledMessageCompanion, animationVector2D.IsEnabledMessage);
        }
    });
    private static final SpringSpec<Float> ColorUtilsCompanion = AnimationSpecKt.ColorUtils(0.0f, 400.0f, null, 5);

    public static /* synthetic */ EnterTransition ColorUtils(FiniteAnimationSpec finiteAnimationSpec, float f, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.ColorUtils(0.0f, 400.0f, null, 5);
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return new EnterTransitionImpl(new TransitionData(new Fade(f, finiteAnimationSpec), null, null, null, false, null, 62, null));
    }

    public static /* synthetic */ ExitTransition ColorUtils(FiniteAnimationSpec finiteAnimationSpec, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.ColorUtils(0.0f, 400.0f, null, 5);
        }
        return new ExitTransitionImpl(new TransitionData(new Fade(0.0f, finiteAnimationSpec), null, null, null, false, null, 62, null));
    }

    private static EnterTransition IsEnabledMessageCompanion(FiniteAnimationSpec<IntOffset> finiteAnimationSpec, Function1<? super IntSize, IntOffset> function1) {
        return new EnterTransitionImpl(new TransitionData(null, new Slide(function1, finiteAnimationSpec), null, null, false, null, 61, null));
    }

    private static ExitTransition WakelockPlusApi(FiniteAnimationSpec<IntOffset> finiteAnimationSpec, Function1<? super IntSize, IntOffset> function1) {
        return new ExitTransitionImpl(new TransitionData(null, new Slide(function1, finiteAnimationSpec), null, null, false, null, 61, null));
    }

    public static /* synthetic */ EnterTransition IsEnabledMessageCompanion(FiniteAnimationSpec finiteAnimationSpec) {
        TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
        return ColorUtils((FiniteAnimationSpec<Float>) finiteAnimationSpec, 0.92f, TransformOrigin.Companion.ColorUtils());
    }

    public static final EnterTransition ColorUtils(FiniteAnimationSpec<Float> finiteAnimationSpec, float f, long j) {
        return new EnterTransitionImpl(new TransitionData(null, null, null, new Scale(f, j, finiteAnimationSpec, null), false, null, 55, null));
    }

    public static /* synthetic */ EnterTransition ColorUtilsCompanion() {
        IntSize.Companion companion = IntSize.INSTANCE;
        SpringSpec springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntSize.IsEnabledMessage(VisibilityThresholdsKt.ToggleMessage()), 1);
        Alignment.Companion companion2 = Alignment.INSTANCE;
        return ColorUtilsCompanion(springSpecColorUtils, Alignment.Companion.FlutterError(), true, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
            public final long IsEnabledMessageCompanion(long j) {
                return IntSizeKt.FlutterError(0, 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntSize invoke(IntSize intSize) {
                return IntSize.IsEnabledMessage(IsEnabledMessageCompanion(intSize.ColorUtils));
            }
        });
    }

    private static EnterTransition ColorUtilsCompanion(FiniteAnimationSpec<IntSize> finiteAnimationSpec, Alignment alignment, boolean z, Function1<? super IntSize, IntSize> function1) {
        return new EnterTransitionImpl(new TransitionData(null, null, new ChangeSize(alignment, function1, finiteAnimationSpec, z), null, false, null, 59, null));
    }

    public static /* synthetic */ ExitTransition IsEnabledMessage() {
        IntSize.Companion companion = IntSize.INSTANCE;
        SpringSpec springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntSize.IsEnabledMessage(VisibilityThresholdsKt.ToggleMessage()), 1);
        Alignment.Companion companion2 = Alignment.INSTANCE;
        return IsEnabledMessage(springSpecColorUtils, Alignment.Companion.FlutterError(), true, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
            public final long FlutterError(long j) {
                return IntSizeKt.FlutterError(0, 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntSize invoke(IntSize intSize) {
                return IntSize.IsEnabledMessage(FlutterError(intSize.ColorUtils));
            }
        });
    }

    private static ExitTransition IsEnabledMessage(FiniteAnimationSpec<IntSize> finiteAnimationSpec, Alignment alignment, boolean z, Function1<? super IntSize, IntSize> function1) {
        return new ExitTransitionImpl(new TransitionData(null, null, new ChangeSize(alignment, function1, finiteAnimationSpec, z), null, false, null, 59, null));
    }

    public static /* synthetic */ EnterTransition ColorUtilsCompanion(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z, final Function1 function1, int i) {
        if ((i & 1) != 0) {
            IntSize.Companion companion = IntSize.INSTANCE;
            finiteAnimationSpec = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntSize.IsEnabledMessage(VisibilityThresholdsKt.ToggleMessage()), 1);
        }
        if ((i & 2) != 0) {
            Alignment.Companion companion2 = Alignment.INSTANCE;
            horizontal = Alignment.Companion.Messages_gKt();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$1
                public final Integer ColorUtilsCompanion(int i2) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Integer invoke(Integer num) {
                    return ColorUtilsCompanion(num.intValue());
                }
            };
        }
        return ColorUtilsCompanion(finiteAnimationSpec, IsEnabledMessage(horizontal), z, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntSize invoke(IntSize intSize) {
                return IntSize.IsEnabledMessage(IsEnabledMessageCompanion(intSize.ColorUtils));
            }

            public final long IsEnabledMessageCompanion(long j) {
                return IntSizeKt.FlutterError(function1.invoke(Integer.valueOf(IntSize.ColorUtilsCompanion(j))).intValue(), IntSize.IsEnabledMessageCompanion(j));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static /* synthetic */ EnterTransition IsEnabledMessage(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z, final Function1 function1, int i) {
        if ((i & 1) != 0) {
            IntSize.Companion companion = IntSize.INSTANCE;
            finiteAnimationSpec = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntSize.IsEnabledMessage(VisibilityThresholdsKt.ToggleMessage()), 1);
        }
        if ((i & 2) != 0) {
            Alignment.Companion companion2 = Alignment.INSTANCE;
            vertical = Alignment.Companion.ColorUtils();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$1
                public final Integer ColorUtils(int i2) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Integer invoke(Integer num) {
                    return ColorUtils(num.intValue());
                }
            };
        }
        return ColorUtilsCompanion(finiteAnimationSpec, ColorUtilsCompanion(vertical), z, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntSize invoke(IntSize intSize) {
                return IntSize.IsEnabledMessage(IsEnabledMessage(intSize.ColorUtils));
            }

            public final long IsEnabledMessage(long j) {
                return IntSizeKt.FlutterError(IntSize.ColorUtilsCompanion(j), function1.invoke(Integer.valueOf(IntSize.IsEnabledMessageCompanion(j))).intValue());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static /* synthetic */ ExitTransition FlutterError(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z, final Function1 function1, int i) {
        if ((i & 1) != 0) {
            IntSize.Companion companion = IntSize.INSTANCE;
            finiteAnimationSpec = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntSize.IsEnabledMessage(VisibilityThresholdsKt.ToggleMessage()), 1);
        }
        if ((i & 2) != 0) {
            Alignment.Companion companion2 = Alignment.INSTANCE;
            horizontal = Alignment.Companion.Messages_gKt();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$1
                public final Integer ColorUtils(int i2) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Integer invoke(Integer num) {
                    return ColorUtils(num.intValue());
                }
            };
        }
        return IsEnabledMessage(finiteAnimationSpec, IsEnabledMessage(horizontal), z, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntSize invoke(IntSize intSize) {
                return IntSize.IsEnabledMessage(IsEnabledMessageCompanion(intSize.ColorUtils));
            }

            public final long IsEnabledMessageCompanion(long j) {
                return IntSizeKt.FlutterError(function1.invoke(Integer.valueOf(IntSize.ColorUtilsCompanion(j))).intValue(), IntSize.IsEnabledMessageCompanion(j));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static /* synthetic */ ExitTransition FlutterError(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z, final Function1 function1, int i) {
        if ((i & 1) != 0) {
            IntSize.Companion companion = IntSize.INSTANCE;
            finiteAnimationSpec = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntSize.IsEnabledMessage(VisibilityThresholdsKt.ToggleMessage()), 1);
        }
        if ((i & 2) != 0) {
            Alignment.Companion companion2 = Alignment.INSTANCE;
            vertical = Alignment.Companion.ColorUtils();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$1
                public final Integer ColorUtils(int i2) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Integer invoke(Integer num) {
                    return ColorUtils(num.intValue());
                }
            };
        }
        return IsEnabledMessage(finiteAnimationSpec, ColorUtilsCompanion(vertical), z, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntSize invoke(IntSize intSize) {
                return IntSize.IsEnabledMessage(IsEnabledMessage(intSize.ColorUtils));
            }

            public final long IsEnabledMessage(long j) {
                return IntSizeKt.FlutterError(IntSize.ColorUtilsCompanion(j), function1.invoke(Integer.valueOf(IntSize.IsEnabledMessageCompanion(j))).intValue());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static final EnterTransition ColorUtilsCompanion(FiniteAnimationSpec<IntOffset> finiteAnimationSpec, final Function1<? super Integer, Integer> function1) {
        return IsEnabledMessageCompanion(finiteAnimationSpec, new Function1<IntSize, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInHorizontally$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntOffset invoke(IntSize intSize) {
                return IntOffset.IsEnabledMessage(IsEnabledMessageCompanion(intSize.ColorUtils));
            }

            public final long IsEnabledMessageCompanion(long j) {
                return IntOffsetKt.ColorUtilsCompanion(function1.invoke(Integer.valueOf(IntSize.ColorUtilsCompanion(j))).intValue(), 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static /* synthetic */ EnterTransition IsEnabledMessageCompanion(Function1 function1) {
        IntOffset.Companion companion = IntOffset.INSTANCE;
        return IsEnabledMessageCompanion(AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntOffset.IsEnabledMessage(VisibilityThresholdsKt.FlutterError()), 1), new EnterExitTransitionKt$slideInVertically$2(function1));
    }

    public static final EnterTransition FlutterError(FiniteAnimationSpec<IntOffset> finiteAnimationSpec, Function1<? super Integer, Integer> function1) {
        return IsEnabledMessageCompanion(finiteAnimationSpec, new EnterExitTransitionKt$slideInVertically$2(function1));
    }

    public static final ExitTransition IsEnabledMessage(FiniteAnimationSpec<IntOffset> finiteAnimationSpec, final Function1<? super Integer, Integer> function1) {
        return WakelockPlusApi(finiteAnimationSpec, new Function1<IntSize, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideOutHorizontally$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntOffset invoke(IntSize intSize) {
                return IntOffset.IsEnabledMessage(ColorUtils(intSize.ColorUtils));
            }

            public final long ColorUtils(long j) {
                return IntOffsetKt.ColorUtilsCompanion(function1.invoke(Integer.valueOf(IntSize.ColorUtilsCompanion(j))).intValue(), 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static /* synthetic */ ExitTransition ColorUtilsCompanion(Function1 function1) {
        IntOffset.Companion companion = IntOffset.INSTANCE;
        return WakelockPlusApi(AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntOffset.IsEnabledMessage(VisibilityThresholdsKt.FlutterError()), 1), new EnterExitTransitionKt$slideOutVertically$2(function1));
    }

    public static final ExitTransition ColorUtils(FiniteAnimationSpec<IntOffset> finiteAnimationSpec, Function1<? super Integer, Integer> function1) {
        return WakelockPlusApi(finiteAnimationSpec, new EnterExitTransitionKt$slideOutVertically$2(function1));
    }

    private static final Alignment IsEnabledMessage(Alignment.Horizontal horizontal) {
        Alignment.Companion companion = Alignment.INSTANCE;
        if (Intrinsics.areEqual(horizontal, Alignment.Companion.ArtificialStackFrames())) {
            Alignment.Companion companion2 = Alignment.INSTANCE;
            return Alignment.Companion.WakelockPlusApi();
        }
        Alignment.Companion companion3 = Alignment.INSTANCE;
        if (Intrinsics.areEqual(horizontal, Alignment.Companion.Messages_gKt())) {
            Alignment.Companion companion4 = Alignment.INSTANCE;
            return Alignment.Companion.ToggleMessageCompanion();
        }
        Alignment.Companion companion5 = Alignment.INSTANCE;
        return Alignment.Companion.IsEnabledMessageCompanion();
    }

    private static final Alignment ColorUtilsCompanion(Alignment.Vertical vertical) {
        Alignment.Companion companion = Alignment.INSTANCE;
        if (Intrinsics.areEqual(vertical, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1())) {
            Alignment.Companion companion2 = Alignment.INSTANCE;
            return Alignment.Companion.WakelockPlusApiCodec();
        }
        Alignment.Companion companion3 = Alignment.INSTANCE;
        if (Intrinsics.areEqual(vertical, Alignment.Companion.ColorUtils())) {
            Alignment.Companion companion4 = Alignment.INSTANCE;
            return Alignment.Companion.ColorUtilsCompanion();
        }
        Alignment.Companion companion5 = Alignment.INSTANCE;
        return Alignment.Companion.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Modifier ColorUtils(final Transition<EnterExitState> transition, EnterTransition enterTransition, ExitTransition exitTransition, String str, Composer composer, int i) {
        Transition.DeferredAnimation deferredAnimationIsEnabledMessageCompanion;
        Transition.DeferredAnimation deferredAnimationIsEnabledMessageCompanion2;
        Transition.DeferredAnimation deferredAnimationIsEnabledMessageCompanion3;
        ChangeSize isEnabledMessageCompanion;
        Transition.DeferredAnimation deferredAnimationIsEnabledMessageCompanion4;
        final Transition.DeferredAnimation deferredAnimationIsEnabledMessageCompanion5;
        composer.IsEnabledMessage(914000546);
        composer.IsEnabledMessage(21614502);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(transition);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(enterTransition, null, 2, null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
        if (transition.ArtificialStackFrames.ColorUtilsCompanion() == transition.IsEnabledMessageCompanion() && transition.ArtificialStackFrames.ColorUtilsCompanion() == EnterExitState.Visible) {
            if (!transition.WakelockPlusApiCompanion()) {
                EnterTransition.Companion companion = EnterTransition.INSTANCE;
                mutableState.IsEnabledMessage(EnterTransition.Companion.ColorUtils());
            } else {
                mutableState.IsEnabledMessage(enterTransition);
            }
        } else if (transition.IsEnabledMessageCompanion() == EnterExitState.Visible) {
            mutableState.IsEnabledMessage(((EnterTransition) mutableState.getIsEnabledMessage()).FlutterError(enterTransition));
        }
        final EnterTransition enterTransition2 = (EnterTransition) mutableState.getIsEnabledMessage();
        composer.Messages_gKt();
        composer.IsEnabledMessage(-1363864804);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(transition);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(exitTransition, null, 2, null);
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        MutableState mutableState2 = (MutableState) objICustomTabsCallback_Parcel2;
        if (transition.ArtificialStackFrames.ColorUtilsCompanion() == transition.IsEnabledMessageCompanion() && transition.ArtificialStackFrames.ColorUtilsCompanion() == EnterExitState.Visible) {
            if (!transition.WakelockPlusApiCompanion()) {
                ExitTransition.Companion companion2 = ExitTransition.INSTANCE;
                mutableState2.IsEnabledMessage(ExitTransition.Companion.IsEnabledMessage());
            } else {
                mutableState2.IsEnabledMessage(exitTransition);
            }
        } else if (transition.IsEnabledMessageCompanion() != EnterExitState.Visible) {
            mutableState2.IsEnabledMessage(((ExitTransition) mutableState2.getIsEnabledMessage()).IsEnabledMessageCompanion(exitTransition));
        }
        final ExitTransition exitTransition2 = (ExitTransition) mutableState2.getIsEnabledMessage();
        composer.Messages_gKt();
        boolean z = (enterTransition2.getIsEnabledMessage().getMessages_gKt() == null && exitTransition2.getIsEnabledMessage().getMessages_gKt() == null) ? false : true;
        boolean z2 = (enterTransition2.getIsEnabledMessage().getIsEnabledMessageCompanion() == null && exitTransition2.getIsEnabledMessage().getIsEnabledMessageCompanion() == null) ? false : true;
        composer.IsEnabledMessage(1657242209);
        if (z) {
            IntOffset.Companion companion3 = IntOffset.INSTANCE;
            TwoWayConverter<IntOffset, AnimationVector2D> twoWayConverterToggleMessage = VectorConvertersKt.ToggleMessage();
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" slide");
                objICustomTabsCallback_Parcel3 = sb.toString();
                composer.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composer.Messages_gKt();
            deferredAnimationIsEnabledMessageCompanion = androidx.compose.animation.core.TransitionKt.IsEnabledMessageCompanion(transition, twoWayConverterToggleMessage, (String) objICustomTabsCallback_Parcel3, composer, 0);
        } else {
            deferredAnimationIsEnabledMessageCompanion = null;
        }
        composer.Messages_gKt();
        composer.IsEnabledMessage(1657242379);
        if (z2) {
            IntSize.Companion companion4 = IntSize.INSTANCE;
            TwoWayConverter<IntSize, AnimationVector2D> twoWayConverterWakelockPlusApiCompanion = VectorConvertersKt.WakelockPlusApiCompanion();
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel4 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(" shrink/expand");
                objICustomTabsCallback_Parcel4 = sb2.toString();
                composer.FlutterError(objICustomTabsCallback_Parcel4);
            }
            composer.Messages_gKt();
            deferredAnimationIsEnabledMessageCompanion2 = androidx.compose.animation.core.TransitionKt.IsEnabledMessageCompanion(transition, twoWayConverterWakelockPlusApiCompanion, (String) objICustomTabsCallback_Parcel4, composer, 0);
        } else {
            deferredAnimationIsEnabledMessageCompanion2 = null;
        }
        composer.Messages_gKt();
        composer.IsEnabledMessage(1657242547);
        if (z2) {
            IntOffset.Companion companion5 = IntOffset.INSTANCE;
            TwoWayConverter<IntOffset, AnimationVector2D> twoWayConverterToggleMessage2 = VectorConvertersKt.ToggleMessage();
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel5 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(" InterruptionHandlingOffset");
                objICustomTabsCallback_Parcel5 = sb3.toString();
                composer.FlutterError(objICustomTabsCallback_Parcel5);
            }
            composer.Messages_gKt();
            deferredAnimationIsEnabledMessageCompanion3 = androidx.compose.animation.core.TransitionKt.IsEnabledMessageCompanion(transition, twoWayConverterToggleMessage2, (String) objICustomTabsCallback_Parcel5, composer, 0);
        } else {
            deferredAnimationIsEnabledMessageCompanion3 = null;
        }
        composer.Messages_gKt();
        ChangeSize isEnabledMessageCompanion2 = enterTransition2.getIsEnabledMessage().getIsEnabledMessageCompanion();
        boolean z3 = ((isEnabledMessageCompanion2 == null || isEnabledMessageCompanion2.getIsEnabledMessage()) && ((isEnabledMessageCompanion = exitTransition2.getIsEnabledMessage().getIsEnabledMessageCompanion()) == null || isEnabledMessageCompanion.getIsEnabledMessage()) && z2) ? false : true;
        composer.IsEnabledMessage(642253525);
        boolean z4 = (enterTransition2.getIsEnabledMessage().getIsEnabledMessage() == null && exitTransition2.getIsEnabledMessage().getIsEnabledMessage() == null) ? false : true;
        boolean z5 = (enterTransition2.getIsEnabledMessage().getColorUtils() == null && exitTransition2.getIsEnabledMessage().getColorUtils() == null) ? false : true;
        composer.IsEnabledMessage(-1158245383);
        if (z4) {
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            TwoWayConverter<Float, AnimationVector1D> twoWayConverterToggleMessageCompanion = VectorConvertersKt.ToggleMessageCompanion();
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel6 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel6 == Composer.Companion.ColorUtils) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str);
                sb4.append(" alpha");
                objICustomTabsCallback_Parcel6 = sb4.toString();
                composer.FlutterError(objICustomTabsCallback_Parcel6);
            }
            composer.Messages_gKt();
            deferredAnimationIsEnabledMessageCompanion4 = androidx.compose.animation.core.TransitionKt.IsEnabledMessageCompanion(transition, twoWayConverterToggleMessageCompanion, (String) objICustomTabsCallback_Parcel6, composer, 0);
        } else {
            deferredAnimationIsEnabledMessageCompanion4 = null;
        }
        composer.Messages_gKt();
        composer.IsEnabledMessage(-1158245186);
        if (z5) {
            FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
            TwoWayConverter<Float, AnimationVector1D> twoWayConverterToggleMessageCompanion2 = VectorConvertersKt.ToggleMessageCompanion();
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel7 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel7 == Composer.Companion.ColorUtils) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str);
                sb5.append(" scale");
                objICustomTabsCallback_Parcel7 = sb5.toString();
                composer.FlutterError(objICustomTabsCallback_Parcel7);
            }
            composer.Messages_gKt();
            deferredAnimationIsEnabledMessageCompanion5 = androidx.compose.animation.core.TransitionKt.IsEnabledMessageCompanion(transition, twoWayConverterToggleMessageCompanion2, (String) objICustomTabsCallback_Parcel7, composer, 0);
        } else {
            deferredAnimationIsEnabledMessageCompanion5 = null;
        }
        composer.Messages_gKt();
        final Transition.DeferredAnimation deferredAnimationIsEnabledMessageCompanion6 = z5 ? androidx.compose.animation.core.TransitionKt.IsEnabledMessageCompanion(transition, FlutterError, "TransformOriginInterruptionHandling", composer, 0) : null;
        final Transition.DeferredAnimation deferredAnimation = deferredAnimationIsEnabledMessageCompanion4;
        GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit = new GraphicsLayerBlockForEnterExit() { // from class: androidx.compose.animation.EnterExitTransitionKt$$ExternalSyntheticLambda0
            @Override // androidx.compose.animation.GraphicsLayerBlockForEnterExit
            public final Function1 ColorUtils() {
                return EnterExitTransitionKt.FlutterError(deferredAnimation, deferredAnimationIsEnabledMessageCompanion5, transition, enterTransition2, exitTransition2, deferredAnimationIsEnabledMessageCompanion6);
            }
        };
        composer.Messages_gKt();
        Modifier modifierFlutterError = GraphicsLayerModifierKt.FlutterError(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, !z3, 0L, 0L, 0, 126975).FlutterError(new EnterExitTransitionElement(transition, deferredAnimationIsEnabledMessageCompanion2, deferredAnimationIsEnabledMessageCompanion3, deferredAnimationIsEnabledMessageCompanion, enterTransition2, exitTransition2, graphicsLayerBlockForEnterExit));
        composer.Messages_gKt();
        return modifierFlutterError;
    }

    static {
        IntOffset.Companion companion = IntOffset.INSTANCE;
        IsEnabledMessage = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntOffset.IsEnabledMessage(VisibilityThresholdsKt.FlutterError()), 1);
        IntSize.Companion companion2 = IntSize.INSTANCE;
        IsEnabledMessageCompanion = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntSize.IsEnabledMessage(VisibilityThresholdsKt.ToggleMessage()), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ kotlin.jvm.functions.Function1 FlutterError(androidx.compose.animation.core.Transition.DeferredAnimation r3, androidx.compose.animation.core.Transition.DeferredAnimation r4, androidx.compose.animation.core.Transition r5, final androidx.compose.animation.EnterTransition r6, final androidx.compose.animation.ExitTransition r7, androidx.compose.animation.core.Transition.DeferredAnimation r8) {
        /*
            r0 = 0
            if (r3 == 0) goto L16
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$1 r1 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$1
            r1.<init>()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$2 r2 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$2
            r2.<init>()
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.State r3 = r3.ColorUtilsCompanion(r1, r2)
            goto L17
        L16:
            r3 = r0
        L17:
            if (r4 == 0) goto L2c
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$1 r1 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$1
            r1.<init>()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$2 r2 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$2
            r2.<init>()
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.State r4 = r4.ColorUtilsCompanion(r1, r2)
            goto L2d
        L2c:
            r4 = r0
        L2d:
            androidx.compose.animation.core.TransitionState<S> r5 = r5.ArtificialStackFrames
            java.lang.Object r5 = r5.ColorUtilsCompanion()
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.PreEnter
            if (r5 != r1) goto L55
            androidx.compose.animation.TransitionData r5 = r6.getIsEnabledMessage()
            androidx.compose.animation.Scale r5 = r5.getColorUtils()
            if (r5 == 0) goto L42
            goto L4c
        L42:
            androidx.compose.animation.TransitionData r5 = r7.getIsEnabledMessage()
            androidx.compose.animation.Scale r5 = r5.getColorUtils()
            if (r5 == 0) goto L6a
        L4c:
            long r1 = r5.getFlutterError()
            androidx.compose.ui.graphics.TransformOrigin r5 = androidx.compose.ui.graphics.TransformOrigin.ColorUtilsCompanion(r1)
            goto L74
        L55:
            androidx.compose.animation.TransitionData r5 = r7.getIsEnabledMessage()
            androidx.compose.animation.Scale r5 = r5.getColorUtils()
            if (r5 == 0) goto L60
            goto L6c
        L60:
            androidx.compose.animation.TransitionData r5 = r6.getIsEnabledMessage()
            androidx.compose.animation.Scale r5 = r5.getColorUtils()
            if (r5 != 0) goto L6c
        L6a:
            r5 = r0
            goto L74
        L6c:
            long r1 = r5.getFlutterError()
            androidx.compose.ui.graphics.TransformOrigin r5 = androidx.compose.ui.graphics.TransformOrigin.ColorUtilsCompanion(r1)
        L74:
            if (r8 == 0) goto L85
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1 r0 = new kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition.Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.TransformOrigin>>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.TransformOrigin> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.animation.EnterExitState> r3) {
                    /*
                        r2 = this;
                        r3 = 0
                        r0 = 7
                        r1 = 0
                        androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.ColorUtils(r1, r1, r3, r0)
                        androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1.invoke(androidx.compose.animation.core.Transition$Segment):androidx.compose.animation.core.FiniteAnimationSpec");
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.TransformOrigin> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.animation.EnterExitState> r1) {
                    /*
                        r0 = this;
                        androidx.compose.animation.core.Transition$Segment r1 = (androidx.compose.animation.core.Transition.Segment) r1
                        androidx.compose.animation.core.FiniteAnimationSpec r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1.invoke(java.lang.Object):java.lang.Object");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1.<init>():void");
                }

                static {
                    /*
                        androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1 r0 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1) androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1.IsEnabledMessage androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1.<clinit>():void");
                }
            }
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$2 r1 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$2
            r1.<init>()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.State r0 = r8.ColorUtilsCompanion(r0, r1)
        L85:
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$block$1 r5 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$block$1
            r5.<init>()
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt.FlutterError(androidx.compose.animation.core.Transition$DeferredAnimation, androidx.compose.animation.core.Transition$DeferredAnimation, androidx.compose.animation.core.Transition, androidx.compose.animation.EnterTransition, androidx.compose.animation.ExitTransition, androidx.compose.animation.core.Transition$DeferredAnimation):kotlin.jvm.functions.Function1");
    }
}
