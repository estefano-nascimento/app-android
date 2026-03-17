package io.ktor.http;

import com.dynatrace.android.agent.Global;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Ljava/net/URI;", "uri", "Lio/ktor/http/Url;", "Url", "(Ljava/net/URI;)Lio/ktor/http/Url;", "Lio/ktor/http/URLBuilder;", "takeFrom", "(Lio/ktor/http/URLBuilder;Ljava/net/URI;)Lio/ktor/http/URLBuilder;", "Ljava/net/URL;", "url", "(Lio/ktor/http/URLBuilder;Ljava/net/URL;)Lio/ktor/http/URLBuilder;", "toURI", "(Lio/ktor/http/Url;)Ljava/net/URI;"}, k = 2, mv = {1, 4, 1})
public final class URLUtilsJvmKt {
    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, URI uri) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(uri, "");
        String scheme = uri.getScheme();
        if (scheme != null) {
            uRLBuilder.setProtocol(URLProtocol.INSTANCE.createOrDefault(scheme));
            uRLBuilder.setPort(uRLBuilder.getProtocol().getDefaultPort());
        }
        if (uri.getPort() > 0) {
            uRLBuilder.setPort(uri.getPort());
        } else {
            String scheme2 = uri.getScheme();
            if (scheme2 != null) {
                int iHashCode = scheme2.hashCode();
                if (iHashCode == 3213448) {
                    if (scheme2.equals("http")) {
                        uRLBuilder.setPort(80);
                    }
                } else if (iHashCode == 99617003 && scheme2.equals("https")) {
                    uRLBuilder.setPort(443);
                }
            }
        }
        if (uri.getUserInfo() != null) {
            String userInfo = uri.getUserInfo();
            Intrinsics.checkNotNullExpressionValue(userInfo, "");
            if (userInfo.length() > 0) {
                String userInfo2 = uri.getUserInfo();
                Intrinsics.checkNotNullExpressionValue(userInfo2, "");
                List listSplit$default = StringsKt.split$default((CharSequence) userInfo2, new String[]{Global.COLON}, false, 0, 6, (Object) null);
                uRLBuilder.setUser((String) CollectionsKt.first(listSplit$default));
                uRLBuilder.setPassword((String) CollectionsKt.getOrNull(listSplit$default, 1));
            }
        }
        String host = uri.getHost();
        if (host != null) {
            uRLBuilder.setHost(host);
        }
        String rawPath = uri.getRawPath();
        Intrinsics.checkNotNullExpressionValue(rawPath, "");
        uRLBuilder.setEncodedPath(rawPath);
        String query = uri.getQuery();
        if (query != null) {
            uRLBuilder.getParameters().appendAll(QueryKt.parseQueryString$default(query, 0, 0, 6, null));
        }
        String query2 = uri.getQuery();
        if (query2 != null && query2.length() == 0) {
            uRLBuilder.setTrailingQuery(true);
        }
        String fragment = uri.getFragment();
        if (fragment != null) {
            uRLBuilder.setFragment(fragment);
        }
        return uRLBuilder;
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, URL url) throws URISyntaxException {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(url, "");
        URI uri = url.toURI();
        Intrinsics.checkNotNullExpressionValue(uri, "");
        return takeFrom(uRLBuilder, uri);
    }

    public static final URI toURI(Url url) {
        Intrinsics.checkNotNullParameter(url, "");
        return new URI(url.toString());
    }

    public static final Url Url(URI uri) {
        Intrinsics.checkNotNullParameter(uri, "");
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uri).build();
    }
}
