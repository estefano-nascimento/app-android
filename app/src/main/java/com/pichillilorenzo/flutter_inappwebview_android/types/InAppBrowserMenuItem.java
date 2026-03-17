package com.pichillilorenzo.flutter_inappwebview_android.types;

import com.pichillilorenzo.flutter_inappwebview_android.Util;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class InAppBrowserMenuItem {
    private Object icon;
    private String iconColor;
    private int id;
    private Integer order;
    private boolean showAsAction;
    private String title;

    public String toString() {
        StringBuilder sb = new StringBuilder("InAppBrowserMenuItem{id=");
        sb.append(this.id);
        sb.append(", title='");
        sb.append(this.title);
        sb.append("', order=");
        sb.append(this.order);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", iconColor='");
        sb.append(this.iconColor);
        sb.append("', showAsAction=");
        sb.append(this.showAsAction);
        sb.append('}');
        return sb.toString();
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setShowAsAction(boolean z) {
        this.showAsAction = z;
    }

    public void setOrder(Integer num) {
        this.order = num;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIconColor(String str) {
        this.iconColor = str;
    }

    public void setIcon(Object obj) {
        this.icon = obj;
    }

    public boolean isShowAsAction() {
        return this.showAsAction;
    }

    public int hashCode() {
        int i = this.id;
        int iHashCode = this.title.hashCode();
        Integer num = this.order;
        int iHashCode2 = num != null ? num.hashCode() : 0;
        Object obj = this.icon;
        int iHashCode3 = obj != null ? obj.hashCode() : 0;
        String str = this.iconColor;
        return (((((((((i * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str != null ? str.hashCode() : 0)) * 31) + (this.showAsAction ? 1 : 0);
    }

    public String getTitle() {
        return this.title;
    }

    public Integer getOrder() {
        return this.order;
    }

    public int getId() {
        return this.id;
    }

    public String getIconColor() {
        return this.iconColor;
    }

    public Object getIcon() {
        return this.icon;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InAppBrowserMenuItem inAppBrowserMenuItem = (InAppBrowserMenuItem) obj;
        if (this.id == inAppBrowserMenuItem.id && this.showAsAction == inAppBrowserMenuItem.showAsAction && this.title.equals(inAppBrowserMenuItem.title) && Objects.equals(this.order, inAppBrowserMenuItem.order) && Objects.equals(this.icon, inAppBrowserMenuItem.icon)) {
            return Objects.equals(this.iconColor, inAppBrowserMenuItem.iconColor);
        }
        return false;
    }

    public static InAppBrowserMenuItem fromMap(Map<String, Object> map) {
        Object obj;
        AndroidResource androidResourceFromMap = null;
        if (map == null) {
            return null;
        }
        int iIntValue = ((Integer) map.get("id")).intValue();
        String str = (String) map.get("title");
        Integer num = (Integer) map.get("order");
        Object obj2 = map.get("icon");
        if (!(obj2 instanceof Map)) {
            if (obj2 instanceof byte[]) {
                obj = obj2;
            }
            return new InAppBrowserMenuItem(iIntValue, str, num, obj, (String) map.get("iconColor"), ((Boolean) Util.getOrDefault(map, "showAsAction", Boolean.FALSE)).booleanValue());
        }
        androidResourceFromMap = AndroidResource.fromMap((Map) map.get("icon"));
        obj = androidResourceFromMap;
        return new InAppBrowserMenuItem(iIntValue, str, num, obj, (String) map.get("iconColor"), ((Boolean) Util.getOrDefault(map, "showAsAction", Boolean.FALSE)).booleanValue());
    }

    public InAppBrowserMenuItem(int i, String str, Integer num, Object obj, String str2, boolean z) {
        this.id = i;
        this.title = str;
        this.order = num;
        this.icon = obj;
        this.iconColor = str2;
        this.showAsAction = z;
    }
}
