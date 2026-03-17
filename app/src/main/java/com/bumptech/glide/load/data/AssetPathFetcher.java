package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {
    private final AssetManager ColorUtils;
    private final String FlutterError;
    private T IsEnabledMessage;

    protected abstract T ColorUtils(AssetManager assetManager, String str) throws IOException;

    protected abstract void FlutterError(T t) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.ColorUtils = assetManager;
        this.FlutterError = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(Priority priority, DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            T tColorUtils = ColorUtils(this.ColorUtils, this.FlutterError);
            this.IsEnabledMessage = tColorUtils;
            dataCallback.onDataReady(tColorUtils);
        } catch (IOException e) {
            dataCallback.onLoadFailed(e);
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        T t = this.IsEnabledMessage;
        if (t == null) {
            return;
        }
        try {
            FlutterError(t);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
