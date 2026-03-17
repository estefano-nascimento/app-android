package androidx.compose.animation.core;

import androidx.compose.animation.core.Animation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bR&\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\nR\u00020\u00000\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR+\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r8C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0010\u0010\u0012R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R+\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\u000e\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/animation/core/InfiniteTransition;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState;", "Landroidx/compose/runtime/collection/MutableVector;", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "ColorUtils", "()Z", "(Z)V", "FlutterError", "Ljava/lang/String;", "", "Messages_gKt", "J", "TransitionAnimationState"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InfiniteTransition {
    public static final int ColorUtils = 8;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final MutableVector<TransitionAnimationState<?, ?>> ColorUtilsCompanion = new MutableVector<>(new TransitionAnimationState[16]);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableState ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private long IsEnabledMessage = Long.MIN_VALUE;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);

    public InfiniteTransition(String str) {
        this.IsEnabledMessageCompanion = str;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final /* synthetic */ void FlutterError(InfiniteTransition infiniteTransition, long j) {
        boolean z;
        MutableVector<TransitionAnimationState<?, ?>> mutableVector = infiniteTransition.ColorUtilsCompanion;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            TransitionAnimationState<?, ?>[] transitionAnimationStateArr = mutableVector.IsEnabledMessage;
            z = true;
            int i2 = 0;
            do {
                TransitionAnimationState<?, ?> transitionAnimationState = transitionAnimationStateArr[i2];
                if (!transitionAnimationState.IsEnabledMessage) {
                    InfiniteTransition.this.IsEnabledMessageCompanion(false);
                    if (transitionAnimationState.WakelockPlusApi) {
                        transitionAnimationState.WakelockPlusApi = false;
                        transitionAnimationState.WakelockPlusApiCompanion = j;
                    }
                    long j2 = j - transitionAnimationState.WakelockPlusApiCompanion;
                    transitionAnimationState.IsEnabledMessage(transitionAnimationState.FlutterError.ColorUtilsCompanion(j2));
                    transitionAnimationState.IsEnabledMessage = Animation.CC.ColorUtils(transitionAnimationState.FlutterError, j2);
                }
                if (!transitionAnimationState.IsEnabledMessage) {
                    z = false;
                }
                i2++;
            } while (i2 < i);
        } else {
            z = true;
        }
        infiniteTransition.ColorUtils(!z);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BC\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f8\u0006@@X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0013\u001a\u00028\u00008\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00178\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u000b8\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0016\u0010\u001f\u001a\u00028\u00008\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b \u0010!R+\u0010&\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00008W@QX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u0010\u0010$\"\u0004\b\u0010\u0010%"}, d2 = {"Landroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "p0", "p1", "Landroidx/compose/animation/core/TwoWayConverter;", "p2", "Landroidx/compose/animation/core/AnimationSpec;", "p3", "", "p4", "<init>", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;)V", "Landroidx/compose/animation/core/TargetBasedAnimation;", "IsEnabledMessage", "Landroidx/compose/animation/core/TargetBasedAnimation;", "FlutterError", "ColorUtilsCompanion", "Landroidx/compose/animation/core/AnimationSpec;", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "", "Z", "WakelockPlusApi", "Ljava/lang/String;", "ColorUtils", "", "J", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessage", "Landroidx/compose/animation/core/TwoWayConverter;", "ArtificialStackFrames", "Landroidx/compose/runtime/MutableState;", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class TransitionAnimationState<T, V extends AnimationVector> implements State<T> {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        private final MutableState ToggleMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        long WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public AnimationSpec<T> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public TargetBasedAnimation<T, V> FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        T ColorUtilsCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        boolean WakelockPlusApi;
        final TwoWayConverter<T, V> ToggleMessage;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        T Messages_gKt;

        public TransitionAnimationState(T t, T t2, TwoWayConverter<T, V> twoWayConverter, AnimationSpec<T> animationSpec, String str) {
            this.ColorUtilsCompanion = t;
            this.Messages_gKt = t2;
            this.ToggleMessage = twoWayConverter;
            this.ColorUtils = str;
            this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
            this.IsEnabledMessageCompanion = animationSpec;
            this.FlutterError = new TargetBasedAnimation<>(this.IsEnabledMessageCompanion, twoWayConverter, this.ColorUtilsCompanion, this.Messages_gKt, null, 16, null);
        }

        @Override // androidx.compose.runtime.State
        /* JADX INFO: renamed from: IsEnabledMessage */
        public final T getIsEnabledMessage() {
            return this.ToggleMessageCompanion.getIsEnabledMessage();
        }

        public final void IsEnabledMessage(T t) {
            this.ToggleMessageCompanion.IsEnabledMessage(t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean IsEnabledMessage() {
        return ((Boolean) this.ColorUtils.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean ColorUtils() {
        return ((Boolean) this.FlutterError.getIsEnabledMessage()).booleanValue();
    }

    public final void IsEnabledMessage(Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-318043801);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
        if (ColorUtils() || IsEnabledMessage()) {
            EffectsKt.FlutterError(this, new InfiniteTransition$run$1(mutableState, this, null), composerFlutterError);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.core.InfiniteTransition$run$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.ColorUtilsCompanion.IsEnabledMessage(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void IsEnabledMessageCompanion(boolean z) {
        this.ColorUtils.IsEnabledMessage(Boolean.valueOf(z));
    }

    private final void ColorUtils(boolean z) {
        this.FlutterError.IsEnabledMessage(Boolean.valueOf(z));
    }
}
