package com.squareup.picasso;

import android.content.Context;
import com.dynatrace.android.callback.OkCallback;
import java.io.File;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class OkHttp3Downloader implements Downloader {
    private boolean ColorUtils;
    private final okhttp3.Cache FlutterError;
    final Call.Factory IsEnabledMessage;

    public OkHttp3Downloader(Context context) {
        this(Utils.FlutterError(context));
    }

    private OkHttp3Downloader(File file) {
        this(file, Utils.FlutterError(file));
    }

    private OkHttp3Downloader(File file, long j) {
        this(new OkHttpClient.Builder().cache(new okhttp3.Cache(file, j)).build());
        this.ColorUtils = false;
    }

    private OkHttp3Downloader(OkHttpClient okHttpClient) {
        this.ColorUtils = true;
        this.IsEnabledMessage = okHttpClient;
        this.FlutterError = okHttpClient.cache();
    }

    @Override // com.squareup.picasso.Downloader
    public final Response FlutterError(okhttp3.Request request) throws IOException {
        return OkCallback.execute(this.IsEnabledMessage.newCall(request));
    }
}
