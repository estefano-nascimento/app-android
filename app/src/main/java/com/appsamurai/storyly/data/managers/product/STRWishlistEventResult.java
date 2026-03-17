package com.appsamurai.storyly.data.managers.product;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lcom/appsamurai/storyly/data/managers/product/STRWishlistEventResult;", "", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/appsamurai/storyly/data/managers/product/STRWishlistEventResult;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {1, 5, 1})
public final /* data */ class STRWishlistEventResult {
    private final String message;

    public STRWishlistEventResult(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRWishlistEventResult(message=");
        sb.append(this.message);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return this.message.hashCode();
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof STRWishlistEventResult) && Intrinsics.areEqual(this.message, ((STRWishlistEventResult) other).message);
    }

    public final STRWishlistEventResult copy(String message) {
        Intrinsics.checkNotNullParameter(message, "");
        return new STRWishlistEventResult(message);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public static /* synthetic */ STRWishlistEventResult copy$default(STRWishlistEventResult sTRWishlistEventResult, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sTRWishlistEventResult.message;
        }
        return sTRWishlistEventResult.copy(str);
    }
}
