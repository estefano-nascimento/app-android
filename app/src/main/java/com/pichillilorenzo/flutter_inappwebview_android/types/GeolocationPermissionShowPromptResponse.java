package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class GeolocationPermissionShowPromptResponse {
    boolean allow;
    private String origin;
    boolean retain;

    public String toString() {
        StringBuilder sb = new StringBuilder("GeolocationPermissionShowPromptResponse{origin='");
        sb.append(this.origin);
        sb.append("', allow=");
        sb.append(this.allow);
        sb.append(", retain=");
        sb.append(this.retain);
        sb.append('}');
        return sb.toString();
    }

    public void setRetain(boolean z) {
        this.retain = z;
    }

    public void setOrigin(String str) {
        this.origin = str;
    }

    public void setAllow(boolean z) {
        this.allow = z;
    }

    public boolean isRetain() {
        return this.retain;
    }

    public boolean isAllow() {
        return this.allow;
    }

    public int hashCode() {
        return (((this.origin.hashCode() * 31) + (this.allow ? 1 : 0)) * 31) + (this.retain ? 1 : 0);
    }

    public String getOrigin() {
        return this.origin;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeolocationPermissionShowPromptResponse geolocationPermissionShowPromptResponse = (GeolocationPermissionShowPromptResponse) obj;
        if (this.allow == geolocationPermissionShowPromptResponse.allow && this.retain == geolocationPermissionShowPromptResponse.retain) {
            return this.origin.equals(geolocationPermissionShowPromptResponse.origin);
        }
        return false;
    }

    public static GeolocationPermissionShowPromptResponse fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new GeolocationPermissionShowPromptResponse((String) map.get("origin"), ((Boolean) map.get("allow")).booleanValue(), ((Boolean) map.get("retain")).booleanValue());
    }

    public GeolocationPermissionShowPromptResponse(String str, boolean z, boolean z2) {
        this.origin = str;
        this.allow = z;
        this.retain = z2;
    }
}
