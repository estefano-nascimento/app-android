package androidx.compose.animation.core;

import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0004\u0010\bJ\u001d\u0010\n\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0010¢\u0006\u0004\b\n\u0010\u000bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u000e\u001a\u00028\u00008\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\n\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u001a\u0010\u0010\u001a\u00028\u00008\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState;", "S", "Landroidx/compose/animation/core/TransitionState;", "", "IsEnabledMessage", "()V", "", "p0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/Transition;", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/Transition;)V", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/Animatable;", "FlutterError", "Ljava/lang/Object;", "()Ljava/lang/Object;", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "ColorUtils", "Landroidx/compose/animation/core/Transition;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SeekableTransitionState<S> extends TransitionState<S> {
    private Transition<S> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final S FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final S IsEnabledMessageCompanion;
    private final SnapshotStateObserver IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Animatable<Float, AnimationVector1D> ColorUtilsCompanion;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.animation.core.SeekableTransitionState$snapToFraction$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.animation.core.SeekableTransitionState$snapToFraction$1 r0 = (androidx.compose.animation.core.SeekableTransitionState$snapToFraction$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.IsEnabledMessage
            int r5 = r5 + r2
            r0.IsEnabledMessage = r5
            goto L19
        L14:
            androidx.compose.animation.core.SeekableTransitionState$snapToFraction$1 r0 = new androidx.compose.animation.core.SeekableTransitionState$snapToFraction$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.ColorUtilsCompanion
            androidx.compose.animation.core.SeekableTransitionState r0 = (androidx.compose.animation.core.SeekableTransitionState) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L5d
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Object r5 = r4.ColorUtilsCompanion()
            java.lang.Object r2 = r4.FlutterError()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r5 == 0) goto L4a
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L4a:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r5 = r4.ColorUtilsCompanion
            r2 = 0
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r0.ColorUtilsCompanion = r4
            r0.IsEnabledMessage = r3
            java.lang.Object r5 = r5.ColorUtils(r2, r0)
            if (r5 != r1) goto L5c
            return r1
        L5c:
            r0 = r4
        L5d:
            r0.IsEnabledMessage()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.SeekableTransitionState.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.animation.core.TransitionState
    public final void ColorUtilsCompanion(Transition<S> p0) {
        Transition<S> transition = this.ColorUtils;
        if (transition != null && !Intrinsics.areEqual(p0, transition)) {
            StringBuilder sb = new StringBuilder("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: ");
            sb.append(this.ColorUtils);
            sb.append(", new instance: ");
            sb.append(p0);
            throw new IllegalStateException(sb.toString().toString());
        }
        this.ColorUtils = p0;
        IsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage() {
        final Transition<S> transition = this.ColorUtils;
        if (transition == null) {
            return;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        this.IsEnabledMessage.ColorUtilsCompanion(Unit.INSTANCE, new Function1<Unit, Unit>(this) { // from class: androidx.compose.animation.core.SeekableTransitionState$seekToFraction$1
            final /* synthetic */ SeekableTransitionState<S> IsEnabledMessageCompanion;

            public final void IsEnabledMessageCompanion(Unit unit) {
                this.IsEnabledMessageCompanion.IsEnabledMessage();
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Unit unit) {
                IsEnabledMessageCompanion(unit);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.IsEnabledMessageCompanion = this;
            }
        }, new Function0<Unit>() { // from class: androidx.compose.animation.core.SeekableTransitionState$seekToFraction$2
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                longRef.element = transition.ColorUtilsCompanion();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        transition.ColorUtils(ColorUtilsCompanion(), FlutterError(), MathKt.roundToLong(((Number) this.ColorUtilsCompanion.ColorUtils.getIsEnabledMessage()).floatValue() * longRef.element));
    }

    @Override // androidx.compose.animation.core.TransitionState
    public final S FlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.animation.core.TransitionState
    public final S ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
