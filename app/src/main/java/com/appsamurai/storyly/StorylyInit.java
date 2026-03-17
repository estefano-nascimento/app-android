package com.appsamurai.storyly;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.appsamurai.storyly.config.StorylyConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lcom/appsamurai/storyly/StorylyInit;", "Lcom/appsamurai/storyly/BaseInit;", "", "storylyId", "Lcom/appsamurai/storyly/config/StorylyConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "<init>", "(Ljava/lang/String;Lcom/appsamurai/storyly/config/StorylyConfig;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/appsamurai/storyly/config/StorylyConfig;", "copy", "(Ljava/lang/String;Lcom/appsamurai/storyly/config/StorylyConfig;)Lcom/appsamurai/storyly/StorylyInit;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStorylyId", "Lcom/appsamurai/storyly/config/StorylyConfig;", "getConfig"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyInit extends BaseInit {
    private final StorylyConfig config;
    private final String storylyId;

    public /* synthetic */ StorylyInit(String str, StorylyConfig storylyConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? new StorylyConfig.Builder().build() : storylyConfig);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyInit(String str, StorylyConfig storylyConfig) {
        super(str, storylyConfig);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        this.storylyId = str;
        this.config = storylyConfig;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyInit(storylyId=");
        sb.append(getStorylyId());
        sb.append(", config=");
        sb.append(getConfig());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (getStorylyId().hashCode() * 31) + getConfig().hashCode();
    }

    @Override // com.appsamurai.storyly.BaseInit
    public final String getStorylyId() {
        return this.storylyId;
    }

    @Override // com.appsamurai.storyly.BaseInit
    public final StorylyConfig getConfig() {
        return this.config;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyInit)) {
            return false;
        }
        StorylyInit storylyInit = (StorylyInit) other;
        return Intrinsics.areEqual(getStorylyId(), storylyInit.getStorylyId()) && Intrinsics.areEqual(getConfig(), storylyInit.getConfig());
    }

    public final StorylyInit copy(String storylyId, StorylyConfig config) {
        Intrinsics.checkNotNullParameter(storylyId, "");
        Intrinsics.checkNotNullParameter(config, "");
        return new StorylyInit(storylyId, config);
    }

    public final StorylyConfig component2() {
        return getConfig();
    }

    public final String component1() {
        return getStorylyId();
    }

    public static /* synthetic */ StorylyInit copy$default(StorylyInit storylyInit, String str, StorylyConfig storylyConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storylyInit.getStorylyId();
        }
        if ((i & 2) != 0) {
            storylyConfig = storylyInit.getConfig();
        }
        return storylyInit.copy(str, storylyConfig);
    }
}
