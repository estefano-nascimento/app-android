package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatBackgroundHelper {
    private TintInfo ColorUtils;
    private int ColorUtilsCompanion = -1;
    private final AppCompatDrawableManager FlutterError = AppCompatDrawableManager.IsEnabledMessage();
    private TintInfo IsEnabledMessage;
    private TintInfo IsEnabledMessageCompanion;
    private final View Messages_gKt;

    AppCompatBackgroundHelper(View view) {
        this.Messages_gKt = view;
    }

    void IsEnabledMessageCompanion(AttributeSet attributeSet, int i) {
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(this.Messages_gKt.getContext(), attributeSet, R.styleable.getLastCustomNonConfigurationInstance, i, 0);
        View view = this.Messages_gKt;
        ViewCompat.IsEnabledMessage(view, view.getContext(), R.styleable.getLastCustomNonConfigurationInstance, attributeSet, tintTypedArrayColorUtils.ColorUtilsCompanion, i, 0);
        try {
            if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.getFullyDrawnReporter)) {
                this.ColorUtilsCompanion = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.getFullyDrawnReporter, -1);
                ColorStateList colorStateListColorUtils = this.FlutterError.ColorUtils(this.Messages_gKt.getContext(), this.ColorUtilsCompanion);
                if (colorStateListColorUtils != null) {
                    IsEnabledMessageCompanion(colorStateListColorUtils);
                }
            }
            if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.getSavedStateRegistry)) {
                ViewCompat.FlutterError(this.Messages_gKt, tintTypedArrayColorUtils.ColorUtils(R.styleable.getSavedStateRegistry));
            }
            if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.onBackPressed)) {
                ViewCompat.ColorUtilsCompanion(this.Messages_gKt, DrawableUtils.FlutterError(tintTypedArrayColorUtils.ColorUtilsCompanion.getInt(R.styleable.onBackPressed, -1), null));
            }
        } finally {
            tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
        }
    }

    void ColorUtilsCompanion(int i) {
        this.ColorUtilsCompanion = i;
        AppCompatDrawableManager appCompatDrawableManager = this.FlutterError;
        IsEnabledMessageCompanion(appCompatDrawableManager != null ? appCompatDrawableManager.ColorUtils(this.Messages_gKt.getContext(), i) : null);
        IsEnabledMessageCompanion();
    }

    void IsEnabledMessageCompanion(Drawable drawable) {
        this.ColorUtilsCompanion = -1;
        IsEnabledMessageCompanion((ColorStateList) null);
        IsEnabledMessageCompanion();
    }

    void ColorUtils(ColorStateList colorStateList) {
        if (this.ColorUtils == null) {
            this.ColorUtils = new TintInfo();
        }
        this.ColorUtils.IsEnabledMessage = colorStateList;
        this.ColorUtils.ColorUtils = true;
        IsEnabledMessageCompanion();
    }

    ColorStateList ColorUtils() {
        TintInfo tintInfo = this.ColorUtils;
        if (tintInfo != null) {
            return tintInfo.IsEnabledMessage;
        }
        return null;
    }

    void ColorUtilsCompanion(PorterDuff.Mode mode) {
        if (this.ColorUtils == null) {
            this.ColorUtils = new TintInfo();
        }
        this.ColorUtils.ColorUtilsCompanion = mode;
        this.ColorUtils.FlutterError = true;
        IsEnabledMessageCompanion();
    }

    PorterDuff.Mode ColorUtilsCompanion() {
        TintInfo tintInfo = this.ColorUtils;
        if (tintInfo != null) {
            return tintInfo.ColorUtilsCompanion;
        }
        return null;
    }

    void IsEnabledMessageCompanion() {
        Drawable background = this.Messages_gKt.getBackground();
        if (background != null) {
            if (FlutterError() && FlutterError(background)) {
                return;
            }
            TintInfo tintInfo = this.ColorUtils;
            if (tintInfo != null) {
                AppCompatDrawableManager.ColorUtils(background, tintInfo, this.Messages_gKt.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.IsEnabledMessageCompanion;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.ColorUtils(background, tintInfo2, this.Messages_gKt.getDrawableState());
            }
        }
    }

    void IsEnabledMessageCompanion(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.IsEnabledMessageCompanion == null) {
                this.IsEnabledMessageCompanion = new TintInfo();
            }
            this.IsEnabledMessageCompanion.IsEnabledMessage = colorStateList;
            this.IsEnabledMessageCompanion.ColorUtils = true;
        } else {
            this.IsEnabledMessageCompanion = null;
        }
        IsEnabledMessageCompanion();
    }

    private boolean FlutterError(Drawable drawable) {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new TintInfo();
        }
        TintInfo tintInfo = this.IsEnabledMessage;
        tintInfo.IsEnabledMessage = null;
        tintInfo.ColorUtils = false;
        tintInfo.ColorUtilsCompanion = null;
        tintInfo.FlutterError = false;
        ColorStateList colorStateListColorUtils = ViewCompat.ColorUtils(this.Messages_gKt);
        if (colorStateListColorUtils != null) {
            tintInfo.ColorUtils = true;
            tintInfo.IsEnabledMessage = colorStateListColorUtils;
        }
        PorterDuff.Mode modeToggleMessage = ViewCompat.ToggleMessage(this.Messages_gKt);
        if (modeToggleMessage != null) {
            tintInfo.FlutterError = true;
            tintInfo.ColorUtilsCompanion = modeToggleMessage;
        }
        if (!tintInfo.ColorUtils && !tintInfo.FlutterError) {
            return false;
        }
        AppCompatDrawableManager.ColorUtils(drawable, tintInfo, this.Messages_gKt.getDrawableState());
        return true;
    }

    private boolean FlutterError() {
        return this.IsEnabledMessageCompanion != null;
    }
}
