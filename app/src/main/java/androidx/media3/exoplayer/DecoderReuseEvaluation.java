package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class DecoderReuseEvaluation {
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final Format FlutterError;
    public final Format IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DecoderDiscardReasons {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DecoderReuseResult {
    }

    public DecoderReuseEvaluation(String str, Format format, Format format2, int i, int i2) {
        Assertions.ColorUtilsCompanion(i == 0 || i2 == 0);
        this.IsEnabledMessageCompanion = Assertions.IsEnabledMessageCompanion(str);
        this.IsEnabledMessage = (Format) Assertions.FlutterError(format);
        this.FlutterError = (Format) Assertions.FlutterError(format2);
        this.ColorUtils = i;
        this.ColorUtilsCompanion = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = (DecoderReuseEvaluation) obj;
        return this.ColorUtils == decoderReuseEvaluation.ColorUtils && this.ColorUtilsCompanion == decoderReuseEvaluation.ColorUtilsCompanion && this.IsEnabledMessageCompanion.equals(decoderReuseEvaluation.IsEnabledMessageCompanion) && this.IsEnabledMessage.equals(decoderReuseEvaluation.IsEnabledMessage) && this.FlutterError.equals(decoderReuseEvaluation.FlutterError);
    }

    public final int hashCode() {
        int i = this.ColorUtils;
        int i2 = this.ColorUtilsCompanion;
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        return ((((((((i + 527) * 31) + i2) * 31) + iHashCode) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.FlutterError.hashCode();
    }
}
