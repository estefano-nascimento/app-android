package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes4.dex */
public class MultiClassKey {
    public Class<?> ColorUtils;
    public Class<?> IsEnabledMessage;
    public Class<?> IsEnabledMessageCompanion;

    public MultiClassKey() {
    }

    public MultiClassKey(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.ColorUtils = cls;
        this.IsEnabledMessage = cls2;
        this.IsEnabledMessageCompanion = cls3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MultiClassKey{first=");
        sb.append(this.ColorUtils);
        sb.append(", second=");
        sb.append(this.IsEnabledMessage);
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MultiClassKey multiClassKey = (MultiClassKey) obj;
        return this.ColorUtils.equals(multiClassKey.ColorUtils) && this.IsEnabledMessage.equals(multiClassKey.IsEnabledMessage) && Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion, multiClassKey.IsEnabledMessageCompanion);
    }

    public int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iHashCode2 = this.IsEnabledMessage.hashCode();
        Class<?> cls = this.IsEnabledMessageCompanion;
        return (((iHashCode * 31) + iHashCode2) * 31) + (cls != null ? cls.hashCode() : 0);
    }
}
