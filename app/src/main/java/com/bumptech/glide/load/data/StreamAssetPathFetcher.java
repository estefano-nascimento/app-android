package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class StreamAssetPathFetcher extends AssetPathFetcher<InputStream> {
    @Override // com.bumptech.glide.load.data.AssetPathFetcher
    protected final /* synthetic */ void FlutterError(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    public StreamAssetPathFetcher(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AssetPathFetcher
    protected final /* synthetic */ InputStream ColorUtils(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }
}
