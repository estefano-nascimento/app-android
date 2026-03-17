package com.squareup.picasso;

import android.net.NetworkInfo;
import android.os.Handler;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import okhttp3.CacheControl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes5.dex */
class NetworkRequestHandler extends RequestHandler {
    private final Downloader IsEnabledMessage;
    private final Stats IsEnabledMessageCompanion;

    @Override // com.squareup.picasso.RequestHandler
    final boolean ColorUtils() {
        return true;
    }

    @Override // com.squareup.picasso.RequestHandler
    final int IsEnabledMessage() {
        return 2;
    }

    NetworkRequestHandler(Downloader downloader, Stats stats) {
        this.IsEnabledMessage = downloader;
        this.IsEnabledMessageCompanion = stats;
    }

    @Override // com.squareup.picasso.RequestHandler
    public final boolean ColorUtilsCompanion(Request request) {
        String scheme = request.ICustomTabsCallbackDefault.getScheme();
        return "http".equals(scheme) || "https".equals(scheme);
    }

    @Override // com.squareup.picasso.RequestHandler
    final boolean FlutterError(NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    static class ContentLengthException extends IOException {
        public ContentLengthException(String str) {
            super(str);
        }
    }

    static final class ResponseException extends IOException {
        final int ColorUtils;
        final int IsEnabledMessageCompanion;

        ResponseException(int i, int i2) {
            StringBuilder sb = new StringBuilder("HTTP ");
            sb.append(i);
            super(sb.toString());
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = i2;
        }
    }

    @Override // com.squareup.picasso.RequestHandler
    public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
        CacheControl cacheControlBuild;
        if (i == 0) {
            cacheControlBuild = null;
        } else if (NetworkPolicy.IsEnabledMessageCompanion(i)) {
            cacheControlBuild = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!NetworkPolicy.IsEnabledMessage(i)) {
                builder.noCache();
            }
            if (!NetworkPolicy.ColorUtils(i)) {
                builder.noStore();
            }
            cacheControlBuild = builder.build();
        }
        Request.Builder builderUrl = new Request.Builder().url(request.ICustomTabsCallbackDefault.toString());
        if (cacheControlBuild != null) {
            builderUrl.cacheControl(cacheControlBuild);
        }
        Response responseFlutterError = this.IsEnabledMessage.FlutterError(builderUrl.build());
        ResponseBody responseBodyBody = responseFlutterError.body();
        if (!responseFlutterError.isSuccessful()) {
            responseBodyBody.close();
            throw new ResponseException(responseFlutterError.code(), request.WakelockPlusApiCompanion);
        }
        Picasso.LoadedFrom loadedFrom = responseFlutterError.cacheResponse() == null ? Picasso.LoadedFrom.NETWORK : Picasso.LoadedFrom.DISK;
        if (loadedFrom == Picasso.LoadedFrom.DISK && responseBodyBody.contentLength() == 0) {
            responseBodyBody.close();
            throw new ContentLengthException("Received response with 0 content-length header.");
        }
        if (loadedFrom == Picasso.LoadedFrom.NETWORK && responseBodyBody.contentLength() > 0) {
            Stats stats = this.IsEnabledMessageCompanion;
            long jContentLength = responseBodyBody.contentLength();
            Handler handler = stats.ToggleMessage;
            handler.sendMessage(handler.obtainMessage(4, Long.valueOf(jContentLength)));
        }
        return new RequestHandler.Result(responseBodyBody.source(), loadedFrom);
    }
}
