package io.ktor.http;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJn\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b)\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b-\u0010\u0015R\u0011\u0010/\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b.\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b6\u0010\u0015"}, d2 = {"Lio/ktor/http/Url;", "", "Lio/ktor/http/URLProtocol;", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "", "specifiedPort", "encodedPath", "Lio/ktor/http/Parameters;", "parameters", "fragment", "user", "password", "", "trailingQuery", "<init>", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/lang/String;Lio/ktor/http/Parameters;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Lio/ktor/http/URLProtocol;", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "component5", "()Lio/ktor/http/Parameters;", "component6", "component7", "component8", "component9", "()Z", "copy", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/lang/String;Lio/ktor/http/Parameters;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lio/ktor/http/Url;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getEncodedPath", "getFragment", "getHost", "Lio/ktor/http/Parameters;", "getParameters", "getPassword", "getPort", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "Lio/ktor/http/URLProtocol;", "getProtocol", "I", "getSpecifiedPort", "Z", "getTrailingQuery", "getUser", "Companion"}, k = 1, mv = {1, 4, 1})
public final /* data */ class Url {
    private final String encodedPath;
    private final String fragment;
    private final String host;
    private final Parameters parameters;
    private final String password;
    private final URLProtocol protocol;
    private final int specifiedPort;
    private final boolean trailingQuery;
    private final String user;

    public Url(URLProtocol uRLProtocol, String str, int i, String str2, Parameters parameters, String str3, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(uRLProtocol, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(parameters, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.protocol = uRLProtocol;
        this.host = str;
        this.specifiedPort = i;
        this.encodedPath = str2;
        this.parameters = parameters;
        this.fragment = str3;
        this.user = str4;
        this.password = str5;
        this.trailingQuery = z;
        if ((i <= 0 || 65536 < i) && i != 0) {
            throw new IllegalArgumentException("port must be between 1 and 65536, or 0 if not set".toString());
        }
    }

    public final int getPort() {
        Integer numValueOf = Integer.valueOf(this.specifiedPort);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.protocol.getDefaultPort();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() throws java.io.IOException {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            io.ktor.http.URLProtocol r1 = r4.protocol
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            io.ktor.http.URLProtocol r1 = r4.protocol
            java.lang.String r1 = r1.getName()
            int r2 = r1.hashCode()
            r3 = -1081572750(0xffffffffbf888272, float:-1.0664809)
            if (r2 == r3) goto L35
            r3 = 3143036(0x2ff57c, float:4.404332E-39)
            if (r2 != r3) goto L58
            java.lang.String r2 = "file"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L58
            r1 = r0
            java.lang.Appendable r1 = (java.lang.Appendable) r1
            java.lang.String r2 = r4.host
            java.lang.String r3 = r4.encodedPath
            io.ktor.http.URLBuilderKt.access$appendFile(r1, r2, r3)
            goto L7f
        L35:
            java.lang.String r2 = "mailto"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L58
            java.lang.String r1 = r4.user
            if (r1 == 0) goto L4a
            r2 = r0
            java.lang.Appendable r2 = (java.lang.Appendable) r2
            java.lang.String r3 = r4.host
            io.ktor.http.URLBuilderKt.access$appendMailto(r2, r1, r3)
            goto L7f
        L4a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "User can't be empty."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        L58:
            java.lang.String r1 = "://"
            r0.append(r1)
            java.lang.String r1 = io.ktor.http.URLBuilderKt.getAuthority(r4)
            r0.append(r1)
            java.lang.String r1 = io.ktor.http.URLUtilsKt.getFullPath(r4)
            r0.append(r1)
            java.lang.String r1 = r4.fragment
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L7f
            r1 = 35
            r0.append(r1)
            java.lang.String r1 = r4.fragment
            r0.append(r1)
        L7f:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.Url.toString():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final int hashCode() {
        URLProtocol uRLProtocol = this.protocol;
        int iHashCode = uRLProtocol != null ? uRLProtocol.hashCode() : 0;
        String str = this.host;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        int i = this.specifiedPort;
        String str2 = this.encodedPath;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        Parameters parameters = this.parameters;
        int iHashCode4 = parameters != null ? parameters.hashCode() : 0;
        String str3 = this.fragment;
        int iHashCode5 = str3 != null ? str3.hashCode() : 0;
        String str4 = this.user;
        int iHashCode6 = str4 != null ? str4.hashCode() : 0;
        String str5 = this.password;
        int iHashCode7 = str5 != null ? str5.hashCode() : 0;
        boolean z = this.trailingQuery;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        return (((((((((((((((iHashCode * 31) + iHashCode2) * 31) + i) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + r8;
    }

    public final String getUser() {
        return this.user;
    }

    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    public final String getPassword() {
        return this.password;
    }

    public final Parameters getParameters() {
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

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Url)) {
            return false;
        }
        Url url = (Url) other;
        return Intrinsics.areEqual(this.protocol, url.protocol) && Intrinsics.areEqual(this.host, url.host) && this.specifiedPort == url.specifiedPort && Intrinsics.areEqual(this.encodedPath, url.encodedPath) && Intrinsics.areEqual(this.parameters, url.parameters) && Intrinsics.areEqual(this.fragment, url.fragment) && Intrinsics.areEqual(this.user, url.user) && Intrinsics.areEqual(this.password, url.password) && this.trailingQuery == url.trailingQuery;
    }

    public final Url copy(URLProtocol protocol, String host, int specifiedPort, String encodedPath, Parameters parameters, String fragment, String user, String password, boolean trailingQuery) {
        Intrinsics.checkNotNullParameter(protocol, "");
        Intrinsics.checkNotNullParameter(host, "");
        Intrinsics.checkNotNullParameter(encodedPath, "");
        Intrinsics.checkNotNullParameter(parameters, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        return new Url(protocol, host, specifiedPort, encodedPath, parameters, fragment, user, password, trailingQuery);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFragment() {
        return this.fragment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Parameters getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEncodedPath() {
        return this.encodedPath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final URLProtocol getProtocol() {
        return this.protocol;
    }
}
