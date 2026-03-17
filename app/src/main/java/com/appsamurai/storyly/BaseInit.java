package com.appsamurai.storyly;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.appsamurai.storyly.config.STRConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lcom/appsamurai/storyly/BaseInit;", "", "", "storylyId", "Lcom/appsamurai/storyly/config/STRConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "<init>", "(Ljava/lang/String;Lcom/appsamurai/storyly/config/STRConfig;)V", "Ljava/lang/String;", "getStorylyId", "()Ljava/lang/String;", "Lcom/appsamurai/storyly/config/STRConfig;", "getConfig", "()Lcom/appsamurai/storyly/config/STRConfig;"}, k = 1, mv = {1, 5, 1})
public abstract class BaseInit {
    private final STRConfig config;
    private final String storylyId;

    public BaseInit(String str, STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.storylyId = str;
        this.config = sTRConfig;
    }

    public String getStorylyId() {
        return this.storylyId;
    }

    public STRConfig getConfig() {
        return this.config;
    }
}
