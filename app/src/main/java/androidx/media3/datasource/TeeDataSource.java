package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class TeeDataSource implements DataSource {
    private long ColorUtils;
    private final DataSource ColorUtilsCompanion;
    private boolean FlutterError;
    private final DataSink IsEnabledMessageCompanion;

    public TeeDataSource(DataSource dataSource, DataSink dataSink) {
        this.ColorUtilsCompanion = (DataSource) Assertions.FlutterError(dataSource);
        this.IsEnabledMessageCompanion = (DataSink) Assertions.FlutterError(dataSink);
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.ColorUtilsCompanion.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        long jColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(dataSpec);
        this.ColorUtils = jColorUtilsCompanion;
        if (jColorUtilsCompanion == 0) {
            return 0L;
        }
        if (dataSpec.ToggleMessageCompanion == -1) {
            long j = this.ColorUtils;
            if (j != -1) {
                dataSpec = dataSpec.IsEnabledMessage(0L, j);
            }
        }
        this.FlutterError = true;
        this.IsEnabledMessageCompanion.ColorUtils(dataSpec);
        return this.ColorUtils;
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        if (this.ColorUtils == 0) {
            return -1;
        }
        int iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(bArr, i, i2);
        if (iColorUtilsCompanion > 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(bArr, i, iColorUtilsCompanion);
            long j = this.ColorUtils;
            if (j != -1) {
                this.ColorUtils = j - ((long) iColorUtilsCompanion);
            }
        }
        return iColorUtilsCompanion;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        return this.ColorUtilsCompanion.ColorUtils();
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws IOException {
        try {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
        } finally {
            if (this.FlutterError) {
                this.FlutterError = false;
                this.IsEnabledMessageCompanion.ColorUtils();
            }
        }
    }
}
