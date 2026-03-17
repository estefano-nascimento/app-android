package androidx.media3.datasource;

import androidx.media3.common.PriorityTaskManager;
import androidx.media3.datasource.DataSource;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class PriorityDataSourceFactory implements DataSource.Factory {
    private final DataSource.Factory ColorUtils;
    private final PriorityTaskManager ColorUtilsCompanion;
    private final int FlutterError;

    @Override // androidx.media3.datasource.DataSource.Factory
    public final /* synthetic */ DataSource IsEnabledMessage() {
        return new PriorityDataSource(this.ColorUtils.IsEnabledMessage(), this.ColorUtilsCompanion, this.FlutterError);
    }
}
