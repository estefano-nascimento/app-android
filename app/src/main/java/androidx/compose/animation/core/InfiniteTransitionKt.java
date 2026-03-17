package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0002\u0010\r\u001a?\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u000e\u001aY\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0007\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0011*\u00020\u0012*\u00020\u00012\u0006\u0010\t\u001a\u0002H\u00102\u0006\u0010\n\u001a\u0002H\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00100\fH\u0007¢\u0006\u0002\u0010\u0015\u001ac\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0007\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0011*\u00020\u0012*\u00020\u00012\u0006\u0010\t\u001a\u0002H\u00102\u0006\u0010\n\u001a\u0002H\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"rememberInfiniteTransition", "Landroidx/compose/animation/core/InfiniteTransition;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/InfiniteTransition;", "label", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/InfiniteTransition;", "animateFloat", "Landroidx/compose/runtime/State;", "", "initialValue", "targetValue", "animationSpec", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "(Landroidx/compose/animation/core/InfiniteTransition;FFLandroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Landroidx/compose/animation/core/InfiniteTransition;FFLandroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateValue", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InfiniteTransitionKt {
    public static final InfiniteTransition ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(1013651573);
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new InfiniteTransition("InfiniteTransition");
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        InfiniteTransition infiniteTransition = (InfiniteTransition) objICustomTabsCallback_Parcel;
        infiniteTransition.IsEnabledMessage(composer, 8);
        composer.Messages_gKt();
        return infiniteTransition;
    }

    public static final <T, V extends AnimationVector> State<T> IsEnabledMessage(final InfiniteTransition infiniteTransition, final T t, final T t2, TwoWayConverter<T, V> twoWayConverter, final InfiniteRepeatableSpec<T> infiniteRepeatableSpec, String str, Composer composer, int i) {
        composer.IsEnabledMessage(-1062847727);
        if ((i & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = infiniteTransition.new TransitionAnimationState(t, t2, twoWayConverter, infiniteRepeatableSpec, str2);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        final InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) objICustomTabsCallback_Parcel;
        EffectsKt.ColorUtils(new Function0<Unit>() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                if (Intrinsics.areEqual(t, transitionAnimationState.ColorUtilsCompanion) && Intrinsics.areEqual(t2, transitionAnimationState.Messages_gKt)) {
                    return;
                }
                InfiniteTransition.TransitionAnimationState<T, V> transitionAnimationState2 = transitionAnimationState;
                T t3 = t;
                T t4 = t2;
                AnimationSpec animationSpec = infiniteRepeatableSpec;
                transitionAnimationState2.ColorUtilsCompanion = t3;
                transitionAnimationState2.Messages_gKt = t4;
                transitionAnimationState2.IsEnabledMessageCompanion = animationSpec;
                transitionAnimationState2.FlutterError = new TargetBasedAnimation<>(animationSpec, transitionAnimationState2.ToggleMessage, t3, t4, null, 16, null);
                InfiniteTransition.this.IsEnabledMessageCompanion(true);
                transitionAnimationState2.IsEnabledMessage = false;
                transitionAnimationState2.WakelockPlusApi = true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, composer);
        EffectsKt.IsEnabledMessageCompanion(transitionAnimationState, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2
            /* JADX WARN: Multi-variable type inference failed */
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
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                InfiniteTransition infiniteTransition2 = infiniteTransition;
                infiniteTransition2.ColorUtilsCompanion.FlutterError(transitionAnimationState);
                infiniteTransition2.IsEnabledMessageCompanion(true);
                final InfiniteTransition infiniteTransition3 = infiniteTransition;
                final InfiniteTransition.TransitionAnimationState<T, V> transitionAnimationState2 = transitionAnimationState;
                return new DisposableEffectResult() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        InfiniteTransition infiniteTransition4 = infiniteTransition3;
                        InfiniteTransition.TransitionAnimationState<?, ?> transitionAnimationState3 = transitionAnimationState2;
                        MutableVector<InfiniteTransition.TransitionAnimationState<?, ?>> mutableVector = infiniteTransition4.ColorUtilsCompanion;
                        int iIsEnabledMessage = mutableVector.IsEnabledMessage(transitionAnimationState3);
                        if (iIsEnabledMessage >= 0) {
                            mutableVector.IsEnabledMessage(iIsEnabledMessage);
                        }
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, composer);
        composer.Messages_gKt();
        return transitionAnimationState;
    }

    public static final State<Float> ColorUtils(InfiniteTransition infiniteTransition, float f, InfiniteRepeatableSpec<Float> infiniteRepeatableSpec, Composer composer, int i) {
        composer.IsEnabledMessage(-644770905);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        State<Float> stateIsEnabledMessage = IsEnabledMessage(infiniteTransition, Float.valueOf(0.0f), Float.valueOf(f), VectorConvertersKt.ToggleMessageCompanion(), infiniteRepeatableSpec, "FloatAnimation", composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessage;
    }
}
