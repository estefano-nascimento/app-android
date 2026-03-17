package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatTextHelper {
    private final TextView ArtificialStackFrames;
    private TintInfo ColorUtils;
    private final AppCompatTextViewAutoSizeHelper ColorUtilsCompanion;
    private TintInfo FlutterError;
    private boolean IsEnabledMessage;
    private TintInfo IsEnabledMessageCompanion;
    private Typeface Messages_gKt;
    private TintInfo ToggleMessage;
    private TintInfo ToggleMessageCompanion;
    private TintInfo WakelockPlusApi;
    private TintInfo WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;

    AppCompatTextHelper(TextView textView) {
        this.ArtificialStackFrames = textView;
        this.ColorUtilsCompanion = new AppCompatTextViewAutoSizeHelper(textView);
    }

    /* JADX WARN: Removed duplicated region for block: B:309:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:422:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void IsEnabledMessage(android.util.AttributeSet r18, int r19) {
        /*
            Method dump skipped, instruction units count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextHelper.IsEnabledMessage(android.util.AttributeSet, int):void");
    }

    private void ColorUtilsCompanion(Context context, TintTypedArray tintTypedArray) {
        int i;
        String string;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = tintTypedArray.ColorUtilsCompanion.getInt(R.styleable.r8lambda2cjYUgBL_h3GYXosVpuLYmdKjEI, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        if (Build.VERSION.SDK_INT >= 28) {
            int i2 = tintTypedArray.ColorUtilsCompanion.getInt(R.styleable.BackEventCompatSwipeEdge, -1);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
            if (i2 != -1) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 &= 2;
            }
        }
        if (!tintTypedArray.ColorUtilsCompanion.hasValue(R.styleable.BackEventCompatCompanion)) {
            if (!tintTypedArray.ColorUtilsCompanion.hasValue(R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0)) {
                if (tintTypedArray.ColorUtilsCompanion.hasValue(R.styleable.ComponentActivity)) {
                    this.IsEnabledMessage = false;
                    int i3 = tintTypedArray.ColorUtilsCompanion.getInt(R.styleable.ComponentActivity, 1);
                    if (i3 == 1) {
                        this.Messages_gKt = Typeface.SANS_SERIF;
                        return;
                    } else if (i3 == 2) {
                        this.Messages_gKt = Typeface.SERIF;
                        return;
                    } else {
                        if (i3 == 3) {
                            this.Messages_gKt = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
        Typeface typefaceFlutterError = null;
        this.Messages_gKt = null;
        if (tintTypedArray.ColorUtilsCompanion.hasValue(R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0)) {
            i = R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0;
        } else {
            i = R.styleable.BackEventCompatCompanion;
        }
        int i4 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (!context.isRestricted()) {
            AnonymousClass1 anonymousClass1 = new ResourcesCompat.FontCallback() { // from class: androidx.appcompat.widget.AppCompatTextHelper.1
                final /* synthetic */ int ColorUtils;
                final /* synthetic */ int FlutterError;
                final /* synthetic */ WeakReference IsEnabledMessageCompanion;

                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                /* JADX INFO: renamed from: onFontRetrievalFailed */
                public void m9xb24343b7(int i6) {
                }

                AnonymousClass1(int i42, int i52, WeakReference weakReference) {
                    i = i42;
                    i = i52;
                    weakReference = weakReference;
                }

                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                /* JADX INFO: renamed from: onFontRetrieved */
                public void m10x46c88379(Typeface typeface) {
                    int i6;
                    if (Build.VERSION.SDK_INT >= 28 && (i6 = i) != -1) {
                        typeface = Api28Impl.IsEnabledMessage(typeface, i6, (i & 2) != 0);
                    }
                    AppCompatTextHelper.this.IsEnabledMessageCompanion(weakReference, typeface);
                }
            };
            try {
                int i6 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int resourceId = tintTypedArray.ColorUtilsCompanion.getResourceId(i, 0);
                if (resourceId != 0) {
                    if (tintTypedArray.IsEnabledMessage == null) {
                        tintTypedArray.IsEnabledMessage = new TypedValue();
                    }
                    typefaceFlutterError = ResourcesCompat.FlutterError(tintTypedArray.FlutterError, resourceId, tintTypedArray.IsEnabledMessage, i6, anonymousClass1);
                }
                if (typefaceFlutterError != null) {
                    if (Build.VERSION.SDK_INT < 28 || this.WakelockPlusApiCompanionExternalSyntheticLambda0 == -1) {
                        this.Messages_gKt = typefaceFlutterError;
                    } else {
                        this.Messages_gKt = Api28Impl.IsEnabledMessage(Typeface.create(typefaceFlutterError, 0), this.WakelockPlusApiCompanionExternalSyntheticLambda0, (this.WakelockPlusApiCompanionExternalSyntheticLambda1 & 2) != 0);
                    }
                }
                this.IsEnabledMessage = this.Messages_gKt == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.Messages_gKt != null || (string = tintTypedArray.ColorUtilsCompanion.getString(i)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && this.WakelockPlusApiCompanionExternalSyntheticLambda0 != -1) {
            this.Messages_gKt = Api28Impl.IsEnabledMessage(Typeface.create(string, 0), this.WakelockPlusApiCompanionExternalSyntheticLambda0, (this.WakelockPlusApiCompanionExternalSyntheticLambda1 & 2) != 0);
        } else {
            this.Messages_gKt = Typeface.create(string, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatTextHelper$1 */
    class AnonymousClass1 extends ResourcesCompat.FontCallback {
        final /* synthetic */ int ColorUtils;
        final /* synthetic */ int FlutterError;
        final /* synthetic */ WeakReference IsEnabledMessageCompanion;

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        /* JADX INFO: renamed from: onFontRetrievalFailed */
        public void m9xb24343b7(int i6) {
        }

        AnonymousClass1(int i42, int i52, WeakReference weakReference) {
            i = i42;
            i = i52;
            weakReference = weakReference;
        }

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        /* JADX INFO: renamed from: onFontRetrieved */
        public void m10x46c88379(Typeface typeface) {
            int i6;
            if (Build.VERSION.SDK_INT >= 28 && (i6 = i) != -1) {
                typeface = Api28Impl.IsEnabledMessage(typeface, i6, (i & 2) != 0);
            }
            AppCompatTextHelper.this.IsEnabledMessageCompanion(weakReference, typeface);
        }
    }

    void IsEnabledMessageCompanion(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.IsEnabledMessage) {
            this.Messages_gKt = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new Runnable() { // from class: androidx.appcompat.widget.AppCompatTextHelper.2
                        final /* synthetic */ int ColorUtilsCompanion;
                        final /* synthetic */ Typeface FlutterError;
                        final /* synthetic */ TextView IsEnabledMessage;

                        AnonymousClass2(TextView textView2, Typeface typeface2, int i) {
                            textView = textView2;
                            typeface = typeface2;
                            i = i;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            textView.setTypeface(typeface, i);
                        }
                    });
                } else {
                    textView2.setTypeface(typeface2, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatTextHelper$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ int ColorUtilsCompanion;
        final /* synthetic */ Typeface FlutterError;
        final /* synthetic */ TextView IsEnabledMessage;

        AnonymousClass2(TextView textView2, Typeface typeface2, int i) {
            textView = textView2;
            typeface = typeface2;
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            textView.setTypeface(typeface, i);
        }
    }

    void IsEnabledMessage(Context context, int i) {
        TintTypedArray tintTypedArrayIsEnabledMessage = TintTypedArray.IsEnabledMessage(context, i, R.styleable.Api34Impl);
        if (tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.hasValue(R.styleable.Cancellable)) {
            IsEnabledMessage(tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.getBoolean(R.styleable.Cancellable, false));
        }
        if (tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.hasValue(R.styleable.Api26Impl)) {
            if (tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.getDimensionPixelSize(R.styleable.Api26Impl, -1) == 0) {
                this.ArtificialStackFrames.setTextSize(0, 0.0f);
            }
        }
        ColorUtilsCompanion(context, tintTypedArrayIsEnabledMessage);
        if (Build.VERSION.SDK_INT >= 26) {
            if (tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.hasValue(R.styleable.r8lambda7aKmqYuIF_m7fi95T1aOJxSNE)) {
                String string = tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.getString(R.styleable.r8lambda7aKmqYuIF_m7fi95T1aOJxSNE);
                if (string != null) {
                    Api26Impl.IsEnabledMessage(this.ArtificialStackFrames, string);
                }
            }
        }
        tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.recycle();
        Typeface typeface = this.Messages_gKt;
        if (typeface != null) {
            this.ArtificialStackFrames.setTypeface(typeface, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    void IsEnabledMessage(boolean z) {
        this.ArtificialStackFrames.setAllCaps(z);
    }

    void WakelockPlusApiCodec() {
        IsEnabledMessage();
    }

    void IsEnabledMessage() {
        if (this.IsEnabledMessageCompanion != null || this.ToggleMessage != null || this.WakelockPlusApi != null || this.ColorUtils != null) {
            Drawable[] compoundDrawables = this.ArtificialStackFrames.getCompoundDrawables();
            IsEnabledMessageCompanion(compoundDrawables[0], this.IsEnabledMessageCompanion);
            IsEnabledMessageCompanion(compoundDrawables[1], this.ToggleMessage);
            IsEnabledMessageCompanion(compoundDrawables[2], this.WakelockPlusApi);
            IsEnabledMessageCompanion(compoundDrawables[3], this.ColorUtils);
        }
        if (this.WakelockPlusApiCompanion == null && this.FlutterError == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.ArtificialStackFrames.getCompoundDrawablesRelative();
        IsEnabledMessageCompanion(compoundDrawablesRelative[0], this.WakelockPlusApiCompanion);
        IsEnabledMessageCompanion(compoundDrawablesRelative[2], this.FlutterError);
    }

    private void IsEnabledMessageCompanion(Drawable drawable, TintInfo tintInfo) {
        if (drawable == null || tintInfo == null) {
            return;
        }
        AppCompatDrawableManager.ColorUtils(drawable, tintInfo, this.ArtificialStackFrames.getDrawableState());
    }

    private static TintInfo IsEnabledMessage(Context context, AppCompatDrawableManager appCompatDrawableManager, int i) {
        ColorStateList colorStateListColorUtils = appCompatDrawableManager.ColorUtils(context, i);
        if (colorStateListColorUtils == null) {
            return null;
        }
        TintInfo tintInfo = new TintInfo();
        tintInfo.ColorUtils = true;
        tintInfo.IsEnabledMessage = colorStateListColorUtils;
        return tintInfo;
    }

    void ColorUtilsCompanion(boolean z, int i, int i2, int i3, int i4) {
        if (ViewUtils.ColorUtilsCompanion) {
            return;
        }
        ColorUtilsCompanion();
    }

    void IsEnabledMessageCompanion(int i, float f) {
        if (ViewUtils.ColorUtilsCompanion || WakelockPlusApi()) {
            return;
        }
        FlutterError(i, f);
    }

    void ColorUtilsCompanion() {
        this.ColorUtilsCompanion.FlutterError();
    }

    boolean WakelockPlusApi() {
        return this.ColorUtilsCompanion.WakelockPlusApi();
    }

    private void FlutterError(int i, float f) {
        this.ColorUtilsCompanion.FlutterError(i, f);
    }

    void IsEnabledMessage(int i) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(i);
    }

    void IsEnabledMessageCompanion(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(i, i2, i3, i4);
    }

    void FlutterError(int[] iArr, int i) throws IllegalArgumentException {
        this.ColorUtilsCompanion.ColorUtils(iArr, i);
    }

    int WakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion.Messages_gKt();
    }

    int IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    int ColorUtils() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }

    int FlutterError() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    int[] ToggleMessage() {
        return this.ColorUtilsCompanion.ColorUtils();
    }

    ColorStateList Messages_gKt() {
        TintInfo tintInfo = this.ToggleMessageCompanion;
        if (tintInfo != null) {
            return tintInfo.IsEnabledMessage;
        }
        return null;
    }

    void IsEnabledMessage(ColorStateList colorStateList) {
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = new TintInfo();
        }
        this.ToggleMessageCompanion.IsEnabledMessage = colorStateList;
        this.ToggleMessageCompanion.ColorUtils = colorStateList != null;
        WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    PorterDuff.Mode ToggleMessageCompanion() {
        TintInfo tintInfo = this.ToggleMessageCompanion;
        if (tintInfo != null) {
            return tintInfo.ColorUtilsCompanion;
        }
        return null;
    }

    void ColorUtilsCompanion(PorterDuff.Mode mode) {
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = new TintInfo();
        }
        this.ToggleMessageCompanion.ColorUtilsCompanion = mode;
        this.ToggleMessageCompanion.FlutterError = mode != null;
        WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    private void ColorUtils(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.ArtificialStackFrames.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.ArtificialStackFrames;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.ArtificialStackFrames.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.ArtificialStackFrames.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.ArtificialStackFrames.getCompoundDrawables();
        TextView textView2 = this.ArtificialStackFrames;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    void IsEnabledMessage(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        EditorInfoCompat.ColorUtils(editorInfo, textView.getText());
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static boolean IsEnabledMessage(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }

        static int IsEnabledMessageCompanion(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void ColorUtilsCompanion(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        static void IsEnabledMessage(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static void bS_(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }

        static LocaleList bR_(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static Locale FlutterError(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static Typeface IsEnabledMessage(Typeface typeface, int i, boolean z) {
            return Typeface.create(typeface, i, z);
        }
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        TintInfo tintInfo = this.ToggleMessageCompanion;
        this.IsEnabledMessageCompanion = tintInfo;
        this.ToggleMessage = tintInfo;
        this.WakelockPlusApi = tintInfo;
        this.ColorUtils = tintInfo;
        this.WakelockPlusApiCompanion = tintInfo;
        this.FlutterError = tintInfo;
    }
}
