package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class AssetDataSource extends BaseDataSource {
    private InputStream ColorUtils;
    private Uri ColorUtilsCompanion;
    private boolean FlutterError;
    private long IsEnabledMessage;
    private final AssetManager IsEnabledMessageCompanion;

    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i) {
            super(th, i);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.IsEnabledMessageCompanion = context.getAssets();
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            Uri uri = dataSpec.WakelockPlusApi;
            this.ColorUtilsCompanion = uri;
            String strSubstring = (String) Assertions.FlutterError(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            FlutterError(dataSpec);
            InputStream inputStreamOpen = this.IsEnabledMessageCompanion.open(strSubstring, 1);
            this.ColorUtils = inputStreamOpen;
            if (inputStreamOpen.skip(dataSpec.ToggleMessage) < dataSpec.ToggleMessage) {
                throw new AssetDataSourceException(null, 2008);
            }
            if (dataSpec.ToggleMessageCompanion != -1) {
                this.IsEnabledMessage = dataSpec.ToggleMessageCompanion;
            } else {
                long jAvailable = this.ColorUtils.available();
                this.IsEnabledMessage = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.IsEnabledMessage = -1L;
                }
            }
            this.FlutterError = true;
            ColorUtils(dataSpec);
            return this.IsEnabledMessage;
        } catch (AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSourceException(e2, e2 instanceof FileNotFoundException ? PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND : 2000);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.IsEnabledMessage;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new AssetDataSourceException(e, 2000);
            }
        }
        int i3 = ((InputStream) Util.ColorUtilsCompanion(this.ColorUtils)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.IsEnabledMessage;
        if (j2 != -1) {
            this.IsEnabledMessage = j2 - ((long) i3);
        }
        ColorUtilsCompanion(i3);
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws AssetDataSourceException {
        this.ColorUtilsCompanion = null;
        try {
            try {
                InputStream inputStream = this.ColorUtils;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e, 2000);
            }
        } finally {
            this.ColorUtils = null;
            if (this.FlutterError) {
                this.FlutterError = false;
                B_();
            }
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
