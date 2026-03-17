package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.core.graphics.PaintCompat;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes6.dex */
class DefaultGlyphChecker implements EmojiCompat.GlyphChecker {
    private static final ThreadLocal<StringBuilder> IsEnabledMessage = new ThreadLocal<>();
    private final TextPaint ColorUtilsCompanion;

    DefaultGlyphChecker() {
        TextPaint textPaint = new TextPaint();
        this.ColorUtilsCompanion = textPaint;
        textPaint.setTextSize(10.0f);
    }

    @Override // androidx.emoji2.text.EmojiCompat.GlyphChecker
    public boolean IsEnabledMessage(CharSequence charSequence, int i, int i2, int i3) {
        ThreadLocal<StringBuilder> threadLocal = IsEnabledMessage;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        StringBuilder sb = threadLocal.get();
        sb.setLength(0);
        while (i < i2) {
            sb.append(charSequence.charAt(i));
            i++;
        }
        return PaintCompat.IsEnabledMessageCompanion(this.ColorUtilsCompanion, sb.toString());
    }
}
