package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\t\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f\"\u0014\u0010\u0005\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0006\"\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\n\"\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\f"}, d2 = {"Landroidx/compose/animation/core/AnimationVector1D;", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/AnimationVector1D;", "FlutterError", "Landroidx/compose/animation/core/AnimationVector2D;", "IsEnabledMessage", "Landroidx/compose/animation/core/AnimationVector2D;", "ColorUtils", "Landroidx/compose/animation/core/AnimationVector3D;", "ColorUtilsCompanion", "Landroidx/compose/animation/core/AnimationVector3D;", "Landroidx/compose/animation/core/AnimationVector4D;", "Landroidx/compose/animation/core/AnimationVector4D;", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnimatableKt {
    private static final AnimationVector1D FlutterError = AnimationVectorsKt.FlutterError(Float.POSITIVE_INFINITY);
    private static final AnimationVector2D ToggleMessageCompanion = AnimationVectorsKt.FlutterError(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    private static final AnimationVector3D WakelockPlusApiCompanion = AnimationVectorsKt.ColorUtilsCompanion(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    private static final AnimationVector4D Messages_gKt = AnimationVectorsKt.ColorUtilsCompanion(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    private static final AnimationVector1D IsEnabledMessageCompanion = AnimationVectorsKt.FlutterError(Float.NEGATIVE_INFINITY);
    private static final AnimationVector2D IsEnabledMessage = AnimationVectorsKt.FlutterError(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    private static final AnimationVector3D ColorUtilsCompanion = AnimationVectorsKt.ColorUtilsCompanion(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    private static final AnimationVector4D ColorUtils = AnimationVectorsKt.ColorUtilsCompanion(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static /* synthetic */ Animatable FlutterError(float f) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return new Animatable(Float.valueOf(f), VectorConvertersKt.ToggleMessageCompanion(), Float.valueOf(0.01f), null, 8, null);
    }
}
