package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class CardViewApi21Impl implements CardViewImpl {
    @Override // androidx.cardview.widget.CardViewImpl
    public void FlutterError() {
    }

    CardViewApi21Impl() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void IsEnabledMessageCompanion(CardViewDelegate cardViewDelegate, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        cardViewDelegate.FlutterError(new RoundRectDrawable(colorStateList, f));
        View viewColorUtils = cardViewDelegate.ColorUtils();
        viewColorUtils.setClipToOutline(true);
        viewColorUtils.setElevation(f2);
        ColorUtils(cardViewDelegate, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ColorUtilsCompanion(CardViewDelegate cardViewDelegate, float f) {
        RoundRectDrawable roundRectDrawableMessages_gKt = Messages_gKt(cardViewDelegate);
        if (f != roundRectDrawableMessages_gKt.IsEnabledMessage) {
            roundRectDrawableMessages_gKt.IsEnabledMessage = f;
            roundRectDrawableMessages_gKt.FlutterError(null);
            roundRectDrawableMessages_gKt.invalidateSelf();
        }
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ColorUtils(CardViewDelegate cardViewDelegate, float f) {
        RoundRectDrawable roundRectDrawableMessages_gKt = Messages_gKt(cardViewDelegate);
        boolean zIsEnabledMessage = cardViewDelegate.IsEnabledMessage();
        boolean zIsEnabledMessageCompanion = cardViewDelegate.IsEnabledMessageCompanion();
        if (f != roundRectDrawableMessages_gKt.ColorUtils || roundRectDrawableMessages_gKt.ColorUtilsCompanion != zIsEnabledMessage || roundRectDrawableMessages_gKt.FlutterError != zIsEnabledMessageCompanion) {
            roundRectDrawableMessages_gKt.ColorUtils = f;
            roundRectDrawableMessages_gKt.ColorUtilsCompanion = zIsEnabledMessage;
            roundRectDrawableMessages_gKt.FlutterError = zIsEnabledMessageCompanion;
            roundRectDrawableMessages_gKt.FlutterError(null);
            roundRectDrawableMessages_gKt.invalidateSelf();
        }
        WakelockPlusApiCompanion(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float IsEnabledMessageCompanion(CardViewDelegate cardViewDelegate) {
        return Messages_gKt(cardViewDelegate).ColorUtils;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float ColorUtilsCompanion(CardViewDelegate cardViewDelegate) {
        return WakelockPlusApi(cardViewDelegate) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float ColorUtils(CardViewDelegate cardViewDelegate) {
        return WakelockPlusApi(cardViewDelegate) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float WakelockPlusApi(CardViewDelegate cardViewDelegate) {
        return Messages_gKt(cardViewDelegate).IsEnabledMessage;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void IsEnabledMessage(CardViewDelegate cardViewDelegate, float f) {
        cardViewDelegate.ColorUtils().setElevation(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float FlutterError(CardViewDelegate cardViewDelegate) {
        return cardViewDelegate.ColorUtils().getElevation();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void WakelockPlusApiCompanion(CardViewDelegate cardViewDelegate) {
        if (!cardViewDelegate.IsEnabledMessage()) {
            cardViewDelegate.ColorUtils(0, 0, 0, 0);
            return;
        }
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(cardViewDelegate);
        float fWakelockPlusApi = WakelockPlusApi(cardViewDelegate);
        int iCeil = (int) Math.ceil(RoundRectDrawableWithShadow.IsEnabledMessageCompanion(fIsEnabledMessageCompanion, fWakelockPlusApi, cardViewDelegate.IsEnabledMessageCompanion()));
        int iCeil2 = (int) Math.ceil(RoundRectDrawableWithShadow.FlutterError(fIsEnabledMessageCompanion, fWakelockPlusApi, cardViewDelegate.IsEnabledMessageCompanion()));
        cardViewDelegate.ColorUtils(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ToggleMessage(CardViewDelegate cardViewDelegate) {
        ColorUtils(cardViewDelegate, IsEnabledMessageCompanion(cardViewDelegate));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ToggleMessageCompanion(CardViewDelegate cardViewDelegate) {
        ColorUtils(cardViewDelegate, IsEnabledMessageCompanion(cardViewDelegate));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ColorUtilsCompanion(CardViewDelegate cardViewDelegate, ColorStateList colorStateList) {
        RoundRectDrawable roundRectDrawableMessages_gKt = Messages_gKt(cardViewDelegate);
        roundRectDrawableMessages_gKt.IsEnabledMessageCompanion(colorStateList);
        roundRectDrawableMessages_gKt.invalidateSelf();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public ColorStateList IsEnabledMessage(CardViewDelegate cardViewDelegate) {
        return Messages_gKt(cardViewDelegate).IsEnabledMessageCompanion;
    }

    private RoundRectDrawable Messages_gKt(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawable) cardViewDelegate.ColorUtilsCompanion();
    }
}
