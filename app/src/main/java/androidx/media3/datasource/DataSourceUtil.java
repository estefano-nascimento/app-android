package androidx.media3.datasource;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class DataSourceUtil {
    private DataSourceUtil() {
    }

    public static byte[] IsEnabledMessage(DataSource dataSource) throws IOException {
        byte[] bArrCopyOf = new byte[1024];
        int iColorUtilsCompanion = 0;
        int i = 0;
        while (iColorUtilsCompanion != -1) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            iColorUtilsCompanion = dataSource.ColorUtilsCompanion(bArrCopyOf, i, bArrCopyOf.length - i);
            if (iColorUtilsCompanion != -1) {
                i += iColorUtilsCompanion;
            }
        }
        return Arrays.copyOf(bArrCopyOf, i);
    }

    public static void ColorUtilsCompanion(DataSource dataSource) {
        if (dataSource != null) {
            try {
                dataSource.ColorUtilsCompanion();
            } catch (IOException unused) {
            }
        }
    }
}
