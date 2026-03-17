package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.ui.unit.Dp;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a=\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/unit/Dp;", "p0", "Landroidx/compose/foundation/interaction/Interaction;", "p1", "p2", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/Animatable;FLandroidx/compose/foundation/interaction/Interaction;Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/TweenSpec;", "ColorUtils", "Landroidx/compose/animation/core/TweenSpec;", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/Easing;", "Landroidx/compose/animation/core/Easing;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElevationKt {
    private static final TweenSpec<Dp> ColorUtils;
    private static final Easing FlutterError;
    private static final TweenSpec<Dp> IsEnabledMessage;
    private static final TweenSpec<Dp> IsEnabledMessageCompanion;

    public static final Object ColorUtilsCompanion(Animatable<Dp, ?> animatable, float f, Interaction interaction, Interaction interaction2, Continuation<? super Unit> continuation) {
        AnimationSpec<Dp> animationSpecColorUtilsCompanion;
        if (interaction2 != null) {
            ElevationDefaults elevationDefaults = ElevationDefaults.INSTANCE;
            animationSpecColorUtilsCompanion = ElevationDefaults.FlutterError(interaction2);
        } else if (interaction != null) {
            ElevationDefaults elevationDefaults2 = ElevationDefaults.INSTANCE;
            animationSpecColorUtilsCompanion = ElevationDefaults.ColorUtilsCompanion(interaction);
        } else {
            animationSpecColorUtilsCompanion = null;
        }
        AnimationSpec<Dp> animationSpec = animationSpecColorUtilsCompanion;
        if (animationSpec != null) {
            Object objFlutterError = Animatable.FlutterError(animatable, Dp.IsEnabledMessageCompanion(f), animationSpec, null, null, continuation, 12);
            return objFlutterError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlutterError : Unit.INSTANCE;
        }
        Object objColorUtils = animatable.ColorUtils(Dp.IsEnabledMessageCompanion(f), continuation);
        return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
    }

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        FlutterError = cubicBezierEasing;
        ColorUtils = new TweenSpec<>(120, 0, EasingKt.IsEnabledMessageCompanion(), 2, null);
        int i = 0;
        int i2 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        IsEnabledMessage = new TweenSpec<>(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, i, cubicBezierEasing, i2, defaultConstructorMarker);
        IsEnabledMessageCompanion = new TweenSpec<>(120, i, cubicBezierEasing, i2, defaultConstructorMarker);
    }
}
