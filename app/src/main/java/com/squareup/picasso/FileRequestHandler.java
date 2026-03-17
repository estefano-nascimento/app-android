package com.squareup.picasso;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
class FileRequestHandler extends ContentStreamRequestHandler {
    FileRequestHandler(Context context) {
        super(context);
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public final boolean ColorUtilsCompanion(Request request) {
        return Constants.FILE.equals(request.ICustomTabsCallbackDefault.getScheme());
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
        return new RequestHandler.Result(null, Okio.FlutterError(this.IsEnabledMessage.getContentResolver().openInputStream(request.ICustomTabsCallbackDefault)), Picasso.LoadedFrom.DISK, new ExifInterface(request.ICustomTabsCallbackDefault.getPath()).IsEnabledMessage("Orientation", 1));
    }
}
