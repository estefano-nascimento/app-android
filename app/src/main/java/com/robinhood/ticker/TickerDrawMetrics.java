package com.robinhood.ticker;

import android.graphics.Paint;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class TickerDrawMetrics {
    private final Paint ColorUtilsCompanion;
    private final Map<Character, Float> FlutterError = new HashMap(256);
    float IsEnabledMessage;
    float IsEnabledMessageCompanion;

    TickerDrawMetrics(Paint paint) {
        this.ColorUtilsCompanion = paint;
        ColorUtils();
    }

    final void ColorUtils() {
        this.FlutterError.clear();
        Paint.FontMetrics fontMetrics = this.ColorUtilsCompanion.getFontMetrics();
        this.IsEnabledMessage = fontMetrics.bottom - fontMetrics.top;
        this.IsEnabledMessageCompanion = -fontMetrics.top;
    }

    final float IsEnabledMessage(char c) {
        if (c == 0) {
            return 0.0f;
        }
        Float f = this.FlutterError.get(Character.valueOf(c));
        if (f != null) {
            return f.floatValue();
        }
        float fMeasureText = this.ColorUtilsCompanion.measureText(Character.toString(c));
        this.FlutterError.put(Character.valueOf(c), Float.valueOf(fMeasureText));
        return fMeasureText;
    }
}
