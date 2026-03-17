package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class URLAuthenticationChallenge {
    private URLProtectionSpace protectionSpace;

    public String toString() {
        StringBuilder sb = new StringBuilder("URLAuthenticationChallenge{protectionSpace=");
        sb.append(this.protectionSpace);
        sb.append('}');
        return sb.toString();
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("protectionSpace", this.protectionSpace.toMap());
        return map;
    }

    public void setProtectionSpace(URLProtectionSpace uRLProtectionSpace) {
        this.protectionSpace = uRLProtectionSpace;
    }

    public int hashCode() {
        return this.protectionSpace.hashCode();
    }

    public URLProtectionSpace getProtectionSpace() {
        return this.protectionSpace;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.protectionSpace.equals(((URLAuthenticationChallenge) obj).protectionSpace);
    }

    public URLAuthenticationChallenge(URLProtectionSpace uRLProtectionSpace) {
        this.protectionSpace = uRLProtectionSpace;
    }
}
