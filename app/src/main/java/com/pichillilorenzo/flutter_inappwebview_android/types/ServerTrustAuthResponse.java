package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ServerTrustAuthResponse {
    private Integer action;

    public String toString() {
        StringBuilder sb = new StringBuilder("ServerTrustAuthResponse{action=");
        sb.append(this.action);
        sb.append('}');
        return sb.toString();
    }

    public void setAction(Integer num) {
        this.action = num;
    }

    public int hashCode() {
        Integer num = this.action;
        if (num != null) {
            return num.hashCode();
        }
        return 0;
    }

    public Integer getAction() {
        return this.action;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Integer num = this.action;
        Integer num2 = ((ServerTrustAuthResponse) obj).action;
        return num != null ? num.equals(num2) : num2 == null;
    }

    public static ServerTrustAuthResponse fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new ServerTrustAuthResponse((Integer) map.get("action"));
    }

    public ServerTrustAuthResponse(Integer num) {
        this.action = num;
    }
}
