package com.appsamurai.storyly.data.managers.product;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lcom/appsamurai/storyly/data/managers/product/STRCart;", "", "", "Lcom/appsamurai/storyly/data/managers/product/STRCartItem;", FirebaseAnalytics.Param.ITEMS, "", "totalPrice", "oldTotalPrice", "", FirebaseAnalytics.Param.CURRENCY, "<init>", "(Ljava/util/List;FLjava/lang/Float;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()F", "component3", "()Ljava/lang/Float;", "component4", "()Ljava/lang/String;", "copy", "(Ljava/util/List;FLjava/lang/Float;Ljava/lang/String;)Lcom/appsamurai/storyly/data/managers/product/STRCart;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getItems", CoreConstants.Wrapper.Type.FLUTTER, "getTotalPrice", "Ljava/lang/Float;", "getOldTotalPrice", "Ljava/lang/String;", "getCurrency"}, k = 1, mv = {1, 5, 1})
public final /* data */ class STRCart {
    private final String currency;
    private final List<STRCartItem> items;
    private final Float oldTotalPrice;
    private final float totalPrice;

    public STRCart(List<STRCartItem> list, float f, Float f2, String str) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.items = list;
        this.totalPrice = f;
        this.oldTotalPrice = f2;
        this.currency = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRCart(items=");
        sb.append(this.items);
        sb.append(", totalPrice=");
        sb.append(this.totalPrice);
        sb.append(", oldTotalPrice=");
        sb.append(this.oldTotalPrice);
        sb.append(", currency=");
        sb.append(this.currency);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.items.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.totalPrice);
        Float f = this.oldTotalPrice;
        return (((((iHashCode * 31) + iFloatToIntBits) * 31) + (f == null ? 0 : f.hashCode())) * 31) + this.currency.hashCode();
    }

    public final float getTotalPrice() {
        return this.totalPrice;
    }

    public final Float getOldTotalPrice() {
        return this.oldTotalPrice;
    }

    public final List<STRCartItem> getItems() {
        return this.items;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof STRCart)) {
            return false;
        }
        STRCart sTRCart = (STRCart) other;
        return Intrinsics.areEqual(this.items, sTRCart.items) && Intrinsics.areEqual((Object) Float.valueOf(this.totalPrice), (Object) Float.valueOf(sTRCart.totalPrice)) && Intrinsics.areEqual((Object) this.oldTotalPrice, (Object) sTRCart.oldTotalPrice) && Intrinsics.areEqual(this.currency, sTRCart.currency);
    }

    public final STRCart copy(List<STRCartItem> items, float totalPrice, Float oldTotalPrice, String currency) {
        Intrinsics.checkNotNullParameter(items, "");
        Intrinsics.checkNotNullParameter(currency, "");
        return new STRCart(items, totalPrice, oldTotalPrice, currency);
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getOldTotalPrice() {
        return this.oldTotalPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTotalPrice() {
        return this.totalPrice;
    }

    public final List<STRCartItem> component1() {
        return this.items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ STRCart copy$default(STRCart sTRCart, List list, float f, Float f2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sTRCart.items;
        }
        if ((i & 2) != 0) {
            f = sTRCart.totalPrice;
        }
        if ((i & 4) != 0) {
            f2 = sTRCart.oldTotalPrice;
        }
        if ((i & 8) != 0) {
            str = sTRCart.currency;
        }
        return sTRCart.copy(list, f, f2, str);
    }
}
