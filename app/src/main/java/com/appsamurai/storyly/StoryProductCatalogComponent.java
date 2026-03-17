package com.appsamurai.storyly;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJL\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b!\u0010\f"}, d2 = {"Lcom/appsamurai/storyly/StoryProductCatalogComponent;", "Lcom/appsamurai/storyly/StoryComponent;", "", "id", "", "actionUrlList", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "products", "customPayload", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/appsamurai/storyly/StoryProductCatalogComponent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getActionUrlList", "getProducts", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StoryProductCatalogComponent extends StoryComponent {
    private final List<String> actionUrlList;
    private final String customPayload;
    private final String id;
    private final List<STRProductItem> products;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryProductCatalogComponent(String str, List<String> list, List<STRProductItem> list2, String str2) {
        super(str, StoryComponentType.ProductCatalog, str2);
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
        this.actionUrlList = list;
        this.products = list2;
        this.customPayload = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoryProductCatalogComponent(id=");
        sb.append(getId());
        sb.append(", actionUrlList=");
        sb.append(this.actionUrlList);
        sb.append(", products=");
        sb.append(this.products);
        sb.append(", customPayload=");
        sb.append((Object) getCustomPayload());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = getId().hashCode();
        List<String> list = this.actionUrlList;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        List<STRProductItem> list2 = this.products;
        return (((((iHashCode * 31) + iHashCode2) * 31) + (list2 == null ? 0 : list2.hashCode())) * 31) + (getCustomPayload() != null ? getCustomPayload().hashCode() : 0);
    }

    public final List<STRProductItem> getProducts() {
        return this.products;
    }

    @Override // com.appsamurai.storyly.StoryComponent
    public final String getId() {
        return this.id;
    }

    @Override // com.appsamurai.storyly.StoryComponent
    public final String getCustomPayload() {
        return this.customPayload;
    }

    public final List<String> getActionUrlList() {
        return this.actionUrlList;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryProductCatalogComponent)) {
            return false;
        }
        StoryProductCatalogComponent storyProductCatalogComponent = (StoryProductCatalogComponent) other;
        return Intrinsics.areEqual(getId(), storyProductCatalogComponent.getId()) && Intrinsics.areEqual(this.actionUrlList, storyProductCatalogComponent.actionUrlList) && Intrinsics.areEqual(this.products, storyProductCatalogComponent.products) && Intrinsics.areEqual(getCustomPayload(), storyProductCatalogComponent.getCustomPayload());
    }

    public final StoryProductCatalogComponent copy(String id, List<String> actionUrlList, List<STRProductItem> products, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        return new StoryProductCatalogComponent(id, actionUrlList, products, customPayload);
    }

    public final String component4() {
        return getCustomPayload();
    }

    public final List<STRProductItem> component3() {
        return this.products;
    }

    public final List<String> component2() {
        return this.actionUrlList;
    }

    public final String component1() {
        return getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoryProductCatalogComponent copy$default(StoryProductCatalogComponent storyProductCatalogComponent, String str, List list, List list2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storyProductCatalogComponent.getId();
        }
        if ((i & 2) != 0) {
            list = storyProductCatalogComponent.actionUrlList;
        }
        if ((i & 4) != 0) {
            list2 = storyProductCatalogComponent.products;
        }
        if ((i & 8) != 0) {
            str2 = storyProductCatalogComponent.getCustomPayload();
        }
        return storyProductCatalogComponent.copy(str, list, list2, str2);
    }
}
