package br.com.xpinc.stock.home.products.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJH\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/model/ProductUiModel;", "", "", "title", "description", "url", "icon", "tag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/home/products/domain/models/ProductModel;", "productModel", "(Lbr/com/xpinc/stock/home/products/domain/models/ProductModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/home/products/presentation/model/ProductUiModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getUrl", "getIcon", "getTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductUiModel {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final String icon;
    private final String tag;
    private final String title;
    private final String url;

    public ProductUiModel(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.description = str2;
        this.url = str3;
        this.icon = str4;
        this.tag = str5;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[PHI: r0
      0x007e: PHI (r0v2 java.lang.String) = (r0v0 java.lang.String), (r0v4 java.lang.String) binds: [B:20:0x007b, B:17:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ProductUiModel(br.com.xpinc.stock.home.products.domain.models.ProductModel r14) {
        /*
            r13 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r1 = r14.getTitle()
            r2 = 2
            if (r1 != 0) goto L1e
            int r1 = br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessageCompanion
            int r1 = r1 + 85
            int r3 = r1 % 128
            br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessage = r3
            int r1 = r1 % r2
            if (r1 == 0) goto L1a
            r1 = 3
            int r1 = r1 % r1
            goto L1c
        L1a:
            int r1 = r2 % r2
        L1c:
            r4 = r0
            goto L1f
        L1e:
            r4 = r1
        L1f:
            java.lang.String r5 = r14.getDescription()
            java.lang.String r6 = r14.getUrl()
            java.lang.String r1 = r14.getIcon()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L85
            int r3 = br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessageCompanion
            int r3 = r3 + 47
            int r7 = r3 % 128
            br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessage = r7
            int r3 = r3 % r2
            if (r3 != 0) goto L80
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r1 = r1 ^ 1
            if (r1 == 0) goto L6b
            java.lang.String r7 = r14.getIcon()
            java.lang.String r8 = "-"
            java.lang.String r9 = "_"
            r10 = 0
            r11 = 4
            r12 = 0
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r7, r8, r9, r10, r11, r12)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "ic_md_"
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            int r1 = br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessage
            int r1 = r1 + 101
            int r3 = r1 % 128
            br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessageCompanion = r3
            int r1 = r1 % r2
            if (r1 != 0) goto L7e
            goto L85
        L6b:
            int r1 = br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessage
            int r1 = r1 + 101
            int r3 = r1 % 128
            br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessageCompanion = r3
            int r1 = r1 % r2
            int r3 = r3 + 49
            int r1 = r3 % 128
            br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.IsEnabledMessage = r1
            int r3 = r3 % r2
            if (r3 == 0) goto L7e
            goto L85
        L7e:
            int r2 = r2 % r2
            goto L85
        L80:
            kotlin.text.StringsKt.isBlank(r1)
            r14 = 0
            throw r14
        L85:
            r7 = r0
            java.lang.String r8 = r14.getTag()
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.products.presentation.model.ProductUiModel.<init>(br.com.xpinc.stock.home.products.domain.models.ProductModel):void");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.url;
        String str4 = this.icon;
        String str5 = this.tag;
        StringBuilder sb = new StringBuilder("ProductUiModel(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str3);
        sb.append(", icon=");
        sb.append(str4);
        sb.append(", tag=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        String str = this.description;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        int iHashCode5 = this.url.hashCode();
        String str2 = this.icon;
        if (str2 == null) {
            int i2 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.tag;
        if (str3 != null) {
            int i4 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 6 / 0;
                iHashCode3 = str3.hashCode();
            } else {
                iHashCode3 = str3.hashCode();
            }
        }
        int i6 = (((((((iHashCode2 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode3;
        int i7 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return i6;
        }
        throw null;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 7 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.tag;
        int i4 = i2 + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof ProductUiModel)) {
            int i3 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        ProductUiModel productUiModel = (ProductUiModel) other;
        if (!Intrinsics.areEqual(this.title, productUiModel.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, productUiModel.description)) {
            int i5 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.url, productUiModel.url) || !Intrinsics.areEqual(this.icon, productUiModel.icon)) {
            return false;
        }
        if (Intrinsics.areEqual(this.tag, productUiModel.tag)) {
            return true;
        }
        int i7 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ProductUiModel copy(String title, String description, String url, String icon, String tag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(url, "");
        ProductUiModel productUiModel = new ProductUiModel(title, description, url, icon, tag);
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return productUiModel;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tag;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 46 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ProductUiModel copy$default(ProductUiModel productUiModel, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = productUiModel.title;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = productUiModel.description;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i6 = i3 + 29;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str8 = productUiModel.url;
                throw null;
            }
            str3 = productUiModel.url;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                String str10 = productUiModel.icon;
                throw null;
            }
            str4 = productUiModel.icon;
        }
        String str11 = str4;
        if ((i & 16) != 0) {
            str5 = productUiModel.tag;
            int i8 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        return productUiModel.copy(str6, str7, str9, str11, str5);
    }
}
