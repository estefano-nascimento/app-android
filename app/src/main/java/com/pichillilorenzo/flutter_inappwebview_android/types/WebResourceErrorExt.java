package com.pichillilorenzo.flutter_inappwebview_android.types;

import android.webkit.WebResourceError;
import androidx.webkit.WebResourceErrorCompat;
import androidx.webkit.WebViewFeature;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class WebResourceErrorExt {
    private String description;
    private int type;

    public String toString() {
        StringBuilder sb = new StringBuilder("WebResourceErrorExt{type=");
        sb.append(this.type);
        sb.append(", description='");
        sb.append(this.description);
        sb.append("'}");
        return sb.toString();
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(getType()));
        map.put("description", getDescription());
        return map;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int hashCode() {
        return (this.type * 31) + this.description.hashCode();
    }

    public int getType() {
        return this.type;
    }

    public String getDescription() {
        return this.description;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WebResourceErrorExt webResourceErrorExt = (WebResourceErrorExt) obj;
        if (this.type != webResourceErrorExt.type) {
            return false;
        }
        return this.description.equals(webResourceErrorExt.description);
    }

    public static WebResourceErrorExt fromWebResourceError(WebResourceErrorCompat webResourceErrorCompat) {
        return new WebResourceErrorExt(WebViewFeature.FlutterError("WEB_RESOURCE_ERROR_GET_CODE") ? webResourceErrorCompat.FlutterError() : -1, WebViewFeature.FlutterError("WEB_RESOURCE_ERROR_GET_DESCRIPTION") ? webResourceErrorCompat.IsEnabledMessageCompanion().toString() : "");
    }

    public static WebResourceErrorExt fromWebResourceError(WebResourceError webResourceError) {
        return new WebResourceErrorExt(webResourceError.getErrorCode(), webResourceError.getDescription().toString());
    }

    public WebResourceErrorExt(int i, String str) {
        this.type = i;
        this.description = str;
    }
}
