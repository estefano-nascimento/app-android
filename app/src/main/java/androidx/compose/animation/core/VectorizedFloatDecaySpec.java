package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\u000fJ'\u0010\n\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000fR\u001a\u0010\f\u001a\u00020\u00108\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u0013\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0016\u0010\n\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0017\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016"}, d2 = {"Landroidx/compose/animation/core/VectorizedFloatDecaySpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "p0", "<init>", "(Landroidx/compose/animation/core/FloatDecayAnimationSpec;)V", "p1", "", "IsEnabledMessage", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "FlutterError", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "p2", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class VectorizedFloatDecaySpec<V extends AnimationVector> implements VectorizedDecayAnimationSpec<V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private V IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FloatDecayAnimationSpec ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private V IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private V ColorUtils;

    public VectorizedFloatDecaySpec(FloatDecayAnimationSpec floatDecayAnimationSpec) {
        this.ColorUtilsCompanion = floatDecayAnimationSpec;
        this.FlutterError = floatDecayAnimationSpec.getColorUtilsCompanion();
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public final V FlutterError(long p0, V p1, V p2) {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = (V) AnimationVectorsKt.FlutterError(p1);
        }
        V v = this.IsEnabledMessage;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int isEnabledMessage = v.getIsEnabledMessage();
        for (int i = 0; i < isEnabledMessage; i++) {
            V v2 = this.IsEnabledMessage;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                v2 = null;
            }
            v2.FlutterError(i, this.ColorUtilsCompanion.IsEnabledMessage(p0, p1.FlutterError(i), p2.FlutterError(i)));
        }
        V v3 = this.IsEnabledMessage;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public final long IsEnabledMessage(V p0, V p1) {
        if (this.ColorUtils == null) {
            this.ColorUtils = (V) AnimationVectorsKt.FlutterError(p0);
        }
        V v = this.ColorUtils;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int isEnabledMessage = v.getIsEnabledMessage();
        long jMax = 0;
        for (int i = 0; i < isEnabledMessage; i++) {
            FloatDecayAnimationSpec floatDecayAnimationSpec = this.ColorUtilsCompanion;
            p0.FlutterError(i);
            jMax = Math.max(jMax, floatDecayAnimationSpec.ColorUtils(p1.FlutterError(i)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public final V IsEnabledMessage(long p0, V p1, V p2) {
        if (this.ColorUtils == null) {
            this.ColorUtils = (V) AnimationVectorsKt.FlutterError(p1);
        }
        V v = this.ColorUtils;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int isEnabledMessage = v.getIsEnabledMessage();
        for (int i = 0; i < isEnabledMessage; i++) {
            V v2 = this.ColorUtils;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                v2 = null;
            }
            FloatDecayAnimationSpec floatDecayAnimationSpec = this.ColorUtilsCompanion;
            p1.FlutterError(i);
            v2.FlutterError(i, floatDecayAnimationSpec.IsEnabledMessage(p0, p2.FlutterError(i)));
        }
        V v3 = this.ColorUtils;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public final V FlutterError(V p0, V p1) {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = (V) AnimationVectorsKt.FlutterError(p0);
        }
        V v = this.IsEnabledMessageCompanion;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int isEnabledMessage = v.getIsEnabledMessage();
        for (int i = 0; i < isEnabledMessage; i++) {
            V v2 = this.IsEnabledMessageCompanion;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                v2 = null;
            }
            v2.FlutterError(i, this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0.FlutterError(i), p1.FlutterError(i)));
        }
        V v3 = this.IsEnabledMessageCompanion;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getFlutterError() {
        return this.FlutterError;
    }
}
