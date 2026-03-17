package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0007\u001a%\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\n\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000e\u001a\u001d\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\u0010*\u00020\u000f*\u00028\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\n\u001a\u00020\u0013\"\b\b\u0000\u0010\u0010*\u00020\u000f*\u00028\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0014\u001a\u001d\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0010*\u00020\u000f*\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0012"}, d2 = {"", "p0", "Landroidx/compose/animation/core/AnimationVector1D;", "FlutterError", "(F)Landroidx/compose/animation/core/AnimationVector1D;", "p1", "Landroidx/compose/animation/core/AnimationVector2D;", "(FF)Landroidx/compose/animation/core/AnimationVector2D;", "p2", "Landroidx/compose/animation/core/AnimationVector3D;", "ColorUtilsCompanion", "(FFF)Landroidx/compose/animation/core/AnimationVector3D;", "p3", "Landroidx/compose/animation/core/AnimationVector4D;", "(FFFF)Landroidx/compose/animation/core/AnimationVector4D;", "Landroidx/compose/animation/core/AnimationVector;", "T", "IsEnabledMessageCompanion", "(Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnimationVectorsKt {
    public static final AnimationVector1D FlutterError(float f) {
        return new AnimationVector1D(f);
    }

    public static final AnimationVector2D FlutterError(float f, float f2) {
        return new AnimationVector2D(f, f2);
    }

    public static final AnimationVector3D ColorUtilsCompanion(float f, float f2, float f3) {
        return new AnimationVector3D(f, f2, f3);
    }

    public static final AnimationVector4D ColorUtilsCompanion(float f, float f2, float f3, float f4) {
        return new AnimationVector4D(f, f2, f3, f4);
    }

    public static final <T extends AnimationVector> T FlutterError(T t) {
        T t2 = (T) t.FlutterError();
        Intrinsics.checkNotNull(t2, "");
        return t2;
    }

    public static final <T extends AnimationVector> void ColorUtilsCompanion(T t, T t2) {
        int isEnabledMessage = t.getFlutterError();
        for (int i = 0; i < isEnabledMessage; i++) {
            t.FlutterError(i, t2.FlutterError(i));
        }
    }

    public static final <T extends AnimationVector> T IsEnabledMessageCompanion(T t) {
        T t2 = (T) t.FlutterError();
        Intrinsics.checkNotNull(t2, "");
        int isEnabledMessage = t2.getFlutterError();
        for (int i = 0; i < isEnabledMessage; i++) {
            t2.FlutterError(i, t.FlutterError(i));
        }
        return t2;
    }
}
