package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
class AssetRequestHandler extends RequestHandler {
    private static final int FlutterError = 22;
    private final Object ColorUtils = new Object();
    private AssetManager IsEnabledMessage;
    private final Context IsEnabledMessageCompanion;

    AssetRequestHandler(Context context) {
        this.IsEnabledMessageCompanion = context;
    }

    @Override // com.squareup.picasso.RequestHandler
    public final boolean ColorUtilsCompanion(Request request) {
        Uri uri = request.ICustomTabsCallbackDefault;
        return Constants.FILE.equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.squareup.picasso.RequestHandler
    public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
        if (this.IsEnabledMessage == null) {
            synchronized (this.ColorUtils) {
                if (this.IsEnabledMessage == null) {
                    this.IsEnabledMessage = this.IsEnabledMessageCompanion.getAssets();
                }
            }
        }
        return new RequestHandler.Result(Okio.FlutterError(this.IsEnabledMessage.open(request.ICustomTabsCallbackDefault.toString().substring(FlutterError))), Picasso.LoadedFrom.DISK);
    }
}
