package br.com.xpinc.acquisition.base.model.analytics;

import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010J\u0088\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b+\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b,\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b-\u0010\u0010R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceItemResponse;", "", "", FirebaseAnalytics.Param.INDEX, "itemName", "itemId", FirebaseAnalytics.Param.PRICE, "itemCategory", "itemVariant", FirebaseAnalytics.Param.QUANTITY, "itemBrand", "itemLabel", "contentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIndex", "getItemName", "getItemId", "getPrice", "getItemCategory", "getItemVariant", "getQuantity", "getItemBrand", "getItemLabel", "getContentType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsEcommerceItemResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String contentType;
    private final String index;
    private final String itemBrand;
    private final String itemCategory;
    private final String itemId;
    private final String itemLabel;
    private final String itemName;
    private final String itemVariant;
    private final String price;
    private final String quantity;

    public AcquisitionAnalyticsEcommerceItemResponse(@Json(name = FirebaseAnalytics.Param.INDEX) String str, @Json(name = FirebaseAnalytics.Param.ITEM_NAME) String str2, @Json(name = FirebaseAnalytics.Param.ITEM_ID) String str3, @Json(name = FirebaseAnalytics.Param.PRICE) String str4, @Json(name = FirebaseAnalytics.Param.ITEM_CATEGORY) String str5, @Json(name = FirebaseAnalytics.Param.ITEM_VARIANT) String str6, @Json(name = FirebaseAnalytics.Param.QUANTITY) String str7, @Json(name = FirebaseAnalytics.Param.ITEM_BRAND) String str8, @Json(name = "item_label") String str9, @Json(name = FirebaseAnalytics.Param.CONTENT_TYPE) String str10) {
        this.index = str;
        this.itemName = str2;
        this.itemId = str3;
        this.price = str4;
        this.itemCategory = str5;
        this.itemVariant = str6;
        this.quantity = str7;
        this.itemBrand = str8;
        this.itemLabel = str9;
        this.contentType = str10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionAnalyticsEcommerceItemResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str11;
        String str12;
        String str13;
        String str14 = null;
        String str15 = (i & 1) != 0 ? null : str;
        String str16 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            str11 = null;
        } else {
            str11 = str3;
        }
        String str17 = (i & 8) != 0 ? null : str4;
        if ((i & 16) != 0) {
            int i3 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str12 = null;
        } else {
            str12 = str5;
        }
        if ((i & 32) != 0) {
            int i6 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            str13 = null;
        } else {
            str13 = str6;
        }
        String str18 = (i & 64) != 0 ? null : str7;
        String str19 = (i & 128) != 0 ? null : str8;
        String str20 = (i & 256) != 0 ? null : str9;
        if ((i & 512) != 0) {
            int i8 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 77 / 0;
            }
        } else {
            str14 = str10;
        }
        this(str15, str16, str11, str17, str12, str13, str18, str19, str20, str14);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.index;
        String str2 = this.itemName;
        String str3 = this.itemId;
        String str4 = this.price;
        String str5 = this.itemCategory;
        String str6 = this.itemVariant;
        String str7 = this.quantity;
        String str8 = this.itemBrand;
        String str9 = this.itemLabel;
        String str10 = this.contentType;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsEcommerceItemResponse(index=");
        sb.append(str);
        sb.append(", itemName=");
        sb.append(str2);
        sb.append(", itemId=");
        sb.append(str3);
        sb.append(", price=");
        sb.append(str4);
        sb.append(", itemCategory=");
        sb.append(str5);
        sb.append(", itemVariant=");
        sb.append(str6);
        sb.append(", quantity=");
        sb.append(str7);
        sb.append(", itemBrand=");
        sb.append(str8);
        sb.append(", itemLabel=");
        sb.append(str9);
        sb.append(", contentType=");
        sb.append(str10);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.index;
        int iHashCode5 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.itemName;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.itemId;
        int iHashCode7 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.price;
        int iHashCode8 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.itemCategory;
        if (str5 == null) {
            int i6 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str5.hashCode();
        }
        String str6 = this.itemVariant;
        if (str6 == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = str6.hashCode();
            int i8 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 5 % 2;
            }
        }
        String str7 = this.quantity;
        int iHashCode9 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.itemBrand;
        if (str8 == null) {
            int i10 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str8.hashCode();
        }
        String str9 = this.itemLabel;
        int iHashCode10 = str9 == null ? 0 : str9.hashCode();
        String str10 = this.contentType;
        if (str10 != null) {
            int i12 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            iHashCode5 = str10.hashCode();
        }
        return (((((((((((((((((iHashCode * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode9) * 31) + iHashCode4) * 31) + iHashCode10) * 31) + iHashCode5;
    }

    public final String getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.quantity;
        int i4 = i2 + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.price;
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getItemVariant() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.itemVariant;
        int i4 = i3 + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getItemName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.itemName;
        int i5 = i3 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getItemLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.itemLabel;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getItemId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.itemId;
        int i4 = i3 + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return str;
    }

    public final String getItemCategory() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.itemCategory;
        int i4 = i2 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getItemBrand() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.itemBrand;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getIndex() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.index;
            int i4 = 23 / 0;
        } else {
            str = this.index;
        }
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    public final String getContentType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.contentType;
        int i4 = i3 + 41;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionAnalyticsEcommerceItemResponse)) {
            return false;
        }
        AcquisitionAnalyticsEcommerceItemResponse acquisitionAnalyticsEcommerceItemResponse = (AcquisitionAnalyticsEcommerceItemResponse) other;
        if (!Intrinsics.areEqual(this.index, acquisitionAnalyticsEcommerceItemResponse.index)) {
            int i4 = IsEnabledMessageCompanion + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.itemName, acquisitionAnalyticsEcommerceItemResponse.itemName)) {
            int i6 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.itemId, acquisitionAnalyticsEcommerceItemResponse.itemId)) {
            int i8 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.price, acquisitionAnalyticsEcommerceItemResponse.price)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.itemCategory, acquisitionAnalyticsEcommerceItemResponse.itemCategory)) {
            int i9 = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.itemVariant, acquisitionAnalyticsEcommerceItemResponse.itemVariant)) {
            int i11 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.quantity, acquisitionAnalyticsEcommerceItemResponse.quantity)) {
            int i13 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.itemBrand, acquisitionAnalyticsEcommerceItemResponse.itemBrand)) {
            int i15 = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.itemLabel, acquisitionAnalyticsEcommerceItemResponse.itemLabel)) {
            return Intrinsics.areEqual(this.contentType, acquisitionAnalyticsEcommerceItemResponse.contentType);
        }
        int i17 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i17 % 128;
        int i18 = i17 % 2;
        return false;
    }

    public final AcquisitionAnalyticsEcommerceItemResponse copy(@Json(name = FirebaseAnalytics.Param.INDEX) String index, @Json(name = FirebaseAnalytics.Param.ITEM_NAME) String itemName, @Json(name = FirebaseAnalytics.Param.ITEM_ID) String itemId, @Json(name = FirebaseAnalytics.Param.PRICE) String price, @Json(name = FirebaseAnalytics.Param.ITEM_CATEGORY) String itemCategory, @Json(name = FirebaseAnalytics.Param.ITEM_VARIANT) String itemVariant, @Json(name = FirebaseAnalytics.Param.QUANTITY) String quantity, @Json(name = FirebaseAnalytics.Param.ITEM_BRAND) String itemBrand, @Json(name = "item_label") String itemLabel, @Json(name = FirebaseAnalytics.Param.CONTENT_TYPE) String contentType) {
        int i = 2 % 2;
        AcquisitionAnalyticsEcommerceItemResponse acquisitionAnalyticsEcommerceItemResponse = new AcquisitionAnalyticsEcommerceItemResponse(index, itemName, itemId, price, itemCategory, itemVariant, quantity, itemBrand, itemLabel, contentType);
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionAnalyticsEcommerceItemResponse;
    }

    public final String component9() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.itemLabel;
            int i4 = 10 / 0;
        } else {
            str = this.itemLabel;
        }
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemBrand;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.quantity;
        int i4 = i2 + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.itemVariant;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.itemCategory;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.itemId;
            int i4 = 19 / 0;
        } else {
            str = this.itemId;
        }
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.itemName;
            int i4 = 40 / 0;
        } else {
            str = this.itemName;
        }
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.contentType;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.index;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionAnalyticsEcommerceItemResponse copy$default(AcquisitionAnalyticsEcommerceItemResponse acquisitionAnalyticsEcommerceItemResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        String str11;
        String str12;
        String str13;
        String str14;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str11 = acquisitionAnalyticsEcommerceItemResponse.index;
        } else {
            str11 = str;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str15 = acquisitionAnalyticsEcommerceItemResponse.itemName;
                throw null;
            }
            str12 = acquisitionAnalyticsEcommerceItemResponse.itemName;
        } else {
            str12 = str2;
        }
        String str16 = (i & 4) != 0 ? acquisitionAnalyticsEcommerceItemResponse.itemId : str3;
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str17 = acquisitionAnalyticsEcommerceItemResponse.price;
                obj2.hashCode();
                throw null;
            }
            str13 = acquisitionAnalyticsEcommerceItemResponse.price;
        } else {
            str13 = str4;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str14 = acquisitionAnalyticsEcommerceItemResponse.itemCategory;
        } else {
            str14 = str5;
        }
        AcquisitionAnalyticsEcommerceItemResponse acquisitionAnalyticsEcommerceItemResponseCopy = acquisitionAnalyticsEcommerceItemResponse.copy(str11, str12, str16, str13, str14, (i & 32) != 0 ? acquisitionAnalyticsEcommerceItemResponse.itemVariant : str6, (i & 64) != 0 ? acquisitionAnalyticsEcommerceItemResponse.quantity : str7, (i & 128) != 0 ? acquisitionAnalyticsEcommerceItemResponse.itemBrand : str8, (i & 256) != 0 ? acquisitionAnalyticsEcommerceItemResponse.itemLabel : str9, (i & 512) != 0 ? acquisitionAnalyticsEcommerceItemResponse.contentType : str10);
        int i9 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return acquisitionAnalyticsEcommerceItemResponseCopy;
        }
        obj2.hashCode();
        throw null;
    }

    public AcquisitionAnalyticsEcommerceItemResponse() {
        this(null, null, null, null, null, null, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }
}
