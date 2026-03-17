package com.robinhood.ticker;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class TickerColumnManager {
    TickerCharacterList[] ColorUtils;
    Set<Character> ColorUtilsCompanion;
    final TickerDrawMetrics IsEnabledMessage;
    final ArrayList<TickerColumn> IsEnabledMessageCompanion = new ArrayList<>();

    TickerColumnManager(TickerDrawMetrics tickerDrawMetrics) {
        this.IsEnabledMessage = tickerDrawMetrics;
    }

    final void ColorUtils() {
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            TickerColumn tickerColumn = this.IsEnabledMessageCompanion.get(i);
            tickerColumn.IsEnabledMessageCompanion();
            tickerColumn.WakelockPlusApiCompanioncodec2 = tickerColumn.WakelockPlusApiCompanion;
        }
    }

    final void FlutterError(float f) {
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            TickerColumn tickerColumn = this.IsEnabledMessageCompanion.get(i);
            if (f == 1.0f) {
                tickerColumn.FlutterError = tickerColumn.ArtificialStackFrames;
                tickerColumn.ColorUtils = 0.0f;
                tickerColumn.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
            }
            float f2 = tickerColumn.Messages_gKt.IsEnabledMessage;
            float fAbs = ((Math.abs(tickerColumn.WakelockPlusApi - tickerColumn.WakelockPlusApiCompanionExternalSyntheticLambda0) * f2) * f) / f2;
            int i2 = (int) fAbs;
            float f3 = tickerColumn.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = tickerColumn.ToggleMessageCompanion;
            tickerColumn.IsEnabledMessageCompanion = ((fAbs - i2) * f2 * i3) + (f3 * (1.0f - f));
            tickerColumn.ColorUtilsCompanion = tickerColumn.WakelockPlusApiCompanionExternalSyntheticLambda0 + (i2 * i3);
            tickerColumn.IsEnabledMessage = f2;
            float f4 = tickerColumn.WakelockPlusApiCodec;
            tickerColumn.WakelockPlusApiCompanion = f4 + ((tickerColumn.ICustomTabsCallback - f4) * f);
        }
    }

    final float IsEnabledMessageCompanion() {
        int size = this.IsEnabledMessageCompanion.size();
        float f = 0.0f;
        for (int i = 0; i < size; i++) {
            TickerColumn tickerColumn = this.IsEnabledMessageCompanion.get(i);
            tickerColumn.IsEnabledMessageCompanion();
            f += tickerColumn.WakelockPlusApiCompanioncodec2;
        }
        return f;
    }

    final float ColorUtilsCompanion() {
        int size = this.IsEnabledMessageCompanion.size();
        float f = 0.0f;
        for (int i = 0; i < size; i++) {
            TickerColumn tickerColumn = this.IsEnabledMessageCompanion.get(i);
            tickerColumn.IsEnabledMessageCompanion();
            f += tickerColumn.WakelockPlusApiCompanion;
        }
        return f;
    }
}
