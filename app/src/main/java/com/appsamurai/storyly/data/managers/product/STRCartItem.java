package com.appsamurai.storyly.data.managers.product;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\"\u0010\u0010"}, d2 = {"Lcom/appsamurai/storyly/data/managers/product/STRCartItem;", "", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "item", "", FirebaseAnalytics.Param.QUANTITY, "", "totalPrice", "oldTotalPrice", "<init>", "(Lcom/appsamurai/storyly/data/managers/product/STRProductItem;ILjava/lang/Float;Ljava/lang/Float;)V", "component1", "()Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "component2", "()I", "component3", "()Ljava/lang/Float;", "component4", "copy", "(Lcom/appsamurai/storyly/data/managers/product/STRProductItem;ILjava/lang/Float;Ljava/lang/Float;)Lcom/appsamurai/storyly/data/managers/product/STRCartItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "getItem", "I", "getQuantity", "Ljava/lang/Float;", "getTotalPrice", "getOldTotalPrice"}, k = 1, mv = {1, 5, 1})
public final /* data */ class STRCartItem {
    private final STRProductItem item;
    private final Float oldTotalPrice;
    private final int quantity;
    private final Float totalPrice;

    public STRCartItem(STRProductItem sTRProductItem, int i, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(sTRProductItem, "");
        this.item = sTRProductItem;
        this.quantity = i;
        this.totalPrice = f;
        this.oldTotalPrice = f2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRCartItem(item=");
        sb.append(this.item);
        sb.append(", quantity=");
        sb.append(this.quantity);
        sb.append(", totalPrice=");
        sb.append(this.totalPrice);
        sb.append(", oldTotalPrice=");
        sb.append(this.oldTotalPrice);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.item.hashCode();
        int i = this.quantity;
        Float f = this.totalPrice;
        int iHashCode2 = f == null ? 0 : f.hashCode();
        Float f2 = this.oldTotalPrice;
        return (((((iHashCode * 31) + i) * 31) + iHashCode2) * 31) + (f2 != null ? f2.hashCode() : 0);
    }

    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final Float getOldTotalPrice() {
        return this.oldTotalPrice;
    }

    public final STRProductItem getItem() {
        return this.item;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof STRCartItem)) {
            return false;
        }
        STRCartItem sTRCartItem = (STRCartItem) other;
        return Intrinsics.areEqual(this.item, sTRCartItem.item) && this.quantity == sTRCartItem.quantity && Intrinsics.areEqual((Object) this.totalPrice, (Object) sTRCartItem.totalPrice) && Intrinsics.areEqual((Object) this.oldTotalPrice, (Object) sTRCartItem.oldTotalPrice);
    }

    public final STRCartItem copy(STRProductItem item, int i, Float totalPrice, Float oldTotalPrice) {
        Intrinsics.checkNotNullParameter(item, "");
        return new STRCartItem(item, i, totalPrice, oldTotalPrice);
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getOldTotalPrice() {
        return this.oldTotalPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final STRProductItem getItem() {
        return this.item;
    }

    public static /* synthetic */ STRCartItem copy$default(STRCartItem sTRCartItem, STRProductItem sTRProductItem, int i, Float f, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sTRProductItem = sTRCartItem.item;
        }
        if ((i2 & 2) != 0) {
            i = sTRCartItem.quantity;
        }
        if ((i2 & 4) != 0) {
            f = sTRCartItem.totalPrice;
        }
        if ((i2 & 8) != 0) {
            f2 = sTRCartItem.oldTotalPrice;
        }
        return sTRCartItem.copy(sTRProductItem, i, f, f2);
    }
}
