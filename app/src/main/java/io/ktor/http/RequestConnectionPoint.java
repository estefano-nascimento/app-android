package io.ktor.http;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0004"}, d2 = {"Lio/ktor/http/RequestConnectionPoint;", "", "", "getHost", "()Ljava/lang/String;", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "Lio/ktor/http/HttpMethod;", "getMethod", "()Lio/ktor/http/HttpMethod;", "method", "", "getPort", "()I", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "getRemoteHost", "remoteHost", "getScheme", "scheme", "getUri", "uri", "getVersion", EventHubConstants.EventDataKeys.VERSION}, k = 1, mv = {1, 4, 1})
public interface RequestConnectionPoint {
    String getHost();

    HttpMethod getMethod();

    int getPort();

    String getRemoteHost();

    String getScheme();

    String getUri();

    String getVersion();
}
