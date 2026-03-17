package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class IcyDataSource implements DataSource {
    private final Listener ColorUtils;
    private int ColorUtilsCompanion;
    private final int FlutterError;
    private final byte[] IsEnabledMessage;
    private final DataSource IsEnabledMessageCompanion;

    public interface Listener {
        void IsEnabledMessageCompanion(ParsableByteArray parsableByteArray);
    }

    public IcyDataSource(DataSource dataSource, int i, Listener listener) {
        Assertions.ColorUtilsCompanion(i > 0);
        this.IsEnabledMessageCompanion = dataSource;
        this.FlutterError = i;
        this.ColorUtils = listener;
        this.IsEnabledMessage = new byte[1];
        this.ColorUtilsCompanion = i;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.IsEnabledMessageCompanion.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        if (this.ColorUtilsCompanion == 0) {
            int i3 = 0;
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessage, 0, 1) != -1) {
                int i4 = (this.IsEnabledMessage[0] & 255) << 4;
                if (i4 != 0) {
                    byte[] bArr2 = new byte[i4];
                    int i5 = i4;
                    while (i5 > 0) {
                        int iColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(bArr2, i3, i5);
                        if (iColorUtilsCompanion != -1) {
                            i3 += iColorUtilsCompanion;
                            i5 -= iColorUtilsCompanion;
                        }
                    }
                    while (i4 > 0 && bArr2[i4 - 1] == 0) {
                        i4--;
                    }
                    if (i4 > 0) {
                        this.ColorUtils.IsEnabledMessageCompanion(new ParsableByteArray(bArr2, i4));
                    }
                }
                this.ColorUtilsCompanion = this.FlutterError;
            }
            return -1;
        }
        int iColorUtilsCompanion2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion(bArr, i, Math.min(this.ColorUtilsCompanion, i2));
        if (iColorUtilsCompanion2 != -1) {
            this.ColorUtilsCompanion -= iColorUtilsCompanion2;
        }
        return iColorUtilsCompanion2;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        return this.IsEnabledMessageCompanion.ColorUtils();
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
        throw new UnsupportedOperationException();
    }
}
