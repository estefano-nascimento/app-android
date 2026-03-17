package com.pichillilorenzo.flutter_inappwebview_android.types;

import android.net.http.SslCertificate;
import android.net.http.SslError;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class URLProtectionSpace {
    private String host;
    private Long id;
    private int port;
    private String protocol;
    private String realm;
    private SslCertificate sslCertificate;
    private SslError sslError;

    public String toString() {
        StringBuilder sb = new StringBuilder("URLProtectionSpace{host='");
        sb.append(this.host);
        sb.append("', protocol='");
        sb.append(this.protocol);
        sb.append("', realm='");
        sb.append(this.realm);
        sb.append("', port=");
        sb.append(this.port);
        sb.append(", sslCertificate=");
        sb.append(this.sslCertificate);
        sb.append(", sslError=");
        sb.append(this.sslError);
        sb.append('}');
        return sb.toString();
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, this.host);
        map.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, this.protocol);
        map.put("realm", this.realm);
        map.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, Integer.valueOf(this.port));
        map.put("sslCertificate", SslCertificateExt.toMap(this.sslCertificate));
        map.put("sslError", SslErrorExt.toMap(this.sslError));
        map.put("authenticationMethod", null);
        map.put("distinguishedNames", null);
        map.put("receivesCredentialSecurely", null);
        map.put("isProxy", null);
        map.put("proxyType", null);
        return map;
    }

    public void setSslError(SslError sslError) {
        this.sslError = sslError;
    }

    public void setSslCertificate(SslCertificate sslCertificate) {
        this.sslCertificate = sslCertificate;
    }

    public void setRealm(String str) {
        this.realm = str;
    }

    public void setProtocol(String str) {
        this.protocol = str;
    }

    public void setPort(int i) {
        this.port = i;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public int hashCode() {
        int iHashCode = this.host.hashCode();
        int iHashCode2 = this.protocol.hashCode();
        String str = this.realm;
        int iHashCode3 = str != null ? str.hashCode() : 0;
        int i = this.port;
        SslCertificate sslCertificate = this.sslCertificate;
        int iHashCode4 = sslCertificate != null ? sslCertificate.hashCode() : 0;
        SslError sslError = this.sslError;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i) * 31) + iHashCode4) * 31) + (sslError != null ? sslError.hashCode() : 0);
    }

    public SslError getSslError() {
        return this.sslError;
    }

    public SslCertificate getSslCertificate() {
        return this.sslCertificate;
    }

    public String getRealm() {
        return this.realm;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public int getPort() {
        return this.port;
    }

    public Long getId() {
        return this.id;
    }

    public String getHost() {
        return this.host;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        URLProtectionSpace uRLProtectionSpace = (URLProtectionSpace) obj;
        if (this.port != uRLProtectionSpace.port || !this.host.equals(uRLProtectionSpace.host) || !this.protocol.equals(uRLProtectionSpace.protocol)) {
            return false;
        }
        String str = this.realm;
        if (str == null ? uRLProtectionSpace.realm != null : !str.equals(uRLProtectionSpace.realm)) {
            return false;
        }
        SslCertificate sslCertificate = this.sslCertificate;
        if (sslCertificate == null ? uRLProtectionSpace.sslCertificate != null : !sslCertificate.equals(uRLProtectionSpace.sslCertificate)) {
            return false;
        }
        SslError sslError = this.sslError;
        SslError sslError2 = uRLProtectionSpace.sslError;
        return sslError != null ? sslError.equals(sslError2) : sslError2 == null;
    }

    public URLProtectionSpace(String str, String str2, String str3, int i, SslCertificate sslCertificate, SslError sslError) {
        this.host = str;
        this.protocol = str2;
        this.realm = str3;
        this.port = i;
        this.sslCertificate = sslCertificate;
        this.sslError = sslError;
    }

    public URLProtectionSpace(Long l, String str, String str2, String str3, int i) {
        this.id = l;
        this.host = str;
        this.protocol = str2;
        this.realm = str3;
        this.port = i;
    }
}
