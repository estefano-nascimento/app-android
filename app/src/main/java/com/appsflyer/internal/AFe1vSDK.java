package com.appsflyer.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u0007*\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\r\u001a\u00020\u000f8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u001b"}, d2 = {"Lcom/appsflyer/internal/AFe1vSDK;", "Lcom/appsflyer/internal/AFd1oSDK;", "Lcom/appsflyer/internal/AFd1pSDK;", "p0", "", "p1", "", "", "p2", "", "p3", "<init>", "(Lcom/appsflyer/internal/AFd1pSDK;[BLjava/util/Map;I)V", "AFKeystoreWrapper", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/appsflyer/internal/AFe1uSDK;", "d", "Lcom/appsflyer/internal/AFe1uSDK;", "AFInAppEventType", "()Lcom/appsflyer/internal/AFe1uSDK;", "Lcom/appsflyer/internal/AFd1pSDK;", "values", "", "Z", "AFInAppEventParameterName", "()Z", "valueOf", "()Ljava/lang/String;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFe1vSDK extends AFd1oSDK {

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    private final boolean valueOf;

    /* JADX INFO: renamed from: AFKeystoreWrapper, reason: from kotlin metadata */
    public AFd1pSDK values;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AFe1uSDK AFKeystoreWrapper;

    public /* synthetic */ AFe1vSDK(AFd1pSDK aFd1pSDK, byte[] bArr, Map map, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFd1pSDK, bArr, (i2 & 4) != 0 ? null : map, (i2 & 8) != 0 ? 2000 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AFe1vSDK(AFd1pSDK aFd1pSDK, byte[] bArr, Map<String, String> map, int i) {
        super(bArr, map, i);
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        this.values = aFd1pSDK;
        this.AFKeystoreWrapper = AFe1uSDK.OCTET_STREAM;
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final String AFKeystoreWrapper() {
        AFi1fSDK aFi1fSDK = new AFi1fSDK(this.values, null, 2, 0 == true ? 1 : 0);
        String strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper(AFi1fSDK.registerClient);
        StringBuilder sb = new StringBuilder();
        sb.append(strAFKeystoreWrapper);
        sb.append(aFi1fSDK.valueOf.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
        return sb.toString();
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final String AFKeystoreWrapper(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return "[RD]: ".concat(String.valueOf(str));
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    /* JADX INFO: renamed from: AFInAppEventType, reason: from getter */
    public final AFe1uSDK getAFKeystoreWrapper() {
        return this.AFKeystoreWrapper;
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from getter */
    public final boolean getValueOf() {
        return this.valueOf;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFe1vSDK(AFd1pSDK aFd1pSDK, byte[] bArr) {
        this(aFd1pSDK, bArr, null, 0, 12, null);
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(bArr, "");
    }
}
