package io.ktor.http;

import io.ktor.http.auth.HttpAuthHeader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006*\u00020\t¢\u0006\u0004\b\u0007\u0010\n\u001a!\u0010\u0007\u001a\u0004\u0018\u00010\u000b*\u00020\t2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\f\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\t¢\u0006\u0004\b\u000e\u0010\u0010\u001a\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u000e\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\t¢\u0006\u0004\b\u0015\u0010\u0017\u001a\u0019\u0010\u0015\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0019\u001a\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0001*\u00020\t¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\t¢\u0006\u0004\b\u001e\u0010 \u001a\u0019\u0010\"\u001a\u00020\u000b*\u00020\t2\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010%\u001a\u00020\u000b*\u00020\t2\u0006\u0010$\u001a\u00020\u0011¢\u0006\u0004\b%\u0010\u0013\u001a\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0001*\u00020\u0000¢\u0006\u0004\b&\u0010\u0004\u001a\u0019\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0001*\u00020\u001dH\u0000¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010*\u001a\u00020\u000b*\u00020\t2\u0006\u0010)\u001a\u00020\u001d¢\u0006\u0004\b*\u0010#\u001a\u0019\u0010+\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b+\u0010\u0004\u001a\u0019\u0010+\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0001*\u00020\t¢\u0006\u0004\b+\u0010\u001c"}, d2 = {"Lio/ktor/http/HttpMessage;", "", "Lio/ktor/http/HeaderValue;", "cacheControl", "(Lio/ktor/http/HttpMessage;)Ljava/util/List;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/FlutterError;", HttpAuthHeader.Parameters.Charset, "(Lio/ktor/http/HttpMessage;)Ljava/nio/charset/Charset;", "Lio/ktor/http/HttpMessageBuilder;", "(Lio/ktor/http/HttpMessageBuilder;)Ljava/nio/charset/Charset;", "", "(Lio/ktor/http/HttpMessageBuilder;Ljava/nio/charset/Charset;)Lkotlin/Unit;", "", "contentLength", "(Lio/ktor/http/HttpMessage;)Ljava/lang/Long;", "(Lio/ktor/http/HttpMessageBuilder;)Ljava/lang/Long;", "", "length", "(Lio/ktor/http/HttpMessageBuilder;I)V", "Lio/ktor/http/ContentType;", "contentType", "(Lio/ktor/http/HttpMessage;)Lio/ktor/http/ContentType;", "(Lio/ktor/http/HttpMessageBuilder;)Lio/ktor/http/ContentType;", "type", "(Lio/ktor/http/HttpMessageBuilder;Lio/ktor/http/ContentType;)V", "Lio/ktor/http/Cookie;", "cookies", "(Lio/ktor/http/HttpMessageBuilder;)Ljava/util/List;", "", "etag", "(Lio/ktor/http/HttpMessage;)Ljava/lang/String;", "(Lio/ktor/http/HttpMessageBuilder;)Ljava/lang/String;", "value", "ifNoneMatch", "(Lio/ktor/http/HttpMessageBuilder;Ljava/lang/String;)V", "seconds", "maxAge", "setCookie", "splitSetCookieHeader", "(Ljava/lang/String;)Ljava/util/List;", "content", "userAgent", "vary"}, k = 2, mv = {1, 4, 1})
public final class HttpMessagePropertiesKt {
    public static final void contentType(HttpMessageBuilder httpMessageBuilder, ContentType contentType) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        Intrinsics.checkNotNullParameter(contentType, "");
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getContentType(), contentType.toString());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Content-Length is controlled by underlying engine. Don't specify it explicitly.")
    public static final void contentLength(HttpMessageBuilder httpMessageBuilder, int i) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getContentLength(), String.valueOf(i));
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use content with particular content type and charset instead")
    public static final Unit charset(HttpMessageBuilder httpMessageBuilder, Charset charset) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        Intrinsics.checkNotNullParameter(charset, "");
        ContentType contentType = contentType(httpMessageBuilder);
        if (contentType == null) {
            return null;
        }
        contentType(httpMessageBuilder, ContentTypesKt.withCharset(contentType, charset));
        return Unit.INSTANCE;
    }

    public static final void maxAge(HttpMessageBuilder httpMessageBuilder, int i) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        HeadersBuilder headers = httpMessageBuilder.getHeaders();
        String cacheControl = HttpHeaders.INSTANCE.getCacheControl();
        StringBuilder sb = new StringBuilder("max-age=");
        sb.append(i);
        headers.append(cacheControl, sb.toString());
    }

    public static final void ifNoneMatch(HttpMessageBuilder httpMessageBuilder, String str) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getIfNoneMatch(), str);
    }

    public static final void userAgent(HttpMessageBuilder httpMessageBuilder, String str) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getUserAgent(), str);
    }

    public static final ContentType contentType(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        String str = httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getContentType());
        if (str != null) {
            return ContentType.INSTANCE.parse(str);
        }
        return null;
    }

    public static final Charset charset(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        ContentType contentType = contentType(httpMessageBuilder);
        if (contentType != null) {
            return ContentTypesKt.charset(contentType);
        }
        return null;
    }

    public static final String etag(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        return httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getETag());
    }

    public static final List<String> vary(HttpMessageBuilder httpMessageBuilder) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        String str = httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getVary());
        if (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        List<String> list = listSplit$default;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str2 : list) {
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            arrayList.add(StringsKt.trim((CharSequence) str2).toString());
        }
        return arrayList;
    }

    public static final Long contentLength(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        String str = httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public static final ContentType contentType(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getContentType());
        if (str != null) {
            return ContentType.INSTANCE.parse(str);
        }
        return null;
    }

    public static final Charset charset(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        ContentType contentType = contentType(httpMessage);
        if (contentType != null) {
            return ContentTypesKt.charset(contentType);
        }
        return null;
    }

    public static final String etag(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        return httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getETag());
    }

    public static final List<String> vary(HttpMessage httpMessage) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(httpMessage, "");
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getVary());
        if (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        List<String> list = listSplit$default;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str2 : list) {
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            arrayList.add(StringsKt.trim((CharSequence) str2).toString());
        }
        return arrayList;
    }

    public static final Long contentLength(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public static final List<Cookie> setCookie(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        List<String> all = httpMessage.getHeaders().getAll(HttpHeaders.INSTANCE.getSetCookie());
        if (all == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, splitSetCookieHeader((String) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(CookieKt.parseServerSetCookieHeader((String) it2.next()));
        }
        return arrayList3;
    }

    public static final List<Cookie> cookies(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        List<String> all = httpMessageBuilder.getHeaders().getAll(HttpHeaders.INSTANCE.getSetCookie());
        if (all == null) {
            return CollectionsKt.emptyList();
        }
        List<String> list = all;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CookieKt.parseServerSetCookieHeader((String) it.next()));
        }
        return arrayList;
    }

    public static final List<HeaderValue> cacheControl(HttpMessage httpMessage) {
        List<HeaderValue> headerValue;
        Intrinsics.checkNotNullParameter(httpMessage, "");
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getCacheControl());
        return (str == null || (headerValue = HttpHeaderValueParserKt.parseHeaderValue(str)) == null) ? CollectionsKt.emptyList() : headerValue;
    }

    public static final List<String> splitSetCookieHeader(String str) {
        int i;
        int iIndexOf$default;
        int i2;
        Intrinsics.checkNotNullParameter(str, "");
        String str2 = str;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str2, ',', 0, false, 6, (Object) null);
        if (iIndexOf$default2 == -1) {
            return CollectionsKt.listOf(str);
        }
        ArrayList arrayList = new ArrayList();
        int iIndexOf$default3 = StringsKt.indexOf$default((CharSequence) str2, '=', iIndexOf$default2, false, 4, (Object) null);
        int i3 = iIndexOf$default2;
        int iIndexOf$default4 = StringsKt.indexOf$default((CharSequence) str2, ';', iIndexOf$default2, false, 4, (Object) null);
        int iIndexOf$default5 = iIndexOf$default3;
        int i4 = 0;
        while (i4 < str.length() && i3 > 0) {
            if (iIndexOf$default5 < i3) {
                iIndexOf$default5 = StringsKt.indexOf$default((CharSequence) str2, '=', i3, false, 4, (Object) null);
            }
            int i5 = i3;
            int i6 = iIndexOf$default5;
            while (true) {
                i = i5 + 1;
                iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, ',', i, false, 4, (Object) null);
                if (iIndexOf$default < 0 || iIndexOf$default >= i6) {
                    break;
                }
                i5 = iIndexOf$default;
            }
            if (iIndexOf$default4 < i5) {
                i2 = iIndexOf$default;
                iIndexOf$default4 = StringsKt.indexOf$default((CharSequence) str2, ';', i5, false, 4, (Object) null);
            } else {
                i2 = iIndexOf$default;
            }
            if (i6 < 0) {
                String strSubstring = str.substring(i4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                arrayList.add(strSubstring);
                return arrayList;
            }
            if (iIndexOf$default4 == -1 || iIndexOf$default4 > i6) {
                String strSubstring2 = str.substring(i4, i5);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                arrayList.add(strSubstring2);
                i4 = i;
            }
            iIndexOf$default5 = i6;
            i3 = i2;
        }
        if (i4 < str.length()) {
            String strSubstring3 = str.substring(i4);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
            arrayList.add(strSubstring3);
        }
        return arrayList;
    }
}
