package com.appsflyer.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010!\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 "}, d2 = {"Lcom/appsflyer/internal/AFh1sSDK;", "", "", "p0", "", "p1", "", "", "p2", "", "p3", "p4", "p5", "<init>", "(JFLjava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "valueOf", "()Z", "AFKeystoreWrapper", "Ljava/lang/String;", "values", "I", "AFInAppEventParameterName", CoreConstants.Wrapper.Type.FLUTTER, "AFInAppEventType", "AFLogger", "Ljava/util/List;", "e", "J", "unregisterClient"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFh1sSDK {

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from kotlin metadata */
    public final float AFInAppEventType;

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    public List<String> e;

    /* JADX INFO: renamed from: AFKeystoreWrapper, reason: from kotlin metadata */
    public long unregisterClient;

    /* JADX INFO: renamed from: AFLogger, reason: from kotlin metadata */
    public final String AFInAppEventParameterName;
    public final String valueOf;
    public final int values;

    public AFh1sSDK(long j, float f, List<String> list, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.unregisterClient = j;
        this.AFInAppEventType = f;
        this.e = list;
        this.values = i;
        this.valueOf = str;
        this.AFInAppEventParameterName = str2;
    }

    public final boolean valueOf() {
        return TimeUnit.SECONDS.toMillis(this.unregisterClient) > AFb1tSDK.AFInAppEventType().values().unregisterClient().AFKeystoreWrapper();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), p0 != null ? p0.getClass() : null)) {
            return false;
        }
        if (p0 != null) {
            AFh1sSDK aFh1sSDK = (AFh1sSDK) p0;
            return this.unregisterClient == aFh1sSDK.unregisterClient && this.AFInAppEventType == aFh1sSDK.AFInAppEventType && Intrinsics.areEqual(this.e, aFh1sSDK.e) && this.values == aFh1sSDK.values && Intrinsics.areEqual(this.valueOf, aFh1sSDK.valueOf) && Intrinsics.areEqual(this.AFInAppEventParameterName, aFh1sSDK.AFInAppEventParameterName);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.appsflyer.internal.model.rc.RDConfiguration");
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.unregisterClient);
        int iFloatToIntBits = Float.floatToIntBits(this.AFInAppEventType);
        int iHashCode = this.e.hashCode();
        int i = this.values;
        return (((((((((iM * 31) + iFloatToIntBits) * 31) + iHashCode) * 31) + i) * 31) + this.valueOf.hashCode()) * 31) + this.AFInAppEventParameterName.hashCode();
    }
}
