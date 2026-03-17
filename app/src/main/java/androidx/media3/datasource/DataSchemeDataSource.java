package androidx.media3.datasource;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Charsets;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes6.dex */
public final class DataSchemeDataSource extends BaseDataSource {
    private int ColorUtils;
    private DataSpec ColorUtilsCompanion;
    private int FlutterError;
    private byte[] IsEnabledMessageCompanion;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        FlutterError(dataSpec);
        this.ColorUtilsCompanion = dataSpec;
        Uri uriNormalizeScheme = dataSpec.WakelockPlusApi.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        boolean zEquals = "data".equals(scheme);
        StringBuilder sb = new StringBuilder("Unsupported scheme: ");
        sb.append(scheme);
        Assertions.FlutterError(zEquals, sb.toString());
        String[] strArrColorUtilsCompanion = Util.ColorUtilsCompanion(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrColorUtilsCompanion.length != 2) {
            StringBuilder sb2 = new StringBuilder("Unexpected URI format: ");
            sb2.append(uriNormalizeScheme);
            throw ParserException.IsEnabledMessage(sb2.toString(), null);
        }
        String str = strArrColorUtilsCompanion[1];
        if (strArrColorUtilsCompanion[0].contains(";base64")) {
            try {
                this.IsEnabledMessageCompanion = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                StringBuilder sb3 = new StringBuilder("Error while parsing Base64 encoded string: ");
                sb3.append(str);
                throw ParserException.IsEnabledMessage(sb3.toString(), e);
            }
        } else {
            this.IsEnabledMessageCompanion = Util.IsEnabledMessage(URLDecoder.decode(str, Charsets.US_ASCII.name()));
        }
        if (dataSpec.ToggleMessage > this.IsEnabledMessageCompanion.length) {
            this.IsEnabledMessageCompanion = null;
            throw new DataSourceException(2008);
        }
        int i = (int) dataSpec.ToggleMessage;
        this.FlutterError = i;
        this.ColorUtils = this.IsEnabledMessageCompanion.length - i;
        if (dataSpec.ToggleMessageCompanion != -1) {
            this.ColorUtils = (int) Math.min(this.ColorUtils, dataSpec.ToggleMessageCompanion);
        }
        ColorUtils(dataSpec);
        return dataSpec.ToggleMessageCompanion != -1 ? dataSpec.ToggleMessageCompanion : this.ColorUtils;
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.ColorUtils;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion), this.FlutterError, bArr, i, iMin);
        this.FlutterError += iMin;
        this.ColorUtils -= iMin;
        ColorUtilsCompanion(iMin);
        return iMin;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        DataSpec dataSpec = this.ColorUtilsCompanion;
        if (dataSpec != null) {
            return dataSpec.WakelockPlusApi;
        }
        return null;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion = null;
            B_();
        }
        this.ColorUtilsCompanion = null;
    }
}
