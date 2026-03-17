package androidx.compose.animation.core;

import androidx.compose.animation.core.Animation;
import androidx.compose.animation.core.AnimationVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004BG\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\rBG\b\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u00108WX\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00028\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0013\u001a\u00028\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0011\u0010 R\u0014\u0010\u001a\u001a\u00028\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\"\u001a\u00028\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010%\u001a\u00020#8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010$R\u001a\u0010&\u001a\u00028\u00008\u0017X\u0097\u0004¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u0014\u0010!\u001a\u00028\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR&\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b\u0013\u0010("}, d2 = {"Landroidx/compose/animation/core/TargetBasedAnimation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/Animation;", "Landroidx/compose/animation/core/AnimationSpec;", "p0", "Landroidx/compose/animation/core/TwoWayConverter;", "p1", "p2", "p3", "p4", "<init>", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "", "ColorUtilsCompanion", "(J)Ljava/lang/Object;", "IsEnabledMessageCompanion", "(J)Landroidx/compose/animation/core/AnimationVector;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "J", "IsEnabledMessage", "()J", "ColorUtils", "FlutterError", "Landroidx/compose/animation/core/AnimationVector;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "WakelockPlusApi", "ToggleMessage", "", "()Z", "ToggleMessageCompanion", "Messages_gKt", "Landroidx/compose/animation/core/TwoWayConverter;", "()Landroidx/compose/animation/core/TwoWayConverter;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TargetBasedAnimation<T, V extends AnimationVector> implements Animation<T, V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final V IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long ColorUtils;
    private final V FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final T IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final VectorizedAnimationSpec<V> ColorUtilsCompanion;
    private final T Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final V WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TwoWayConverter<T, V> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final V ToggleMessage;

    private TargetBasedAnimation(VectorizedAnimationSpec<V> vectorizedAnimationSpec, TwoWayConverter<T, V> twoWayConverter, T t, T t2, V v) {
        this.ColorUtilsCompanion = vectorizedAnimationSpec;
        this.WakelockPlusApiCompanion = twoWayConverter;
        this.IsEnabledMessageCompanion = t;
        this.Messages_gKt = t2;
        V vInvoke = IsEnabledMessageCompanion().ColorUtilsCompanion().invoke(t);
        this.IsEnabledMessage = vInvoke;
        V vInvoke2 = IsEnabledMessageCompanion().ColorUtilsCompanion().invoke(FlutterError());
        this.WakelockPlusApi = vInvoke2;
        V v2 = (v == null || (v2 = (V) AnimationVectorsKt.IsEnabledMessageCompanion(v)) == null) ? (V) AnimationVectorsKt.FlutterError(IsEnabledMessageCompanion().ColorUtilsCompanion().invoke(t)) : v2;
        this.ToggleMessage = v2;
        this.ColorUtils = vectorizedAnimationSpec.ColorUtilsCompanion(vInvoke, vInvoke2, v2);
        this.FlutterError = (V) vectorizedAnimationSpec.ColorUtils(vInvoke, vInvoke2, v2);
    }

    public /* synthetic */ TargetBasedAnimation(AnimationSpec animationSpec, TwoWayConverter twoWayConverter, Object obj, Object obj2, AnimationVector animationVector, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((AnimationSpec<Object>) animationSpec, (TwoWayConverter<Object, AnimationVector>) twoWayConverter, obj, obj2, (i & 16) != 0 ? null : animationVector);
    }

    public TargetBasedAnimation(AnimationSpec<T> animationSpec, TwoWayConverter<T, V> twoWayConverter, T t, T t2, V v) {
        this(animationSpec.IsEnabledMessage(twoWayConverter), twoWayConverter, t, t2, v);
    }

    @Override // androidx.compose.animation.core.Animation
    public final boolean ColorUtils() {
        return this.ColorUtilsCompanion.ColorUtils();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TargetBasedAnimation: ");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(" -> ");
        sb.append(FlutterError());
        sb.append(",initial velocity: ");
        sb.append(this.ToggleMessage);
        sb.append(", duration: ");
        sb.append(AnimationKt.ColorUtilsCompanion(this));
        sb.append(" ms,animationSpec: ");
        sb.append(this.ColorUtilsCompanion);
        return sb.toString();
    }

    @Override // androidx.compose.animation.core.Animation
    public final T ColorUtilsCompanion(long p0) {
        if (!Animation.CC.ColorUtils(this, p0)) {
            AnimationVector animationVectorIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, this.IsEnabledMessage, this.WakelockPlusApi, this.ToggleMessage);
            int flutterError = animationVectorIsEnabledMessageCompanion.getFlutterError();
            for (int i = 0; i < flutterError; i++) {
                if (!(!Float.isNaN(animationVectorIsEnabledMessageCompanion.FlutterError(i)))) {
                    StringBuilder sb = new StringBuilder("AnimationVector cannot contain a NaN. ");
                    sb.append(animationVectorIsEnabledMessageCompanion);
                    sb.append(". Animation: ");
                    sb.append(this);
                    sb.append(", playTimeNanos: ");
                    sb.append(p0);
                    throw new IllegalStateException(sb.toString().toString());
                }
            }
            return (T) IsEnabledMessageCompanion().FlutterError().invoke(animationVectorIsEnabledMessageCompanion);
        }
        return FlutterError();
    }

    @Override // androidx.compose.animation.core.Animation
    public final V IsEnabledMessageCompanion(long p0) {
        return !Animation.CC.ColorUtils(this, p0) ? (V) this.ColorUtilsCompanion.IsEnabledMessage(p0, this.IsEnabledMessage, this.WakelockPlusApi, this.ToggleMessage) : this.FlutterError;
    }

    @Override // androidx.compose.animation.core.Animation
    public final /* synthetic */ boolean ColorUtils(long j) {
        return Animation.CC.ColorUtils(this, j);
    }

    @Override // androidx.compose.animation.core.Animation
    public final TwoWayConverter<T, V> IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.animation.core.Animation
    public final T FlutterError() {
        return this.Messages_gKt;
    }

    public final T ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.animation.core.Animation
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getColorUtils() {
        return this.ColorUtils;
    }
}
