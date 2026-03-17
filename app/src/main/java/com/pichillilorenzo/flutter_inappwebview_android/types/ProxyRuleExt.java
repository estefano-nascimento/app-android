package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ProxyRuleExt {
    private String schemeFilter;
    private String url;

    public String toString() {
        StringBuilder sb = new StringBuilder("ProxyRuleExt{schemeFilter='");
        sb.append(this.schemeFilter);
        sb.append("', url='");
        sb.append(this.url);
        sb.append("'}");
        return sb.toString();
    }

    public Map<String, String> toMap() {
        HashMap map = new HashMap();
        map.put("url", this.url);
        map.put("schemeFilter", this.schemeFilter);
        return map;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setSchemeFilter(String str) {
        this.schemeFilter = str;
    }

    public int hashCode() {
        String str = this.schemeFilter;
        return ((str != null ? str.hashCode() : 0) * 31) + this.url.hashCode();
    }

    public String getUrl() {
        return this.url;
    }

    public String getSchemeFilter() {
        return this.schemeFilter;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ProxyRuleExt proxyRuleExt = (ProxyRuleExt) obj;
        String str = this.schemeFilter;
        if (str == null ? proxyRuleExt.schemeFilter == null : str.equals(proxyRuleExt.schemeFilter)) {
            return this.url.equals(proxyRuleExt.url);
        }
        return false;
    }

    public static ProxyRuleExt fromMap(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        return new ProxyRuleExt(map.get("schemeFilter"), map.get("url"));
    }

    public ProxyRuleExt(String str, String str2) {
        this.schemeFilter = str;
        this.url = str2;
    }
}
