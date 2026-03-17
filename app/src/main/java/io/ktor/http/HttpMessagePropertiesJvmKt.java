package io.ktor.http;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0007¢\u0006\u0004\b\u0001\u0010\b\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\n¢\u0006\u0004\b\t\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0000*\u00020\u0007¢\u0006\u0004\b\u000f\u0010\b\u001a\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0000*\u00020\n¢\u0006\u0004\b\u000f\u0010\u000b\"\u0014\u0010\u0013\u001a\u00020\u00108CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Ljava/util/Date;", "date", "", "formatHttpDate", "(Ljava/util/Date;)Ljava/lang/String;", "parseHttpDate", "(Ljava/lang/String;)Ljava/util/Date;", "Lio/ktor/http/HttpMessage;", "(Lio/ktor/http/HttpMessage;)Ljava/util/Date;", "expires", "Lio/ktor/http/HttpMessageBuilder;", "(Lio/ktor/http/HttpMessageBuilder;)Ljava/util/Date;", "", "ifModifiedSince", "(Lio/ktor/http/HttpMessageBuilder;Ljava/util/Date;)V", "lastModified", "Ljava/text/SimpleDateFormat;", "getHTTP_DATE_FORMAT", "()Ljava/text/SimpleDateFormat;", "HTTP_DATE_FORMAT"}, k = 2, mv = {1, 4, 1})
public final class HttpMessagePropertiesJvmKt {
    private static final SimpleDateFormat getHTTP_DATE_FORMAT() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private static final Date parseHttpDate(String str) throws ParseException {
        Date date = getHTTP_DATE_FORMAT().parse(str);
        Intrinsics.checkNotNullExpressionValue(date, "");
        return date;
    }

    private static final String formatHttpDate(Date date) {
        String str = getHTTP_DATE_FORMAT().format(date);
        Intrinsics.checkNotNullExpressionValue(str, "");
        return str;
    }

    public static final void ifModifiedSince(HttpMessageBuilder httpMessageBuilder, Date date) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        Intrinsics.checkNotNullParameter(date, "");
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getIfModifiedSince(), formatHttpDate(date));
    }

    public static final Date lastModified(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        String str = httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getLastModified());
        if (str != null) {
            return parseHttpDate(str);
        }
        return null;
    }

    public static final Date expires(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.checkNotNullParameter(httpMessageBuilder, "");
        String str = httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getExpires());
        if (str != null) {
            return parseHttpDate(str);
        }
        return null;
    }

    public static final Date lastModified(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getLastModified());
        if (str != null) {
            return parseHttpDate(str);
        }
        return null;
    }

    public static final Date expires(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getExpires());
        if (str != null) {
            return parseHttpDate(str);
        }
        return null;
    }

    public static final Date date(HttpMessage httpMessage) {
        Intrinsics.checkNotNullParameter(httpMessage, "");
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getDate());
        if (str != null) {
            return parseHttpDate(str);
        }
        return null;
    }
}
