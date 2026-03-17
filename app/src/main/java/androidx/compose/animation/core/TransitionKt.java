package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.Transition.DeferredAnimation;
import androidx.compose.animation.core.Transition.TransitionAnimationState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\t\u001a-\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u000b\u001a\u0002H\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\f\u001a3\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\u000e\u001a\u0082\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001f0\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\"0\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020$0\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020&0\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020(0\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00032*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020*0\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u0010\u001d\u001a¦\u0001\u0010+\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0010\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0004\"\b\b\u0002\u0010,*\u00020-*\b\u0012\u0004\u0012\u0002H\u00120\u00032\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H,0/2*\b\n\u0010\u0013\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u0010\u0019\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u0002H\u00040\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u00100\u001a\\\u00101\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00120\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2&\u00102\u001a\"\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(3\u0012\u0004\u0012\u0002H\u00040\u0014¢\u0006\u0002\b\u0017H\u0087\b¢\u0006\u0002\u00104\u001aA\u00105\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00120\u00032\u0006\u00106\u001a\u0002H\u00042\u0006\u0010\u000b\u001a\u0002H\u00042\u0006\u00107\u001a\u00020\bH\u0001¢\u0006\u0002\u00108\u001aa\u00109\u001a\u0018\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H,0:R\b\u0012\u0004\u0012\u0002H\u00120\u0003\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0004\"\b\b\u0002\u0010,*\u00020-*\b\u0012\u0004\u0012\u0002H\u00120\u00032\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H,0/2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010;\u001am\u0010<\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0010\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0004\"\b\b\u0002\u0010,*\u00020-*\b\u0012\u0004\u0012\u0002H\u00120\u00032\u0006\u0010=\u001a\u0002H\u00042\u0006\u0010>\u001a\u0002H\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00162\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H,0/2\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\u0010@\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"AnimationDebugDurationScale", "", "rememberTransition", "Landroidx/compose/animation/core/Transition;", "T", "transitionState", "Landroidx/compose/animation/core/TransitionState;", "label", "", "(Landroidx/compose/animation/core/TransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "updateTransition", "targetState", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/core/MutableTransitionState;", "(Landroidx/compose/animation/core/MutableTransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "animateDp", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/unit/Dp;", "S", "transitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "targetValueByState", "Lkotlin/ParameterName;", "name", "state", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateFloat", "", "animateInt", "animateIntOffset", "Landroidx/compose/ui/unit/IntOffset;", "animateIntSize", "Landroidx/compose/ui/unit/IntSize;", "animateOffset", "Landroidx/compose/ui/geometry/Offset;", "animateRect", "Landroidx/compose/ui/geometry/Rect;", "animateSize", "Landroidx/compose/ui/geometry/Size;", "animateValue", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "createChildTransition", "transformToChildState", "parentState", "(Landroidx/compose/animation/core/Transition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "createChildTransitionInternal", "initialState", "childLabel", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/Transition;", "createDeferredAnimation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition$DeferredAnimation;", "createTransitionAnimation", "initialValue", "targetValue", "animationSpec", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TransitionKt {
    public static final <T> Transition<T> IsEnabledMessage(T t, String str, Composer composer, int i, int i2) {
        composer.IsEnabledMessage(2029166765);
        if ((i2 & 2) != 0) {
            str = null;
        }
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new Transition(t, str);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        final Transition<T> transition = (Transition) objICustomTabsCallback_Parcel;
        transition.IsEnabledMessage(t, composer, (i & 8) | 48 | (i & 14));
        composer.IsEnabledMessage(-561051652);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(transition);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    final Transition<T> transition2 = transition;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void dispose() {
                            transition2.WakelockPlusApi();
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.IsEnabledMessageCompanion(transition, (Function1) objICustomTabsCallback_Parcel2, composer);
        composer.Messages_gKt();
        return transition;
    }

    public static final <T> Transition<T> ColorUtilsCompanion(MutableTransitionState<T> mutableTransitionState, String str, Composer composer, int i) {
        composer.IsEnabledMessage(882913843);
        MutableTransitionState<T> mutableTransitionState2 = mutableTransitionState;
        composer.IsEnabledMessage(1643203617);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(mutableTransitionState2);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new Transition((TransitionState) mutableTransitionState2, str);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        final Transition<T> transition = (Transition) objICustomTabsCallback_Parcel;
        transition.IsEnabledMessage(mutableTransitionState2.FlutterError(), composer, 0);
        composer.IsEnabledMessage(-561041970);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(transition);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$rememberTransition$1$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    final Transition<T> transition2 = transition;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$rememberTransition$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void dispose() {
                            transition2.WakelockPlusApi();
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.IsEnabledMessageCompanion(transition, (Function1) objICustomTabsCallback_Parcel2, composer);
        composer.Messages_gKt();
        composer.Messages_gKt();
        return transition;
    }

    public static final <S, T, V extends AnimationVector> Transition<S>.DeferredAnimation<T, V> IsEnabledMessageCompanion(final Transition<S> transition, TwoWayConverter<T, V> twoWayConverter, String str, Composer composer, int i) {
        Transition<S>.DeferredAnimationData<T, V>.DeferredAnimationData<T, V> deferredAnimationDataIsEnabledMessage;
        composer.IsEnabledMessage(-1714122528);
        if ((i & 2) != 0) {
            str = "DeferredAnimation";
        }
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(transition);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = transition.new DeferredAnimation(twoWayConverter, str);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        final Transition<S>.DeferredAnimation<T, V> deferredAnimation = (Transition.DeferredAnimation) objICustomTabsCallback_Parcel;
        EffectsKt.IsEnabledMessageCompanion(deferredAnimation, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                final Transition<S> transition2 = transition;
                final Transition<S>.DeferredAnimation<T, V> deferredAnimation2 = deferredAnimation;
                return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        Transition.TransitionAnimationState transitionAnimationStateIsEnabledMessageCompanion;
                        Transition transition3 = transition2;
                        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationDataIsEnabledMessage2 = deferredAnimation2.IsEnabledMessage();
                        if (deferredAnimationDataIsEnabledMessage2 == null || (transitionAnimationStateIsEnabledMessageCompanion = deferredAnimationDataIsEnabledMessage2.IsEnabledMessageCompanion()) == null) {
                            return;
                        }
                        transition3.IsEnabledMessageCompanion.remove(transitionAnimationStateIsEnabledMessageCompanion);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, composer);
        if (transition.WakelockPlusApiCompanion() && (deferredAnimationDataIsEnabledMessage = deferredAnimation.IsEnabledMessage()) != null) {
            Transition<S> transition2 = Transition.this;
            deferredAnimationDataIsEnabledMessage.IsEnabledMessageCompanion().FlutterError(deferredAnimationDataIsEnabledMessage.IsEnabledMessage.invoke(transition2.ColorUtils().IsEnabledMessageCompanion()), deferredAnimationDataIsEnabledMessage.IsEnabledMessage.invoke(transition2.ColorUtils().ColorUtils()), deferredAnimationDataIsEnabledMessage.FlutterError.invoke(transition2.ColorUtils()));
        }
        composer.Messages_gKt();
        return deferredAnimation;
    }

    public static final <S, T> Transition<T> IsEnabledMessageCompanion(final Transition<S> transition, T t, T t2, String str, Composer composer, int i) {
        composer.IsEnabledMessage(-198307638);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(transition);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            MutableTransitionState mutableTransitionState = new MutableTransitionState(t);
            StringBuilder sb = new StringBuilder();
            sb.append(transition.getColorUtilsCompanion());
            sb.append(" > ");
            sb.append(str);
            Object transition2 = new Transition(mutableTransitionState, sb.toString());
            composer.FlutterError(transition2);
            objICustomTabsCallback_Parcel = transition2;
        }
        composer.Messages_gKt();
        final Transition<T> transition3 = (Transition) objICustomTabsCallback_Parcel;
        composer.IsEnabledMessage(-561014285);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(transition);
        boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(transition3);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    Transition<S> transition4 = transition;
                    transition4.ColorUtils.add(transition3);
                    final Transition<S> transition5 = transition;
                    final Transition<T> transition6 = transition3;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void dispose() {
                            Transition transition7 = transition5;
                            transition7.ColorUtils.remove(transition6);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.IsEnabledMessageCompanion(transition3, (Function1) objICustomTabsCallback_Parcel2, composer);
        if (transition.WakelockPlusApiCompanion()) {
            transition3.ColorUtils(t, t2, transition.FlutterError);
        } else {
            transition3.ColorUtilsCompanion(t2, composer, ((i >> 3) & 8) | ((i >> 6) & 14));
            transition3.IsEnabledMessage(false);
        }
        composer.Messages_gKt();
        return transition3;
    }

    public static final <S, T, V extends AnimationVector> State<T> FlutterError(final Transition<S> transition, T t, T t2, FiniteAnimationSpec<T> finiteAnimationSpec, TwoWayConverter<T, V> twoWayConverter, String str, Composer composer) {
        composer.IsEnabledMessage(-304821198);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(transition);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = transition.new TransitionAnimationState(t, AnimationStateKt.ColorUtils(twoWayConverter, t2), twoWayConverter, str);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        final Transition.TransitionAnimationState transitionAnimationState = (Transition.TransitionAnimationState) objICustomTabsCallback_Parcel;
        if (transition.WakelockPlusApiCompanion()) {
            transitionAnimationState.FlutterError(t, t2, finiteAnimationSpec);
        } else {
            transitionAnimationState.FlutterError(t2, finiteAnimationSpec);
        }
        composer.IsEnabledMessage(-561010487);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(transition);
        boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(transitionAnimationState);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    Transition<S> transition2 = transition;
                    transition2.IsEnabledMessageCompanion.add((Transition<S>.TransitionAnimationState<?, ?>) transitionAnimationState);
                    final Transition<S> transition3 = transition;
                    final Transition<S>.TransitionAnimationState<T, V> transitionAnimationState2 = transitionAnimationState;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void dispose() {
                            Transition transition4 = transition3;
                            transition4.IsEnabledMessageCompanion.remove(transitionAnimationState2);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.IsEnabledMessageCompanion(transitionAnimationState, (Function1) objICustomTabsCallback_Parcel2, composer);
        composer.Messages_gKt();
        return transitionAnimationState;
    }
}
