package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class JsPromptResponse {
    private Integer action;
    private String cancelButtonTitle;
    private String confirmButtonTitle;
    private String defaultValue;
    private boolean handledByClient;
    private String message;
    private String value;

    public String toString() {
        StringBuilder sb = new StringBuilder("JsPromptResponse{message='");
        sb.append(this.message);
        sb.append("', defaultValue='");
        sb.append(this.defaultValue);
        sb.append("', confirmButtonTitle='");
        sb.append(this.confirmButtonTitle);
        sb.append("', cancelButtonTitle='");
        sb.append(this.cancelButtonTitle);
        sb.append("', handledByClient=");
        sb.append(this.handledByClient);
        sb.append(", value='");
        sb.append(this.value);
        sb.append("', action=");
        sb.append(this.action);
        sb.append('}');
        return sb.toString();
    }

    public void setValue(String str) {
        this.value = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setHandledByClient(boolean z) {
        this.handledByClient = z;
    }

    public void setDefaultValue(String str) {
        this.defaultValue = str;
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
        String str2 = this.defaultValue;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.confirmButtonTitle;
        int iHashCode3 = str3 != null ? str3.hashCode() : 0;
        String str4 = this.cancelButtonTitle;
        int iHashCode4 = str4 != null ? str4.hashCode() : 0;
        boolean z = this.handledByClient;
        String str5 = this.value;
        int iHashCode5 = str5 != null ? str5.hashCode() : 0;
        Integer num = this.action;
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (z ? 1 : 0)) * 31) + iHashCode5) * 31) + (num != null ? num.hashCode() : 0);
    }

    public String getValue() {
        return this.value;
    }

    public String getMessage() {
        return this.message;
    }

    public String getDefaultValue() {
        return this.defaultValue;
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
        JsPromptResponse jsPromptResponse = (JsPromptResponse) obj;
        if (this.handledByClient != jsPromptResponse.handledByClient) {
            return false;
        }
        String str = this.message;
        if (str == null ? jsPromptResponse.message != null : !str.equals(jsPromptResponse.message)) {
            return false;
        }
        String str2 = this.defaultValue;
        if (str2 == null ? jsPromptResponse.defaultValue != null : !str2.equals(jsPromptResponse.defaultValue)) {
            return false;
        }
        String str3 = this.confirmButtonTitle;
        if (str3 == null ? jsPromptResponse.confirmButtonTitle != null : !str3.equals(jsPromptResponse.confirmButtonTitle)) {
            return false;
        }
        String str4 = this.cancelButtonTitle;
        if (str4 == null ? jsPromptResponse.cancelButtonTitle != null : !str4.equals(jsPromptResponse.cancelButtonTitle)) {
            return false;
        }
        String str5 = this.value;
        if (str5 == null ? jsPromptResponse.value != null : !str5.equals(jsPromptResponse.value)) {
            return false;
        }
        Integer num = this.action;
        Integer num2 = jsPromptResponse.action;
        return num != null ? num.equals(num2) : num2 == null;
    }

    public static JsPromptResponse fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new JsPromptResponse((String) map.get("message"), (String) map.get("defaultValue"), (String) map.get("confirmButtonTitle"), (String) map.get("cancelButtonTitle"), ((Boolean) map.get("handledByClient")).booleanValue(), (String) map.get("value"), (Integer) map.get("action"));
    }

    public JsPromptResponse(String str, String str2, String str3, String str4, boolean z, String str5, Integer num) {
        this.message = str;
        this.defaultValue = str2;
        this.confirmButtonTitle = str3;
        this.cancelButtonTitle = str4;
        this.handledByClient = z;
        this.value = str5;
        this.action = num;
    }
}
