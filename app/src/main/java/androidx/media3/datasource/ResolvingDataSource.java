package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ResolvingDataSource implements DataSource {
    private final Resolver ColorUtilsCompanion;
    private boolean FlutterError;
    private final DataSource IsEnabledMessage;

    public interface Resolver {
        DataSpec ColorUtils() throws IOException;

        Uri FlutterError();
    }

    public ResolvingDataSource(DataSource dataSource, Resolver resolver) {
        this.IsEnabledMessage = dataSource;
        this.ColorUtilsCompanion = resolver;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.IsEnabledMessage.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        DataSpec dataSpecColorUtils = this.ColorUtilsCompanion.ColorUtils();
        this.FlutterError = true;
        return this.IsEnabledMessage.ColorUtilsCompanion(dataSpecColorUtils);
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        return this.IsEnabledMessage.ColorUtilsCompanion(bArr, i, i2);
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        if (this.IsEnabledMessage.IsEnabledMessageCompanion() == null) {
            return null;
        }
        return this.ColorUtilsCompanion.FlutterError();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        return this.IsEnabledMessage.ColorUtils();
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws IOException {
        if (this.FlutterError) {
            this.FlutterError = false;
            this.IsEnabledMessage.ColorUtilsCompanion();
        }
    }

    public static final class Factory implements DataSource.Factory {
        private final Resolver FlutterError;
        private final DataSource.Factory IsEnabledMessage;

        @Override // androidx.media3.datasource.DataSource.Factory
        public final /* synthetic */ DataSource IsEnabledMessage() {
            return new ResolvingDataSource(this.IsEnabledMessage.IsEnabledMessage(), this.FlutterError);
        }
    }
}
