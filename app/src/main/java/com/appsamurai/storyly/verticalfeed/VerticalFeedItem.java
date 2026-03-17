package com.appsamurai.storyly.verticalfeed;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b#\u0010!J\u008c\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0016J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u0018J\u001a\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b4\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b5\u0010\u0016R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b8\u0010\u0016R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00106\u001a\u0004\b9\u0010!"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;", "", "", "uniqueId", "", FirebaseAnalytics.Param.INDEX, "title", "name", "", "seen", "", "currentTime", "previewUrl", "", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "verticalFeedItemComponentList", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "actionProducts", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()Z", "component6", "()Ljava/lang/Long;", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUniqueId", "I", "getIndex", "getTitle", "getName", "Z", "getSeen", "Ljava/lang/Long;", "getCurrentTime", "getPreviewUrl", "Ljava/util/List;", "getVerticalFeedItemComponentList", "getActionUrl", "getActionProducts"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItem {
    private final List<STRProductItem> actionProducts;
    private final String actionUrl;
    private final Long currentTime;
    private final int index;
    private final String name;
    private final String previewUrl;
    private final boolean seen;
    private final String title;
    private final String uniqueId;
    private final List<VerticalFeedItemComponent> verticalFeedItemComponentList;

    /* JADX WARN: Multi-variable type inference failed */
    public VerticalFeedItem(String str, int i, String str2, String str3, boolean z, Long l, String str4, List<? extends VerticalFeedItemComponent> list, String str5, List<STRProductItem> list2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.uniqueId = str;
        this.index = i;
        this.title = str2;
        this.name = str3;
        this.seen = z;
        this.currentTime = l;
        this.previewUrl = str4;
        this.verticalFeedItemComponentList = list;
        this.actionUrl = str5;
        this.actionProducts = list2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItem(uniqueId=");
        sb.append(this.uniqueId);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", name=");
        sb.append((Object) this.name);
        sb.append(", seen=");
        sb.append(this.seen);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append(", previewUrl=");
        sb.append((Object) this.previewUrl);
        sb.append(", verticalFeedItemComponentList=");
        sb.append(this.verticalFeedItemComponentList);
        sb.append(", actionUrl=");
        sb.append((Object) this.actionUrl);
        sb.append(", actionProducts=");
        sb.append(this.actionProducts);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    public final int hashCode() {
        int iHashCode = this.uniqueId.hashCode();
        int i = this.index;
        int iHashCode2 = this.title.hashCode();
        String str = this.name;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        boolean z = this.seen;
        ?? r5 = z;
        if (z) {
            r5 = 1;
        }
        Long l = this.currentTime;
        int iHashCode4 = l == null ? 0 : l.hashCode();
        String str2 = this.previewUrl;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        List<VerticalFeedItemComponent> list = this.verticalFeedItemComponentList;
        int iHashCode6 = list == null ? 0 : list.hashCode();
        String str3 = this.actionUrl;
        int iHashCode7 = str3 == null ? 0 : str3.hashCode();
        List<STRProductItem> list2 = this.actionProducts;
        return (((((((((((((((((iHashCode * 31) + i) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + r5) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + (list2 != null ? list2.hashCode() : 0);
    }

    public final List<VerticalFeedItemComponent> getVerticalFeedItemComponentList() {
        return this.verticalFeedItemComponentList;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getSeen() {
        return this.seen;
    }

    public final String getPreviewUrl() {
        return this.previewUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final int getIndex() {
        return this.index;
    }

    public final Long getCurrentTime() {
        return this.currentTime;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final List<STRProductItem> getActionProducts() {
        return this.actionProducts;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedItem)) {
            return false;
        }
        VerticalFeedItem verticalFeedItem = (VerticalFeedItem) other;
        return Intrinsics.areEqual(this.uniqueId, verticalFeedItem.uniqueId) && this.index == verticalFeedItem.index && Intrinsics.areEqual(this.title, verticalFeedItem.title) && Intrinsics.areEqual(this.name, verticalFeedItem.name) && this.seen == verticalFeedItem.seen && Intrinsics.areEqual(this.currentTime, verticalFeedItem.currentTime) && Intrinsics.areEqual(this.previewUrl, verticalFeedItem.previewUrl) && Intrinsics.areEqual(this.verticalFeedItemComponentList, verticalFeedItem.verticalFeedItemComponentList) && Intrinsics.areEqual(this.actionUrl, verticalFeedItem.actionUrl) && Intrinsics.areEqual(this.actionProducts, verticalFeedItem.actionProducts);
    }

    public final VerticalFeedItem copy(String uniqueId, int index, String title, String name, boolean seen, Long currentTime, String previewUrl, List<? extends VerticalFeedItemComponent> verticalFeedItemComponentList, String actionUrl, List<STRProductItem> actionProducts) {
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(title, "");
        return new VerticalFeedItem(uniqueId, index, title, name, seen, currentTime, previewUrl, verticalFeedItemComponentList, actionUrl, actionProducts);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final List<VerticalFeedItemComponent> component8() {
        return this.verticalFeedItemComponentList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPreviewUrl() {
        return this.previewUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getCurrentTime() {
        return this.currentTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSeen() {
        return this.seen;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final List<STRProductItem> component10() {
        return this.actionProducts;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }
}
