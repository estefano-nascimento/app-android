package com.appsflyer.internal;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class AFe1ySDK {
    final AFe1rSDK AFKeystoreWrapper;
    final ExecutorService values;

    public AFe1ySDK(AFe1rSDK aFe1rSDK, ExecutorService executorService) {
        this.AFKeystoreWrapper = aFe1rSDK;
        this.values = executorService;
    }
}
