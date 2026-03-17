package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {
    private T ColorUtilsCompanion;
    private final Uri FlutterError;
    private final ContentResolver IsEnabledMessageCompanion;

    protected abstract T ColorUtils(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    protected abstract void IsEnabledMessage(T t) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.IsEnabledMessageCompanion = contentResolver;
        this.FlutterError = uri;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public final void loadData(Priority priority, DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            T tColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion);
            this.ColorUtilsCompanion = tColorUtils;
            dataCallback.onDataReady(tColorUtils);
        } catch (FileNotFoundException e) {
            dataCallback.onLoadFailed(e);
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        T t = this.ColorUtilsCompanion;
        if (t != null) {
            try {
                IsEnabledMessage(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
