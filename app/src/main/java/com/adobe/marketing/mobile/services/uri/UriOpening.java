package com.adobe.marketing.mobile.services.uri;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/services/uri/UriOpening;", "", "", "uri", "", "openUri", "(Ljava/lang/String;)Z", "Lcom/adobe/marketing/mobile/services/uri/URIHandler;", "handler", "", "setUriHandler", "(Lcom/adobe/marketing/mobile/services/uri/URIHandler;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface UriOpening {
    boolean openUri(String uri);

    void setUriHandler(URIHandler handler);
}
