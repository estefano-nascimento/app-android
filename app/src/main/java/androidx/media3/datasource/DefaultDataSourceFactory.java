package androidx.media3.datasource;

import android.content.Context;
import androidx.media3.datasource.DataSource;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class DefaultDataSourceFactory implements DataSource.Factory {
    private final TransferListener FlutterError;
    private final Context IsEnabledMessage;
    private final DataSource.Factory IsEnabledMessageCompanion;

    @Override // androidx.media3.datasource.DataSource.Factory
    public final /* synthetic */ DataSource IsEnabledMessage() {
        DefaultDataSource defaultDataSource = new DefaultDataSource(this.IsEnabledMessage, this.IsEnabledMessageCompanion.IsEnabledMessage());
        TransferListener transferListener = this.FlutterError;
        if (transferListener != null) {
            defaultDataSource.ColorUtils(transferListener);
        }
        return defaultDataSource;
    }
}
