package br.com.xpinc.stock.home.investment.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ4\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u0003\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0011R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "", "", "isSuccess", "Lbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;", "lists", "", "Lbr/com/xpinc/stock/home/investment/domain/model/Asset;", "assets", "<init>", "(ZLbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;Ljava/util/List;)V", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "firstFiveStockAssetItemVO", "()Ljava/util/List;", "component1", "()Z", "component2", "()Lbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;", "component3", "copy", "(ZLbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;Ljava/util/List;)Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "Lbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;", "getLists", "Ljava/util/List;", "getAssets"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentLists {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<Asset> assets;
    private final boolean isSuccess;
    private final SegmentedList lists;

    public InvestmentLists(boolean z, SegmentedList segmentedList, List<Asset> list) {
        Intrinsics.checkNotNullParameter(segmentedList, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.isSuccess = z;
        this.lists = segmentedList;
        this.assets = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO> firstFiveStockAssetItemVO() {
        /*
            r19 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = r19
            java.util.List<br.com.xpinc.stock.home.investment.domain.model.Asset> r2 = r1.assets
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 5
            java.util.List r2 = kotlin.collections.CollectionsKt.take(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
            r3.<init>(r4)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r2 = r2.iterator()
            int r4 = br.com.xpinc.stock.home.investment.domain.model.InvestmentLists.ColorUtils
            int r4 = r4 + 83
            int r5 = r4 % 128
            br.com.xpinc.stock.home.investment.domain.model.InvestmentLists.ColorUtilsCompanion = r5
            int r4 = r4 % r0
        L2a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto La1
            java.lang.Object r4 = r2.next()
            br.com.xpinc.stock.home.investment.domain.model.Asset r4 = (br.com.xpinc.stock.home.investment.domain.model.Asset) r4
            java.lang.String r6 = r4.getName()
            java.lang.String r7 = r4.getLastPriceFormatted()
            java.lang.Double r8 = r4.getLastPrice()
            java.lang.String r9 = r4.getAssetImageUrl()
            java.lang.String r5 = r4.getTradeTime()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r5 == 0) goto L73
            int r10 = br.com.xpinc.stock.home.investment.domain.model.InvestmentLists.ColorUtilsCompanion
            int r10 = r10 + 81
            int r11 = r10 % 128
            br.com.xpinc.stock.home.investment.domain.model.InvestmentLists.ColorUtils = r11
            int r10 = r10 % r0
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)
            if (r5 != 0) goto L73
            java.lang.String r5 = r4.getTradeTime()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r5)
            java.lang.String r5 = " | "
            r10.append(r5)
            java.lang.String r5 = r10.toString()
            goto L75
        L73:
            java.lang.String r5 = ""
        L75:
            r11 = r5
            java.lang.String r5 = r4.getStatus()
            java.lang.String r10 = "K"
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r10)
            java.lang.String r13 = r4.getAssetDescription()
            double r4 = r4.getNetChange()
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO r15 = new br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO
            r10 = 0
            r14 = 0
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            r16 = 0
            r17 = 1024(0x400, float:1.435E-42)
            r18 = 0
            r5 = r15
            r0 = r15
            r15 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r3.add(r0)
            r0 = 2
            goto L2a
        La1:
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.domain.model.InvestmentLists.firstFiveStockAssetItemVO():java.util.List");
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isSuccess;
        SegmentedList segmentedList = this.lists;
        List<Asset> list = this.assets;
        StringBuilder sb = new StringBuilder("InvestmentLists(isSuccess=");
        sb.append(z);
        sb.append(", lists=");
        sb.append(segmentedList);
        sb.append(", assets=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final boolean isSuccess() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isSuccess;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((UByte$$ExternalSyntheticBackport0.m(this.isSuccess) * 31) + this.lists.hashCode()) * 31) + this.assets.hashCode();
        int i4 = ColorUtils + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final SegmentedList getLists() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lists;
        }
        throw null;
    }

    public final List<Asset> getAssets() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Asset> list = this.assets;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 19;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 31 / 0;
            }
            return true;
        }
        if (!(other instanceof InvestmentLists)) {
            return false;
        }
        InvestmentLists investmentLists = (InvestmentLists) other;
        if (this.isSuccess == investmentLists.isSuccess) {
            return !(Intrinsics.areEqual(this.lists, investmentLists.lists) ^ true) && Intrinsics.areEqual(this.assets, investmentLists.assets);
        }
        int i4 = ColorUtils + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final InvestmentLists copy(boolean isSuccess, SegmentedList lists, List<Asset> assets) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lists, "");
        Intrinsics.checkNotNullParameter(assets, "");
        InvestmentLists investmentLists = new InvestmentLists(isSuccess, lists, assets);
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentLists;
    }

    public final List<Asset> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<Asset> list = this.assets;
        int i4 = i3 + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final SegmentedList component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SegmentedList segmentedList = this.lists;
        int i4 = i2 + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return segmentedList;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isSuccess;
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvestmentLists copy$default(InvestmentLists investmentLists, boolean z, SegmentedList segmentedList, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            z = investmentLists.isSuccess;
        }
        if ((i & 2) != 0) {
            segmentedList = investmentLists.lists;
            int i3 = ColorUtilsCompanion + 11;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 41;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                List<Asset> list2 = investmentLists.assets;
                throw null;
            }
            list = investmentLists.assets;
        }
        InvestmentLists investmentListsCopy = investmentLists.copy(z, segmentedList, list);
        int i6 = ColorUtilsCompanion + 101;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 32 / 0;
        }
        return investmentListsCopy;
    }
}
