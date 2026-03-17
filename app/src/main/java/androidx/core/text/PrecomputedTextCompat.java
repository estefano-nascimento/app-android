package androidx.core.text;

import android.os.Build;
import android.os.Trace;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class PrecomputedTextCompat implements Spannable {
    private static final Object FlutterError = new Object();
    private final int[] ColorUtils;
    private final Params ColorUtilsCompanion;
    private final PrecomputedText IsEnabledMessage;
    private final Spannable IsEnabledMessageCompanion;

    public static final class Params {
        private final TextDirectionHeuristic ColorUtils;
        final PrecomputedText.Params ColorUtilsCompanion;
        private final TextPaint FlutterError;
        private final int IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        public static class Builder {
            private final TextPaint FlutterError;
            private int ColorUtils = 1;
            private int IsEnabledMessage = 1;
            private TextDirectionHeuristic IsEnabledMessageCompanion = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public Builder(TextPaint textPaint) {
                this.FlutterError = textPaint;
            }

            public Params IsEnabledMessageCompanion() {
                return new Params(this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage);
            }

            public Builder ColorUtils(TextDirectionHeuristic textDirectionHeuristic) {
                this.IsEnabledMessageCompanion = textDirectionHeuristic;
                return this;
            }

            public Builder IsEnabledMessage(int i) {
                this.IsEnabledMessage = i;
                return this;
            }

            public Builder ColorUtilsCompanion(int i) {
                this.ColorUtils = i;
                return this;
            }
        }

        Params(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.ColorUtilsCompanion = Build.VERSION.SDK_INT >= 29 ? HalfKt$$ExternalSyntheticApiModelOutline0.jc_(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build() : null;
            this.FlutterError = textPaint;
            this.ColorUtils = textDirectionHeuristic;
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = i2;
        }

        public Params(PrecomputedText.Params params) {
            this.FlutterError = params.getTextPaint();
            this.ColorUtils = params.getTextDirection();
            this.IsEnabledMessage = params.getBreakStrategy();
            this.IsEnabledMessageCompanion = params.getHyphenationFrequency();
            this.ColorUtilsCompanion = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        public final boolean ColorUtilsCompanion(Params params) {
            if (this.IsEnabledMessage != params.IsEnabledMessageCompanion() || this.IsEnabledMessageCompanion != params.ColorUtilsCompanion() || this.FlutterError.getTextSize() != params.FlutterError().getTextSize() || this.FlutterError.getTextScaleX() != params.FlutterError().getTextScaleX() || this.FlutterError.getTextSkewX() != params.FlutterError().getTextSkewX() || this.FlutterError.getLetterSpacing() != params.FlutterError().getLetterSpacing() || !TextUtils.equals(this.FlutterError.getFontFeatureSettings(), params.FlutterError().getFontFeatureSettings()) || this.FlutterError.getFlags() != params.FlutterError().getFlags()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 24) {
                if (!this.FlutterError.getTextLocale().equals(params.FlutterError().getTextLocale())) {
                    return false;
                }
            } else if (!this.FlutterError.getTextLocales().equals(params.FlutterError().getTextLocales())) {
                return false;
            }
            return this.FlutterError.getTypeface() == null ? params.FlutterError().getTypeface() == null : this.FlutterError.getTypeface().equals(params.FlutterError().getTypeface());
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return ColorUtilsCompanion(params) && this.ColorUtils == params.IsEnabledMessage();
        }

        public final int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return ObjectsCompat.IsEnabledMessage(Float.valueOf(this.FlutterError.getTextSize()), Float.valueOf(this.FlutterError.getTextScaleX()), Float.valueOf(this.FlutterError.getTextSkewX()), Float.valueOf(this.FlutterError.getLetterSpacing()), Integer.valueOf(this.FlutterError.getFlags()), this.FlutterError.getTextLocales(), this.FlutterError.getTypeface(), Boolean.valueOf(this.FlutterError.isElegantTextHeight()), this.ColorUtils, Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(this.IsEnabledMessageCompanion));
            }
            return ObjectsCompat.IsEnabledMessage(Float.valueOf(this.FlutterError.getTextSize()), Float.valueOf(this.FlutterError.getTextScaleX()), Float.valueOf(this.FlutterError.getTextSkewX()), Float.valueOf(this.FlutterError.getLetterSpacing()), Integer.valueOf(this.FlutterError.getFlags()), this.FlutterError.getTextLocale(), this.FlutterError.getTypeface(), Boolean.valueOf(this.FlutterError.isElegantTextHeight()), this.ColorUtils, Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(this.IsEnabledMessageCompanion));
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("{");
            StringBuilder sb2 = new StringBuilder("textSize=");
            sb2.append(this.FlutterError.getTextSize());
            sb.append(sb2.toString());
            StringBuilder sb3 = new StringBuilder(", textScaleX=");
            sb3.append(this.FlutterError.getTextScaleX());
            sb.append(sb3.toString());
            StringBuilder sb4 = new StringBuilder(", textSkewX=");
            sb4.append(this.FlutterError.getTextSkewX());
            sb.append(sb4.toString());
            StringBuilder sb5 = new StringBuilder(", letterSpacing=");
            sb5.append(this.FlutterError.getLetterSpacing());
            sb.append(sb5.toString());
            StringBuilder sb6 = new StringBuilder(", elegantTextHeight=");
            sb6.append(this.FlutterError.isElegantTextHeight());
            sb.append(sb6.toString());
            if (Build.VERSION.SDK_INT >= 24) {
                StringBuilder sb7 = new StringBuilder(", textLocale=");
                sb7.append(this.FlutterError.getTextLocales());
                sb.append(sb7.toString());
            } else {
                StringBuilder sb8 = new StringBuilder(", textLocale=");
                sb8.append(this.FlutterError.getTextLocale());
                sb.append(sb8.toString());
            }
            StringBuilder sb9 = new StringBuilder(", typeface=");
            sb9.append(this.FlutterError.getTypeface());
            sb.append(sb9.toString());
            if (Build.VERSION.SDK_INT >= 26) {
                StringBuilder sb10 = new StringBuilder(", variationSettings=");
                sb10.append(this.FlutterError.getFontVariationSettings());
                sb.append(sb10.toString());
            }
            StringBuilder sb11 = new StringBuilder(", textDir=");
            sb11.append(this.ColorUtils);
            sb.append(sb11.toString());
            StringBuilder sb12 = new StringBuilder(", breakStrategy=");
            sb12.append(this.IsEnabledMessage);
            sb.append(sb12.toString());
            StringBuilder sb13 = new StringBuilder(", hyphenationFrequency=");
            sb13.append(this.IsEnabledMessageCompanion);
            sb.append(sb13.toString());
            sb.append("}");
            return sb.toString();
        }

        public final TextPaint FlutterError() {
            return this.FlutterError;
        }

        public final TextDirectionHeuristic IsEnabledMessage() {
            return this.ColorUtils;
        }

        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final int IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }

    public static PrecomputedTextCompat IsEnabledMessageCompanion(CharSequence charSequence, Params params) {
        Preconditions.IsEnabledMessage(charSequence);
        Preconditions.IsEnabledMessage(params);
        try {
            Trace.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && params.ColorUtilsCompanion != null) {
                return new PrecomputedTextCompat(PrecomputedText.create(charSequence, params.ColorUtilsCompanion), params);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i, length);
                i = iIndexOf < 0 ? length : iIndexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), params.FlutterError(), Integer.MAX_VALUE).setBreakStrategy(params.IsEnabledMessageCompanion()).setHyphenationFrequency(params.ColorUtilsCompanion()).setTextDirection(params.IsEnabledMessage()).build();
            return new PrecomputedTextCompat(charSequence, params, iArr);
        } finally {
            Trace.endSection();
        }
    }

    private PrecomputedTextCompat(CharSequence charSequence, Params params, int[] iArr) {
        this.IsEnabledMessageCompanion = new SpannableString(charSequence);
        this.ColorUtilsCompanion = params;
        this.ColorUtils = iArr;
        this.IsEnabledMessage = null;
    }

    private PrecomputedTextCompat(PrecomputedText precomputedText, Params params) {
        this.IsEnabledMessageCompanion = Api28Impl.iK_(precomputedText);
        this.ColorUtilsCompanion = params;
        this.ColorUtils = null;
        this.IsEnabledMessage = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    public PrecomputedText iJ_() {
        if (HalfKt$$ExternalSyntheticApiModelOutline0.ToggleMessage(this.IsEnabledMessageCompanion)) {
            return HalfKt$$ExternalSyntheticApiModelOutline0.jf_(this.IsEnabledMessageCompanion);
        }
        return null;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class PrecomputedTextFutureTask extends FutureTask<PrecomputedTextCompat> {

        static class PrecomputedTextCallback implements Callable<PrecomputedTextCompat> {
            private Params ColorUtilsCompanion;
            private CharSequence IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public PrecomputedTextCompat call() throws Exception {
                return PrecomputedTextCompat.IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion);
            }
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT < 29) {
            this.IsEnabledMessageCompanion.setSpan(obj, i, i2, i3);
        } else {
            this.IsEnabledMessage.setSpan(obj, i, i2, i3);
        }
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT < 29) {
            this.IsEnabledMessageCompanion.removeSpan(obj);
        } else {
            this.IsEnabledMessage.removeSpan(obj);
        }
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (Build.VERSION.SDK_INT < 29) {
            return (T[]) this.IsEnabledMessageCompanion.getSpans(i, i2, cls);
        }
        return (T[]) this.IsEnabledMessage.getSpans(i, i2, cls);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.IsEnabledMessageCompanion.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.IsEnabledMessageCompanion.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.IsEnabledMessageCompanion.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.IsEnabledMessageCompanion.nextSpanTransition(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.IsEnabledMessageCompanion.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.IsEnabledMessageCompanion.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.IsEnabledMessageCompanion.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.IsEnabledMessageCompanion.toString();
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api28Impl {
        static Spannable iK_(PrecomputedText precomputedText) {
            return precomputedText;
        }

        private Api28Impl() {
        }
    }

    public Params IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
