package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class PriorityDataSource implements DataSource {
    private final int FlutterError;
    private final DataSource IsEnabledMessage;
    private final PriorityTaskManager IsEnabledMessageCompanion;

    public PriorityDataSource(DataSource dataSource, PriorityTaskManager priorityTaskManager, int i) {
        this.IsEnabledMessage = (DataSource) Assertions.FlutterError(dataSource);
        this.IsEnabledMessageCompanion = (PriorityTaskManager) Assertions.FlutterError(priorityTaskManager);
        this.FlutterError = i;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.IsEnabledMessage.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        this.IsEnabledMessageCompanion.ColorUtils(this.FlutterError);
        return this.IsEnabledMessage.ColorUtilsCompanion(dataSpec);
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        this.IsEnabledMessageCompanion.ColorUtils(this.FlutterError);
        return this.IsEnabledMessage.ColorUtilsCompanion(bArr, i, i2);
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        return this.IsEnabledMessage.ColorUtils();
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion();
    }

    public static final class Factory implements DataSource.Factory {
        private final PriorityTaskManager FlutterError;
        private final DataSource.Factory IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        @Override // androidx.media3.datasource.DataSource.Factory
        public final /* synthetic */ DataSource IsEnabledMessage() {
            return new PriorityDataSource(this.IsEnabledMessage.IsEnabledMessage(), this.FlutterError, this.IsEnabledMessageCompanion);
        }
    }
}
