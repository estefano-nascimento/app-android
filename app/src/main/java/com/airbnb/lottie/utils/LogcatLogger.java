package com.airbnb.lottie.utils;

import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieLogger;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class LogcatLogger implements LottieLogger {
    private static final Set<String> ColorUtils = new HashSet();

    @Override // com.airbnb.lottie.LottieLogger
    public final void ColorUtils(String str) {
        Set<String> set = ColorUtils;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
    }

    @Override // com.airbnb.lottie.LottieLogger
    public final void ColorUtilsCompanion(String str) {
        Set<String> set = ColorUtils;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
    }

    @Override // com.airbnb.lottie.LottieLogger
    public final void IsEnabledMessageCompanion(String str) {
        boolean z = L.IsEnabledMessageCompanion;
    }
}
