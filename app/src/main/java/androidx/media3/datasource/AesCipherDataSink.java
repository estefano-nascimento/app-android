package androidx.media3.datasource;

import androidx.media3.common.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class AesCipherDataSink implements DataSink {
    private AesFlushingCipher ColorUtils;
    private final byte[] ColorUtilsCompanion;
    private final byte[] IsEnabledMessage;
    private final DataSink IsEnabledMessageCompanion;

    @Override // androidx.media3.datasource.DataSink
    public final void ColorUtils(DataSpec dataSpec) throws IOException {
        this.IsEnabledMessageCompanion.ColorUtils(dataSpec);
        this.ColorUtils = new AesFlushingCipher(1, this.IsEnabledMessage, dataSpec.Messages_gKt, dataSpec.WakelockPlusApiCompanionExternalSyntheticLambda0 + dataSpec.ToggleMessage);
    }

    @Override // androidx.media3.datasource.DataSink
    public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
        if (this.ColorUtilsCompanion == null) {
            ((AesFlushingCipher) Util.ColorUtilsCompanion(this.ColorUtils)).ColorUtilsCompanion(bArr, i, i2, bArr, i);
            this.IsEnabledMessageCompanion.IsEnabledMessage(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int iMin = Math.min(i2 - i3, this.ColorUtilsCompanion.length);
            ((AesFlushingCipher) Util.ColorUtilsCompanion(this.ColorUtils)).ColorUtilsCompanion(bArr, i + i3, iMin, this.ColorUtilsCompanion, 0);
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtilsCompanion, 0, iMin);
            i3 += iMin;
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public final void ColorUtils() throws IOException {
        this.ColorUtils = null;
        this.IsEnabledMessageCompanion.ColorUtils();
    }
}
