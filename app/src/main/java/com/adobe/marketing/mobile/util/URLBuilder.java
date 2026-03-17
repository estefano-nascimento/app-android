package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.dynatrace.android.agent.Global;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class URLBuilder {
    private boolean sslEnabled = true;
    private String path = "";
    private String query = "";
    private String server = "";

    public enum EncodeType {
        NONE(1),
        ENCODE(2);

        public final int id;

        EncodeType(int i) {
            this.id = i;
        }
    }

    public URLBuilder addPath(String str) {
        if (str != null && str.length() != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.path);
            sb.append("/");
            sb.append(UrlUtils.urlEncode(str));
            this.path = sb.toString();
        }
        return this;
    }

    public URLBuilder addQueryParameters(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                addQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    public URLBuilder addQueryParameter(String str, String str2) {
        if (StringUtils.isNullOrEmpty(str) || StringUtils.isNullOrEmpty(str2)) {
            return this;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(UrlUtils.urlEncode(str));
        sb.append("=");
        sb.append(UrlUtils.urlEncode(str2));
        return addQuery(sb.toString(), EncodeType.NONE);
    }

    public URLBuilder addQuery(String str) {
        return addQuery(str, EncodeType.ENCODE);
    }

    public URLBuilder addQuery(String str, EncodeType encodeType) {
        if (str != null && str.length() != 0) {
            if (encodeType == EncodeType.ENCODE) {
                str = UrlUtils.urlEncode(str);
            }
            String str2 = this.query;
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.query);
                sb.append("&");
                sb.append(str);
                str = sb.toString();
            }
            this.query = str;
        }
        return this;
    }

    public String build() {
        if (StringUtils.isNullOrEmpty(this.server)) {
            Log.error("URLBuilder", "Failed to generate the URL for (server:%s,  path:%s, query:%s)", this.server, this.path, this.query);
            return null;
        }
        String str = this.query;
        boolean z = str != null && str.length() > 0;
        Object[] objArr = new Object[5];
        objArr[0] = this.sslEnabled ? "https" : "http";
        objArr[1] = this.server;
        objArr[2] = this.path;
        objArr[3] = z ? Global.QUESTION : "";
        objArr[4] = this.query;
        String str2 = String.format("%s://%s%s%s%s", objArr);
        try {
            new URL(str2).toURI();
            return str2;
        } catch (Exception e) {
            Log.error(CoreConstants.LOG_TAG, "URLBuilder", "Failed to generate the URL for (server:%s,  path:%s, query:%s) (%s)", this.server, this.path, this.query, e);
            return null;
        }
    }

    public URLBuilder setServer(String str) {
        this.server = str;
        return this;
    }

    public URLBuilder enableSSL(boolean z) {
        this.sslEnabled = z;
        return this;
    }
}
