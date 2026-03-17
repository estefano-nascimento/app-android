package com.appsamurai.storyly.data.managers.product.feed;

import com.appsamurai.storyly.config.StorylyProductConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final StorylyProductConfig a;

    public e(StorylyProductConfig storylyProductConfig) {
        Intrinsics.checkNotNullParameter(storylyProductConfig, "");
        this.a = storylyProductConfig;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x00a1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<org.json.JSONObject> a(java.util.List<com.appsamurai.storyly.data.managers.product.feed.b> r37, java.util.List<com.appsamurai.storyly.data.managers.product.STRProductItem> r38) {
        /*
            Method dump skipped, instruction units count: 1324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.managers.product.feed.e.a(java.util.List, java.util.List):java.util.List");
    }

    public final String a(STRProductItem sTRProductItem) {
        StringBuilder sb = new StringBuilder("{\"product_group_id\":\"");
        sb.append(sTRProductItem.getProductGroupId());
        sb.append("\",\"product_id\":\"");
        sb.append(sTRProductItem.getProductId());
        sb.append("\"}");
        return sb.toString();
    }

    public static final class a extends Lambda implements Function1<STRProductItem, Boolean> {
        public final /* synthetic */ Set<String> a;

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(STRProductItem sTRProductItem) {
            STRProductItem sTRProductItem2 = sTRProductItem;
            Intrinsics.checkNotNullParameter(sTRProductItem2, "");
            return Boolean.valueOf(this.a.contains(sTRProductItem2.getProductId()));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set<String> set) {
            super(1);
            this.a = set;
        }
    }
}
