package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class ByteArrayDataSource extends BaseDataSource {
    private boolean ColorUtils;
    private byte[] ColorUtilsCompanion;
    private int FlutterError;
    private Uri IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private final UriResolver ToggleMessageCompanion;

    public interface UriResolver {
        byte[] IsEnabledMessage() throws IOException;
    }

    static /* synthetic */ byte[] ColorUtils(byte[] bArr) throws IOException {
        return bArr;
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        FlutterError(dataSpec);
        this.IsEnabledMessage = dataSpec.WakelockPlusApi;
        this.ColorUtilsCompanion = this.ToggleMessageCompanion.IsEnabledMessage();
        if (dataSpec.ToggleMessage > this.ColorUtilsCompanion.length) {
            throw new DataSourceException(2008);
        }
        this.FlutterError = (int) dataSpec.ToggleMessage;
        this.IsEnabledMessageCompanion = this.ColorUtilsCompanion.length - ((int) dataSpec.ToggleMessage);
        if (dataSpec.ToggleMessageCompanion != -1) {
            this.IsEnabledMessageCompanion = (int) Math.min(this.IsEnabledMessageCompanion, dataSpec.ToggleMessageCompanion);
        }
        this.ColorUtils = true;
        ColorUtils(dataSpec);
        return dataSpec.ToggleMessageCompanion != -1 ? dataSpec.ToggleMessageCompanion : this.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(Assertions.IsEnabledMessageCompanion(this.ColorUtilsCompanion), this.FlutterError, bArr, i, iMin);
        this.FlutterError += iMin;
        this.IsEnabledMessageCompanion -= iMin;
        ColorUtilsCompanion(iMin);
        return iMin;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
        if (this.ColorUtils) {
            this.ColorUtils = false;
            B_();
        }
        this.IsEnabledMessage = null;
        this.ColorUtilsCompanion = null;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
