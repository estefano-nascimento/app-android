package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class PermissionResponse {
    private Integer action;
    private List<String> resources;

    public String toString() {
        StringBuilder sb = new StringBuilder("PermissionResponse{resources=");
        sb.append(this.resources);
        sb.append(", action=");
        sb.append(this.action);
        sb.append('}');
        return sb.toString();
    }

    public void setResources(List<String> list) {
        this.resources = list;
    }

    public void setAction(Integer num) {
        this.action = num;
    }

    public int hashCode() {
        int iHashCode = this.resources.hashCode();
        Integer num = this.action;
        return (iHashCode * 31) + (num != null ? num.hashCode() : 0);
    }

    public List<String> getResources() {
        return this.resources;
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
        PermissionResponse permissionResponse = (PermissionResponse) obj;
        if (!this.resources.equals(permissionResponse.resources)) {
            return false;
        }
        Integer num = this.action;
        Integer num2 = permissionResponse.action;
        return num != null ? num.equals(num2) : num2 == null;
    }

    public static PermissionResponse fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new PermissionResponse((List) map.get("resources"), (Integer) map.get("action"));
    }

    public PermissionResponse(List<String> list, Integer num) {
        this.resources = list;
        this.action = num;
    }
}
