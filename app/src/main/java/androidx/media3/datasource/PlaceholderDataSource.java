package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.DataSource;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class PlaceholderDataSource implements DataSource {
    public static final PlaceholderDataSource FlutterError = new PlaceholderDataSource();
    public static final DataSource.Factory IsEnabledMessage = new DataSource.Factory() { // from class: androidx.media3.datasource.PlaceholderDataSource$$ExternalSyntheticLambda0
        @Override // androidx.media3.datasource.DataSource.Factory
        public final DataSource IsEnabledMessage() {
            return PlaceholderDataSource.IsEnabledMessage();
        }
    };

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return null;
    }

    private PlaceholderDataSource() {
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.DataSource
    public final /* synthetic */ Map ColorUtils() {
        return DataSource.CC.ColorUtils();
    }

    public static /* synthetic */ PlaceholderDataSource IsEnabledMessage() {
        return new PlaceholderDataSource();
    }
}
