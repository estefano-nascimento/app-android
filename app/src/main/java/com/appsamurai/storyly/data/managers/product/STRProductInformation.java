package com.appsamurai.storyly.data.managers.product;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lcom/appsamurai/storyly/data/managers/product/STRProductInformation;", "", "", "productId", "productGroupId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/appsamurai/storyly/data/managers/product/STRProductInformation;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductId", "getProductGroupId"}, k = 1, mv = {1, 5, 1})
public final /* data */ class STRProductInformation {
    private final String productGroupId;
    private final String productId;

    public STRProductInformation(String str, String str2) {
        this.productId = str;
        this.productGroupId = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRProductInformation(productId=");
        sb.append((Object) this.productId);
        sb.append(", productGroupId=");
        sb.append((Object) this.productGroupId);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.productId;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.productGroupId;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductGroupId() {
        return this.productGroupId;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof STRProductInformation)) {
            return false;
        }
        STRProductInformation sTRProductInformation = (STRProductInformation) other;
        return Intrinsics.areEqual(this.productId, sTRProductInformation.productId) && Intrinsics.areEqual(this.productGroupId, sTRProductInformation.productGroupId);
    }

    public final STRProductInformation copy(String productId, String productGroupId) {
        return new STRProductInformation(productId, productGroupId);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductGroupId() {
        return this.productGroupId;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public static /* synthetic */ STRProductInformation copy$default(STRProductInformation sTRProductInformation, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sTRProductInformation.productId;
        }
        if ((i & 2) != 0) {
            str2 = sTRProductInformation.productGroupId;
        }
        return sTRProductInformation.copy(str, str2);
    }
}
