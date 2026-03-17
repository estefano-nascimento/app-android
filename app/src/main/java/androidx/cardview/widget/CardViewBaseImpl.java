package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.cardview.widget.RoundRectDrawableWithShadow;

/* JADX INFO: loaded from: classes6.dex */
class CardViewBaseImpl implements CardViewImpl {
    final RectF IsEnabledMessage = new RectF();

    @Override // androidx.cardview.widget.CardViewImpl
    public void ToggleMessage(CardViewDelegate cardViewDelegate) {
    }

    CardViewBaseImpl() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void FlutterError() {
        RoundRectDrawableWithShadow.IsEnabledMessage = new RoundRectDrawableWithShadow.RoundRectHelper() { // from class: androidx.cardview.widget.CardViewBaseImpl.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.RoundRectHelper
            public void ColorUtilsCompanion(Canvas canvas, RectF rectF, float f, Paint paint) {
                float f2 = f * 2.0f;
                float fWidth = (rectF.width() - f2) - 1.0f;
                float fHeight = rectF.height();
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    CardViewBaseImpl.this.IsEnabledMessage.set(f4, f4, f3, f3);
                    int iSave = canvas.save();
                    canvas.translate(rectF.left + f3, rectF.top + f3);
                    canvas.drawArc(CardViewBaseImpl.this.IsEnabledMessage, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.IsEnabledMessage, 180.0f, 90.0f, true, paint);
                    canvas.translate((fHeight - f2) - 1.0f, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.IsEnabledMessage, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.IsEnabledMessage, 180.0f, 90.0f, true, paint);
                    canvas.restoreToCount(iSave);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.top, (rectF.right - f3) + 1.0f, rectF.top + f3, paint);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.bottom - f3, (rectF.right - f3) + 1.0f, rectF.bottom, paint);
                }
                canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
            }
        };
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void IsEnabledMessageCompanion(CardViewDelegate cardViewDelegate, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowColorUtils = ColorUtils(context, colorStateList, f, f2, f3);
        roundRectDrawableWithShadowColorUtils.IsEnabledMessageCompanion = cardViewDelegate.IsEnabledMessageCompanion();
        roundRectDrawableWithShadowColorUtils.invalidateSelf();
        cardViewDelegate.FlutterError(roundRectDrawableWithShadowColorUtils);
        WakelockPlusApiCompanion(cardViewDelegate);
    }

    private RoundRectDrawableWithShadow ColorUtils(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new RoundRectDrawableWithShadow(context.getResources(), colorStateList, f, f2, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void WakelockPlusApiCompanion(CardViewDelegate cardViewDelegate) {
        Rect rect = new Rect();
        Messages_gKt(cardViewDelegate).getPadding(rect);
        cardViewDelegate.ColorUtilsCompanion((int) Math.ceil(ColorUtilsCompanion(cardViewDelegate)), (int) Math.ceil(ColorUtils(cardViewDelegate)));
        cardViewDelegate.ColorUtils(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ToggleMessageCompanion(CardViewDelegate cardViewDelegate) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowMessages_gKt = Messages_gKt(cardViewDelegate);
        roundRectDrawableWithShadowMessages_gKt.IsEnabledMessageCompanion = cardViewDelegate.IsEnabledMessageCompanion();
        roundRectDrawableWithShadowMessages_gKt.invalidateSelf();
        WakelockPlusApiCompanion(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ColorUtilsCompanion(CardViewDelegate cardViewDelegate, ColorStateList colorStateList) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowMessages_gKt = Messages_gKt(cardViewDelegate);
        roundRectDrawableWithShadowMessages_gKt.FlutterError(colorStateList);
        roundRectDrawableWithShadowMessages_gKt.invalidateSelf();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public ColorStateList IsEnabledMessage(CardViewDelegate cardViewDelegate) {
        return Messages_gKt(cardViewDelegate).ColorUtils;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ColorUtilsCompanion(CardViewDelegate cardViewDelegate, float f) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowMessages_gKt = Messages_gKt(cardViewDelegate);
        if (f >= 0.0f) {
            float f2 = (int) (f + 0.5f);
            if (roundRectDrawableWithShadowMessages_gKt.FlutterError != f2) {
                roundRectDrawableWithShadowMessages_gKt.FlutterError = f2;
                roundRectDrawableWithShadowMessages_gKt.ColorUtilsCompanion = true;
                roundRectDrawableWithShadowMessages_gKt.invalidateSelf();
            }
            WakelockPlusApiCompanion(cardViewDelegate);
            return;
        }
        StringBuilder sb = new StringBuilder("Invalid radius ");
        sb.append(f);
        sb.append(". Must be >= 0");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float WakelockPlusApi(CardViewDelegate cardViewDelegate) {
        return Messages_gKt(cardViewDelegate).FlutterError;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void IsEnabledMessage(CardViewDelegate cardViewDelegate, float f) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowMessages_gKt = Messages_gKt(cardViewDelegate);
        roundRectDrawableWithShadowMessages_gKt.FlutterError(f, roundRectDrawableWithShadowMessages_gKt.ToggleMessage);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float FlutterError(CardViewDelegate cardViewDelegate) {
        return Messages_gKt(cardViewDelegate).ToggleMessageCompanion;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void ColorUtils(CardViewDelegate cardViewDelegate, float f) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowMessages_gKt = Messages_gKt(cardViewDelegate);
        roundRectDrawableWithShadowMessages_gKt.FlutterError(roundRectDrawableWithShadowMessages_gKt.ToggleMessageCompanion, f);
        WakelockPlusApiCompanion(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float IsEnabledMessageCompanion(CardViewDelegate cardViewDelegate) {
        return Messages_gKt(cardViewDelegate).ToggleMessage;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float ColorUtilsCompanion(CardViewDelegate cardViewDelegate) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowMessages_gKt = Messages_gKt(cardViewDelegate);
        float f = roundRectDrawableWithShadowMessages_gKt.ToggleMessage;
        return (Math.max(f, roundRectDrawableWithShadowMessages_gKt.FlutterError + roundRectDrawableWithShadowMessages_gKt.WakelockPlusApiCompanion + (f / 2.0f)) * 2.0f) + ((roundRectDrawableWithShadowMessages_gKt.ToggleMessage + roundRectDrawableWithShadowMessages_gKt.WakelockPlusApiCompanion) * 2.0f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float ColorUtils(CardViewDelegate cardViewDelegate) {
        RoundRectDrawableWithShadow roundRectDrawableWithShadowMessages_gKt = Messages_gKt(cardViewDelegate);
        float f = roundRectDrawableWithShadowMessages_gKt.ToggleMessage;
        return (Math.max(f, roundRectDrawableWithShadowMessages_gKt.FlutterError + roundRectDrawableWithShadowMessages_gKt.WakelockPlusApiCompanion + ((f * 1.5f) / 2.0f)) * 2.0f) + (((roundRectDrawableWithShadowMessages_gKt.ToggleMessage * 1.5f) + roundRectDrawableWithShadowMessages_gKt.WakelockPlusApiCompanion) * 2.0f);
    }

    private RoundRectDrawableWithShadow Messages_gKt(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawableWithShadow) cardViewDelegate.ColorUtilsCompanion();
    }
}
