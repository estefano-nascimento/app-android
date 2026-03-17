package com.appsamurai.storyly.exoplayer2.hls;

import com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource;

/* JADX INFO: loaded from: classes4.dex */
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {
    private final DataSource.Factory dataSourceFactory;

    public DefaultHlsDataSourceFactory(DataSource.Factory factory) {
        this.dataSourceFactory = factory;
    }

    @Override // com.appsamurai.storyly.exoplayer2.hls.HlsDataSourceFactory
    public final DataSource createDataSource(int i) {
        return this.dataSourceFactory.createDataSource();
    }
}
