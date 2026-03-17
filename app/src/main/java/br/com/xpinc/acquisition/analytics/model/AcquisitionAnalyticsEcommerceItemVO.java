package br.com.xpinc.acquisition.analytics.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012Jt\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b+\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b.\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b/\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b2\u0010\u0012R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b3\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b4\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceItemVO;", "", "", FirebaseAnalytics.Param.INDEX, "itemName", "itemId", "", FirebaseAnalytics.Param.PRICE, "itemCategory", "itemVariant", "", FirebaseAnalytics.Param.QUANTITY, "itemBrand", "itemLabel", "contentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()D", "component5", "component6", "component7", "()J", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIndex", "getItemName", "getItemId", "D", "getPrice", "getItemCategory", "getItemVariant", "J", "getQuantity", "getItemBrand", "getItemLabel", "getContentType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsEcommerceItemVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String contentType;
    private final String index;
    private final String itemBrand;
    private final String itemCategory;
    private final String itemId;
    private final String itemLabel;
    private final String itemName;
    private final String itemVariant;
    private final double price;
    private final long quantity;

    public AcquisitionAnalyticsEcommerceItemVO(String str, String str2, String str3, double d, String str4, String str5, long j, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        this.index = str;
        this.itemName = str2;
        this.itemId = str3;
        this.price = d;
        this.itemCategory = str4;
        this.itemVariant = str5;
        this.quantity = j;
        this.itemBrand = str6;
        this.itemLabel = str7;
        this.contentType = str8;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.index;
        String str2 = this.itemName;
        String str3 = this.itemId;
        double d = this.price;
        String str4 = this.itemCategory;
        String str5 = this.itemVariant;
        long j = this.quantity;
        String str6 = this.itemBrand;
        String str7 = this.itemLabel;
        String str8 = this.contentType;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsEcommerceItemVO(index=");
        sb.append(str);
        sb.append(", itemName=");
        sb.append(str2);
        sb.append(", itemId=");
        sb.append(str3);
        sb.append(", price=");
        sb.append(d);
        sb.append(", itemCategory=");
        sb.append(str4);
        sb.append(", itemVariant=");
        sb.append(str5);
        sb.append(", quantity=");
        sb.append(j);
        sb.append(", itemBrand=");
        sb.append(str6);
        sb.append(", itemLabel=");
        sb.append(str7);
        sb.append(", contentType=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((this.index.hashCode() * 31) + this.itemName.hashCode()) * 31) + this.itemId.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.price)) * 31) + this.itemCategory.hashCode()) * 31) + this.itemVariant.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + this.itemBrand.hashCode()) * 31) + this.itemLabel.hashCode()) * 31) + this.contentType.hashCode();
        int i4 = FlutterError + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final long getQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.quantity;
        }
        int i3 = 97 / 0;
        return this.quantity;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getItemVariant() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.itemVariant;
        }
        throw null;
    }

    public final String getItemName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemName;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return str;
    }

    public final String getItemLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.itemLabel;
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return str;
    }

    public final String getItemId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemId;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final String getItemCategory() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemCategory;
        int i5 = i2 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getItemBrand() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemBrand;
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIndex() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.index;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getContentType() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.contentType;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 3;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionAnalyticsEcommerceItemVO)) {
            return false;
        }
        AcquisitionAnalyticsEcommerceItemVO acquisitionAnalyticsEcommerceItemVO = (AcquisitionAnalyticsEcommerceItemVO) other;
        if (!Intrinsics.areEqual(this.index, acquisitionAnalyticsEcommerceItemVO.index) || !Intrinsics.areEqual(this.itemName, acquisitionAnalyticsEcommerceItemVO.itemName) || !Intrinsics.areEqual(this.itemId, acquisitionAnalyticsEcommerceItemVO.itemId) || Double.compare(this.price, acquisitionAnalyticsEcommerceItemVO.price) != 0 || !Intrinsics.areEqual(this.itemCategory, acquisitionAnalyticsEcommerceItemVO.itemCategory)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.itemVariant, acquisitionAnalyticsEcommerceItemVO.itemVariant)) {
            int i4 = ColorUtilsCompanion + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.quantity != acquisitionAnalyticsEcommerceItemVO.quantity || !Intrinsics.areEqual(this.itemBrand, acquisitionAnalyticsEcommerceItemVO.itemBrand) || !Intrinsics.areEqual(this.itemLabel, acquisitionAnalyticsEcommerceItemVO.itemLabel)) {
            return false;
        }
        if (Intrinsics.areEqual(this.contentType, acquisitionAnalyticsEcommerceItemVO.contentType)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 25;
        FlutterError = i6 % 128;
        return i6 % 2 != 0;
    }

    public final AcquisitionAnalyticsEcommerceItemVO copy(String index, String itemName, String itemId, double price, String itemCategory, String itemVariant, long quantity, String itemBrand, String itemLabel, String contentType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(index, "");
        Intrinsics.checkNotNullParameter(itemName, "");
        Intrinsics.checkNotNullParameter(itemId, "");
        Intrinsics.checkNotNullParameter(itemCategory, "");
        Intrinsics.checkNotNullParameter(itemVariant, "");
        Intrinsics.checkNotNullParameter(itemBrand, "");
        Intrinsics.checkNotNullParameter(itemLabel, "");
        Intrinsics.checkNotNullParameter(contentType, "");
        AcquisitionAnalyticsEcommerceItemVO acquisitionAnalyticsEcommerceItemVO = new AcquisitionAnalyticsEcommerceItemVO(index, itemName, itemId, price, itemCategory, itemVariant, quantity, itemBrand, itemLabel, contentType);
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionAnalyticsEcommerceItemVO;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.itemLabel;
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.itemBrand;
        int i4 = i2 + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final long component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantity;
        }
        int i3 = 0 / 0;
        return this.quantity;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.itemVariant;
        }
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.itemCategory;
            int i4 = 41 / 0;
        } else {
            str = this.itemCategory;
        }
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.price;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.itemId;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.itemName;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.contentType;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.index;
        int i4 = i3 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionAnalyticsEcommerceItemVO copy$default(AcquisitionAnalyticsEcommerceItemVO acquisitionAnalyticsEcommerceItemVO, String str, String str2, String str3, double d, String str4, String str5, long j, String str6, String str7, String str8, int i, Object obj) {
        String str9;
        String str10;
        double d2;
        long j2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 123;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        String str11 = (i & 1) != 0 ? acquisitionAnalyticsEcommerceItemVO.index : str;
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i6 = i4 + 119;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str12 = acquisitionAnalyticsEcommerceItemVO.itemName;
                throw null;
            }
            str9 = acquisitionAnalyticsEcommerceItemVO.itemName;
        } else {
            str9 = str2;
        }
        if ((i & 4) != 0) {
            int i7 = i4 + 83;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str10 = acquisitionAnalyticsEcommerceItemVO.itemId;
        } else {
            str10 = str3;
        }
        if ((i & 8) != 0) {
            int i9 = ColorUtilsCompanion + 3;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                d2 = acquisitionAnalyticsEcommerceItemVO.price;
                int i10 = 29 / 0;
            } else {
                d2 = acquisitionAnalyticsEcommerceItemVO.price;
            }
        } else {
            d2 = d;
        }
        String str13 = (i & 16) != 0 ? acquisitionAnalyticsEcommerceItemVO.itemCategory : str4;
        String str14 = (i & 32) != 0 ? acquisitionAnalyticsEcommerceItemVO.itemVariant : str5;
        if ((i & 64) != 0) {
            j2 = acquisitionAnalyticsEcommerceItemVO.quantity;
            int i11 = FlutterError + 109;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            j2 = j;
        }
        AcquisitionAnalyticsEcommerceItemVO acquisitionAnalyticsEcommerceItemVOCopy = acquisitionAnalyticsEcommerceItemVO.copy(str11, str9, str10, d2, str13, str14, j2, (i & 128) != 0 ? acquisitionAnalyticsEcommerceItemVO.itemBrand : str6, (i & 256) != 0 ? acquisitionAnalyticsEcommerceItemVO.itemLabel : str7, (i & 512) != 0 ? acquisitionAnalyticsEcommerceItemVO.contentType : str8);
        int i13 = ColorUtilsCompanion + 69;
        FlutterError = i13 % 128;
        if (i13 % 2 == 0) {
            return acquisitionAnalyticsEcommerceItemVOCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
