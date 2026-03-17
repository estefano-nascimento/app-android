package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b$\"\u0011\u0010\u0003\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0011\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"\u0011\u0010\u0006\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0002\"\u0011\u0010\u0004\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0003\u0010\u0002\"\u0011\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0002\"\u0011\u0010\b\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\u0002\"\u0011\u0010\u0007\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0002\"\u0011\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u0002\"\u0011\u0010\n\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u0002\"\u0011\u0010\t\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u0002\"\u0011\u0010\r\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0002\"\u0011\u0010\u000f\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0002\"\u0011\u0010\f\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0002\"\u0011\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0002\"\u0011\u0010\u0010\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0002\"\u0011\u0010\u0012\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0002\"\u0011\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0002\"\u0011\u0010\u0015\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0002\"\u0011\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0002\"\u0011\u0010\u0013\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0002\"\u0011\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0002\"\u0011\u0010\u0018\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0002\"\u0011\u0010\u0019\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u0002\"\u0011\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u0002\"\u0011\u0010\u0016\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0002\"\u0011\u0010\u001c\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u001b\u0010\u0002\"\u0011\u0010\u001e\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010\u0002\"\u0011\u0010\u001b\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u001e\u0010\u0002\"\u0011\u0010\u001d\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\u0002\"\u0011\u0010\u001f\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010\u0002\"\u0011\u0010!\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b \u0010\u0002\"\u0011\u0010\"\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\"\u0010\u0002\"\u0011\u0010 \u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b#\u0010\u0002\"\u0011\u0010#\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b$\u0010\u0002"}, d2 = {"Landroidx/compose/animation/core/Easing;", "FlutterError", "Landroidx/compose/animation/core/Easing;", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "_CREATION", "_BOUNDARY", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "CoroutineDebuggingKt", "ICustomTabsCallbackStubProxy", "ICustomTabsServiceDefault", "ICustomTabsCallback_Parcel", "ICustomTabsService", "ICustomTabsCallbackStub", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallbackDefault", "ICustomTabsService_Parcel", "IEngagementSignalsCallback", "ICustomTabsServiceStub", "IEngagementSignalsCallbackStub", "IEngagementSignalsCallbackStubProxy", "IEngagementSignalsCallback_Parcel", "IPostMessageService", "IPostMessageServiceDefault"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EasingFunctionsKt {
    private static final Easing FlutterError = new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f);
    private static final Easing ICustomTabsCallbackStub = new CubicBezierEasing(0.0f, 0.0f, 0.58f, 1.0f);
    private static final Easing IsEnabledMessage = new CubicBezierEasing(0.42f, 0.0f, 1.0f, 1.0f);
    private static final Easing ToggleMessage = new CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f);
    private static final Easing ICustomTabsService = new CubicBezierEasing(0.12f, 0.0f, 0.39f, 0.0f);
    private static final Easing IPostMessageServiceDefault = new CubicBezierEasing(0.61f, 1.0f, 0.88f, 1.0f);
    private static final Easing CoroutineDebuggingKt = new CubicBezierEasing(0.37f, 0.0f, 0.63f, 1.0f);
    private static final Easing ToggleMessageCompanion = new CubicBezierEasing(0.32f, 0.0f, 0.67f, 0.0f);
    private static final Easing IEngagementSignalsCallback = new CubicBezierEasing(0.33f, 1.0f, 0.68f, 1.0f);
    private static final Easing WakelockPlusApiCompanionExternalSyntheticLambda1 = new CubicBezierEasing(0.65f, 0.0f, 0.35f, 1.0f);
    private static final Easing ICustomTabsServiceDefault = new CubicBezierEasing(0.64f, 0.0f, 0.78f, 0.0f);
    private static final Easing IPostMessageService = new CubicBezierEasing(0.22f, 1.0f, 0.36f, 1.0f);
    private static final Easing ICustomTabsCallback = new CubicBezierEasing(0.83f, 0.0f, 0.17f, 1.0f);
    private static final Easing IsEnabledMessageCompanion = new CubicBezierEasing(0.55f, 0.0f, 1.0f, 0.45f);
    private static final Easing ICustomTabsService_Parcel = new CubicBezierEasing(0.0f, 0.55f, 0.45f, 1.0f);
    private static final Easing WakelockPlusApiCompanionExternalSyntheticLambda0 = new CubicBezierEasing(0.85f, 0.0f, 0.15f, 1.0f);
    private static final Easing _BOUNDARY = new CubicBezierEasing(0.11f, 0.0f, 0.5f, 0.0f);
    private static final Easing IEngagementSignalsCallbackStub = new CubicBezierEasing(0.5f, 1.0f, 0.89f, 1.0f);
    private static final Easing _CREATION = new CubicBezierEasing(0.45f, 0.0f, 0.55f, 1.0f);
    private static final Easing ICustomTabsCallbackStubProxy = new CubicBezierEasing(0.5f, 0.0f, 0.75f, 0.0f);
    private static final Easing IEngagementSignalsCallback_Parcel = new CubicBezierEasing(0.25f, 1.0f, 0.5f, 1.0f);
    private static final Easing ICustomTabsCallbackDefault = new CubicBezierEasing(0.76f, 0.0f, 0.24f, 1.0f);
    private static final Easing WakelockPlusApiCompanion = new CubicBezierEasing(0.7f, 0.0f, 0.84f, 0.0f);
    private static final Easing ICustomTabsServiceStub = new CubicBezierEasing(0.16f, 1.0f, 0.3f, 1.0f);
    private static final Easing ArtificialStackFrames = new CubicBezierEasing(0.87f, 0.0f, 0.13f, 1.0f);
    private static final Easing ColorUtilsCompanion = new CubicBezierEasing(0.36f, 0.0f, 0.66f, -0.56f);
    private static final Easing ICustomTabsCallback_Parcel = new CubicBezierEasing(0.34f, 1.56f, 0.64f, 1.0f);
    private static final Easing Messages_gKt = new CubicBezierEasing(0.68f, -0.6f, 0.32f, 1.6f);
    private static final Easing WakelockPlusApi = new Easing() { // from class: androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda0
        @Override // androidx.compose.animation.core.Easing
        public final float ColorUtils(float f) {
            return EasingFunctionsKt.ColorUtilsCompanion(f);
        }
    };
    private static final Easing IEngagementSignalsCallbackDefault = new Easing() { // from class: androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda1
        @Override // androidx.compose.animation.core.Easing
        public final float ColorUtils(float f) {
            return EasingFunctionsKt.IsEnabledMessage(f);
        }
    };
    private static final Easing WakelockPlusApiCompanioncodec2 = new Easing() { // from class: androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda2
        @Override // androidx.compose.animation.core.Easing
        public final float ColorUtils(float f) {
            return EasingFunctionsKt.ColorUtils(f);
        }
    };
    private static final Easing ICustomTabsServiceStubProxy = new Easing() { // from class: androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda3
        @Override // androidx.compose.animation.core.Easing
        public final float ColorUtils(float f) {
            return EasingFunctionsKt.IsEnabledMessageCompanion(f);
        }
    };
    private static final Easing ColorUtils = new Easing() { // from class: androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda4
        @Override // androidx.compose.animation.core.Easing
        public final float ColorUtils(float f) {
            return EasingFunctionsKt.FlutterError(f);
        }
    };
    private static final Easing WakelockPlusApiCodec = new Easing() { // from class: androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda5
        @Override // androidx.compose.animation.core.Easing
        public final float ColorUtils(float f) {
            return EasingFunctionsKt.ToggleMessageCompanion(f);
        }
    };

    public static /* synthetic */ float IsEnabledMessageCompanion(float f) {
        float f2;
        float f3;
        if (f < 0.36363637f) {
            return 7.5625f * f * f;
        }
        if (f < 0.72727275f) {
            float f4 = f - 0.54545456f;
            f2 = 7.5625f * f4 * f4;
            f3 = 0.75f;
        } else if (f < 0.90909094f) {
            float f5 = f - 0.8181818f;
            f2 = 7.5625f * f5 * f5;
            f3 = 0.9375f;
        } else {
            float f6 = f - 0.95454544f;
            f2 = 7.5625f * f6 * f6;
            f3 = 0.984375f;
        }
        return f2 + f3;
    }

    public static /* synthetic */ float FlutterError(float f) {
        return 1.0f - ICustomTabsServiceStubProxy.ColorUtils(1.0f - f);
    }

    public static /* synthetic */ float ColorUtils(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        if (f == 1.0f) {
            return 1.0f;
        }
        if (0.0f <= f && f <= 0.5f) {
            return (float) ((-(((double) ((float) Math.pow(2.0d, r11 - 10.0f))) * Math.sin(((double) ((f * 20.0f) - 11.125f)) * 1.3962634015954636d))) / 2.0d);
        }
        return ((float) ((((double) ((float) Math.pow(2.0d, ((-20.0f) * f) + 10.0f))) * Math.sin(((double) ((f * 20.0f) - 11.125f)) * 1.3962634015954636d)) / 2.0d)) + 1.0f;
    }

    public static /* synthetic */ float ColorUtilsCompanion(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        if (f == 1.0f) {
            return 1.0f;
        }
        return (float) (((double) (-((float) Math.pow(2.0d, r6 - 10.0f)))) * Math.sin(((double) ((f * 10.0f) - 10.75f)) * 2.0943951023931953d));
    }

    public static /* synthetic */ float IsEnabledMessage(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        if (f == 1.0f) {
            return 1.0f;
        }
        return (float) ((((double) ((float) Math.pow(2.0d, (-10.0f) * f))) * Math.sin(((double) ((f * 10.0f) - 0.75f)) * 2.0943951023931953d)) + 1.0d);
    }

    public static /* synthetic */ float ToggleMessageCompanion(float f) {
        return (((double) f) < 0.5d ? 1.0f - ICustomTabsServiceStubProxy.ColorUtils(1.0f - (f * 2.0f)) : 1.0f + ICustomTabsServiceStubProxy.ColorUtils((f * 2.0f) - 1.0f)) / 2.0f;
    }
}
