package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00058\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015"}, d2 = {"Lcom/appsflyer/internal/AFe1iSDK;", "", "", "p0", "p1", "Lcom/appsflyer/internal/AFe1kSDK;", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/appsflyer/internal/AFe1kSDK;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "AFKeystoreWrapper", "Lcom/appsflyer/internal/AFe1kSDK;", "values", "AFInAppEventType", "Ljava/lang/String;", "valueOf", "AFInAppEventParameterName"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class AFe1iSDK {

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    public final String valueOf;

    /* JADX INFO: renamed from: AFKeystoreWrapper, reason: from kotlin metadata */
    public final AFe1kSDK values;

    /* JADX INFO: renamed from: values, reason: from kotlin metadata */
    public final String AFInAppEventParameterName;

    public AFe1iSDK(String str, String str2, AFe1kSDK aFe1kSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(aFe1kSDK, "");
        this.valueOf = str;
        this.AFInAppEventParameterName = str2;
        this.values = aFe1kSDK;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AFe1iSDK(valueOf=");
        sb.append(this.valueOf);
        sb.append(", AFInAppEventParameterName=");
        sb.append(this.AFInAppEventParameterName);
        sb.append(", values=");
        sb.append(this.values);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.valueOf.hashCode();
        String str = this.AFInAppEventParameterName;
        return (((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + this.values.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AFe1iSDK)) {
            return false;
        }
        AFe1iSDK aFe1iSDK = (AFe1iSDK) p0;
        return Intrinsics.areEqual(this.valueOf, aFe1iSDK.valueOf) && Intrinsics.areEqual(this.AFInAppEventParameterName, aFe1iSDK.AFInAppEventParameterName) && this.values == aFe1iSDK.values;
    }
}
