package br.com.xpinc.pix.pix_service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJh\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0013J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0015R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b.\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b1\u0010\u0015R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b3\u0010\u001e"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "", "", "id", "", "name", "address", "", "Lbr/com/xpinc/pix/pix_service/model/PixPlaceTypeResponse;", "products", "openingHours", "", "maxAmount", "conditions", "Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "coordinates", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()D", "component7", "component8", "()Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;)Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getName", "getAddress", "Ljava/util/List;", "getProducts", "getOpeningHours", "D", "getMaxAmount", "getConditions", "Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "getCoordinates"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixWithdrawPlacesResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String address;
    private final String conditions;
    private final PixCoordinatesResponse coordinates;
    private final int id;
    private final double maxAmount;
    private final String name;
    private final String openingHours;
    private final List<PixPlaceTypeResponse> products;

    /* JADX WARN: Multi-variable type inference failed */
    public PixWithdrawPlacesResponse(int i, String str, String str2, List<? extends PixPlaceTypeResponse> list, String str3, double d, String str4, PixCoordinatesResponse pixCoordinatesResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.id = i;
        this.name = str;
        this.address = str2;
        this.products = list;
        this.openingHours = str3;
        this.maxAmount = d;
        this.conditions = str4;
        this.coordinates = pixCoordinatesResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        String str2 = this.address;
        List<PixPlaceTypeResponse> list = this.products;
        String str3 = this.openingHours;
        double d = this.maxAmount;
        String str4 = this.conditions;
        PixCoordinatesResponse pixCoordinatesResponse = this.coordinates;
        StringBuilder sb = new StringBuilder("PixWithdrawPlacesResponse(id=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", address=");
        sb.append(str2);
        sb.append(", products=");
        sb.append(list);
        sb.append(", openingHours=");
        sb.append(str3);
        sb.append(", maxAmount=");
        sb.append(d);
        sb.append(", conditions=");
        sb.append(str4);
        sb.append(", coordinates=");
        sb.append(pixCoordinatesResponse);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        int iHashCode = this.name.hashCode();
        int iHashCode2 = this.address.hashCode();
        int iHashCode3 = this.products.hashCode();
        int iHashCode4 = this.openingHours.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.maxAmount);
        int iHashCode5 = this.conditions.hashCode();
        PixCoordinatesResponse pixCoordinatesResponse = this.coordinates;
        int iHashCode6 = (((((((((((((i4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iM) * 31) + iHashCode5) * 31) + (pixCoordinatesResponse == null ? 0 : pixCoordinatesResponse.hashCode());
        int i5 = FlutterError + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return iHashCode6;
        }
        throw null;
    }

    public final List<PixPlaceTypeResponse> getProducts() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<PixPlaceTypeResponse> list = this.products;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getOpeningHours() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.openingHours;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double getMaxAmount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maxAmount;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 49;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final PixCoordinatesResponse getCoordinates() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixCoordinatesResponse pixCoordinatesResponse = this.coordinates;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 25 / 0;
        }
        return pixCoordinatesResponse;
    }

    public final String getConditions() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.conditions;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAddress() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.address;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixWithdrawPlacesResponse)) {
            int i4 = i3 + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PixWithdrawPlacesResponse pixWithdrawPlacesResponse = (PixWithdrawPlacesResponse) other;
        if (this.id != pixWithdrawPlacesResponse.id) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, pixWithdrawPlacesResponse.name)) {
            int i6 = IsEnabledMessage + 71;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.address, pixWithdrawPlacesResponse.address)) {
            int i8 = IsEnabledMessage + 43;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.products, pixWithdrawPlacesResponse.products)) {
            int i10 = FlutterError + 27;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.openingHours, pixWithdrawPlacesResponse.openingHours)) {
            return false;
        }
        if (Double.compare(this.maxAmount, pixWithdrawPlacesResponse.maxAmount) != 0) {
            int i12 = FlutterError + 25;
            IsEnabledMessage = i12 % 128;
            return i12 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.conditions, pixWithdrawPlacesResponse.conditions)) {
            return false;
        }
        if (Intrinsics.areEqual(this.coordinates, pixWithdrawPlacesResponse.coordinates)) {
            return true;
        }
        int i13 = FlutterError + 37;
        IsEnabledMessage = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final PixWithdrawPlacesResponse copy(int id, String name, String address, List<? extends PixPlaceTypeResponse> products, String openingHours, double maxAmount, String conditions, PixCoordinatesResponse coordinates) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(address, "");
        Intrinsics.checkNotNullParameter(products, "");
        Intrinsics.checkNotNullParameter(openingHours, "");
        Intrinsics.checkNotNullParameter(conditions, "");
        PixWithdrawPlacesResponse pixWithdrawPlacesResponse = new PixWithdrawPlacesResponse(id, name, address, products, openingHours, maxAmount, conditions, coordinates);
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawPlacesResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixCoordinatesResponse component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        PixCoordinatesResponse pixCoordinatesResponse = this.coordinates;
        int i4 = i2 + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pixCoordinatesResponse;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.conditions;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.maxAmount;
        if (i4 != 0) {
            int i5 = 62 / 0;
        }
        int i6 = i3 + 1;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.openingHours;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PixPlaceTypeResponse> component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<PixPlaceTypeResponse> list = this.products;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.address;
        int i4 = i2 + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 71;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixWithdrawPlacesResponse copy$default(PixWithdrawPlacesResponse pixWithdrawPlacesResponse, int i, String str, String str2, List list, String str3, double d, String str4, PixCoordinatesResponse pixCoordinatesResponse, int i2, Object obj) {
        int i3;
        String str5;
        String str6;
        PixCoordinatesResponse pixCoordinatesResponse2;
        int i4 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i5 = FlutterError + 93;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i3 = pixWithdrawPlacesResponse.id;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            int i7 = FlutterError + 83;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str5 = pixWithdrawPlacesResponse.name;
        } else {
            str5 = str;
        }
        String str7 = (i2 & 4) != 0 ? pixWithdrawPlacesResponse.address : str2;
        List list2 = (i2 & 8) != 0 ? pixWithdrawPlacesResponse.products : list;
        if ((i2 & 16) != 0) {
            int i9 = IsEnabledMessage + 47;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                str6 = pixWithdrawPlacesResponse.openingHours;
                int i10 = 78 / 0;
            } else {
                str6 = pixWithdrawPlacesResponse.openingHours;
            }
        } else {
            str6 = str3;
        }
        double d2 = (i2 & 32) != 0 ? pixWithdrawPlacesResponse.maxAmount : d;
        String str8 = (i2 & 64) != 0 ? pixWithdrawPlacesResponse.conditions : str4;
        if ((i2 & 128) != 0) {
            int i11 = FlutterError + 7;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            pixCoordinatesResponse2 = pixWithdrawPlacesResponse.coordinates;
        } else {
            pixCoordinatesResponse2 = pixCoordinatesResponse;
        }
        return pixWithdrawPlacesResponse.copy(i3, str5, str7, list2, str6, d2, str8, pixCoordinatesResponse2);
    }
}
