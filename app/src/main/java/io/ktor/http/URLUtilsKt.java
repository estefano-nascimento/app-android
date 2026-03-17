package io.ktor.http;

import com.dynatrace.android.agent.Global;
import com.fasterxml.jackson.core.JsonPointer;
import io.ktor.util.StringValuesKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\f\u001a/\u0010\u0015\u001a\u00020\u0014*\u00060\rj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0015\u001a\u00020\u0014*\u00060\rj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0018\u001a\u0019\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001b\"\u0015\u0010\u001e\u001a\u00020\u0007*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0015\u0010 \u001a\u00020\u0007*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d"}, d2 = {"Lio/ktor/http/URLBuilder;", "builder", "URLBuilder", "(Lio/ktor/http/URLBuilder;)Lio/ktor/http/URLBuilder;", "Lio/ktor/http/Url;", "url", "(Lio/ktor/http/Url;)Lio/ktor/http/URLBuilder;", "", "urlString", "(Ljava/lang/String;)Lio/ktor/http/URLBuilder;", "Url", "(Lio/ktor/http/URLBuilder;)Lio/ktor/http/Url;", "(Ljava/lang/String;)Lio/ktor/http/Url;", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "encodedPath", "Lio/ktor/http/Parameters;", "queryParameters", "", "trailingQuery", "", "appendUrlFullPath", "(Ljava/lang/Appendable;Ljava/lang/String;Lio/ktor/http/Parameters;Z)V", "Lio/ktor/http/ParametersBuilder;", "(Ljava/lang/Appendable;Ljava/lang/String;Lio/ktor/http/ParametersBuilder;Z)V", "takeFrom", "(Lio/ktor/http/URLBuilder;Lio/ktor/http/URLBuilder;)Lio/ktor/http/URLBuilder;", "(Lio/ktor/http/URLBuilder;Lio/ktor/http/Url;)Lio/ktor/http/URLBuilder;", "getFullPath", "(Lio/ktor/http/Url;)Ljava/lang/String;", "fullPath", "getHostWithPort", "hostWithPort"}, k = 2, mv = {1, 4, 1})
public final class URLUtilsKt {
    public static final Url Url(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return URLBuilder(str).build();
    }

    public static final Url Url(URLBuilder uRLBuilder) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uRLBuilder).build();
    }

    public static final URLBuilder URLBuilder(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return URLParserKt.takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), str);
    }

    public static final URLBuilder URLBuilder(Url url) {
        Intrinsics.checkNotNullParameter(url, "");
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), url);
    }

    public static final URLBuilder URLBuilder(URLBuilder uRLBuilder) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uRLBuilder);
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(uRLBuilder2, "");
        uRLBuilder.setProtocol(uRLBuilder2.getProtocol());
        uRLBuilder.setHost(uRLBuilder2.getHost());
        uRLBuilder.setPort(uRLBuilder2.getPort());
        uRLBuilder.setEncodedPath(uRLBuilder2.getEncodedPath());
        uRLBuilder.setUser(uRLBuilder2.getUser());
        uRLBuilder.setPassword(uRLBuilder2.getPassword());
        StringValuesKt.appendAll(uRLBuilder.getParameters(), uRLBuilder2.getParameters());
        uRLBuilder.setFragment(uRLBuilder2.getFragment());
        uRLBuilder.setTrailingQuery(uRLBuilder2.getTrailingQuery());
        return uRLBuilder;
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, Url url) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(url, "");
        uRLBuilder.setProtocol(url.getProtocol());
        uRLBuilder.setHost(url.getHost());
        uRLBuilder.setPort(url.getSpecifiedPort());
        uRLBuilder.setEncodedPath(url.getEncodedPath());
        uRLBuilder.setUser(url.getUser());
        uRLBuilder.setPassword(url.getPassword());
        uRLBuilder.getParameters().appendAll(url.getParameters());
        uRLBuilder.setFragment(url.getFragment());
        uRLBuilder.setTrailingQuery(url.getTrailingQuery());
        return uRLBuilder;
    }

    public static final String getFullPath(Url url) throws IOException {
        Intrinsics.checkNotNullParameter(url, "");
        StringBuilder sb = new StringBuilder();
        appendUrlFullPath(sb, url.getEncodedPath(), url.getParameters(), url.getTrailingQuery());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String getHostWithPort(Url url) {
        Intrinsics.checkNotNullParameter(url, "");
        StringBuilder sb = new StringBuilder();
        sb.append(url.getHost());
        sb.append(':');
        sb.append(url.getPort());
        return sb.toString();
    }

    public static final void appendUrlFullPath(Appendable appendable, String str, Parameters parameters, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(appendable, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(parameters, "");
        String str2 = str;
        if ((!StringsKt.isBlank(str2)) && !StringsKt.startsWith$default(str, "/", false, 2, (Object) null)) {
            appendable.append(JsonPointer.SEPARATOR);
        }
        appendable.append(str2);
        if (!parameters.isEmpty() || z) {
            appendable.append(Global.QUESTION);
        }
        HttpUrlEncodedKt.formUrlEncodeTo(parameters, appendable);
    }

    public static final void appendUrlFullPath(Appendable appendable, String str, ParametersBuilder parametersBuilder, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(appendable, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(parametersBuilder, "");
        String str2 = str;
        if ((!StringsKt.isBlank(str2)) && !StringsKt.startsWith$default(str, "/", false, 2, (Object) null)) {
            appendable.append(JsonPointer.SEPARATOR);
        }
        appendable.append(str2);
        if (!parametersBuilder.isEmpty() || z) {
            appendable.append(Global.QUESTION);
        }
        HttpUrlEncodedKt.formUrlEncodeTo(parametersBuilder, appendable);
    }
}
