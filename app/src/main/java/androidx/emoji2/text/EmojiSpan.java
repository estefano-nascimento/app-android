package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public abstract class EmojiSpan extends ReplacementSpan {
    private final TypefaceEmojiRasterizer IsEnabledMessageCompanion;
    private final Paint.FontMetricsInt IsEnabledMessage = new Paint.FontMetricsInt();
    private short ColorUtils = -1;
    private short FlutterError = -1;
    private float ColorUtilsCompanion = 1.0f;

    EmojiSpan(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        Preconditions.IsEnabledMessageCompanion(typefaceEmojiRasterizer, "rasterizer cannot be null");
        this.IsEnabledMessageCompanion = typefaceEmojiRasterizer;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.IsEnabledMessage);
        this.ColorUtilsCompanion = (Math.abs(this.IsEnabledMessage.descent - this.IsEnabledMessage.ascent) * 1.0f) / this.IsEnabledMessageCompanion.ColorUtilsCompanion().IsEnabledMessageCompanion();
        this.FlutterError = (short) (this.IsEnabledMessageCompanion.ColorUtilsCompanion().IsEnabledMessageCompanion() * this.ColorUtilsCompanion);
        this.ColorUtils = (short) (this.IsEnabledMessageCompanion.ColorUtilsCompanion().WakelockPlusApi() * this.ColorUtilsCompanion);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = this.IsEnabledMessage.ascent;
            fontMetricsInt.descent = this.IsEnabledMessage.descent;
            fontMetricsInt.top = this.IsEnabledMessage.top;
            fontMetricsInt.bottom = this.IsEnabledMessage.bottom;
        }
        return this.ColorUtils;
    }

    final int ColorUtils() {
        return this.ColorUtils;
    }

    public final TypefaceEmojiRasterizer IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
