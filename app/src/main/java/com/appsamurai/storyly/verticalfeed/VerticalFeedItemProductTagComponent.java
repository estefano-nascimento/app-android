package com.appsamurai.storyly.verticalfeed;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJD\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b!\u0010\f"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemProductTagComponent;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "id", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "products", "customPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemProductTagComponent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getActionUrl", "Ljava/util/List;", "getProducts", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItemProductTagComponent extends VerticalFeedItemComponent {
    private final String actionUrl;
    private final String customPayload;
    private final String id;
    private final List<STRProductItem> products;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFeedItemProductTagComponent(String str, String str2, List<STRProductItem> list, String str3) {
        super(str, VerticalFeedItemComponentType.ProductTag, str3);
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
        this.actionUrl = str2;
        this.products = list;
        this.customPayload = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItemProductTagComponent(id=");
        sb.append(getId());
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
        String str = this.actionUrl;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        List<STRProductItem> list = this.products;
        return (((((iHashCode * 31) + iHashCode2) * 31) + (list == null ? 0 : list.hashCode())) * 31) + (getCustomPayload() != null ? getCustomPayload().hashCode() : 0);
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
        if (!(other instanceof VerticalFeedItemProductTagComponent)) {
            return false;
        }
        VerticalFeedItemProductTagComponent verticalFeedItemProductTagComponent = (VerticalFeedItemProductTagComponent) other;
        return Intrinsics.areEqual(getId(), verticalFeedItemProductTagComponent.getId()) && Intrinsics.areEqual(this.actionUrl, verticalFeedItemProductTagComponent.actionUrl) && Intrinsics.areEqual(this.products, verticalFeedItemProductTagComponent.products) && Intrinsics.areEqual(getCustomPayload(), verticalFeedItemProductTagComponent.getCustomPayload());
    }

    public final VerticalFeedItemProductTagComponent copy(String id, String actionUrl, List<STRProductItem> products, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        return new VerticalFeedItemProductTagComponent(id, actionUrl, products, customPayload);
    }

    public final String component4() {
        return getCustomPayload();
    }

    public final List<STRProductItem> component3() {
        return this.products;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final String component1() {
        return getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerticalFeedItemProductTagComponent copy$default(VerticalFeedItemProductTagComponent verticalFeedItemProductTagComponent, String str, String str2, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = verticalFeedItemProductTagComponent.getId();
        }
        if ((i & 2) != 0) {
            str2 = verticalFeedItemProductTagComponent.actionUrl;
        }
        if ((i & 4) != 0) {
            list = verticalFeedItemProductTagComponent.products;
        }
        if ((i & 8) != 0) {
            str3 = verticalFeedItemProductTagComponent.getCustomPayload();
        }
        return verticalFeedItemProductTagComponent.copy(str, str2, list, str3);
    }
}
