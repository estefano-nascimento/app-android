package com.appsflyer.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\b"}, d2 = {"Lcom/appsflyer/internal/AFe1kSDK;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "AFInAppEventType", "Ljava/lang/String;", "AFInAppEventParameterName", "AFKeystoreWrapper", "values"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum AFe1kSDK {
    API("api"),
    RC("rc"),
    DEFAULT("");


    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    public final String AFInAppEventParameterName;

    AFe1kSDK(String str) {
        this.AFInAppEventParameterName = str;
    }
}
