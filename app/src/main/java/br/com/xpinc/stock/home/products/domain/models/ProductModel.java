package br.com.xpinc.stock.home.products.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJJ\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/products/domain/models/ProductModel;", "", "", "title", "description", "url", "icon", "tag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/home/products/domain/models/ProductModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getUrl", "getIcon", "getTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductModel {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String description;
    private final String icon;
    private final String tag;
    private final String title;
    private final String url;

    public ProductModel(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.description = str2;
        this.url = str3;
        this.icon = str4;
        this.tag = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.url;
        String str4 = this.icon;
        String str5 = this.tag;
        StringBuilder sb = new StringBuilder("ProductModel(title=");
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
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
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
        String str = this.title;
        int i2 = 0;
        if (str == null) {
            int i3 = ColorUtilsCompanion + 1;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i5 = ColorUtilsCompanion + 79;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        String str2 = this.description;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int iHashCode3 = this.url.hashCode();
        String str3 = this.icon;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.tag;
        if (str4 != null) {
            int i7 = ColorUtils + 69;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int iHashCode5 = str4.hashCode();
            if (i8 == 0) {
                int i9 = 60 / 0;
            }
            i2 = iHashCode5;
        }
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i2;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return str;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 81 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tag;
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.icon;
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductModel)) {
            int i2 = ColorUtils + 105;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 83 / 0;
            }
            return false;
        }
        ProductModel productModel = (ProductModel) other;
        if (!Intrinsics.areEqual(this.title, productModel.title) || !Intrinsics.areEqual(this.description, productModel.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.url, productModel.url)) {
            if (Intrinsics.areEqual(this.icon, productModel.icon)) {
                return Intrinsics.areEqual(this.tag, productModel.tag);
            }
            int i4 = ColorUtils + 83;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        int i5 = ColorUtilsCompanion + 41;
        int i6 = i5 % 128;
        ColorUtils = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 33;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProductModel copy(String title, String description, String url, String icon, String tag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(url, "");
        ProductModel productModel = new ProductModel(title, description, url, icon, tag);
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return productModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.tag;
            int i4 = 30 / 0;
        } else {
            str = this.tag;
        }
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
        return str;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.icon;
            int i4 = 32 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ProductModel copy$default(ProductModel productModel, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = productModel.title;
            int i3 = ColorUtilsCompanion + 121;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 / 5;
            }
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = productModel.description;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = productModel.url;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            int i7 = ColorUtilsCompanion + 99;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str4 = productModel.icon;
            if (i8 != 0) {
                int i9 = 99 / 0;
            }
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            int i10 = ColorUtilsCompanion + 101;
            ColorUtils = i10 % 128;
            if (i10 % 2 != 0) {
                String str10 = productModel.tag;
                throw null;
            }
            str5 = productModel.tag;
        }
        return productModel.copy(str6, str7, str8, str9, str5);
    }
}
