package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.managers.product.STRProductItem;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u0 extends p0 {
    public final String a(STRProductItem sTRProductItem, String str) {
        return sTRProductItem == null ? str == null ? "" : str : (str == null || str.length() == 0) ? "" : sTRProductItem.getTitle();
    }

    public final String b(STRProductItem sTRProductItem, com.appsamurai.storyly.util.formatter.f fVar, String str) {
        String strA;
        String strA2;
        if (sTRProductItem == null) {
            return str == null ? "" : str;
        }
        if (str == null || str.length() == 0) {
            return "";
        }
        if (fVar == null) {
            strA = null;
        } else {
            Float salesPrice = sTRProductItem.getSalesPrice();
            strA = fVar.a(Float.valueOf(salesPrice == null ? sTRProductItem.getPrice() : salesPrice.floatValue()), sTRProductItem.getCurrency());
        }
        return strA == null ? (fVar == null || (strA2 = fVar.a(Float.valueOf(sTRProductItem.getPrice()), sTRProductItem.getCurrency())) == null) ? "" : strA2 : strA;
    }

    public final String a(STRProductItem sTRProductItem, com.appsamurai.storyly.util.formatter.f fVar, String str) {
        String strA;
        return sTRProductItem == null ? str == null ? "" : str : (str == null || str.length() == 0 || !sTRProductItem.hasSpecialPrice$storyly_release() || fVar == null || (strA = fVar.a(Float.valueOf(sTRProductItem.getPrice()), sTRProductItem.getCurrency())) == null) ? "" : strA;
    }
}
