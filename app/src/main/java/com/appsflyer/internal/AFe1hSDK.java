package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class AFe1hSDK {
    final String AFInAppEventType;
    final String values;

    public AFe1hSDK(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.AFInAppEventType = str;
        this.values = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HostConfig(prefix=");
        sb.append(this.AFInAppEventType);
        sb.append(", host=");
        sb.append(this.values);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.AFInAppEventType.hashCode() * 31) + this.values.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFe1hSDK)) {
            return false;
        }
        AFe1hSDK aFe1hSDK = (AFe1hSDK) obj;
        return Intrinsics.areEqual(this.AFInAppEventType, aFe1hSDK.AFInAppEventType) && Intrinsics.areEqual(this.values, aFe1hSDK.values);
    }
}
