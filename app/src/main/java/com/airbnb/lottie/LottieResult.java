package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class LottieResult<V> {
    final Throwable ColorUtilsCompanion;
    public final V IsEnabledMessageCompanion;

    public LottieResult(V v) {
        this.IsEnabledMessageCompanion = v;
        this.ColorUtilsCompanion = null;
    }

    public LottieResult(Throwable th) {
        this.ColorUtilsCompanion = th;
        this.IsEnabledMessageCompanion = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieResult)) {
            return false;
        }
        LottieResult lottieResult = (LottieResult) obj;
        V v = this.IsEnabledMessageCompanion;
        if (v != null && v.equals(lottieResult.IsEnabledMessageCompanion)) {
            return true;
        }
        Throwable th = this.ColorUtilsCompanion;
        if (th == null || lottieResult.ColorUtilsCompanion == null) {
            return false;
        }
        return th.toString().equals(this.ColorUtilsCompanion.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.IsEnabledMessageCompanion, this.ColorUtilsCompanion});
    }
}
