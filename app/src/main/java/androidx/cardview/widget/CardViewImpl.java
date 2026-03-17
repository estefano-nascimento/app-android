package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes2.dex */
interface CardViewImpl {
    float ColorUtils(CardViewDelegate cardViewDelegate);

    void ColorUtils(CardViewDelegate cardViewDelegate, float f);

    float ColorUtilsCompanion(CardViewDelegate cardViewDelegate);

    void ColorUtilsCompanion(CardViewDelegate cardViewDelegate, float f);

    void ColorUtilsCompanion(CardViewDelegate cardViewDelegate, ColorStateList colorStateList);

    float FlutterError(CardViewDelegate cardViewDelegate);

    void FlutterError();

    ColorStateList IsEnabledMessage(CardViewDelegate cardViewDelegate);

    void IsEnabledMessage(CardViewDelegate cardViewDelegate, float f);

    float IsEnabledMessageCompanion(CardViewDelegate cardViewDelegate);

    void IsEnabledMessageCompanion(CardViewDelegate cardViewDelegate, Context context, ColorStateList colorStateList, float f, float f2, float f3);

    void ToggleMessage(CardViewDelegate cardViewDelegate);

    void ToggleMessageCompanion(CardViewDelegate cardViewDelegate);

    float WakelockPlusApi(CardViewDelegate cardViewDelegate);

    void WakelockPlusApiCompanion(CardViewDelegate cardViewDelegate);
}
