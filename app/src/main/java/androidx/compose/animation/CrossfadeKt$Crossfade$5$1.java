package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "", "FlutterError", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class CrossfadeKt$Crossfade$5$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Transition<T> $ColorUtils;
    final /* synthetic */ Function3<T, Composer, Integer, Unit> $FlutterError;
    final /* synthetic */ FiniteAnimationSpec<Float> $IsEnabledMessage;
    final /* synthetic */ T $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
        FlutterError(composer, num.intValue());
        return Unit.INSTANCE;
    }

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
    public final void FlutterError(Composer composer, int i) {
        if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
            return;
        }
        Transition<T> transition = this.$ColorUtils;
        final FiniteAnimationSpec<Float> finiteAnimationSpec = this.$IsEnabledMessage;
        Function3 function3 = new Function3<Transition.Segment<T>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$alpha$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ FiniteAnimationSpec<Float> invoke(Object obj, Composer composer2, Integer num) {
                return IsEnabledMessage((Transition.Segment) obj, composer2, num.intValue());
            }

            public final FiniteAnimationSpec<Float> IsEnabledMessage(Transition.Segment<T> segment, Composer composer2, int i2) {
                composer2.IsEnabledMessage(438406499);
                FiniteAnimationSpec<Float> finiteAnimationSpec2 = finiteAnimationSpec;
                composer2.Messages_gKt();
                return finiteAnimationSpec2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        };
        T t = this.$IsEnabledMessageCompanion;
        composer.IsEnabledMessage(-1338768149);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        TwoWayConverter<Float, AnimationVector1D> twoWayConverterToggleMessageCompanion = VectorConvertersKt.ToggleMessageCompanion();
        composer.IsEnabledMessage(-142660079);
        Object objColorUtilsCompanion = transition.ArtificialStackFrames.ColorUtilsCompanion();
        composer.IsEnabledMessage(-438678252);
        float f = Intrinsics.areEqual(objColorUtilsCompanion, t) ? 1.0f : 0.0f;
        composer.Messages_gKt();
        Object objIsEnabledMessageCompanion = transition.IsEnabledMessageCompanion();
        composer.IsEnabledMessage(-438678252);
        float f2 = Intrinsics.areEqual(objIsEnabledMessageCompanion, t) ? 1.0f : 0.0f;
        composer.Messages_gKt();
        final State stateFlutterError = androidx.compose.animation.core.TransitionKt.FlutterError(transition, Float.valueOf(f), Float.valueOf(f2), (FiniteAnimationSpec) function3.invoke(transition.ColorUtils(), composer, 0), twoWayConverterToggleMessageCompanion, "FloatAnimation", composer);
        composer.Messages_gKt();
        composer.Messages_gKt();
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.IsEnabledMessage(317054099);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(stateFlutterError);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function1) new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$1$1
                public final void ColorUtils(GraphicsLayerScope graphicsLayerScope) {
                    graphicsLayerScope.WakelockPlusApiCompanion(((Number) stateFlutterError.getIsEnabledMessage()).floatValue());
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(GraphicsLayerScope graphicsLayerScope) {
                    ColorUtils(graphicsLayerScope);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        Modifier modifierIsEnabledMessage = GraphicsLayerModifierKt.IsEnabledMessage(companion, (Function1) objICustomTabsCallback_Parcel);
        Function3<T, Composer, Integer, Unit> function32 = this.$FlutterError;
        T t2 = this.$IsEnabledMessageCompanion;
        composer.IsEnabledMessage(733328855);
        Alignment.Companion companion2 = Alignment.INSTANCE;
        MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer);
        composer.IsEnabledMessage(-1323940314);
        int iFlutterError = ComposablesKt.FlutterError(composer);
        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer.CoroutineDebuggingKt();
        ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
        Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
        if (!(composer.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
            ComposablesKt.IsEnabledMessageCompanion();
        }
        composer.ICustomTabsServiceStubProxy();
        if (composer.getICustomTabsCallbackStub()) {
            composer.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
        } else {
            composer.IEngagementSignalsCallback();
        }
        Composer composerColorUtils = Updater.ColorUtils(composer);
        ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
        ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
        ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
        Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
        if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
            composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
            composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
        }
        function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer)), composer, 0);
        composer.IsEnabledMessage(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        function32.invoke(t2, composer, 0);
        composer.Messages_gKt();
        composer.ToggleMessageCompanion();
        composer.Messages_gKt();
        composer.Messages_gKt();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CrossfadeKt$Crossfade$5$1(Transition<T> transition, FiniteAnimationSpec<Float> finiteAnimationSpec, T t, Function3<? super T, ? super Composer, ? super Integer, Unit> function3) {
        super(2);
        this.$ColorUtils = transition;
        this.$IsEnabledMessage = finiteAnimationSpec;
        this.$IsEnabledMessageCompanion = t;
        this.$FlutterError = function3;
    }
}
