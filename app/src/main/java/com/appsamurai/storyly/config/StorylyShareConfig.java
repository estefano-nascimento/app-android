package com.appsamurai.storyly.config;

import com.appsamurai.storyly.data.h;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÀ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 "}, d2 = {"Lcom/appsamurai/storyly/config/StorylyShareConfig;", "", "", "url", "facebookAppID", "", "isAppLogoVisible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1$storyly_release", "()Ljava/lang/String;", "component2$storyly_release", "component3$storyly_release", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/appsamurai/storyly/config/StorylyShareConfig;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl$storyly_release", "setUrl$storyly_release", "(Ljava/lang/String;)V", "getFacebookAppID$storyly_release", "setFacebookAppID$storyly_release", "Z", "isAppLogoVisible$storyly_release", "setAppLogoVisible$storyly_release", "(Z)V", "Builder"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyShareConfig {
    private String facebookAppID;
    private boolean isAppLogoVisible;
    private String url;

    public StorylyShareConfig(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.url = str;
        this.facebookAppID = str2;
        this.isAppLogoVisible = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyShareConfig(url=");
        sb.append(this.url);
        sb.append(", facebookAppID=");
        sb.append((Object) this.facebookAppID);
        sb.append(", isAppLogoVisible=");
        sb.append(this.isAppLogoVisible);
        sb.append(')');
        return sb.toString();
    }

    public final void setUrl$storyly_release(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.url = str;
    }

    public final void setFacebookAppID$storyly_release(String str) {
        this.facebookAppID = str;
    }

    public final void setAppLogoVisible$storyly_release(boolean z) {
        this.isAppLogoVisible = z;
    }

    public final boolean isAppLogoVisible$storyly_release() {
        return this.isAppLogoVisible;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public final int hashCode() {
        int iHashCode = this.url.hashCode();
        String str = this.facebookAppID;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        boolean z = this.isAppLogoVisible;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + r2;
    }

    public final String getUrl$storyly_release() {
        return this.url;
    }

    public final String getFacebookAppID$storyly_release() {
        return this.facebookAppID;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyShareConfig)) {
            return false;
        }
        StorylyShareConfig storylyShareConfig = (StorylyShareConfig) other;
        return Intrinsics.areEqual(this.url, storylyShareConfig.url) && Intrinsics.areEqual(this.facebookAppID, storylyShareConfig.facebookAppID) && this.isAppLogoVisible == storylyShareConfig.isAppLogoVisible;
    }

    public final StorylyShareConfig copy(String url, String facebookAppID, boolean isAppLogoVisible) {
        Intrinsics.checkNotNullParameter(url, "");
        return new StorylyShareConfig(url, facebookAppID, isAppLogoVisible);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lcom/appsamurai/storyly/config/StorylyShareConfig$Builder;", "", "<init>", "()V", "", "url", "setShareUrl", "(Ljava/lang/String;)Lcom/appsamurai/storyly/config/StorylyShareConfig$Builder;", "id", "setFacebookAppID", "", "isVisible", "setAppLogoVisibility", "(Z)Lcom/appsamurai/storyly/config/StorylyShareConfig$Builder;", "Lcom/appsamurai/storyly/config/StorylyShareConfig;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/StorylyShareConfig;", "shareUrl", "Ljava/lang/String;", "facebookAppID", "isAppLogoVisible", "Z"}, k = 1, mv = {1, 5, 1})
    public static final class Builder {
        private String facebookAppID;
        private String shareUrl = h.a().a();
        private boolean isAppLogoVisible = true;

        public final StorylyShareConfig build() {
            return new StorylyShareConfig(this.shareUrl, this.facebookAppID, this.isAppLogoVisible);
        }

        public final Builder setShareUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "");
            this.shareUrl = url;
            return this;
        }

        public final Builder setFacebookAppID(String id) {
            Intrinsics.checkNotNullParameter(id, "");
            this.facebookAppID = id;
            return this;
        }

        public final Builder setAppLogoVisibility(boolean isVisible) {
            this.isAppLogoVisible = isVisible;
            return this;
        }
    }

    /* JADX INFO: renamed from: component3$storyly_release, reason: from getter */
    public final boolean getIsAppLogoVisible() {
        return this.isAppLogoVisible;
    }

    /* JADX INFO: renamed from: component2$storyly_release, reason: from getter */
    public final String getFacebookAppID() {
        return this.facebookAppID;
    }

    /* JADX INFO: renamed from: component1$storyly_release, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public static /* synthetic */ StorylyShareConfig copy$default(StorylyShareConfig storylyShareConfig, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storylyShareConfig.url;
        }
        if ((i & 2) != 0) {
            str2 = storylyShareConfig.facebookAppID;
        }
        if ((i & 4) != 0) {
            z = storylyShareConfig.isAppLogoVisible;
        }
        return storylyShareConfig.copy(str, str2, z);
    }
}
