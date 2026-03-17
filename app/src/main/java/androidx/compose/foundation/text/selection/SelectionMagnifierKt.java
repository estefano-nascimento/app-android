package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001aC\u0010\u0014\u001a\u00020\u0015*\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122'\u0010\u0017\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0018H\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0016\u0010\u0005\u001a\u00020\u0002X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c²\u0006\n\u0010\u001b\u001a\u00020\u0002X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"MagnifierSpringSpec", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/geometry/Offset;", "getMagnifierSpringSpec", "()Landroidx/compose/animation/core/SpringSpec;", "OffsetDisplacementThreshold", "getOffsetDisplacementThreshold", "()J", "J", "UnspecifiedAnimationVector2D", "Landroidx/compose/animation/core/AnimationVector2D;", "UnspecifiedSafeOffsetVectorConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "getUnspecifiedSafeOffsetVectorConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "rememberAnimatedMagnifierPosition", "Landroidx/compose/runtime/State;", "targetCalculation", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animatedSelectionMagnifier", "Landroidx/compose/ui/Modifier;", "magnifierCenter", "platformMagnifier", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animatedCenter", "foundation_release", "targetValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionMagnifierKt {
    private static final long ColorUtilsCompanion;
    private static final SpringSpec<Offset> FlutterError;
    private static final AnimationVector2D IsEnabledMessage = new AnimationVector2D(Float.NaN, Float.NaN);
    private static final TwoWayConverter<Offset, AnimationVector2D> ColorUtils = VectorConvertersKt.ColorUtilsCompanion(new Function1<Offset, AnimationVector2D>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector2D invoke(Offset offset) {
            return ColorUtils(offset.ColorUtils);
        }

        public final AnimationVector2D ColorUtils(long j) {
            if (OffsetKt.IsEnabledMessage(j)) {
                return new AnimationVector2D(Offset.ToggleMessage(j), Offset.Messages_gKt(j));
            }
            return SelectionMagnifierKt.IsEnabledMessage;
        }
    }, new Function1<AnimationVector2D, Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Offset invoke(AnimationVector2D animationVector2D) {
            return Offset.ColorUtilsCompanion(FlutterError(animationVector2D));
        }

        public final long FlutterError(AnimationVector2D animationVector2D) {
            return OffsetKt.ColorUtils(animationVector2D.IsEnabledMessageCompanion, animationVector2D.IsEnabledMessage);
        }
    });

    public static final /* synthetic */ State ColorUtils(Function0 function0, Composer composer) {
        composer.IsEnabledMessage(-1589795249);
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt.IsEnabledMessageCompanion(function0);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        State state = (State) objICustomTabsCallback_Parcel;
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = new Animatable(Offset.ColorUtilsCompanion(((Offset) state.getIsEnabledMessage()).ColorUtils), ColorUtils, Offset.ColorUtilsCompanion(ColorUtilsCompanion), null, 8, null);
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        Animatable animatable = (Animatable) objICustomTabsCallback_Parcel2;
        EffectsKt.FlutterError(Unit.INSTANCE, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1(state, animatable, null), composer);
        State state2 = animatable.ColorUtils;
        composer.Messages_gKt();
        return state2;
    }

    static {
        long jColorUtils = OffsetKt.ColorUtils(0.01f, 0.01f);
        ColorUtilsCompanion = jColorUtils;
        FlutterError = new SpringSpec<>(0.0f, 0.0f, Offset.ColorUtilsCompanion(jColorUtils), 3, null);
    }

    public static final Modifier ColorUtilsCompanion(Modifier modifier, Function0<Offset> function0, Function1<? super Function0<Offset>, ? extends Modifier> function1) {
        return modifier.FlutterError(new ComposedModifier(InspectableValueKt.IsEnabledMessageCompanion(), new SelectionMagnifierKt$animatedSelectionMagnifier$1(function0, function1)));
    }

    public static final TwoWayConverter<Offset, AnimationVector2D> IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static final long ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }

    public static final SpringSpec<Offset> ColorUtils() {
        return FlutterError;
    }
}
