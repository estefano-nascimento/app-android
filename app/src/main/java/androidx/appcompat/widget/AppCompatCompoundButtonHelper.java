package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatCompoundButtonHelper {
    private boolean ColorUtilsCompanion;
    private final CompoundButton WakelockPlusApiCompanion;
    private ColorStateList FlutterError = null;
    private PorterDuff.Mode IsEnabledMessage = null;
    private boolean IsEnabledMessageCompanion = false;
    private boolean ColorUtils = false;

    AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.WakelockPlusApiCompanion = compoundButton;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003f A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #0 {all -> 0x0098, blocks: (B:33:0x001d, B:35:0x0027, B:37:0x0031, B:44:0x0060, B:46:0x006a, B:47:0x0075, B:49:0x007f, B:39:0x003f, B:41:0x0049, B:43:0x0053), top: B:56:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0049 A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:33:0x001d, B:35:0x0027, B:37:0x0031, B:44:0x0060, B:46:0x006a, B:47:0x0075, B:49:0x007f, B:39:0x003f, B:41:0x0049, B:43:0x0053), top: B:56:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void FlutterError(android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.CompoundButton r0 = r10.WakelockPlusApiCompanion
            android.content.Context r0 = r0.getContext()
            int[] r1 = androidx.appcompat.R.styleable.MediaDescriptionCompat
            r2 = 0
            androidx.appcompat.widget.TintTypedArray r0 = androidx.appcompat.widget.TintTypedArray.ColorUtils(r0, r11, r1, r12, r2)
            android.widget.CompoundButton r3 = r10.WakelockPlusApiCompanion
            android.content.Context r4 = r3.getContext()
            int[] r5 = androidx.appcompat.R.styleable.MediaDescriptionCompat
            android.content.res.TypedArray r7 = r0.ColorUtilsCompanion
            r9 = 0
            r6 = r11
            r8 = r12
            androidx.core.view.ViewCompat.IsEnabledMessage(r3, r4, r5, r6, r7, r8, r9)
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscriptionCallback     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L3f
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscriptionCallback     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            int r11 = r12.getResourceId(r11, r2)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L3f
            android.widget.CompoundButton r12 = r10.WakelockPlusApiCompanion     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            android.content.Context r1 = r12.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            android.graphics.drawable.Drawable r11 = androidx.appcompat.content.res.AppCompatResources.ColorUtilsCompanion(r1, r11)     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            r12.setButtonDrawable(r11)     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            goto L60
        L3f:
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L60
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            int r11 = r12.getResourceId(r11, r2)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L60
            android.widget.CompoundButton r12 = r10.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L98
            android.content.Context r1 = r12.getContext()     // Catch: java.lang.Throwable -> L98
            android.graphics.drawable.Drawable r11 = androidx.appcompat.content.res.AppCompatResources.ColorUtilsCompanion(r1, r11)     // Catch: java.lang.Throwable -> L98
            r12.setButtonDrawable(r11)     // Catch: java.lang.Throwable -> L98
        L60:
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L75
            android.widget.CompoundButton r11 = r10.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L98
            int r12 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26     // Catch: java.lang.Throwable -> L98
            android.content.res.ColorStateList r12 = r0.ColorUtils(r12)     // Catch: java.lang.Throwable -> L98
            androidx.core.widget.CompoundButtonCompat.ColorUtils(r11, r12)     // Catch: java.lang.Throwable -> L98
        L75:
            int r11 = androidx.appcompat.R.styleable.MediaDescriptionCompat1     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L92
            android.widget.CompoundButton r11 = r10.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L98
            int r12 = androidx.appcompat.R.styleable.MediaDescriptionCompat1     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r1 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            r2 = -1
            int r12 = r1.getInt(r12, r2)     // Catch: java.lang.Throwable -> L98
            r1 = 0
            android.graphics.PorterDuff$Mode r12 = androidx.appcompat.widget.DrawableUtils.FlutterError(r12, r1)     // Catch: java.lang.Throwable -> L98
            androidx.core.widget.CompoundButtonCompat.FlutterError(r11, r12)     // Catch: java.lang.Throwable -> L98
        L92:
            android.content.res.TypedArray r11 = r0.ColorUtilsCompanion
            r11.recycle()
            return
        L98:
            r11 = move-exception
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion
            r12.recycle()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCompoundButtonHelper.FlutterError(android.util.AttributeSet, int):void");
    }

    void ColorUtils(ColorStateList colorStateList) {
        this.FlutterError = colorStateList;
        this.IsEnabledMessageCompanion = true;
        IsEnabledMessage();
    }

    void ColorUtils(PorterDuff.Mode mode) {
        this.IsEnabledMessage = mode;
        this.ColorUtils = true;
        IsEnabledMessage();
    }

    void ColorUtils() {
        if (this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = false;
        } else {
            this.ColorUtilsCompanion = true;
            IsEnabledMessage();
        }
    }

    void IsEnabledMessage() {
        Drawable drawableFlutterError = CompoundButtonCompat.FlutterError(this.WakelockPlusApiCompanion);
        if (drawableFlutterError != null) {
            if (this.IsEnabledMessageCompanion || this.ColorUtils) {
                Drawable drawableMutate = DrawableCompat.WakelockPlusApi(drawableFlutterError).mutate();
                if (this.IsEnabledMessageCompanion) {
                    DrawableCompat.ColorUtils(drawableMutate, this.FlutterError);
                }
                if (this.ColorUtils) {
                    DrawableCompat.FlutterError(drawableMutate, this.IsEnabledMessage);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.WakelockPlusApiCompanion.getDrawableState());
                }
                this.WakelockPlusApiCompanion.setButtonDrawable(drawableMutate);
            }
        }
    }

    PorterDuff.Mode FlutterError() {
        return this.IsEnabledMessage;
    }

    ColorStateList ColorUtilsCompanion() {
        return this.FlutterError;
    }
}
