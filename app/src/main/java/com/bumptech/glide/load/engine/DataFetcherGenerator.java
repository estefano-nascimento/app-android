package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;

/* JADX INFO: loaded from: classes4.dex */
interface DataFetcherGenerator {

    public interface FetcherReadyCallback {
        void ColorUtils();

        void FlutterError(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource);

        void FlutterError(Key key, Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2);
    }

    boolean IsEnabledMessage();

    void IsEnabledMessageCompanion();
}
