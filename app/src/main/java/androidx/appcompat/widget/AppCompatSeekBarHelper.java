package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {
    private boolean ColorUtils;
    private Drawable ColorUtilsCompanion;
    private PorterDuff.Mode FlutterError;
    private boolean IsEnabledMessage;
    private ColorStateList IsEnabledMessageCompanion;
    private final SeekBar WakelockPlusApiCompanion;

    AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.IsEnabledMessageCompanion = null;
        this.FlutterError = null;
        this.IsEnabledMessage = false;
        this.ColorUtils = false;
        this.WakelockPlusApiCompanion = seekBar;
    }

    @Override // androidx.appcompat.widget.AppCompatProgressBarHelper
    void ColorUtils(AttributeSet attributeSet, int i) {
        super.ColorUtils(attributeSet, i);
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(this.WakelockPlusApiCompanion.getContext(), attributeSet, R.styleable.INotificationSideChannelDefault, i, 0);
        SeekBar seekBar = this.WakelockPlusApiCompanion;
        ViewCompat.IsEnabledMessage(seekBar, seekBar.getContext(), R.styleable.INotificationSideChannelDefault, attributeSet, tintTypedArrayColorUtils.ColorUtilsCompanion, i, 0);
        Drawable drawableFlutterError = tintTypedArrayColorUtils.FlutterError(R.styleable.ITrustedWebActivityServiceStub);
        if (drawableFlutterError != null) {
            this.WakelockPlusApiCompanion.setThumb(drawableFlutterError);
        }
        ColorUtils(tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable.INotificationSideChannel));
        if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.RemoteActionCompatParcelizer)) {
            this.FlutterError = DrawableUtils.FlutterError(tintTypedArrayColorUtils.ColorUtilsCompanion.getInt(R.styleable.RemoteActionCompatParcelizer, -1), this.FlutterError);
            this.ColorUtils = true;
        }
        if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.INotificationSideChannel_Parcel)) {
            this.IsEnabledMessageCompanion = tintTypedArrayColorUtils.ColorUtils(R.styleable.INotificationSideChannel_Parcel);
            this.IsEnabledMessage = true;
        }
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
        ColorUtils();
    }

    void ColorUtils(Drawable drawable) {
        Drawable drawable2 = this.ColorUtilsCompanion;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.ColorUtilsCompanion = drawable;
        if (drawable != null) {
            drawable.setCallback(this.WakelockPlusApiCompanion);
            DrawableCompat.IsEnabledMessageCompanion(drawable, this.WakelockPlusApiCompanion.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.WakelockPlusApiCompanion.getDrawableState());
            }
            ColorUtils();
        }
        this.WakelockPlusApiCompanion.invalidate();
    }

    private void ColorUtils() {
        Drawable drawable = this.ColorUtilsCompanion;
        if (drawable != null) {
            if (this.IsEnabledMessage || this.ColorUtils) {
                Drawable drawableWakelockPlusApi = DrawableCompat.WakelockPlusApi(drawable.mutate());
                this.ColorUtilsCompanion = drawableWakelockPlusApi;
                if (this.IsEnabledMessage) {
                    DrawableCompat.ColorUtils(drawableWakelockPlusApi, this.IsEnabledMessageCompanion);
                }
                if (this.ColorUtils) {
                    DrawableCompat.FlutterError(this.ColorUtilsCompanion, this.FlutterError);
                }
                if (this.ColorUtilsCompanion.isStateful()) {
                    this.ColorUtilsCompanion.setState(this.WakelockPlusApiCompanion.getDrawableState());
                }
            }
        }
    }

    void FlutterError() {
        Drawable drawable = this.ColorUtilsCompanion;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void IsEnabledMessage() {
        Drawable drawable = this.ColorUtilsCompanion;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.WakelockPlusApiCompanion.getDrawableState())) {
            this.WakelockPlusApiCompanion.invalidateDrawable(drawable);
        }
    }

    void ColorUtils(Canvas canvas) {
        if (this.ColorUtilsCompanion != null) {
            int max = this.WakelockPlusApiCompanion.getMax();
            if (max > 1) {
                int intrinsicWidth = this.ColorUtilsCompanion.getIntrinsicWidth();
                int intrinsicHeight = this.ColorUtilsCompanion.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.ColorUtilsCompanion.setBounds(-i, -i2, i, i2);
                float width = ((this.WakelockPlusApiCompanion.getWidth() - this.WakelockPlusApiCompanion.getPaddingLeft()) - this.WakelockPlusApiCompanion.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.WakelockPlusApiCompanion.getPaddingLeft(), this.WakelockPlusApiCompanion.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.ColorUtilsCompanion.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
