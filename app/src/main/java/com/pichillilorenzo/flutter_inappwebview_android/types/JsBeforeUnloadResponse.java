package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class JsBeforeUnloadResponse {
    private Integer action;
    private String cancelButtonTitle;
    private String confirmButtonTitle;
    private boolean handledByClient;
    private String message;

    public String toString() {
        StringBuilder sb = new StringBuilder("JsConfirmResponse{message='");
        sb.append(this.message);
        sb.append("', confirmButtonTitle='");
        sb.append(this.confirmButtonTitle);
        sb.append("', cancelButtonTitle='");
        sb.append(this.cancelButtonTitle);
        sb.append("', handledByClient=");
        sb.append(this.handledByClient);
        sb.append(", action=");
        sb.append(this.action);
        sb.append('}');
        return sb.toString();
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setHandledByClient(boolean z) {
        this.handledByClient = z;
    }

    public void setConfirmButtonTitle(String str) {
        this.confirmButtonTitle = str;
    }

    public void setCancelButtonTitle(String str) {
        this.cancelButtonTitle = str;
    }

    public void setAction(Integer num) {
        this.action = num;
    }

    public boolean isHandledByClient() {
        return this.handledByClient;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.confirmButtonTitle;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.cancelButtonTitle;
        int iHashCode3 = str3 != null ? str3.hashCode() : 0;
        boolean z = this.handledByClient;
        Integer num = this.action;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (z ? 1 : 0)) * 31) + (num != null ? num.hashCode() : 0);
    }

    public String getMessage() {
        return this.message;
    }

    public String getConfirmButtonTitle() {
        return this.confirmButtonTitle;
    }

    public String getCancelButtonTitle() {
        return this.cancelButtonTitle;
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
        JsBeforeUnloadResponse jsBeforeUnloadResponse = (JsBeforeUnloadResponse) obj;
        if (this.handledByClient != jsBeforeUnloadResponse.handledByClient) {
            return false;
        }
        String str = this.message;
        if (str == null ? jsBeforeUnloadResponse.message != null : !str.equals(jsBeforeUnloadResponse.message)) {
            return false;
        }
        String str2 = this.confirmButtonTitle;
        if (str2 == null ? jsBeforeUnloadResponse.confirmButtonTitle != null : !str2.equals(jsBeforeUnloadResponse.confirmButtonTitle)) {
            return false;
        }
        String str3 = this.cancelButtonTitle;
        if (str3 == null ? jsBeforeUnloadResponse.cancelButtonTitle != null : !str3.equals(jsBeforeUnloadResponse.cancelButtonTitle)) {
            return false;
        }
        Integer num = this.action;
        Integer num2 = jsBeforeUnloadResponse.action;
        return num != null ? num.equals(num2) : num2 == null;
    }

    public static JsBeforeUnloadResponse fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new JsBeforeUnloadResponse((String) map.get("message"), (String) map.get("confirmButtonTitle"), (String) map.get("cancelButtonTitle"), ((Boolean) map.get("handledByClient")).booleanValue(), (Integer) map.get("action"));
    }

    public JsBeforeUnloadResponse(String str, String str2, String str3, boolean z, Integer num) {
        this.message = str;
        this.confirmButtonTitle = str2;
        this.cancelButtonTitle = str3;
        this.handledByClient = z;
        this.action = num;
    }
}
