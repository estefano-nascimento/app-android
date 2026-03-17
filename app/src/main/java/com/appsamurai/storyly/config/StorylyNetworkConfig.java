package com.appsamurai.storyly.config;

import android.net.Uri;
import com.appsamurai.storyly.data.h;
import com.appsamurai.storyly.util.s;
import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB+\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "", "", "listUrl", "analyticUrl", "productUrl", "cdnHost", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1$storyly_release", "()Ljava/lang/String;", "component2$storyly_release", "component3$storyly_release", "component4$storyly_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getListUrl$storyly_release", "getAnalyticUrl$storyly_release", "getProductUrl$storyly_release", "getCdnHost$storyly_release", "Builder"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyNetworkConfig {
    private final String analyticUrl;
    private final String cdnHost;
    private final String listUrl;
    private final String productUrl;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013"}, d2 = {"Lcom/appsamurai/storyly/config/StorylyNetworkConfig$Builder;", "", "<init>", "()V", "", "baseUrl", "defaultUrl", "getCombinedUrl", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "url", "setListHost", "(Ljava/lang/String;)Lcom/appsamurai/storyly/config/StorylyNetworkConfig$Builder;", "setAnalyticHost", "setProductHost", "setCdnHost", "Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "listUrl", "Ljava/lang/String;", "analyticUrl", "productUrl", "cdnHost"}, k = 1, mv = {1, 5, 1})
    public static final class Builder {
        private String analyticUrl;
        private String cdnHost;
        private String listUrl;
        private String productUrl;

        private final String getCombinedUrl(String baseUrl, String defaultUrl) {
            Uri uri;
            if (baseUrl == null) {
                return defaultUrl;
            }
            String strA = s.a(baseUrl);
            String string = null;
            if (strA != null) {
                String path = (defaultUrl == null || (uri = Uri.parse(defaultUrl)) == null) ? null : uri.getPath();
                if (path != null) {
                    String strTrimEnd = StringsKt.trimEnd(strA, JsonPointer.SEPARATOR);
                    String strTrimStart = StringsKt.trimStart(path, JsonPointer.SEPARATOR);
                    StringBuilder sb = new StringBuilder();
                    sb.append(strTrimEnd);
                    sb.append(JsonPointer.SEPARATOR);
                    sb.append(strTrimStart);
                    string = sb.toString();
                }
            }
            return string != null ? string : defaultUrl;
        }

        public final StorylyNetworkConfig build() {
            String combinedUrl = getCombinedUrl(this.listUrl, h.a.a);
            String combinedUrl2 = getCombinedUrl(this.analyticUrl, h.a.b);
            String combinedUrl3 = getCombinedUrl(this.productUrl, h.a.c);
            String str = this.cdnHost;
            return new StorylyNetworkConfig(combinedUrl, combinedUrl2, combinedUrl3, str == null ? null : s.a(str));
        }

        public final Builder setProductHost(String url) {
            this.productUrl = url;
            return this;
        }

        public final Builder setListHost(String url) {
            this.listUrl = url;
            return this;
        }

        public final Builder setCdnHost(String url) {
            this.cdnHost = url;
            return this;
        }

        public final Builder setAnalyticHost(String url) {
            this.analyticUrl = url;
            return this;
        }
    }

    public StorylyNetworkConfig(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.listUrl = str;
        this.analyticUrl = str2;
        this.productUrl = str3;
        this.cdnHost = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyNetworkConfig(listUrl=");
        sb.append(this.listUrl);
        sb.append(", analyticUrl=");
        sb.append(this.analyticUrl);
        sb.append(", productUrl=");
        sb.append(this.productUrl);
        sb.append(", cdnHost=");
        sb.append((Object) this.cdnHost);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.listUrl.hashCode();
        int iHashCode2 = this.analyticUrl.hashCode();
        int iHashCode3 = this.productUrl.hashCode();
        String str = this.cdnHost;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str == null ? 0 : str.hashCode());
    }

    public final String getProductUrl$storyly_release() {
        return this.productUrl;
    }

    public final String getListUrl$storyly_release() {
        return this.listUrl;
    }

    public final String getCdnHost$storyly_release() {
        return this.cdnHost;
    }

    public final String getAnalyticUrl$storyly_release() {
        return this.analyticUrl;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyNetworkConfig)) {
            return false;
        }
        StorylyNetworkConfig storylyNetworkConfig = (StorylyNetworkConfig) other;
        return Intrinsics.areEqual(this.listUrl, storylyNetworkConfig.listUrl) && Intrinsics.areEqual(this.analyticUrl, storylyNetworkConfig.analyticUrl) && Intrinsics.areEqual(this.productUrl, storylyNetworkConfig.productUrl) && Intrinsics.areEqual(this.cdnHost, storylyNetworkConfig.cdnHost);
    }

    public final StorylyNetworkConfig copy(String listUrl, String analyticUrl, String productUrl, String cdnHost) {
        Intrinsics.checkNotNullParameter(listUrl, "");
        Intrinsics.checkNotNullParameter(analyticUrl, "");
        Intrinsics.checkNotNullParameter(productUrl, "");
        return new StorylyNetworkConfig(listUrl, analyticUrl, productUrl, cdnHost);
    }

    /* JADX INFO: renamed from: component4$storyly_release, reason: from getter */
    public final String getCdnHost() {
        return this.cdnHost;
    }

    /* JADX INFO: renamed from: component3$storyly_release, reason: from getter */
    public final String getProductUrl() {
        return this.productUrl;
    }

    /* JADX INFO: renamed from: component2$storyly_release, reason: from getter */
    public final String getAnalyticUrl() {
        return this.analyticUrl;
    }

    /* JADX INFO: renamed from: component1$storyly_release, reason: from getter */
    public final String getListUrl() {
        return this.listUrl;
    }

    public static /* synthetic */ StorylyNetworkConfig copy$default(StorylyNetworkConfig storylyNetworkConfig, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storylyNetworkConfig.listUrl;
        }
        if ((i & 2) != 0) {
            str2 = storylyNetworkConfig.analyticUrl;
        }
        if ((i & 4) != 0) {
            str3 = storylyNetworkConfig.productUrl;
        }
        if ((i & 8) != 0) {
            str4 = storylyNetworkConfig.cdnHost;
        }
        return storylyNetworkConfig.copy(str, str2, str3, str4);
    }
}
