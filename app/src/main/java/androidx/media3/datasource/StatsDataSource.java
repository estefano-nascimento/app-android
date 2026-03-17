package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class StatsDataSource implements DataSource {
    public final DataSource ColorUtils;
    public long ColorUtilsCompanion;
    public Uri IsEnabledMessageCompanion = Uri.EMPTY;
    public Map<String, List<String>> IsEnabledMessage = Collections.emptyMap();

    public StatsDataSource(DataSource dataSource) {
        this.ColorUtils = (DataSource) Assertions.FlutterError(dataSource);
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.ColorUtils.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        this.IsEnabledMessageCompanion = dataSpec.WakelockPlusApi;
        this.IsEnabledMessage = Collections.emptyMap();
        long jColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(dataSpec);
        this.IsEnabledMessageCompanion = (Uri) Assertions.FlutterError(this.ColorUtils.IsEnabledMessageCompanion());
        this.IsEnabledMessage = this.ColorUtils.ColorUtils();
        return jColorUtilsCompanion;
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        int iColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(bArr, i, i2);
        if (iColorUtilsCompanion != -1) {
            this.ColorUtilsCompanion += (long) iColorUtilsCompanion;
        }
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
        this.ColorUtils.ColorUtilsCompanion();
    }
}
