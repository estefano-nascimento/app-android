package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0017\u0010\u0001\u001a\u00020\u00008\u0007¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u0005\u0010\u0004\"\u001a\u0010\u0007\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u001a\u0010\u0006\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/Easing;", "IsEnabledMessage", "Landroidx/compose/animation/core/Easing;", "ColorUtilsCompanion", "()Landroidx/compose/animation/core/Easing;", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EasingKt {
    private static final Easing ColorUtilsCompanion = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);
    private static final Easing IsEnabledMessageCompanion = new CubicBezierEasing(0.0f, 0.0f, 0.2f, 1.0f);
    private static final Easing IsEnabledMessage = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
    private static final Easing FlutterError = new Easing() { // from class: androidx.compose.animation.core.EasingKt$$ExternalSyntheticLambda0
        @Override // androidx.compose.animation.core.Easing
        public final float ColorUtils(float f) {
            return EasingKt.ColorUtils(f);
        }
    };

    public static /* synthetic */ float ColorUtils(float f) {
        return f;
    }

    public static final Easing IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static final Easing FlutterError() {
        return FlutterError;
    }

    public static final Easing IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static final Easing ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
