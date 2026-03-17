package androidx.compose.animation.core;

import androidx.compose.animation.core.Animation;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004789:B\u001b\b\u0010\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0010\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\tB#\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u001a\u0010\u000eR,\u0010\u001e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001cR\b\u0012\u0004\u0012\u00028\u00000\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u001e\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR+\u0010\r\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\r\u0010#R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0011\u0010\u0019R\u0016\u0010\u0011\u001a\u00020\u000f8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u001e\u0010&R+\u0010$\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010'\u001a\u0004\b\r\u0010(\"\u0004\b\r\u0010)R7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000*8G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b\u0016\u0010,\"\u0004\b\u001e\u0010-R+\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010'\u001a\u0004\b.\u0010(\"\u0004\b\u001e\u0010)R+\u0010.\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008G@AX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010 \u001a\u0004\b\u001e\u0010/\"\u0004\b\u001e\u00100R\u001b\u0010!\u001a\u00020\u000f8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u001a\u0010(R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u00103R+\u00106\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010 \u001a\u0004\b+\u0010\"\"\u0004\b\u0016\u0010#"}, d2 = {"Landroidx/compose/animation/core/Transition;", "S", "", "p0", "", "p1", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "Landroidx/compose/animation/core/MutableTransitionState;", "(Landroidx/compose/animation/core/MutableTransitionState;Ljava/lang/String;)V", "Landroidx/compose/animation/core/TransitionState;", "(Landroidx/compose/animation/core/TransitionState;Ljava/lang/String;)V", "", "IsEnabledMessage", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "", "", "FlutterError", "(JF)V", "WakelockPlusApi", "()V", "p2", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "IsEnabledMessageCompanion", "", "Landroidx/compose/runtime/MutableState;", "WakelockPlusApiCompanion", "()Z", "(Z)V", "ToggleMessageCompanion", "Ljava/lang/String;", "J", "Landroidx/compose/runtime/MutableLongState;", "()J", "(J)V", "Landroidx/compose/animation/core/Transition$Segment;", "ToggleMessage", "()Landroidx/compose/animation/core/Transition$Segment;", "(Landroidx/compose/animation/core/Transition$Segment;)V", "Messages_gKt", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/TransitionState;", "ArtificialStackFrames", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "DeferredAnimation", "Segment", "SegmentImpl", "TransitionAnimationState"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Transition<S> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final TransitionState<S> ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final SnapshotStateList<Transition<?>> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final SnapshotStateList<Transition<S>.TransitionAnimationState<?, ?>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    long FlutterError;
    private final MutableState Messages_gKt;
    private final MutableState ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLongState ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLongState WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final State WakelockPlusApiCompanion;

    public Transition(TransitionState<S> transitionState, String str) {
        this.ArtificialStackFrames = transitionState;
        this.ColorUtilsCompanion = str;
        this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(transitionState.ColorUtilsCompanion(), null, 2, null);
        this.ToggleMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new SegmentImpl(transitionState.ColorUtilsCompanion(), transitionState.ColorUtilsCompanion()), null, 2, null);
        this.ToggleMessageCompanion = SnapshotLongStateKt.ColorUtils(0L);
        this.WakelockPlusApi = SnapshotLongStateKt.ColorUtils(Long.MIN_VALUE);
        this.WakelockPlusApiCompanioncodec2 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
        this.IsEnabledMessageCompanion = SnapshotStateKt.FlutterError();
        this.ColorUtils = SnapshotStateKt.FlutterError();
        this.IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        this.WakelockPlusApiCompanion = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Long>(this) { // from class: androidx.compose.animation.core.Transition$totalDurationNanos$2
            final /* synthetic */ Transition<S> IsEnabledMessageCompanion;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Long invoke() {
                SnapshotStateList snapshotStateList = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
                int size = snapshotStateList.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    jMax = Math.max(jMax, ((Transition.TransitionAnimationState) snapshotStateList.get(i)).ColorUtilsCompanion().getColorUtils());
                }
                SnapshotStateList snapshotStateList2 = this.IsEnabledMessageCompanion.ColorUtils;
                int size2 = snapshotStateList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    jMax = Math.max(jMax, ((Transition) snapshotStateList2.get(i2)).ColorUtilsCompanion());
                }
                return Long.valueOf(jMax);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.IsEnabledMessageCompanion = this;
            }
        });
        transitionState.ColorUtilsCompanion(this);
    }

    public Transition(S s, String str) {
        this(new MutableTransitionState(s), str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Transition(MutableTransitionState<S> mutableTransitionState, String str) {
        this((TransitionState) mutableTransitionState, str);
        Intrinsics.checkNotNull(mutableTransitionState, "");
    }

    public final S IsEnabledMessageCompanion() {
        return (S) this.Messages_gKt.getIsEnabledMessage();
    }

    public final Segment<S> ColorUtils() {
        return (Segment) this.ToggleMessage.getIsEnabledMessage();
    }

    public final long IsEnabledMessage() {
        return this.ToggleMessageCompanion.ColorUtilsCompanion();
    }

    private final long Messages_gKt() {
        return this.WakelockPlusApi.ColorUtilsCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ToggleMessage() {
        return ((Boolean) this.WakelockPlusApiCompanioncodec2.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean WakelockPlusApiCompanion() {
        return ((Boolean) this.IsEnabledMessage.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.AnimationVector] */
    public final void FlutterError(long p0, float p1) {
        long colorUtils;
        if (Messages_gKt() == Long.MIN_VALUE) {
            IsEnabledMessageCompanion(p0);
            this.ArtificialStackFrames.ColorUtilsCompanion(true);
        }
        ColorUtils(false);
        IsEnabledMessage(p0 - Messages_gKt());
        SnapshotStateList<Transition<S>.TransitionAnimationState<?, ?>> snapshotStateList = this.IsEnabledMessageCompanion;
        int size = snapshotStateList.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            Transition<S>.TransitionAnimationState<?, ?> transitionAnimationState = snapshotStateList.get(i);
            if (!transitionAnimationState.IsEnabledMessageCompanion()) {
                long jIsEnabledMessage = IsEnabledMessage();
                if (p1 > 0.0f) {
                    float fColorUtils = (jIsEnabledMessage - transitionAnimationState.ColorUtils()) / p1;
                    if (!(!Float.isNaN(fColorUtils))) {
                        StringBuilder sb = new StringBuilder("Duration scale adjusted time is NaN. Duration scale: ");
                        sb.append(p1);
                        sb.append(",playTimeNanos: ");
                        sb.append(jIsEnabledMessage);
                        sb.append(", offsetTimeNanos: ");
                        sb.append(transitionAnimationState.ColorUtils());
                        throw new IllegalStateException(sb.toString().toString());
                    }
                    colorUtils = (long) fColorUtils;
                } else {
                    colorUtils = transitionAnimationState.ColorUtilsCompanion().getColorUtils();
                }
                transitionAnimationState.ColorUtils(transitionAnimationState.ColorUtilsCompanion().ColorUtilsCompanion(colorUtils));
                transitionAnimationState.WakelockPlusApiCompanioncodec2 = transitionAnimationState.ColorUtilsCompanion().IsEnabledMessageCompanion(colorUtils);
                if (Animation.CC.ColorUtils(transitionAnimationState.ColorUtilsCompanion(), colorUtils)) {
                    transitionAnimationState.IsEnabledMessage(true);
                    transitionAnimationState.FlutterError(0L);
                }
            }
            if (!transitionAnimationState.IsEnabledMessageCompanion()) {
                z = false;
            }
        }
        SnapshotStateList<Transition<?>> snapshotStateList2 = this.ColorUtils;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Transition<?> transition = snapshotStateList2.get(i2);
            if (!Intrinsics.areEqual(transition.IsEnabledMessageCompanion(), transition.ArtificialStackFrames.ColorUtilsCompanion())) {
                transition.FlutterError(IsEnabledMessage(), p1);
            }
            if (!Intrinsics.areEqual(transition.IsEnabledMessageCompanion(), transition.ArtificialStackFrames.ColorUtilsCompanion())) {
                z = false;
            }
        }
        if (z) {
            WakelockPlusApi();
        }
    }

    public final void WakelockPlusApi() {
        IsEnabledMessageCompanion(Long.MIN_VALUE);
        TransitionState<S> transitionState = this.ArtificialStackFrames;
        if (transitionState instanceof MutableTransitionState) {
            ((MutableTransitionState) transitionState).IsEnabledMessage(IsEnabledMessageCompanion());
        }
        IsEnabledMessage(0L);
        this.ArtificialStackFrames.ColorUtilsCompanion(false);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.AnimationVector] */
    public final void ColorUtils(S p0, S p1, long p2) {
        IsEnabledMessageCompanion(Long.MIN_VALUE);
        this.ArtificialStackFrames.ColorUtilsCompanion(false);
        if (!WakelockPlusApiCompanion() || !Intrinsics.areEqual(this.ArtificialStackFrames.ColorUtilsCompanion(), p0) || !Intrinsics.areEqual(IsEnabledMessageCompanion(), p1)) {
            if (!Intrinsics.areEqual(this.ArtificialStackFrames.ColorUtilsCompanion(), p0)) {
                TransitionState<S> transitionState = this.ArtificialStackFrames;
                if (transitionState instanceof MutableTransitionState) {
                    ((MutableTransitionState) transitionState).IsEnabledMessage(p0);
                }
            }
            IsEnabledMessageCompanion(p1);
            IsEnabledMessage(true);
            IsEnabledMessageCompanion((Segment) new SegmentImpl(p0, p1));
        }
        SnapshotStateList<Transition<?>> snapshotStateList = this.ColorUtils;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            Transition<?> transition = snapshotStateList.get(i);
            Intrinsics.checkNotNull(transition, "");
            if (transition.WakelockPlusApiCompanion()) {
                transition.ColorUtils(transition.ArtificialStackFrames.ColorUtilsCompanion(), transition.IsEnabledMessageCompanion(), p2);
            }
        }
        SnapshotStateList<Transition<S>.TransitionAnimationState<?, ?>> snapshotStateList2 = this.IsEnabledMessageCompanion;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Transition<S>.TransitionAnimationState<?, ?> transitionAnimationState = snapshotStateList2.get(i2);
            transitionAnimationState.ColorUtils(transitionAnimationState.ColorUtilsCompanion().ColorUtilsCompanion(p2));
            transitionAnimationState.WakelockPlusApiCompanioncodec2 = transitionAnimationState.ColorUtilsCompanion().IsEnabledMessageCompanion(p2);
        }
        this.FlutterError = p2;
    }

    public final void ColorUtilsCompanion(final S s, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-583974681);
        int i2 = (i & 14) == 0 ? (composerFlutterError.IsEnabledMessageCompanion(s) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(this) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (!WakelockPlusApiCompanion() && !Intrinsics.areEqual(IsEnabledMessageCompanion(), s)) {
                IsEnabledMessageCompanion((Segment) new SegmentImpl(IsEnabledMessageCompanion(), s));
                if (!Intrinsics.areEqual(this.ArtificialStackFrames.ColorUtilsCompanion(), IsEnabledMessageCompanion())) {
                    TransitionState<S> transitionState = this.ArtificialStackFrames;
                    if (!(transitionState instanceof MutableTransitionState)) {
                        throw new IllegalStateException("Can only update the current state with MutableTransitionState".toString());
                    }
                    ((MutableTransitionState) transitionState).IsEnabledMessage(IsEnabledMessageCompanion());
                }
                IsEnabledMessageCompanion(s);
                if (Messages_gKt() == Long.MIN_VALUE) {
                    ColorUtils(true);
                }
                SnapshotStateList<Transition<S>.TransitionAnimationState<?, ?>> snapshotStateList = this.IsEnabledMessageCompanion;
                int size = snapshotStateList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    snapshotStateList.get(i3).IsEnabledMessageCompanion(true);
                }
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>(this) { // from class: androidx.compose.animation.core.Transition$updateTarget$3
                final /* synthetic */ Transition<S> ColorUtilsCompanion;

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
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.ColorUtilsCompanion.ColorUtilsCompanion(s, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.ColorUtilsCompanion = this;
                }
            });
        }
    }

    public final void IsEnabledMessage(final S s, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1493585151);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(s) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(this) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (!WakelockPlusApiCompanion()) {
                ColorUtilsCompanion(s, composerFlutterError, (i2 & 112) | (i2 & 14));
                if (!Intrinsics.areEqual(s, this.ArtificialStackFrames.ColorUtilsCompanion()) || Messages_gKt() != Long.MIN_VALUE || ToggleMessage()) {
                    composerFlutterError.IsEnabledMessage(-561029496);
                    boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(this);
                    Transition$animateTo$1$1 transition$animateTo$1$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
                    if (zIsEnabledMessageCompanion || transition$animateTo$1$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                        transition$animateTo$1$1ICustomTabsCallback_Parcel = new Transition$animateTo$1$1(this, null);
                        composerFlutterError.FlutterError(transition$animateTo$1$1ICustomTabsCallback_Parcel);
                    }
                    composerFlutterError.Messages_gKt();
                    EffectsKt.FlutterError(this, (Function2) transition$animateTo$1$1ICustomTabsCallback_Parcel, composerFlutterError);
                }
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>(this) { // from class: androidx.compose.animation.core.Transition$animateTo$2
                final /* synthetic */ Transition<S> IsEnabledMessage;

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
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.IsEnabledMessage.IsEnabledMessage(s, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.IsEnabledMessage = this;
                }
            });
        }
    }

    public final String toString() {
        SnapshotStateList<Transition<S>.TransitionAnimationState<?, ?>> snapshotStateList = this.IsEnabledMessageCompanion;
        int size = snapshotStateList.size();
        String string = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            Transition<S>.TransitionAnimationState<?, ?> transitionAnimationState = snapshotStateList.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(transitionAnimationState);
            sb.append(", ");
            string = sb.toString();
        }
        return string;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00028\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00028\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0013RC\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00148G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f8G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0011\u0010\u001b\"\u0004\b\u0017\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR+\u0010\u0019\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001f8A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b\u0019\u0010!\"\u0004\b\u0015\u0010\"R\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R+\u0010%\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001f8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010!\"\u0004\b\u0019\u0010\"R+\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020'8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*\"\u0004\b\u0011\u0010+R+\u0010#\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u00018C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b(\u0010,\"\u0004\b\u0017\u0010-R \u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010/R+\u0010&\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u00018W@QX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0016\u001a\u0004\b\u0015\u0010,\"\u0004\b\u001d\u0010-R\u0016\u00102\u001a\u00028\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u00101"}, d2 = {"Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "p0", "p1", "Landroidx/compose/animation/core/TwoWayConverter;", "p2", "", "p3", "<init>", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "FlutterError", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "(Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "Landroidx/compose/animation/core/TargetBasedAnimation;", "IsEnabledMessage", "Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "()Landroidx/compose/animation/core/TargetBasedAnimation;", "IsEnabledMessageCompanion", "(Landroidx/compose/animation/core/TargetBasedAnimation;)V", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "(Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "ColorUtils", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "ToggleMessage", "()Z", "(Z)V", "Messages_gKt", "Ljava/lang/String;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "", "WakelockPlusApi", "Landroidx/compose/runtime/MutableLongState;", "()J", "(J)V", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/animation/core/TwoWayConverter;", "ArtificialStackFrames", "Landroidx/compose/animation/core/AnimationVector;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class TransitionAnimationState<T, V extends AnimationVector> implements State<T> {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        private final MutableState ToggleMessageCompanion;
        private final FiniteAnimationSpec<T> ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        V WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final MutableState ColorUtilsCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final MutableState Messages_gKt;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
        private final TwoWayConverter<T, V> ToggleMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7), null, 2, null);

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private final MutableState IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
        private final MutableLongState WakelockPlusApi = SnapshotLongStateKt.ColorUtils(0);
        private final MutableState WakelockPlusApiCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);

        public TransitionAnimationState(T t, V v, TwoWayConverter<T, V> twoWayConverter, String str) {
            this.ToggleMessage = twoWayConverter;
            this.FlutterError = str;
            T tInvoke = null;
            this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
            this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new TargetBasedAnimation(FlutterError(), twoWayConverter, t, WakelockPlusApi(), v), null, 2, null);
            this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
            this.WakelockPlusApiCompanioncodec2 = v;
            Float f = VisibilityThresholdsKt.WakelockPlusApi().get(twoWayConverter);
            if (f != null) {
                float fFloatValue = f.floatValue();
                V vInvoke = twoWayConverter.ColorUtilsCompanion().invoke(t);
                int flutterError = vInvoke.getFlutterError();
                for (int i = 0; i < flutterError; i++) {
                    vInvoke.FlutterError(i, fFloatValue);
                }
                tInvoke = this.ToggleMessage.FlutterError().invoke(vInvoke);
            }
            this.ColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, tInvoke, 3);
        }

        private final T WakelockPlusApi() {
            return this.Messages_gKt.getIsEnabledMessage();
        }

        public final FiniteAnimationSpec<T> FlutterError() {
            return (FiniteAnimationSpec) this.IsEnabledMessage.getIsEnabledMessage();
        }

        public final TargetBasedAnimation<T, V> ColorUtilsCompanion() {
            return (TargetBasedAnimation) this.ColorUtilsCompanion.getIsEnabledMessage();
        }

        public final boolean IsEnabledMessageCompanion() {
            return ((Boolean) this.IsEnabledMessageCompanion.getIsEnabledMessage()).booleanValue();
        }

        final long ColorUtils() {
            return this.WakelockPlusApi.ColorUtilsCompanion();
        }

        private final boolean ToggleMessageCompanion() {
            return ((Boolean) this.WakelockPlusApiCompanion.getIsEnabledMessage()).booleanValue();
        }

        @Override // androidx.compose.runtime.State
        /* JADX INFO: renamed from: IsEnabledMessage */
        public final T getIsEnabledMessage() {
            return this.ToggleMessageCompanion.getIsEnabledMessage();
        }

        private static /* synthetic */ void ColorUtils(TransitionAnimationState transitionAnimationState, Object obj, boolean z, int i) {
            if ((i & 1) != 0) {
                obj = transitionAnimationState.getIsEnabledMessage();
            }
            transitionAnimationState.IsEnabledMessageCompanion(new TargetBasedAnimation<>(((i & 2) == 0 && z && !(transitionAnimationState.FlutterError() instanceof SpringSpec)) ? transitionAnimationState.ColorUtils : transitionAnimationState.FlutterError(), transitionAnimationState.ToggleMessage, obj, transitionAnimationState.WakelockPlusApi(), transitionAnimationState.WakelockPlusApiCompanioncodec2));
            Transition.IsEnabledMessage(Transition.this);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("current value: ");
            sb.append(getIsEnabledMessage());
            sb.append(", target: ");
            sb.append(WakelockPlusApi());
            sb.append(", spec: ");
            sb.append(FlutterError());
            return sb.toString();
        }

        public final void FlutterError(T p0, FiniteAnimationSpec<T> p1) {
            if (!Intrinsics.areEqual(WakelockPlusApi(), p0) || ToggleMessageCompanion()) {
                ColorUtilsCompanion(p0);
                ColorUtilsCompanion((FiniteAnimationSpec) p1);
                ColorUtils(this, null, !IsEnabledMessageCompanion(), 1);
                IsEnabledMessage(false);
                FlutterError(Transition.this.IsEnabledMessage());
                IsEnabledMessageCompanion(false);
            }
        }

        public final void FlutterError(T p0, T p1, FiniteAnimationSpec<T> p2) {
            ColorUtilsCompanion(p1);
            ColorUtilsCompanion((FiniteAnimationSpec) p2);
            if (Intrinsics.areEqual(ColorUtilsCompanion().ColorUtilsCompanion(), p0) && Intrinsics.areEqual(ColorUtilsCompanion().FlutterError(), p1)) {
                return;
            }
            ColorUtils(this, p0, false, 2);
        }

        private final void ColorUtilsCompanion(T t) {
            this.Messages_gKt.IsEnabledMessage(t);
        }

        private final void ColorUtilsCompanion(FiniteAnimationSpec<T> finiteAnimationSpec) {
            this.IsEnabledMessage.IsEnabledMessage(finiteAnimationSpec);
        }

        private final void IsEnabledMessageCompanion(TargetBasedAnimation<T, V> targetBasedAnimation) {
            this.ColorUtilsCompanion.IsEnabledMessage(targetBasedAnimation);
        }

        public final void IsEnabledMessage(boolean z) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(Boolean.valueOf(z));
        }

        final void FlutterError(long j) {
            this.WakelockPlusApi.ColorUtilsCompanion(j);
        }

        final void IsEnabledMessageCompanion(boolean z) {
            this.WakelockPlusApiCompanion.IsEnabledMessage(Boolean.valueOf(z));
        }

        public final void ColorUtils(T t) {
            this.ToggleMessageCompanion.IsEnabledMessage(t);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00028\u00018\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00028\u00018\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011"}, d2 = {"Landroidx/compose/animation/core/Transition$SegmentImpl;", "S", "Landroidx/compose/animation/core/Transition$Segment;", "p0", "p1", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SegmentImpl<S> implements Segment<S> {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final S IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final S ColorUtils;

        public SegmentImpl(S s, S s2) {
            this.IsEnabledMessageCompanion = s;
            this.ColorUtils = s2;
        }

        public final boolean equals(Object p0) {
            if (p0 instanceof Segment) {
                Segment segment = (Segment) p0;
                if (Intrinsics.areEqual(IsEnabledMessageCompanion(), segment.IsEnabledMessageCompanion()) && Intrinsics.areEqual(ColorUtils(), segment.ColorUtils())) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            S sIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int iHashCode = sIsEnabledMessageCompanion != null ? sIsEnabledMessageCompanion.hashCode() : 0;
            S sColorUtils = ColorUtils();
            return (iHashCode * 31) + (sColorUtils != null ? sColorUtils.hashCode() : 0);
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        public final /* synthetic */ boolean IsEnabledMessage(Object obj, Object obj2) {
            return Segment.CC.IsEnabledMessageCompanion(this, obj, obj2);
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        public final S ColorUtils() {
            return this.ColorUtils;
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        public final S IsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0005\u001a\u00020\u0004*\u00028\u00012\u0006\u0010\u0003\u001a\u00028\u0001H¦\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00018'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00028\u00018'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/Transition$Segment;", "S", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Segment<S> {

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        S ColorUtils();

        boolean IsEnabledMessage(S s, S s2);

        S IsEnabledMessageCompanion();

        /* JADX INFO: renamed from: androidx.compose.animation.core.Transition$Segment$-CC */
        public final /* synthetic */ class CC {
            public static boolean IsEnabledMessageCompanion(Segment segment, Object obj, Object obj2) {
                return Intrinsics.areEqual(obj, segment.IsEnabledMessageCompanion()) && Intrinsics.areEqual(obj2, segment.ColorUtils());
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u001dB%\b\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJQ\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102#\u0010\u0006\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000b¢\u0006\u0002\b\u000e2\u0017\u0010\b\u001a\u0013\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012R{\u0010\u0017\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0013R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\u00142.\u0010\u0006\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0013R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\u00148A@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0015\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "Landroidx/compose/animation/core/TwoWayConverter;", "p0", "", "p1", "<init>", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;)V", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/ParameterName;", "Landroidx/compose/runtime/State;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "Landroidx/compose/animation/core/Transition;", "FlutterError", "Landroidx/compose/runtime/MutableState;", "IsEnabledMessage", "()Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "(Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;)V", "Ljava/lang/String;", "ColorUtils", "Landroidx/compose/animation/core/TwoWayConverter;", "DeferredAnimationData"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class DeferredAnimation<T, V extends AnimationVector> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final TwoWayConverter<T, V> FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);

        public DeferredAnimation(TwoWayConverter<T, V> twoWayConverter, String str) {
            this.FlutterError = twoWayConverter;
            this.ColorUtils = str;
        }

        public final Transition<S>.DeferredAnimationData<T, V>.DeferredAnimationData<T, V> IsEnabledMessage() {
            return (DeferredAnimationData) this.IsEnabledMessage.getIsEnabledMessage();
        }

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004Bc\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\r\u0012\u0004\u0012\u00028\u00030\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0012\u0010\u0013R-\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00068\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R'\u0010\u0018\u001a\u0013\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\r\u0012\u0004\u0012\u00028\u00030\b8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R3\u0010\u001a\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u0016\u001a\u00028\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b"}, d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "Landroidx/compose/animation/core/Transition;", "p0", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "p1", "Lkotlin/ParameterName;", "p2", "<init>", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$TransitionAnimationState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/Transition$Segment;)V", "ColorUtils", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "IsEnabledMessageCompanion", "()Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "FlutterError", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public final class DeferredAnimationData<T, V extends AnimationVector> implements State<T> {
            private final Transition<S>.TransitionAnimationState<T, V> ColorUtils;
            Function1<? super S, ? extends T> IsEnabledMessage;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            Function1<? super Segment<S>, ? extends FiniteAnimationSpec<T>> FlutterError;

            public DeferredAnimationData(Transition<S>.TransitionAnimationState<T, V> transitionAnimationState, Function1<? super Segment<S>, ? extends FiniteAnimationSpec<T>> function1, Function1<? super S, ? extends T> function12) {
                this.ColorUtils = transitionAnimationState;
                this.FlutterError = function1;
                this.IsEnabledMessage = function12;
            }

            public final void ColorUtilsCompanion(Segment<S> p0) {
                T tInvoke = this.IsEnabledMessage.invoke(p0.ColorUtils());
                if (Transition.this.WakelockPlusApiCompanion()) {
                    this.ColorUtils.FlutterError(this.IsEnabledMessage.invoke(p0.IsEnabledMessageCompanion()), tInvoke, this.FlutterError.invoke(p0));
                } else {
                    this.ColorUtils.FlutterError(tInvoke, this.FlutterError.invoke(p0));
                }
            }

            @Override // androidx.compose.runtime.State
            /* JADX INFO: renamed from: IsEnabledMessage */
            public final T getIsEnabledMessage() {
                ColorUtilsCompanion(Transition.this.ColorUtils());
                return this.ColorUtils.getIsEnabledMessage();
            }

            public final Transition<S>.TransitionAnimationState<T, V> IsEnabledMessageCompanion() {
                return this.ColorUtils;
            }
        }

        public final State<T> ColorUtilsCompanion(Function1<? super Segment<S>, ? extends FiniteAnimationSpec<T>> p0, Function1<? super S, ? extends T> p1) {
            Transition<S>.DeferredAnimationData<T, V>.DeferredAnimationData<T, V> deferredAnimationDataIsEnabledMessage = IsEnabledMessage();
            if (deferredAnimationDataIsEnabledMessage == null) {
                Transition<S> transition = Transition.this;
                Transition<S>.DeferredAnimationData<T, V>.DeferredAnimationData<T, V> deferredAnimationData = new DeferredAnimationData<>(transition.new TransitionAnimationState(p1.invoke(transition.ArtificialStackFrames.ColorUtilsCompanion()), AnimationStateKt.ColorUtils(this.FlutterError, p1.invoke(Transition.this.ArtificialStackFrames.ColorUtilsCompanion())), this.FlutterError, this.ColorUtils), p0, p1);
                Transition<S> transition2 = Transition.this;
                FlutterError(deferredAnimationData);
                transition2.IsEnabledMessageCompanion.add(deferredAnimationData.IsEnabledMessageCompanion());
                deferredAnimationDataIsEnabledMessage = deferredAnimationData;
            }
            Transition<S> transition3 = Transition.this;
            deferredAnimationDataIsEnabledMessage.IsEnabledMessage = p1;
            deferredAnimationDataIsEnabledMessage.FlutterError = p0;
            deferredAnimationDataIsEnabledMessage.ColorUtilsCompanion(transition3.ColorUtils());
            return deferredAnimationDataIsEnabledMessage;
        }

        public final void FlutterError(Transition<S>.DeferredAnimationData<T, V>.DeferredAnimationData<T, V> deferredAnimationData) {
            this.IsEnabledMessage.IsEnabledMessage(deferredAnimationData);
        }
    }

    public final void IsEnabledMessageCompanion(S s) {
        this.Messages_gKt.IsEnabledMessage(s);
    }

    private final void IsEnabledMessageCompanion(Segment<S> segment) {
        this.ToggleMessage.IsEnabledMessage(segment);
    }

    public final void IsEnabledMessage(long j) {
        this.ToggleMessageCompanion.ColorUtilsCompanion(j);
    }

    private final void IsEnabledMessageCompanion(long j) {
        this.WakelockPlusApi.ColorUtilsCompanion(j);
    }

    public final void ColorUtils(boolean z) {
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void IsEnabledMessage(boolean z) {
        this.IsEnabledMessage.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final long ColorUtilsCompanion() {
        return ((Number) this.WakelockPlusApiCompanion.getIsEnabledMessage()).longValue();
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.AnimationVector] */
    public static final /* synthetic */ void IsEnabledMessage(Transition transition) {
        transition.ColorUtils(true);
        if (transition.WakelockPlusApiCompanion()) {
            SnapshotStateList<Transition<S>.TransitionAnimationState<?, ?>> snapshotStateList = transition.IsEnabledMessageCompanion;
            int size = snapshotStateList.size();
            for (int i = 0; i < size; i++) {
                Transition<S>.TransitionAnimationState<?, ?> transitionAnimationState = snapshotStateList.get(i);
                transitionAnimationState.ColorUtilsCompanion().getColorUtils();
                long j = transition.FlutterError;
                transitionAnimationState.ColorUtils(transitionAnimationState.ColorUtilsCompanion().ColorUtilsCompanion(j));
                transitionAnimationState.WakelockPlusApiCompanioncodec2 = transitionAnimationState.ColorUtilsCompanion().IsEnabledMessageCompanion(j);
            }
            transition.ColorUtils(false);
        }
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
