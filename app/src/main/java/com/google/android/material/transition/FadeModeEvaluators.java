package com.google.android.material.transition;

import android.os.SystemClock;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class FadeModeEvaluators {
    private static final FadeModeEvaluator IN = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.1
        @Override // com.google.android.material.transition.FadeModeEvaluator
        public final FadeModeResult evaluate(float f, float f2, float f3, float f4) {
            return FadeModeResult.endOnTop(255, TransitionUtils.lerp(0, 255, f2, f3, f));
        }
    };
    private static final FadeModeEvaluator OUT = new AnonymousClass2();
    private static final FadeModeEvaluator CROSS = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.3
        @Override // com.google.android.material.transition.FadeModeEvaluator
        public final FadeModeResult evaluate(float f, float f2, float f3, float f4) {
            return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f2, f3, f), TransitionUtils.lerp(0, 255, f2, f3, f));
        }
    };
    private static final FadeModeEvaluator THROUGH = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.4
        @Override // com.google.android.material.transition.FadeModeEvaluator
        public final FadeModeResult evaluate(float f, float f2, float f3, float f4) {
            float f5 = ((f3 - f2) * f4) + f2;
            return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f2, f5, f), TransitionUtils.lerp(0, 255, f5, f3, f));
        }
    };

    /* JADX INFO: renamed from: com.google.android.material.transition.FadeModeEvaluators$2, reason: invalid class name */
    public static final class AnonymousClass2 implements FadeModeEvaluator {
        public static int ColorUtils;
        public static int IsEnabledMessage;

        AnonymousClass2() {
        }

        @Override // com.google.android.material.transition.FadeModeEvaluator
        public final FadeModeResult evaluate(float f, float f2, float f3, float f4) {
            return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f2, f3, f), 255);
        }

        public static int IsEnabledMessageCompanion() {
            int i = IsEnabledMessage;
            int i2 = i % 7172558;
            IsEnabledMessage = i + 1;
            if (i2 != 0) {
                return ColorUtils;
            }
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            ColorUtils = iUptimeMillis;
            return iUptimeMillis;
        }
    }

    static FadeModeEvaluator get(int i, boolean z) {
        if (i == 0) {
            return z ? IN : OUT;
        }
        if (i == 1) {
            return z ? OUT : IN;
        }
        if (i == 2) {
            return CROSS;
        }
        if (i == 3) {
            return THROUGH;
        }
        StringBuilder sb = new StringBuilder("Invalid fade mode: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    private FadeModeEvaluators() {
    }
}
