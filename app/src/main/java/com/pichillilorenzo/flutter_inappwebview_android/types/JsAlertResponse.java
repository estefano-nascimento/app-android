package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class JsAlertResponse {
    private Integer action;
    private String confirmButtonTitle;
    private boolean handledByClient;
    private String message;

    public String toString() {
        StringBuilder sb = new StringBuilder("JsAlertResponse{message='");
        sb.append(this.message);
        sb.append("', confirmButtonTitle='");
        sb.append(this.confirmButtonTitle);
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
        boolean z = this.handledByClient;
        Integer num = this.action;
        return (((((iHashCode * 31) + iHashCode2) * 31) + (z ? 1 : 0)) * 31) + (num != null ? num.hashCode() : 0);
    }

    public String getMessage() {
        return this.message;
    }

    public String getConfirmButtonTitle() {
        return this.confirmButtonTitle;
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
        JsAlertResponse jsAlertResponse = (JsAlertResponse) obj;
        if (this.handledByClient != jsAlertResponse.handledByClient) {
            return false;
        }
        String str = this.message;
        if (str == null ? jsAlertResponse.message != null : !str.equals(jsAlertResponse.message)) {
            return false;
        }
        String str2 = this.confirmButtonTitle;
        if (str2 == null ? jsAlertResponse.confirmButtonTitle != null : !str2.equals(jsAlertResponse.confirmButtonTitle)) {
            return false;
        }
        Integer num = this.action;
        Integer num2 = jsAlertResponse.action;
        return num != null ? num.equals(num2) : num2 == null;
    }

    public static JsAlertResponse fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new JsAlertResponse((String) map.get("message"), (String) map.get("confirmButtonTitle"), ((Boolean) map.get("handledByClient")).booleanValue(), (Integer) map.get("action"));
    }

    public JsAlertResponse(String str, String str2, boolean z, Integer num) {
        this.message = str;
        this.confirmButtonTitle = str2;
        this.handledByClient = z;
        this.action = num;
    }
}
