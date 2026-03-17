package com.appsamurai.storyly.verticalfeed;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJP\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b$\u0010\r"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemProductCardComponent;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "id", "text", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "products", "customPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemProductCardComponent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getText", "getActionUrl", "Ljava/util/List;", "getProducts", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItemProductCardComponent extends VerticalFeedItemComponent {
    private final String actionUrl;
    private final String customPayload;
    private final String id;
    private final List<STRProductItem> products;
    private final String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFeedItemProductCardComponent(String str, String str2, String str3, List<STRProductItem> list, String str4) {
        super(str, VerticalFeedItemComponentType.ProductCard, str4);
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
        this.text = str2;
        this.actionUrl = str3;
        this.products = list;
        this.customPayload = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItemProductCardComponent(id=");
        sb.append(getId());
        sb.append(", text=");
        sb.append((Object) this.text);
        sb.append(", actionUrl=");
        sb.append((Object) this.actionUrl);
        sb.append(", products=");
        sb.append(this.products);
        sb.append(", customPayload=");
        sb.append((Object) getCustomPayload());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = getId().hashCode();
        String str = this.text;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.actionUrl;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        List<STRProductItem> list = this.products;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (list == null ? 0 : list.hashCode())) * 31) + (getCustomPayload() != null ? getCustomPayload().hashCode() : 0);
    }

    public final String getText() {
        return this.text;
    }

    public final List<STRProductItem> getProducts() {
        return this.products;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getId() {
        return this.id;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getCustomPayload() {
        return this.customPayload;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedItemProductCardComponent)) {
            return false;
        }
        VerticalFeedItemProductCardComponent verticalFeedItemProductCardComponent = (VerticalFeedItemProductCardComponent) other;
        return Intrinsics.areEqual(getId(), verticalFeedItemProductCardComponent.getId()) && Intrinsics.areEqual(this.text, verticalFeedItemProductCardComponent.text) && Intrinsics.areEqual(this.actionUrl, verticalFeedItemProductCardComponent.actionUrl) && Intrinsics.areEqual(this.products, verticalFeedItemProductCardComponent.products) && Intrinsics.areEqual(getCustomPayload(), verticalFeedItemProductCardComponent.getCustomPayload());
    }

    public final VerticalFeedItemProductCardComponent copy(String id, String text, String actionUrl, List<STRProductItem> products, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        return new VerticalFeedItemProductCardComponent(id, text, actionUrl, products, customPayload);
    }

    public final String component5() {
        return getCustomPayload();
    }

    public final List<STRProductItem> component4() {
        return this.products;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final String component1() {
        return getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerticalFeedItemProductCardComponent copy$default(VerticalFeedItemProductCardComponent verticalFeedItemProductCardComponent, String str, String str2, String str3, List list, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = verticalFeedItemProductCardComponent.getId();
        }
        if ((i & 2) != 0) {
            str2 = verticalFeedItemProductCardComponent.text;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = verticalFeedItemProductCardComponent.actionUrl;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            list = verticalFeedItemProductCardComponent.products;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            str4 = verticalFeedItemProductCardComponent.getCustomPayload();
        }
        return verticalFeedItemProductCardComponent.copy(str, str5, str6, list2, str4);
    }
}
