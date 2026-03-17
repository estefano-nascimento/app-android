package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public interface TrackOutput {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SampleDataPart {
    }

    int ColorUtils(DataReader dataReader, int i, boolean z) throws IOException;

    void ColorUtilsCompanion(long j, int i, int i2, int i3, CryptoData cryptoData);

    void ColorUtilsCompanion(Format format);

    int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException;

    void FlutterError(ParsableByteArray parsableByteArray, int i);

    void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2);

    public static final class CryptoData {
        public final int ColorUtils;
        public final byte[] ColorUtilsCompanion;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public CryptoData(int i, byte[] bArr, int i2, int i3) {
            this.ColorUtils = i;
            this.ColorUtilsCompanion = bArr;
            this.IsEnabledMessageCompanion = i2;
            this.IsEnabledMessage = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            CryptoData cryptoData = (CryptoData) obj;
            return this.ColorUtils == cryptoData.ColorUtils && this.IsEnabledMessageCompanion == cryptoData.IsEnabledMessageCompanion && this.IsEnabledMessage == cryptoData.IsEnabledMessage && Arrays.equals(this.ColorUtilsCompanion, cryptoData.ColorUtilsCompanion);
        }

        public final int hashCode() {
            return (((((this.ColorUtils * 31) + Arrays.hashCode(this.ColorUtilsCompanion)) * 31) + this.IsEnabledMessageCompanion) * 31) + this.IsEnabledMessage;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.TrackOutput$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int IsEnabledMessage(TrackOutput trackOutput, DataReader dataReader, int i, boolean z) throws IOException {
            return trackOutput.FlutterError(dataReader, i, z, 0);
        }

        public static void ColorUtils(TrackOutput trackOutput, ParsableByteArray parsableByteArray, int i) {
            trackOutput.IsEnabledMessage(parsableByteArray, i, 0);
        }
    }
}
