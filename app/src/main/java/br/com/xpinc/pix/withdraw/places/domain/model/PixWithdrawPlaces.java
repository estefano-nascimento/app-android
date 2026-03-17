package br.com.xpinc.pix.withdraw.places.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJh\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0013J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0015R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b.\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b1\u0010\u0015R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b3\u0010\u001e"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "", "", "id", "", "name", "address", "", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixPlaceType;", "products", "openingHours", "", "maxAmount", "conditions", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "coordinates", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()D", "component7", "component8", "()Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;)Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getName", "getAddress", "Ljava/util/List;", "getProducts", "getOpeningHours", "D", "getMaxAmount", "getConditions", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "getCoordinates"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixWithdrawPlaces {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String address;
    private final String conditions;
    private final PixCoordinates coordinates;
    private final int id;
    private final double maxAmount;
    private final String name;
    private final String openingHours;
    private final List<PixPlaceType> products;

    /* JADX WARN: Multi-variable type inference failed */
    public PixWithdrawPlaces(int i, String str, String str2, List<? extends PixPlaceType> list, String str3, double d, String str4, PixCoordinates pixCoordinates) {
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
        this.coordinates = pixCoordinates;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        String str2 = this.address;
        List<PixPlaceType> list = this.products;
        String str3 = this.openingHours;
        double d = this.maxAmount;
        String str4 = this.conditions;
        PixCoordinates pixCoordinates = this.coordinates;
        StringBuilder sb = new StringBuilder("PixWithdrawPlaces(id=");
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
        sb.append(pixCoordinates);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 61 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = this.id;
        int iHashCode2 = this.name.hashCode();
        int iHashCode3 = this.address.hashCode();
        int iHashCode4 = this.products.hashCode();
        int iHashCode5 = this.openingHours.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.maxAmount);
        int iHashCode6 = this.conditions.hashCode();
        PixCoordinates pixCoordinates = this.coordinates;
        if (pixCoordinates == null) {
            int i3 = IsEnabledMessage + 83;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = pixCoordinates.hashCode();
            int i5 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        int i7 = (((((((((((((i2 * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iM) * 31) + iHashCode6) * 31) + iHashCode;
        int i8 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return i7;
    }

    public final List<PixPlaceType> getProducts() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<PixPlaceType> list = this.products;
        int i4 = i3 + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String getOpeningHours() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.openingHours;
        int i4 = i3 + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final double getMaxAmount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.maxAmount;
        int i4 = i3 + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    public final PixCoordinates getCoordinates() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixCoordinates pixCoordinates = this.coordinates;
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        return pixCoordinates;
    }

    public final String getConditions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.conditions;
        }
        throw null;
    }

    public final String getAddress() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.address;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixWithdrawPlaces)) {
            int i4 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PixWithdrawPlaces pixWithdrawPlaces = (PixWithdrawPlaces) other;
        if (this.id != pixWithdrawPlaces.id || !Intrinsics.areEqual(this.name, pixWithdrawPlaces.name) || !Intrinsics.areEqual(this.address, pixWithdrawPlaces.address) || !Intrinsics.areEqual(this.products, pixWithdrawPlaces.products)) {
            return false;
        }
        if (Intrinsics.areEqual(this.openingHours, pixWithdrawPlaces.openingHours)) {
            return Double.compare(this.maxAmount, pixWithdrawPlaces.maxAmount) == 0 && !(Intrinsics.areEqual(this.conditions, pixWithdrawPlaces.conditions) ^ true) && Intrinsics.areEqual(this.coordinates, pixWithdrawPlaces.coordinates);
        }
        int i6 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PixWithdrawPlaces copy(int id, String name, String address, List<? extends PixPlaceType> products, String openingHours, double maxAmount, String conditions, PixCoordinates coordinates) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(address, "");
        Intrinsics.checkNotNullParameter(products, "");
        Intrinsics.checkNotNullParameter(openingHours, "");
        Intrinsics.checkNotNullParameter(conditions, "");
        PixWithdrawPlaces pixWithdrawPlaces = new PixWithdrawPlaces(id, name, address, products, openingHours, maxAmount, conditions, coordinates);
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawPlaces;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixCoordinates component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixCoordinates pixCoordinates = this.coordinates;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixCoordinates;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.conditions;
        }
        throw null;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maxAmount;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.openingHours;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<PixPlaceType> component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<PixPlaceType> list = this.products;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.address;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 43;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixWithdrawPlaces copy$default(PixWithdrawPlaces pixWithdrawPlaces, int i, String str, String str2, List list, String str3, double d, String str4, PixCoordinates pixCoordinates, int i2, Object obj) {
        int i3;
        String str5;
        String str6;
        List list2;
        double d2;
        int i4 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i5 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = pixWithdrawPlaces.id;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i3 = pixWithdrawPlaces.id;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            int i7 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str5 = pixWithdrawPlaces.name;
        } else {
            str5 = str;
        }
        if ((i2 & 4) != 0) {
            int i9 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            str6 = pixWithdrawPlaces.address;
        } else {
            str6 = str2;
        }
        if ((i2 & 8) != 0) {
            int i11 = IsEnabledMessage;
            int i12 = i11 + 5;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                list2 = pixWithdrawPlaces.products;
                int i13 = 81 / 0;
            } else {
                list2 = pixWithdrawPlaces.products;
            }
            int i14 = i11 + 119;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            list2 = list;
        }
        String str7 = (i2 & 16) != 0 ? pixWithdrawPlaces.openingHours : str3;
        if ((i2 & 32) != 0) {
            int i16 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i16 % 128;
            int i17 = i16 % 2;
            d2 = pixWithdrawPlaces.maxAmount;
        } else {
            d2 = d;
        }
        PixWithdrawPlaces pixWithdrawPlacesCopy = pixWithdrawPlaces.copy(i3, str5, str6, list2, str7, d2, (i2 & 64) != 0 ? pixWithdrawPlaces.conditions : str4, (i2 & 128) != 0 ? pixWithdrawPlaces.coordinates : pixCoordinates);
        int i18 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i18 % 128;
        int i19 = i18 % 2;
        return pixWithdrawPlacesCopy;
    }
}
