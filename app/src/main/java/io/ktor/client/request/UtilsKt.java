package io.ktor.client.request;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentType;
import io.ktor.http.Cookie;
import io.ktor.http.CookieKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\r\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a{\u0010\u0014\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0018\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u0019\"(\u0010\u001f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\"(\u0010$\u001a\u00020\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/http/ContentType;", "contentType", "", "accept", "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/http/ContentType;)V", "", "name", "value", "", "maxAge", "Lio/ktor/util/date/GMTDate;", "expires", DynamicLink.Builder.KEY_DOMAIN, "path", "", "secure", "httpOnly", "", EventHubConstants.EventDataKeys.EXTENSIONS, "cookie", "(Lio/ktor/client/request/HttpRequestBuilder;Ljava/lang/String;Ljava/lang/String;ILio/ktor/util/date/GMTDate;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;)V", Constants.KEY, "", "header", "(Lio/ktor/client/request/HttpRequestBuilder;Ljava/lang/String;Ljava/lang/Object;)V", "parameter", "getHost", "(Lio/ktor/client/request/HttpRequestBuilder;)Ljava/lang/String;", "setHost", "(Lio/ktor/client/request/HttpRequestBuilder;Ljava/lang/String;)V", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "getPort", "(Lio/ktor/client/request/HttpRequestBuilder;)I", "setPort", "(Lio/ktor/client/request/HttpRequestBuilder;I)V", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT}, k = 2, mv = {1, 4, 1})
public final class UtilsKt {
    public static final String getHost(HttpRequestBuilder httpRequestBuilder) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        return httpRequestBuilder.getUrl().getHost();
    }

    public static final void setHost(HttpRequestBuilder httpRequestBuilder, String str) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        httpRequestBuilder.getUrl().setHost(str);
    }

    public static final int getPort(HttpRequestBuilder httpRequestBuilder) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        return httpRequestBuilder.getUrl().getPort();
    }

    public static final void setPort(HttpRequestBuilder httpRequestBuilder, int i) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        httpRequestBuilder.getUrl().setPort(i);
    }

    public static final void header(HttpRequestBuilder httpRequestBuilder, String str, Object obj) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (obj != null) {
            httpRequestBuilder.getHeaders().append(str, obj.toString());
        }
    }

    public static final void cookie(HttpRequestBuilder httpRequestBuilder, String str, String str2, int i, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(map, "");
        String strRenderCookieHeader = CookieKt.renderCookieHeader(new Cookie(str, str2, null, i, gMTDate, str3, str4, z, z2, map, 4, null));
        if (!httpRequestBuilder.getHeaders().contains(HttpHeaders.INSTANCE.getCookie())) {
            httpRequestBuilder.getHeaders().append(HttpHeaders.INSTANCE.getCookie(), strRenderCookieHeader);
            return;
        }
        HeadersBuilder headers = httpRequestBuilder.getHeaders();
        String cookie = HttpHeaders.INSTANCE.getCookie();
        StringBuilder sb = new StringBuilder();
        sb.append(httpRequestBuilder.getHeaders().get(HttpHeaders.INSTANCE.getCookie()));
        sb.append("; ");
        sb.append(strRenderCookieHeader);
        headers.set(cookie, sb.toString());
    }

    public static final void parameter(HttpRequestBuilder httpRequestBuilder, String str, Object obj) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (obj != null) {
            httpRequestBuilder.getUrl().getParameters().append(str, obj.toString());
        }
    }

    public static final void accept(HttpRequestBuilder httpRequestBuilder, ContentType contentType) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(contentType, "");
        httpRequestBuilder.getHeaders().append(HttpHeaders.INSTANCE.getAccept(), contentType.toString());
    }
}
