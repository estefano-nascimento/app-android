package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class AppCompatImageHelper {
    private TintInfo ColorUtils;
    private TintInfo ColorUtilsCompanion;
    private int FlutterError = 0;
    private TintInfo IsEnabledMessage;
    private final ImageView IsEnabledMessageCompanion;

    public AppCompatImageHelper(ImageView imageView) {
        this.IsEnabledMessageCompanion = imageView;
    }

    public void ColorUtilsCompanion(AttributeSet attributeSet, int i) {
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(this.IsEnabledMessageCompanion.getContext(), attributeSet, R.styleable.ITrustedWebActivityServiceDefault, i, 0);
        ImageView imageView = this.IsEnabledMessageCompanion;
        ViewCompat.IsEnabledMessage(imageView, imageView.getContext(), R.styleable.ITrustedWebActivityServiceDefault, attributeSet, tintTypedArrayColorUtils.ColorUtilsCompanion, i, 0);
        try {
            Drawable drawable = this.IsEnabledMessageCompanion.getDrawable();
            if (drawable == null) {
                int resourceId = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.ITrustedWebActivityCallback_Parcel, -1);
                if (resourceId != -1 && (drawable = AppCompatResources.ColorUtilsCompanion(this.IsEnabledMessageCompanion.getContext(), resourceId)) != null) {
                    this.IsEnabledMessageCompanion.setImageDrawable(drawable);
                }
            }
            if (drawable != null) {
                DrawableUtils.IsEnabledMessageCompanion(drawable);
            }
            if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.ITrustedWebActivityServiceStubProxy)) {
                ImageViewCompat.IsEnabledMessage(this.IsEnabledMessageCompanion, tintTypedArrayColorUtils.ColorUtils(R.styleable.ITrustedWebActivityServiceStubProxy));
            }
            if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.ITrustedWebActivityService_Parcel)) {
                ImageViewCompat.ColorUtilsCompanion(this.IsEnabledMessageCompanion, DrawableUtils.FlutterError(tintTypedArrayColorUtils.ColorUtilsCompanion.getInt(R.styleable.ITrustedWebActivityService_Parcel, -1), null));
            }
        } finally {
            tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
        }
    }

    public void IsEnabledMessageCompanion(int i) {
        if (i != 0) {
            Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(this.IsEnabledMessageCompanion.getContext(), i);
            if (drawableColorUtilsCompanion != null) {
                DrawableUtils.IsEnabledMessageCompanion(drawableColorUtilsCompanion);
            }
            this.IsEnabledMessageCompanion.setImageDrawable(drawableColorUtilsCompanion);
        } else {
            this.IsEnabledMessageCompanion.setImageDrawable(null);
        }
        ColorUtilsCompanion();
    }

    boolean FlutterError() {
        return !(this.IsEnabledMessageCompanion.getBackground() instanceof RippleDrawable);
    }

    void ColorUtilsCompanion(ColorStateList colorStateList) {
        if (this.ColorUtils == null) {
            this.ColorUtils = new TintInfo();
        }
        this.ColorUtils.IsEnabledMessage = colorStateList;
        this.ColorUtils.ColorUtils = true;
        ColorUtilsCompanion();
    }

    ColorStateList ColorUtils() {
        TintInfo tintInfo = this.ColorUtils;
        if (tintInfo != null) {
            return tintInfo.IsEnabledMessage;
        }
        return null;
    }

    void FlutterError(PorterDuff.Mode mode) {
        if (this.ColorUtils == null) {
            this.ColorUtils = new TintInfo();
        }
        this.ColorUtils.ColorUtilsCompanion = mode;
        this.ColorUtils.FlutterError = true;
        ColorUtilsCompanion();
    }

    PorterDuff.Mode IsEnabledMessage() {
        TintInfo tintInfo = this.ColorUtils;
        if (tintInfo != null) {
            return tintInfo.ColorUtilsCompanion;
        }
        return null;
    }

    void ColorUtilsCompanion() {
        Drawable drawable = this.IsEnabledMessageCompanion.getDrawable();
        if (drawable != null) {
            DrawableUtils.IsEnabledMessageCompanion(drawable);
        }
        if (drawable != null) {
            if (WakelockPlusApi() && IsEnabledMessage(drawable)) {
                return;
            }
            TintInfo tintInfo = this.ColorUtils;
            if (tintInfo != null) {
                AppCompatDrawableManager.ColorUtils(drawable, tintInfo, this.IsEnabledMessageCompanion.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.IsEnabledMessage;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.ColorUtils(drawable, tintInfo2, this.IsEnabledMessageCompanion.getDrawableState());
            }
        }
    }

    private boolean IsEnabledMessage(Drawable drawable) {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new TintInfo();
        }
        TintInfo tintInfo = this.ColorUtilsCompanion;
        tintInfo.IsEnabledMessage = null;
        tintInfo.ColorUtils = false;
        tintInfo.ColorUtilsCompanion = null;
        tintInfo.FlutterError = false;
        ColorStateList colorStateListColorUtilsCompanion = ImageViewCompat.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        if (colorStateListColorUtilsCompanion != null) {
            tintInfo.ColorUtils = true;
            tintInfo.IsEnabledMessage = colorStateListColorUtilsCompanion;
        }
        PorterDuff.Mode modeIsEnabledMessage = ImageViewCompat.IsEnabledMessage(this.IsEnabledMessageCompanion);
        if (modeIsEnabledMessage != null) {
            tintInfo.FlutterError = true;
            tintInfo.ColorUtilsCompanion = modeIsEnabledMessage;
        }
        if (!tintInfo.ColorUtils && !tintInfo.FlutterError) {
            return false;
        }
        AppCompatDrawableManager.ColorUtils(drawable, tintInfo, this.IsEnabledMessageCompanion.getDrawableState());
        return true;
    }

    void IsEnabledMessageCompanion(Drawable drawable) {
        this.FlutterError = drawable.getLevel();
    }

    void IsEnabledMessageCompanion() {
        if (this.IsEnabledMessageCompanion.getDrawable() != null) {
            this.IsEnabledMessageCompanion.getDrawable().setLevel(this.FlutterError);
        }
    }

    private boolean WakelockPlusApi() {
        return this.IsEnabledMessage != null;
    }
}
