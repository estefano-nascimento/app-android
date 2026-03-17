package io.ktor.http;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b \u0018\u0000 A2\u00020\u0001:\u0001ABe\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00028\u0000\"\f\b\u0000\u0010\u0014*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00002\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u001d\"\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\u001f\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040!¢\u0006\u0004\b\u001f\u0010\"R\"\u0010\n\u001a\u00020\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010&R\"\u0010\r\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010#\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010&R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b.\u0010\u001c\"\u0004\b/\u0010&R\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u000f\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010&"}, d2 = {"Lio/ktor/http/URLBuilder;", "", "Lio/ktor/http/URLProtocol;", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "user", "password", "encodedPath", "Lio/ktor/http/ParametersBuilder;", "parameters", "fragment", "", "trailingQuery", "<init>", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/ParametersBuilder;Ljava/lang/String;Z)V", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "A", "out", "appendTo", "(Ljava/lang/Appendable;)Ljava/lang/Appendable;", "Lio/ktor/http/Url;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lio/ktor/http/Url;", "buildString", "()Ljava/lang/String;", "", "components", "path", "([Ljava/lang/String;)Lio/ktor/http/URLBuilder;", "", "(Ljava/util/List;)Lio/ktor/http/URLBuilder;", "Ljava/lang/String;", "getEncodedPath", "setEncodedPath", "(Ljava/lang/String;)V", "getFragment", "setFragment", "getHost", "setHost", "Lio/ktor/http/ParametersBuilder;", "getParameters", "()Lio/ktor/http/ParametersBuilder;", "getPassword", "setPassword", "I", "getPort", "()I", "setPort", "(I)V", "Lio/ktor/http/URLProtocol;", "getProtocol", "()Lio/ktor/http/URLProtocol;", "setProtocol", "(Lio/ktor/http/URLProtocol;)V", "Z", "getTrailingQuery", "()Z", "setTrailingQuery", "(Z)V", "getUser", "setUser", "Companion"}, k = 1, mv = {1, 4, 1})
public final class URLBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String encodedPath;
    private String fragment;
    private String host;
    private final ParametersBuilder parameters;
    private String password;
    private int port;
    private URLProtocol protocol;
    private boolean trailingQuery;
    private String user;

    public URLBuilder(URLProtocol uRLProtocol, String str, int i, String str2, String str3, String str4, ParametersBuilder parametersBuilder, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(uRLProtocol, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(parametersBuilder, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.protocol = uRLProtocol;
        this.host = str;
        this.port = i;
        this.user = str2;
        this.password = str3;
        this.encodedPath = str4;
        this.parameters = parametersBuilder;
        this.fragment = str5;
        this.trailingQuery = z;
        String originHost = URLBuilderJvmKt.getOriginHost(INSTANCE);
        if (originHost != null) {
            URLParserKt.takeFrom(this, originHost);
        }
        if (this.encodedPath.length() == 0) {
            this.encodedPath = "/";
        }
    }

    public /* synthetic */ URLBuilder(URLProtocol uRLProtocol, String str, int i, String str2, String str3, String str4, ParametersBuilder parametersBuilder, String str5, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? URLProtocol.INSTANCE.getHTTP() : uRLProtocol, (i2 & 2) != 0 ? "localhost" : str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? "/" : str4, (i2 & 64) != 0 ? new ParametersBuilder(0, 1, null) : parametersBuilder, (i2 & 128) != 0 ? "" : str5, (i2 & 256) == 0 ? z : false);
    }

    public final URLBuilder path(String... components) {
        Intrinsics.checkNotNullParameter(components, "");
        path(ArraysKt.asList(components));
        return this;
    }

    public final URLBuilder path(List<String> components) {
        Intrinsics.checkNotNullParameter(components, "");
        this.encodedPath = CollectionsKt.joinToString$default(components, "/", "/", null, 0, null, new Function1<String, CharSequence>() { // from class: io.ktor.http.URLBuilder.path.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "");
                return CodecsKt.encodeURLQueryComponent$default(str, false, false, null, 7, null);
            }
        }, 28, null);
        return this;
    }

    private final <A extends Appendable> A appendTo(A out) throws IOException {
        out.append(this.protocol.getName());
        String name = this.protocol.getName();
        int iHashCode = name.hashCode();
        if (iHashCode != -1081572750) {
            if (iHashCode == 3143036 && name.equals(Constants.FILE)) {
                URLBuilderKt.appendFile(out, this.host, this.encodedPath);
                return out;
            }
        } else if (name.equals("mailto")) {
            URLBuilderKt.appendMailto(out, URLBuilderKt.getUserAndPassword(this), this.encodedPath);
            return out;
        }
        out.append("://");
        out.append(URLBuilderKt.getAuthority(this));
        URLUtilsKt.appendUrlFullPath(out, this.encodedPath, this.parameters, this.trailingQuery);
        if (this.fragment.length() > 0) {
            out.append('#');
            out.append(CodecsKt.encodeURLQueryComponent$default(this.fragment, false, false, null, 7, null));
        }
        return out;
    }

    public final String buildString() {
        String string = ((StringBuilder) appendTo(new StringBuilder(256))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public final Url build() {
        return new Url(this.protocol, this.host, this.port, this.encodedPath, this.parameters.build(), this.fragment, this.user, this.password, this.trailingQuery);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/http/URLBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setUser(String str) {
        this.user = str;
    }

    public final void setTrailingQuery(boolean z) {
        this.trailingQuery = z;
    }

    public final void setProtocol(URLProtocol uRLProtocol) {
        Intrinsics.checkNotNullParameter(uRLProtocol, "");
        this.protocol = uRLProtocol;
    }

    public final void setPort(int i) {
        this.port = i;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final void setHost(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.host = str;
    }

    public final void setFragment(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.fragment = str;
    }

    public final void setEncodedPath(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.encodedPath = str;
    }

    public final String getUser() {
        return this.user;
    }

    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getPassword() {
        return this.password;
    }

    public final ParametersBuilder getParameters() {
        return this.parameters;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getFragment() {
        return this.fragment;
    }

    public final String getEncodedPath() {
        return this.encodedPath;
    }

    public URLBuilder() {
        this(null, null, 0, null, null, null, null, null, false, 511, null);
    }
}
