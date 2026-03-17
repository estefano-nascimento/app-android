package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BM\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0001\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\t8G@AX\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\f8\u0007@AX\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\t8G@AX\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R#\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001aR+\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00008W@QX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e\"\u0004\b\u0013\u0010\u001fR\u0016\u0010!\u001a\u00028\u00018\u0007@AX\u0087\f¢\u0006\u0006\n\u0004\b\u001b\u0010 "}, d2 = {"Landroidx/compose/animation/core/AnimationState;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/TwoWayConverter;", "p0", "p1", "p2", "", "p3", "p4", "", "p5", "<init>", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;JJZ)V", "", "toString", "()Ljava/lang/String;", "FlutterError", "J", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage", "ColorUtils", "Landroidx/compose/animation/core/TwoWayConverter;", "()Landroidx/compose/animation/core/TwoWayConverter;", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/MutableState;", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "Landroidx/compose/animation/core/AnimationVector;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimationState<T, V extends AnimationVector> implements State<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final TwoWayConverter<T, V> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public V ToggleMessage;
    long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    long ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    public AnimationState(TwoWayConverter<T, V> twoWayConverter, T t, V v, long j, long j2, boolean z) {
        V v2;
        this.ColorUtilsCompanion = twoWayConverter;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
        this.ToggleMessage = (v == null || (v2 = (V) AnimationVectorsKt.IsEnabledMessageCompanion(v)) == null) ? (V) AnimationStateKt.ColorUtils(twoWayConverter, t) : v2;
        this.ColorUtils = j;
        this.FlutterError = j2;
        this.IsEnabledMessage = z;
    }

    public /* synthetic */ AnimationState(TwoWayConverter twoWayConverter, Object obj, AnimationVector animationVector, long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(twoWayConverter, obj, (i & 4) != 0 ? null : animationVector, (i & 8) != 0 ? Long.MIN_VALUE : j, (i & 16) != 0 ? Long.MIN_VALUE : j2, (i & 32) != 0 ? false : z);
    }

    @Override // androidx.compose.runtime.State
    public final T IsEnabledMessage() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(IsEnabledMessage());
        sb.append(", velocity=");
        sb.append(this.ColorUtilsCompanion.FlutterError().invoke(this.ToggleMessage));
        sb.append(", isRunning=");
        sb.append(this.IsEnabledMessage);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.ColorUtils);
        sb.append(", finishedTimeNanos=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final void FlutterError(T t) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(t);
    }

    public final TwoWayConverter<T, V> FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
