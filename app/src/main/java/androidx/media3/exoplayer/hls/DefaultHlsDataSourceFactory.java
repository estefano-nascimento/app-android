package androidx.media3.exoplayer.hls;

import androidx.media3.datasource.DataSource;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {
    private final DataSource.Factory ColorUtilsCompanion;

    public DefaultHlsDataSourceFactory(DataSource.Factory factory) {
        this.ColorUtilsCompanion = factory;
    }

    @Override // androidx.media3.exoplayer.hls.HlsDataSourceFactory
    public final DataSource IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }
}
