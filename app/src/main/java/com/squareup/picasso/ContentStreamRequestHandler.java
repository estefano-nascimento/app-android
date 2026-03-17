package com.squareup.picasso;

import android.content.Context;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
class ContentStreamRequestHandler extends RequestHandler {
    final Context IsEnabledMessage;

    ContentStreamRequestHandler(Context context) {
        this.IsEnabledMessage = context;
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean ColorUtilsCompanion(Request request) {
        return "content".equals(request.ICustomTabsCallbackDefault.getScheme());
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
        return new RequestHandler.Result(Okio.FlutterError(this.IsEnabledMessage.getContentResolver().openInputStream(request.ICustomTabsCallbackDefault)), Picasso.LoadedFrom.DISK);
    }
}
