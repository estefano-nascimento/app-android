package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes6.dex */
public final class ExtractorUtil {
    @Pure
    public static void IsEnabledMessage(boolean z, String str) throws ParserException {
        if (!z) {
            throw ParserException.ColorUtils(str, null);
        }
    }

    public static int ColorUtils(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int iFlutterError = extractorInput.FlutterError(bArr, i + i3, i2 - i3);
            if (iFlutterError == -1) {
                break;
            }
            i3 += iFlutterError;
        }
        return i3;
    }

    public static boolean IsEnabledMessageCompanion(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException {
        try {
            extractorInput.IsEnabledMessage(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean ColorUtils(ExtractorInput extractorInput, int i) throws IOException {
        try {
            extractorInput.IsEnabledMessageCompanion(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean IsEnabledMessage(ExtractorInput extractorInput, byte[] bArr, int i, boolean z) throws IOException {
        try {
            return extractorInput.ColorUtils(bArr, 0, i, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    private ExtractorUtil() {
    }
}
