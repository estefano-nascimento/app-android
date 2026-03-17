package com.appsamurai.storyly.exoplayer2.datasource.upstream;

import android.net.Uri;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class PlaceholderDataSource implements DataSource {
    public static final PlaceholderDataSource INSTANCE = new PlaceholderDataSource();
    public static final DataSource.Factory FACTORY = new DataSource.Factory() { // from class: com.appsamurai.storyly.exoplayer2.datasource.upstream.PlaceholderDataSource$$ExternalSyntheticLambda0
        @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource.Factory
        public final DataSource createDataSource() {
            return PlaceholderDataSource.$r8$lambda$K7ZPDxVDi64sjYfPmzBImrDy0iU();
        }
    };

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource
    public final void addTransferListener(TransferListener transferListener) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource
    public final void close() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource
    public final Uri getUri() {
        return null;
    }

    private PlaceholderDataSource() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource
    public final long open(DataSpec dataSpec) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.upstream.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource
    public final /* synthetic */ Map getResponseHeaders() {
        return Collections.emptyMap();
    }

    public static /* synthetic */ PlaceholderDataSource $r8$lambda$K7ZPDxVDi64sjYfPmzBImrDy0iU() {
        return new PlaceholderDataSource();
    }
}
