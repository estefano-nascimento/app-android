package com.adobe.marketing.mobile.services.uri;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/services/uri/UriService;", "Lcom/adobe/marketing/mobile/services/uri/UriOpening;", "<init>", "()V", "", "uri", "", "openUri", "(Ljava/lang/String;)Z", "Lcom/adobe/marketing/mobile/services/uri/URIHandler;", "handler", "", "setUriHandler", "(Lcom/adobe/marketing/mobile/services/uri/URIHandler;)V", "uriHandler", "Lcom/adobe/marketing/mobile/services/uri/URIHandler;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UriService implements UriOpening {
    private static final String LOG_TAG = "UriService";
    private URIHandler uriHandler;

    @Override // com.adobe.marketing.mobile.services.uri.UriOpening
    public final boolean openUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "");
        if (StringsKt.isBlank(uri)) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, "Cannot open URI. URI is empty.", new Object[0]);
            return false;
        }
        Activity currentActivity = ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
        if (currentActivity == null) {
            StringBuilder sb = new StringBuilder("Cannot open URI: ");
            sb.append(uri);
            sb.append(". No current activity found.");
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return false;
        }
        URIHandler uRIHandler = this.uriHandler;
        Intent uRIDestination = uRIHandler != null ? uRIHandler.getURIDestination(uri) : null;
        if (uRIDestination == null) {
            try {
                uRIDestination = new Intent("android.intent.action.VIEW");
                uRIDestination.setData(Uri.parse(uri));
            } catch (Exception e) {
                StringBuilder sb2 = new StringBuilder("Failed to open URI: ");
                sb2.append(uri);
                sb2.append(". ");
                sb2.append(e.getMessage());
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, sb2.toString(), new Object[0]);
                return false;
            }
        }
        currentActivity.startActivity(uRIDestination);
        return true;
    }

    @Override // com.adobe.marketing.mobile.services.uri.UriOpening
    public final void setUriHandler(URIHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "");
        this.uriHandler = handler;
    }
}
