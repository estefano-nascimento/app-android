package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes6.dex */
class UnprecomputeTextOnModificationSpannable implements Spannable {
    Spannable ColorUtils;
    private boolean IsEnabledMessageCompanion = false;

    UnprecomputeTextOnModificationSpannable(Spannable spannable) {
        this.ColorUtils = spannable;
    }

    UnprecomputeTextOnModificationSpannable(CharSequence charSequence) {
        this.ColorUtils = new SpannableString(charSequence);
    }

    private void FlutterError() {
        Spannable spannable = this.ColorUtils;
        if (!this.IsEnabledMessageCompanion) {
            if ((Build.VERSION.SDK_INT < 28 ? new PrecomputedTextDetector() : new PrecomputedTextDetector_28()).IsEnabledMessageCompanion(spannable)) {
                this.ColorUtils = new SpannableString(spannable);
            }
        }
        this.IsEnabledMessageCompanion = true;
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        FlutterError();
        this.ColorUtils.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        FlutterError();
        this.ColorUtils.removeSpan(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return (T[]) this.ColorUtils.getSpans(i, i2, cls);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.ColorUtils.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.ColorUtils.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.ColorUtils.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.ColorUtils.nextSpanTransition(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.ColorUtils.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.ColorUtils.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.ColorUtils.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.ColorUtils.toString();
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return CharSequenceHelper_API24.kx_(this.ColorUtils);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return CharSequenceHelper_API24.ky_(this.ColorUtils);
    }

    static class CharSequenceHelper_API24 {
        private CharSequenceHelper_API24() {
        }

        static IntStream ky_(CharSequence charSequence) {
            return charSequence.codePoints();
        }

        static IntStream kx_(CharSequence charSequence) {
            return charSequence.chars();
        }
    }

    static class PrecomputedTextDetector {
        PrecomputedTextDetector() {
        }

        boolean IsEnabledMessageCompanion(CharSequence charSequence) {
            return charSequence instanceof PrecomputedTextCompat;
        }
    }

    static class PrecomputedTextDetector_28 extends PrecomputedTextDetector {
        PrecomputedTextDetector_28() {
        }

        @Override // androidx.emoji2.text.UnprecomputeTextOnModificationSpannable.PrecomputedTextDetector
        final boolean IsEnabledMessageCompanion(CharSequence charSequence) {
            return HalfKt$$ExternalSyntheticApiModelOutline0.ToggleMessage(charSequence) || (charSequence instanceof PrecomputedTextCompat);
        }
    }
}
