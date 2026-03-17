package androidx.compose.animation.core;

import androidx.compose.animation.core.Animation;
import androidx.compose.animation.core.AnimationVector;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B;\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fB9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0010\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00028\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0015\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0017\u001a\u00028\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u001d\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001a\u0010\"\u001a\u00020\u001e8\u0017X\u0097D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0015\u0010!R\u001a\u0010#\u001a\u00028\u00008\u0017X\u0097\u0004¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b\u001a\u0010$R&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b\u0012\u0010&"}, d2 = {"Landroidx/compose/animation/core/DecayAnimation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/Animation;", "Landroidx/compose/animation/core/DecayAnimationSpec;", "p0", "Landroidx/compose/animation/core/TwoWayConverter;", "p1", "p2", "p3", "<init>", "(Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;", "(Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "", "ColorUtilsCompanion", "(J)Ljava/lang/Object;", "IsEnabledMessageCompanion", "(J)Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;", "ColorUtils", "J", "IsEnabledMessage", "()J", "Landroidx/compose/animation/core/AnimationVector;", "FlutterError", "Ljava/lang/Object;", "WakelockPlusApiCompanion", "Messages_gKt", "", "ToggleMessageCompanion", "Z", "()Z", "ToggleMessage", "WakelockPlusApi", "()Ljava/lang/Object;", "Landroidx/compose/animation/core/TwoWayConverter;", "()Landroidx/compose/animation/core/TwoWayConverter;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DecayAnimation<T, V extends AnimationVector> implements Animation<T, V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final V IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final T ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final V FlutterError;
    private final VectorizedDecayAnimationSpec<V> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TwoWayConverter<T, V> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean ToggleMessage;
    private final T WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final V Messages_gKt;

    private DecayAnimation(VectorizedDecayAnimationSpec<V> vectorizedDecayAnimationSpec, TwoWayConverter<T, V> twoWayConverter, T t, V v) {
        this.IsEnabledMessageCompanion = vectorizedDecayAnimationSpec;
        this.ToggleMessageCompanion = twoWayConverter;
        this.ColorUtils = t;
        V vInvoke = IsEnabledMessageCompanion().ColorUtilsCompanion().invoke(t);
        this.IsEnabledMessage = vInvoke;
        this.Messages_gKt = (V) AnimationVectorsKt.IsEnabledMessageCompanion(v);
        this.WakelockPlusApi = (T) IsEnabledMessageCompanion().FlutterError().invoke(vectorizedDecayAnimationSpec.FlutterError(vInvoke, v));
        this.ColorUtilsCompanion = vectorizedDecayAnimationSpec.IsEnabledMessage(vInvoke, v);
        V v2 = (V) AnimationVectorsKt.IsEnabledMessageCompanion(vectorizedDecayAnimationSpec.IsEnabledMessage(getColorUtilsCompanion(), vInvoke, v));
        this.FlutterError = v2;
        int flutterError = v2.getFlutterError();
        for (int i = 0; i < flutterError; i++) {
            V v3 = this.FlutterError;
            v3.FlutterError(i, RangesKt.coerceIn(v3.FlutterError(i), -this.IsEnabledMessageCompanion.getFlutterError(), this.IsEnabledMessageCompanion.getFlutterError()));
        }
    }

    public DecayAnimation(DecayAnimationSpec<T> decayAnimationSpec, TwoWayConverter<T, V> twoWayConverter, T t, V v) {
        this(decayAnimationSpec.ColorUtils(), twoWayConverter, t, v);
    }

    @Override // androidx.compose.animation.core.Animation
    public final T ColorUtilsCompanion(long p0) {
        if (!Animation.CC.ColorUtils(this, p0)) {
            return (T) IsEnabledMessageCompanion().FlutterError().invoke(this.IsEnabledMessageCompanion.FlutterError(p0, this.IsEnabledMessage, this.Messages_gKt));
        }
        return FlutterError();
    }

    @Override // androidx.compose.animation.core.Animation
    public final V IsEnabledMessageCompanion(long p0) {
        return !Animation.CC.ColorUtils(this, p0) ? (V) this.IsEnabledMessageCompanion.IsEnabledMessage(p0, this.IsEnabledMessage, this.Messages_gKt) : this.FlutterError;
    }

    @Override // androidx.compose.animation.core.Animation
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final boolean getToggleMessage() {
        return this.ToggleMessage;
    }

    @Override // androidx.compose.animation.core.Animation
    public final /* synthetic */ boolean ColorUtils(long j) {
        return Animation.CC.ColorUtils(this, j);
    }

    @Override // androidx.compose.animation.core.Animation
    public final TwoWayConverter<T, V> IsEnabledMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.animation.core.Animation
    public final T FlutterError() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.compose.animation.core.Animation
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
