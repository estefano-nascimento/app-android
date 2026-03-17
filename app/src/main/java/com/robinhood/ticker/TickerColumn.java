package com.robinhood.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.robinhood.ticker.TickerCharacterList;
import com.robinhood.ticker.TickerCharacterList.CharacterIndices;

/* JADX INFO: loaded from: classes5.dex */
class TickerColumn {
    float ColorUtils;
    int ColorUtilsCompanion;
    float ICustomTabsCallback;
    float IsEnabledMessage;
    float IsEnabledMessageCompanion;
    final TickerDrawMetrics Messages_gKt;
    char[] ToggleMessage;
    int ToggleMessageCompanion;
    int WakelockPlusApi;
    float WakelockPlusApiCodec;
    float WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    float WakelockPlusApiCompanionExternalSyntheticLambda1;
    float WakelockPlusApiCompanioncodec2;
    private final TickerCharacterList[] _BOUNDARY;
    char FlutterError = 0;
    char ArtificialStackFrames = 0;

    TickerColumn(TickerCharacterList[] tickerCharacterListArr, TickerDrawMetrics tickerDrawMetrics) {
        this._BOUNDARY = tickerCharacterListArr;
        this.Messages_gKt = tickerDrawMetrics;
    }

    final void ColorUtils(char c) {
        TickerCharacterList.CharacterIndices characterIndices;
        this.ArtificialStackFrames = c;
        this.WakelockPlusApiCodec = this.WakelockPlusApiCompanion;
        float fIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(c);
        this.ICustomTabsCallback = fIsEnabledMessage;
        this.WakelockPlusApiCompanioncodec2 = Math.max(this.WakelockPlusApiCodec, fIsEnabledMessage);
        this.ToggleMessage = null;
        int i = 0;
        while (true) {
            TickerCharacterList[] tickerCharacterListArr = this._BOUNDARY;
            if (i >= tickerCharacterListArr.length) {
                break;
            }
            TickerCharacterList tickerCharacterList = tickerCharacterListArr[i];
            char c2 = this.FlutterError;
            char c3 = this.ArtificialStackFrames;
            int iColorUtils = tickerCharacterList.ColorUtils(c2);
            int iColorUtils2 = tickerCharacterList.ColorUtils(c3);
            if (iColorUtils < 0 || iColorUtils2 < 0) {
                characterIndices = null;
            } else {
                if (c2 != 0 && c3 != 0) {
                    if (iColorUtils2 < iColorUtils) {
                        int i2 = tickerCharacterList.FlutterError;
                        if ((i2 - iColorUtils) + iColorUtils2 < iColorUtils - iColorUtils2) {
                            iColorUtils2 += i2;
                        }
                    } else if (iColorUtils < iColorUtils2) {
                        int i3 = tickerCharacterList.FlutterError;
                        if ((i3 - iColorUtils2) + iColorUtils < iColorUtils2 - iColorUtils) {
                            iColorUtils += i3;
                        }
                    }
                }
                characterIndices = tickerCharacterList.new CharacterIndices(iColorUtils, iColorUtils2);
            }
            if (characterIndices != null) {
                this.ToggleMessage = this._BOUNDARY[i].ColorUtils;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = characterIndices.ColorUtilsCompanion;
                this.WakelockPlusApi = characterIndices.FlutterError;
            }
            i++;
        }
        if (this.ToggleMessage == null) {
            char c4 = this.FlutterError;
            char c5 = this.ArtificialStackFrames;
            if (c4 == c5) {
                this.ToggleMessage = new char[]{c4};
                this.WakelockPlusApi = 0;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
            } else {
                this.ToggleMessage = new char[]{c4, c5};
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
                this.WakelockPlusApi = 1;
            }
        }
        this.ToggleMessageCompanion = this.WakelockPlusApi < this.WakelockPlusApiCompanionExternalSyntheticLambda0 ? -1 : 1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.ColorUtils;
        this.ColorUtils = 0.0f;
    }

    final void IsEnabledMessageCompanion() {
        float fIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(this.ArtificialStackFrames);
        float f = this.WakelockPlusApiCompanion;
        float f2 = this.ICustomTabsCallback;
        if (f != f2 || f2 == fIsEnabledMessage) {
            return;
        }
        this.ICustomTabsCallback = fIsEnabledMessage;
        this.WakelockPlusApiCompanion = fIsEnabledMessage;
        this.WakelockPlusApiCompanioncodec2 = fIsEnabledMessage;
    }

    static boolean IsEnabledMessageCompanion(Canvas canvas, Paint paint, char[] cArr, int i, float f) {
        if (i < 0 || i >= cArr.length) {
            return false;
        }
        canvas.drawText(cArr, i, 1, 0.0f, f, paint);
        return true;
    }
}
