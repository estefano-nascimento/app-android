package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CheckedTextViewCompat;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatCheckedTextViewHelper {
    private boolean ColorUtils;
    private final CheckedTextView WakelockPlusApi;
    private ColorStateList FlutterError = null;
    private PorterDuff.Mode IsEnabledMessage = null;
    private boolean ColorUtilsCompanion = false;
    private boolean IsEnabledMessageCompanion = false;

    AppCompatCheckedTextViewHelper(CheckedTextView checkedTextView) {
        this.WakelockPlusApi = checkedTextView;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049 A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:3:0x001d, B:5:0x0027, B:7:0x0031, B:14:0x0060, B:16:0x006a, B:17:0x0075, B:19:0x007f, B:9:0x003f, B:11:0x0049, B:13:0x0053), top: B:26:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #0 {all -> 0x0098, blocks: (B:3:0x001d, B:5:0x0027, B:7:0x0031, B:14:0x0060, B:16:0x006a, B:17:0x0075, B:19:0x007f, B:9:0x003f, B:11:0x0049, B:13:0x0053), top: B:26:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void IsEnabledMessageCompanion(android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.CheckedTextView r0 = r10.WakelockPlusApi
            android.content.Context r0 = r0.getContext()
            int[] r1 = androidx.appcompat.R.styleable.MediaBrowserCompatMediaItem1
            r2 = 0
            androidx.appcompat.widget.TintTypedArray r0 = androidx.appcompat.widget.TintTypedArray.ColorUtils(r0, r11, r1, r12, r2)
            android.widget.CheckedTextView r3 = r10.WakelockPlusApi
            android.content.Context r4 = r3.getContext()
            int[] r5 = androidx.appcompat.R.styleable.MediaBrowserCompatMediaItem1
            android.content.res.TypedArray r7 = r0.ColorUtilsCompanion
            r9 = 0
            r6 = r11
            r8 = r12
            androidx.core.view.ViewCompat.IsEnabledMessage(r3, r4, r5, r6, r7, r8, r9)
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSearchResultReceiver     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L3f
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSearchResultReceiver     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            int r11 = r12.getResourceId(r11, r2)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L3f
            android.widget.CheckedTextView r12 = r10.WakelockPlusApi     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            android.content.Context r1 = r12.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            android.graphics.drawable.Drawable r11 = androidx.appcompat.content.res.AppCompatResources.ColorUtilsCompanion(r1, r11)     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            r12.setCheckMarkDrawable(r11)     // Catch: android.content.res.Resources.NotFoundException -> L3f java.lang.Throwable -> L98
            goto L60
        L3f:
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscription     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L60
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSubscription     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            int r11 = r12.getResourceId(r11, r2)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L60
            android.widget.CheckedTextView r12 = r10.WakelockPlusApi     // Catch: java.lang.Throwable -> L98
            android.content.Context r1 = r12.getContext()     // Catch: java.lang.Throwable -> L98
            android.graphics.drawable.Drawable r11 = androidx.appcompat.content.res.AppCompatResources.ColorUtilsCompanion(r1, r11)     // Catch: java.lang.Throwable -> L98
            r12.setCheckMarkDrawable(r11)     // Catch: java.lang.Throwable -> L98
        L60:
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatSearchCallback     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L75
            android.widget.CheckedTextView r11 = r10.WakelockPlusApi     // Catch: java.lang.Throwable -> L98
            int r12 = androidx.appcompat.R.styleable.MediaBrowserCompatSearchCallback     // Catch: java.lang.Throwable -> L98
            android.content.res.ColorStateList r12 = r0.ColorUtils(r12)     // Catch: java.lang.Throwable -> L98
            androidx.core.widget.CheckedTextViewCompat.ColorUtilsCompanion(r11, r12)     // Catch: java.lang.Throwable -> L98
        L75:
            int r11 = androidx.appcompat.R.styleable.MediaBrowserCompatServiceBinderWrapper     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r12 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            boolean r11 = r12.hasValue(r11)     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto L92
            android.widget.CheckedTextView r11 = r10.WakelockPlusApi     // Catch: java.lang.Throwable -> L98
            int r12 = androidx.appcompat.R.styleable.MediaBrowserCompatServiceBinderWrapper     // Catch: java.lang.Throwable -> L98
            android.content.res.TypedArray r1 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L98
            r2 = -1
            int r12 = r1.getInt(r12, r2)     // Catch: java.lang.Throwable -> L98
            r1 = 0
            android.graphics.PorterDuff$Mode r12 = androidx.appcompat.widget.DrawableUtils.FlutterError(r12, r1)     // Catch: java.lang.Throwable -> L98
            androidx.core.widget.CheckedTextViewCompat.ColorUtils(r11, r12)     // Catch: java.lang.Throwable -> L98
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCheckedTextViewHelper.IsEnabledMessageCompanion(android.util.AttributeSet, int):void");
    }

    void ColorUtilsCompanion(ColorStateList colorStateList) {
        this.FlutterError = colorStateList;
        this.ColorUtilsCompanion = true;
        IsEnabledMessageCompanion();
    }

    void ColorUtilsCompanion(PorterDuff.Mode mode) {
        this.IsEnabledMessage = mode;
        this.IsEnabledMessageCompanion = true;
        IsEnabledMessageCompanion();
    }

    void ColorUtils() {
        if (this.ColorUtils) {
            this.ColorUtils = false;
        } else {
            this.ColorUtils = true;
            IsEnabledMessageCompanion();
        }
    }

    void IsEnabledMessageCompanion() {
        Drawable drawableFlutterError = CheckedTextViewCompat.FlutterError(this.WakelockPlusApi);
        if (drawableFlutterError != null) {
            if (this.ColorUtilsCompanion || this.IsEnabledMessageCompanion) {
                Drawable drawableMutate = DrawableCompat.WakelockPlusApi(drawableFlutterError).mutate();
                if (this.ColorUtilsCompanion) {
                    DrawableCompat.ColorUtils(drawableMutate, this.FlutterError);
                }
                if (this.IsEnabledMessageCompanion) {
                    DrawableCompat.FlutterError(drawableMutate, this.IsEnabledMessage);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.WakelockPlusApi.getDrawableState());
                }
                this.WakelockPlusApi.setCheckMarkDrawable(drawableMutate);
            }
        }
    }
}
