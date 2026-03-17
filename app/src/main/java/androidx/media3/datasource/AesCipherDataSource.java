package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class AesCipherDataSource implements DataSource {
    private final DataSource ColorUtils;
    private final byte[] IsEnabledMessage;
    private AesFlushingCipher IsEnabledMessageCompanion;

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.ColorUtils.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        long jColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(dataSpec);
        this.IsEnabledMessageCompanion = new AesFlushingCipher(2, this.IsEnabledMessage, dataSpec.Messages_gKt, dataSpec.WakelockPlusApiCompanionExternalSyntheticLambda0 + dataSpec.ToggleMessage);
        return jColorUtilsCompanion;
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int iColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(bArr, i, i2);
        if (iColorUtilsCompanion == -1) {
            return -1;
        }
        ((AesFlushingCipher) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).ColorUtilsCompanion(bArr, i, iColorUtilsCompanion, bArr, i);
        return iColorUtilsCompanion;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        return this.ColorUtils.ColorUtils();
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws IOException {
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils.ColorUtilsCompanion();
    }
}
