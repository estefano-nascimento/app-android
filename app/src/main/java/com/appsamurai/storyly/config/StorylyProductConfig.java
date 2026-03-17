package com.appsamurai.storyly.config;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.util.formatter.f;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0001-B?\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J$\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u0007HÀ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JN\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\"\u0010\u0005\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010&R6\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u00078\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010,"}, d2 = {"Lcom/appsamurai/storyly/config/StorylyProductConfig;", "", "Lcom/appsamurai/storyly/util/formatter/f;", "priceFormatter", "", "isFallbackEnabled", "isCartEnabled", "", "", "", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "feed", "<init>", "(Lcom/appsamurai/storyly/util/formatter/f;ZZLjava/util/Map;)V", "component1$storyly_release", "()Lcom/appsamurai/storyly/util/formatter/f;", "component2$storyly_release", "()Z", "component3$storyly_release", "component4$storyly_release", "()Ljava/util/Map;", "copy", "(Lcom/appsamurai/storyly/util/formatter/f;ZZLjava/util/Map;)Lcom/appsamurai/storyly/config/StorylyProductConfig;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/appsamurai/storyly/util/formatter/f;", "getPriceFormatter$storyly_release", "setPriceFormatter$storyly_release", "(Lcom/appsamurai/storyly/util/formatter/f;)V", "Z", "isFallbackEnabled$storyly_release", "setFallbackEnabled$storyly_release", "(Z)V", "isCartEnabled$storyly_release", "setCartEnabled$storyly_release", "Ljava/util/Map;", "getFeed$storyly_release", "setFeed$storyly_release", "(Ljava/util/Map;)V", "Builder"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyProductConfig {
    private Map<String, ? extends List<STRProductItem>> feed;
    private boolean isCartEnabled;
    private boolean isFallbackEnabled;
    private f priceFormatter;

    public StorylyProductConfig(f fVar, boolean z, boolean z2, Map<String, ? extends List<STRProductItem>> map) {
        this.priceFormatter = fVar;
        this.isFallbackEnabled = z;
        this.isCartEnabled = z2;
        this.feed = map;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyProductConfig(priceFormatter=");
        sb.append(this.priceFormatter);
        sb.append(", isFallbackEnabled=");
        sb.append(this.isFallbackEnabled);
        sb.append(", isCartEnabled=");
        sb.append(this.isCartEnabled);
        sb.append(", feed=");
        sb.append(this.feed);
        sb.append(')');
        return sb.toString();
    }

    public final void setPriceFormatter$storyly_release(f fVar) {
        this.priceFormatter = fVar;
    }

    public final void setFeed$storyly_release(Map<String, ? extends List<STRProductItem>> map) {
        this.feed = map;
    }

    public final void setFallbackEnabled$storyly_release(boolean z) {
        this.isFallbackEnabled = z;
    }

    public final void setCartEnabled$storyly_release(boolean z) {
        this.isCartEnabled = z;
    }

    public final boolean isFallbackEnabled$storyly_release() {
        return this.isFallbackEnabled;
    }

    public final boolean isCartEnabled$storyly_release() {
        return this.isCartEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        f fVar = this.priceFormatter;
        int iHashCode = fVar == null ? 0 : fVar.hashCode();
        boolean z = this.isFallbackEnabled;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        boolean z2 = this.isCartEnabled;
        ?? r3 = z2 ? 1 : z2;
        Map<String, ? extends List<STRProductItem>> map = this.feed;
        return (((((iHashCode * 31) + r2) * 31) + r3) * 31) + (map != null ? map.hashCode() : 0);
    }

    public final f getPriceFormatter$storyly_release() {
        return this.priceFormatter;
    }

    public final Map<String, List<STRProductItem>> getFeed$storyly_release() {
        return this.feed;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyProductConfig)) {
            return false;
        }
        StorylyProductConfig storylyProductConfig = (StorylyProductConfig) other;
        return Intrinsics.areEqual(this.priceFormatter, storylyProductConfig.priceFormatter) && this.isFallbackEnabled == storylyProductConfig.isFallbackEnabled && this.isCartEnabled == storylyProductConfig.isCartEnabled && Intrinsics.areEqual(this.feed, storylyProductConfig.feed);
    }

    public final StorylyProductConfig copy(f priceFormatter, boolean isFallbackEnabled, boolean isCartEnabled, Map<String, ? extends List<STRProductItem>> feed) {
        return new StorylyProductConfig(priceFormatter, isFallbackEnabled, isCartEnabled, feed);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00002\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR*\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001c"}, d2 = {"Lcom/appsamurai/storyly/config/StorylyProductConfig$Builder;", "", "<init>", "()V", "Lcom/appsamurai/storyly/util/formatter/f;", "formatter", "setPriceFormatter", "(Lcom/appsamurai/storyly/util/formatter/f;)Lcom/appsamurai/storyly/config/StorylyProductConfig$Builder;", "", "isEnabled", "setFallbackAvailability", "(Z)Lcom/appsamurai/storyly/config/StorylyProductConfig$Builder;", "setCartAvailability", "", "", "", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "feed", "setProductFeed", "(Ljava/util/Map;)Lcom/appsamurai/storyly/config/StorylyProductConfig$Builder;", "Lcom/appsamurai/storyly/config/StorylyProductConfig;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/StorylyProductConfig;", "priceFormatter", "Lcom/appsamurai/storyly/util/formatter/f;", "isFallbackEnabled", "Z", "isCartEnabled", "Ljava/util/Map;"}, k = 1, mv = {1, 5, 1})
    public static final class Builder {
        private Map<String, ? extends List<STRProductItem>> feed;
        private boolean isCartEnabled;
        private boolean isFallbackEnabled = true;
        private f priceFormatter;

        public final StorylyProductConfig build() {
            return new StorylyProductConfig(this.priceFormatter, this.isFallbackEnabled, this.isCartEnabled, this.feed);
        }

        public final Builder setProductFeed(Map<String, ? extends List<STRProductItem>> feed) {
            this.feed = feed;
            return this;
        }

        public final Builder setPriceFormatter(f formatter) {
            Intrinsics.checkNotNullParameter(formatter, "");
            this.priceFormatter = formatter;
            return this;
        }

        public final Builder setFallbackAvailability(boolean isEnabled) {
            this.isFallbackEnabled = isEnabled;
            return this;
        }

        public final Builder setCartAvailability(boolean isEnabled) {
            this.isCartEnabled = isEnabled;
            return this;
        }
    }

    public final Map<String, List<STRProductItem>> component4$storyly_release() {
        return this.feed;
    }

    /* JADX INFO: renamed from: component3$storyly_release, reason: from getter */
    public final boolean getIsCartEnabled() {
        return this.isCartEnabled;
    }

    /* JADX INFO: renamed from: component2$storyly_release, reason: from getter */
    public final boolean getIsFallbackEnabled() {
        return this.isFallbackEnabled;
    }

    /* JADX INFO: renamed from: component1$storyly_release, reason: from getter */
    public final f getPriceFormatter() {
        return this.priceFormatter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StorylyProductConfig copy$default(StorylyProductConfig storylyProductConfig, f fVar, boolean z, boolean z2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            fVar = storylyProductConfig.priceFormatter;
        }
        if ((i & 2) != 0) {
            z = storylyProductConfig.isFallbackEnabled;
        }
        if ((i & 4) != 0) {
            z2 = storylyProductConfig.isCartEnabled;
        }
        if ((i & 8) != 0) {
            map = storylyProductConfig.feed;
        }
        return storylyProductConfig.copy(fVar, z, z2, map);
    }
}
