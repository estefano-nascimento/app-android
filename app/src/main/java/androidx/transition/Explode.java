package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes6.dex */
public class Explode extends Visibility {
    private int[] IsEnabledMessageCompanion;
    private static final TimeInterpolator IsEnabledMessage = new DecelerateInterpolator();
    private static final TimeInterpolator ColorUtilsCompanion = new AccelerateInterpolator();

    public Explode() {
        this.IsEnabledMessageCompanion = new int[2];
        setPropagation(new CircularPropagation());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IsEnabledMessageCompanion = new int[2];
        setPropagation(new CircularPropagation());
    }

    private void ColorUtilsCompanion(TransitionValues transitionValues) {
        View view = transitionValues.ColorUtils;
        view.getLocationOnScreen(this.IsEnabledMessageCompanion);
        int[] iArr = this.IsEnabledMessageCompanion;
        int i = iArr[0];
        int i2 = iArr[1];
        transitionValues.IsEnabledMessageCompanion.put("android:explode:screenBounds", new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        ColorUtilsCompanion(transitionValues);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        super.captureEndValues(transitionValues);
        ColorUtilsCompanion(transitionValues);
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues2.IsEnabledMessageCompanion.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        FlutterError(viewGroup, rect, this.IsEnabledMessageCompanion);
        int[] iArr = this.IsEnabledMessageCompanion;
        return TranslationAnimationCreator.ColorUtils(view, transitionValues2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, IsEnabledMessage, this);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        float f;
        float f2;
        if (transitionValues == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues.IsEnabledMessageCompanion.get("android:explode:screenBounds");
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.ColorUtils.getTag(R.id.WakelockPlusApi);
        if (iArr != null) {
            f = (iArr[0] - rect.left) + translationX;
            f2 = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f = translationX;
            f2 = translationY;
        }
        FlutterError(viewGroup, rect, this.IsEnabledMessageCompanion);
        return TranslationAnimationCreator.ColorUtils(view, transitionValues, i, i2, translationX, translationY, f + this.IsEnabledMessageCompanion[0], f2 + r11[1], ColorUtilsCompanion, this);
    }

    private void FlutterError(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        view.getLocationOnScreen(this.IsEnabledMessageCompanion);
        int[] iArr2 = this.IsEnabledMessageCompanion;
        int i = iArr2[0];
        int i2 = iArr2[1];
        Rect epicenter = getEpicenter();
        if (epicenter == null) {
            width = (view.getWidth() / 2) + i + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i2 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = epicenter.centerX();
            iCenterY = epicenter.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fSqrt = (float) Math.sqrt((fCenterX * fCenterX) + (fCenterY * fCenterY));
        int i3 = width - i;
        int i4 = iCenterY - i2;
        float fMax = Math.max(i3, view.getWidth() - i3);
        float fMax2 = Math.max(i4, view.getHeight() - i4);
        float fSqrt2 = (float) Math.sqrt((fMax * fMax) + (fMax2 * fMax2));
        iArr[0] = Math.round((fCenterX / fSqrt) * fSqrt2);
        iArr[1] = Math.round(fSqrt2 * (fCenterY / fSqrt));
    }
}
