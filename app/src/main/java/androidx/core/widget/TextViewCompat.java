package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewCompat {

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AutoSizeTextType {
    }

    private TextViewCompat() {
    }

    public static void FlutterError(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public static int FlutterError(TextView textView) {
        return textView.getMaxLines();
    }

    public static void FlutterError(TextView textView, int i) {
        textView.setTextAppearance(i);
    }

    public static Drawable[] ColorUtilsCompanion(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ColorUtils(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 27) {
            Api26Impl.ColorUtilsCompanion(textView, i);
        } else if (textView instanceof AutoSizeableTextView) {
            ((AutoSizeableTextView) textView).setAutoSizeTextTypeWithDefaults(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ColorUtilsCompanion(TextView textView, int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 27) {
            Api26Impl.ColorUtils(textView, i, i2, i3, i4);
        } else if (textView instanceof AutoSizeableTextView) {
            ((AutoSizeableTextView) textView).setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }
    }

    public static ActionMode.Callback ColorUtils(TextView textView, ActionMode.Callback callback) {
        return (Build.VERSION.SDK_INT < 26 || Build.VERSION.SDK_INT > 27 || (callback instanceof OreoCallback) || callback == null) ? callback : new OreoCallback(callback, textView);
    }

    public static ActionMode.Callback ColorUtilsCompanion(ActionMode.Callback callback) {
        return (!(callback instanceof OreoCallback) || Build.VERSION.SDK_INT < 26) ? callback : ((OreoCallback) callback).IsEnabledMessage();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class OreoCallback implements ActionMode.Callback {
        private final ActionMode.Callback ColorUtils;
        private Method ColorUtilsCompanion;
        private Class<?> FlutterError;
        private boolean IsEnabledMessage;
        private boolean IsEnabledMessageCompanion = false;
        private final TextView Messages_gKt;

        OreoCallback(ActionMode.Callback callback, TextView textView) {
            this.ColorUtils = callback;
            this.Messages_gKt = textView;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.ColorUtils.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            ColorUtils(menu);
            return this.ColorUtils.onPrepareActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.ColorUtils.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.ColorUtils.onDestroyActionMode(actionMode);
        }

        private void ColorUtils(Menu menu) {
            Context context = this.Messages_gKt.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (!this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = true;
                try {
                    Class<?> cls = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.FlutterError = cls;
                    this.ColorUtilsCompanion = cls.getDeclaredMethod("removeItemAt", Integer.TYPE);
                    this.IsEnabledMessage = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.FlutterError = null;
                    this.ColorUtilsCompanion = null;
                    this.IsEnabledMessage = false;
                }
            }
            try {
                Method declaredMethod = (this.IsEnabledMessage && this.FlutterError.isInstance(menu)) ? this.ColorUtilsCompanion : menu.getClass().getDeclaredMethod("removeItemAt", Integer.TYPE);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> listIsEnabledMessage = IsEnabledMessage(context, packageManager);
                for (int i = 0; i < listIsEnabledMessage.size(); i++) {
                    ResolveInfo resolveInfo = listIsEnabledMessage.get(i);
                    menu.add(0, 0, i + 100, resolveInfo.loadLabel(packageManager)).setIntent(ColorUtilsCompanion(resolveInfo, this.Messages_gKt)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        private List<ResolveInfo> IsEnabledMessage(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (!(context instanceof Activity)) {
                return arrayList;
            }
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(ColorUtilsCompanion(), 0)) {
                if (FlutterError(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
            return arrayList;
        }

        private boolean FlutterError(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            if (resolveInfo.activityInfo.exported) {
                return resolveInfo.activityInfo.permission == null || context.checkSelfPermission(resolveInfo.activityInfo.permission) == 0;
            }
            return false;
        }

        private Intent ColorUtilsCompanion(ResolveInfo resolveInfo, TextView textView) {
            return ColorUtilsCompanion().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !IsEnabledMessageCompanion(textView)).setClassName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
        }

        private boolean IsEnabledMessageCompanion(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        private Intent ColorUtilsCompanion() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        ActionMode.Callback IsEnabledMessage() {
            return this.ColorUtils;
        }
    }

    public static void ColorUtilsCompanion(TextView textView, int i) {
        int i2;
        Preconditions.FlutterError(i);
        if (Build.VERSION.SDK_INT >= 28) {
            Api28Impl.FlutterError(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i2 = fontMetricsInt.top;
        } else {
            i2 = fontMetricsInt.ascent;
        }
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void IsEnabledMessage(TextView textView, int i) {
        int i2;
        Preconditions.FlutterError(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i2 = fontMetricsInt.bottom;
        } else {
            i2 = fontMetricsInt.descent;
        }
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static int IsEnabledMessageCompanion(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static int IsEnabledMessage(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    public static void IsEnabledMessageCompanion(TextView textView, int i) {
        Preconditions.FlutterError(i);
        if (i != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i - r0, 1.0f);
        }
    }

    public static void IsEnabledMessageCompanion(TextView textView, int i, float f) {
        if (Build.VERSION.SDK_INT >= 34) {
            Api34Impl.IsEnabledMessage(textView, i, f);
        } else {
            IsEnabledMessageCompanion(textView, Math.round(TypedValue.applyDimension(i, f, textView.getResources().getDisplayMetrics())));
        }
    }

    public static PrecomputedTextCompat.Params ColorUtils(TextView textView) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new PrecomputedTextCompat.Params(Api28Impl.kw_(textView));
        }
        PrecomputedTextCompat.Params.Builder builder = new PrecomputedTextCompat.Params.Builder(new TextPaint(textView.getPaint()));
        builder.ColorUtilsCompanion(Api23Impl.FlutterError(textView));
        builder.IsEnabledMessage(Api23Impl.ColorUtilsCompanion(textView));
        builder.ColorUtils(ToggleMessage(textView));
        return builder.IsEnabledMessageCompanion();
    }

    public static void IsEnabledMessageCompanion(TextView textView, PrecomputedTextCompat.Params params) {
        textView.setTextDirection(ColorUtilsCompanion(params.IsEnabledMessage()));
        textView.getPaint().set(params.FlutterError());
        Api23Impl.ColorUtils(textView, params.IsEnabledMessageCompanion());
        Api23Impl.IsEnabledMessage(textView, params.ColorUtilsCompanion());
    }

    public static void FlutterError(TextView textView, PrecomputedTextCompat precomputedTextCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setText(Api28Impl.ku_(precomputedTextCompat.iJ_()));
        } else {
            if (!ColorUtils(textView).ColorUtilsCompanion(precomputedTextCompat.IsEnabledMessageCompanion())) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
            textView.setText(precomputedTextCompat);
        }
    }

    private static TextDirectionHeuristic ToggleMessage(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(Api28Impl.kv_(Api24Impl.kt_(textView.getTextLocale()))[0].codePointAt(0));
            if (directionality == 1 || directionality == 2) {
                return TextDirectionHeuristics.RTL;
            }
            return TextDirectionHeuristics.LTR;
        }
        boolean z = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            default:
                if (!z) {
                }
                break;
        }
        return TextDirectionHeuristics.LTR;
    }

    private static int ColorUtilsCompanion(TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 6;
        }
        return textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL ? 7 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ColorUtilsCompanion(TextView textView, ColorStateList colorStateList) {
        Preconditions.IsEnabledMessage(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            Api23Impl.ColorUtilsCompanion(textView, colorStateList);
        } else if (textView instanceof TintableCompoundDrawablesView) {
            ((TintableCompoundDrawablesView) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ColorUtils(TextView textView, PorterDuff.Mode mode) {
        Preconditions.IsEnabledMessage(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            Api23Impl.ColorUtilsCompanion(textView, mode);
        } else if (textView instanceof TintableCompoundDrawablesView) {
            ((TintableCompoundDrawablesView) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api26Impl {
        private Api26Impl() {
        }

        static void ColorUtilsCompanion(TextView textView, int i) {
            textView.setAutoSizeTextTypeWithDefaults(i);
        }

        static void ColorUtils(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api28Impl {
        static CharSequence ku_(PrecomputedText precomputedText) {
            return precomputedText;
        }

        private Api28Impl() {
        }

        static void FlutterError(TextView textView, int i) {
            textView.setFirstBaselineToTopHeight(i);
        }

        static PrecomputedText.Params kw_(TextView textView) {
            return textView.getTextMetricsParams();
        }

        static String[] kv_(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api23Impl {
        private Api23Impl() {
        }

        static int FlutterError(TextView textView) {
            return textView.getBreakStrategy();
        }

        static void ColorUtils(TextView textView, int i) {
            textView.setBreakStrategy(i);
        }

        static int ColorUtilsCompanion(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        static void IsEnabledMessage(TextView textView, int i) {
            textView.setHyphenationFrequency(i);
        }

        static void ColorUtilsCompanion(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        static void ColorUtilsCompanion(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api24Impl {
        private Api24Impl() {
        }

        static DecimalFormatSymbols kt_(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api34Impl {
        private Api34Impl() {
        }

        public static void IsEnabledMessage(TextView textView, int i, float f) {
            textView.setLineHeight(i, f);
        }
    }
}
