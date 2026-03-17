package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes9.dex */
public final class PreFillType {
    static final Bitmap.Config IsEnabledMessageCompanion = Bitmap.Config.RGB_565;
    private final int ColorUtils;
    final int ColorUtilsCompanion;
    final int FlutterError;
    final Bitmap.Config IsEnabledMessage;

    public static class Builder {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PreFillType)) {
            return false;
        }
        PreFillType preFillType = (PreFillType) obj;
        return this.FlutterError == preFillType.FlutterError && this.ColorUtilsCompanion == preFillType.ColorUtilsCompanion && this.ColorUtils == preFillType.ColorUtils && this.IsEnabledMessage == preFillType.IsEnabledMessage;
    }

    public final int hashCode() {
        int i = this.ColorUtilsCompanion;
        return (((((i * 31) + this.FlutterError) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ColorUtils;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreFillSize{width=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", height=");
        sb.append(this.FlutterError);
        sb.append(", config=");
        sb.append(this.IsEnabledMessage);
        sb.append(", weight=");
        sb.append(this.ColorUtils);
        sb.append('}');
        return sb.toString();
    }
}
