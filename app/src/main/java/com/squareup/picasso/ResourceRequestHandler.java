package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class ResourceRequestHandler extends RequestHandler {
    private final Context FlutterError;

    ResourceRequestHandler(Context context) {
        this.FlutterError = context;
    }

    @Override // com.squareup.picasso.RequestHandler
    public final boolean ColorUtilsCompanion(Request request) {
        if (request.WakelockPlusApiCodec != 0) {
            return true;
        }
        return "android.resource".equals(request.ICustomTabsCallbackDefault.getScheme());
    }

    @Override // com.squareup.picasso.RequestHandler
    public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
        Resources resourcesFlutterError = Utils.FlutterError(this.FlutterError, request);
        return new RequestHandler.Result(FlutterError(resourcesFlutterError, Utils.FlutterError(resourcesFlutterError, request), request), Picasso.LoadedFrom.DISK);
    }

    private static Bitmap FlutterError(Resources resources, int i, Request request) {
        BitmapFactory.Options optionsFlutterError = FlutterError(request);
        if (optionsFlutterError != null && optionsFlutterError.inJustDecodeBounds) {
            BitmapFactory.decodeResource(resources, i, optionsFlutterError);
            RequestHandler.ColorUtilsCompanion(request.ICustomTabsCallback, request._BOUNDARY, optionsFlutterError.outWidth, optionsFlutterError.outHeight, optionsFlutterError, request);
        }
        return BitmapFactory.decodeResource(resources, i, optionsFlutterError);
    }
}
