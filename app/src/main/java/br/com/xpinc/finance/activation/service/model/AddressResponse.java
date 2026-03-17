package br.com.xpinc.finance.activation.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJX\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b$\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/AddressResponse;", "", "", "zipCode", "place", "number", "complement", "neighborhood", "city", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/service/model/AddressResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getZipCode", "getPlace", "getNumber", "getComplement", "getNeighborhood", "getCity", "getState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AddressResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String city;
    private final String complement;
    private final String neighborhood;
    private final String number;
    private final String place;
    private final String state;
    private final String zipCode;

    public AddressResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.zipCode = str;
        this.place = str2;
        this.number = str3;
        this.complement = str4;
        this.neighborhood = str5;
        this.city = str6;
        this.state = str7;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.zipCode;
        String str2 = this.place;
        String str3 = this.number;
        String str4 = this.complement;
        String str5 = this.neighborhood;
        String str6 = this.city;
        String str7 = this.state;
        StringBuilder sb = new StringBuilder("AddressResponse(zipCode=");
        sb.append(str);
        sb.append(", place=");
        sb.append(str2);
        sb.append(", number=");
        sb.append(str3);
        sb.append(", complement=");
        sb.append(str4);
        sb.append(", neighborhood=");
        sb.append(str5);
        sb.append(", city=");
        sb.append(str6);
        sb.append(", state=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.zipCode.hashCode();
        int iHashCode2 = this.place.hashCode();
        int iHashCode3 = this.number.hashCode();
        String str = this.complement;
        if (str == null) {
            int i3 = IsEnabledMessageCompanion + 103;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode4 = str.hashCode();
            int i5 = FlutterError + 31;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 % 3;
            }
            i = iHashCode4;
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i) * 31) + this.neighborhood.hashCode()) * 31) + this.city.hashCode()) * 31) + this.state.hashCode();
    }

    public final String getZipCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.zipCode;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.state;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getPlace() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.place;
        int i4 = i3 + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return str;
    }

    public final String getNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.number;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNeighborhood() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.neighborhood;
        }
        throw null;
    }

    public final String getComplement() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.complement;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.city;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressResponse)) {
            return false;
        }
        AddressResponse addressResponse = (AddressResponse) other;
        if (!Intrinsics.areEqual(this.zipCode, addressResponse.zipCode)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.place, addressResponse.place)) {
            int i2 = FlutterError + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.number, addressResponse.number)) {
            int i4 = IsEnabledMessageCompanion + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.complement, addressResponse.complement)) || !Intrinsics.areEqual(this.neighborhood, addressResponse.neighborhood) || !Intrinsics.areEqual(this.city, addressResponse.city)) {
            return false;
        }
        if (Intrinsics.areEqual(this.state, addressResponse.state)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 83;
        FlutterError = i6 % 128;
        return i6 % 2 == 0;
    }

    public final AddressResponse copy(String zipCode, String place, String number, String complement, String neighborhood, String city, String state) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(zipCode, "");
        Intrinsics.checkNotNullParameter(place, "");
        Intrinsics.checkNotNullParameter(number, "");
        Intrinsics.checkNotNullParameter(neighborhood, "");
        Intrinsics.checkNotNullParameter(city, "");
        Intrinsics.checkNotNullParameter(state, "");
        AddressResponse addressResponse = new AddressResponse(zipCode, place, number, complement, neighborhood, city, state);
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 0;
        }
        return addressResponse;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.state;
        int i4 = i2 + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.city;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.neighborhood;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.complement;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.number;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.place;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.zipCode;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AddressResponse copy$default(AddressResponse addressResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        int i3 = FlutterError + 31;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        String str12 = (i & 1) != 0 ? addressResponse.zipCode : str;
        String str13 = (i & 2) != 0 ? addressResponse.place : str2;
        if ((i & 4) != 0) {
            int i6 = i4 + 91;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str8 = addressResponse.number;
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = FlutterError + 67;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str9 = addressResponse.complement;
        } else {
            str9 = str4;
        }
        if ((i & 16) != 0) {
            int i10 = FlutterError + 81;
            int i11 = i10 % 128;
            IsEnabledMessageCompanion = i11;
            if (i10 % 2 != 0) {
                String str14 = addressResponse.neighborhood;
                throw null;
            }
            str10 = addressResponse.neighborhood;
            int i12 = i11 + 39;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
        } else {
            str10 = str5;
        }
        String str15 = (i & 32) != 0 ? addressResponse.city : str6;
        if ((i & 64) != 0) {
            str11 = addressResponse.state;
            int i14 = FlutterError + 11;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            str11 = str7;
        }
        return addressResponse.copy(str12, str13, str8, str9, str10, str15, str11);
    }
}
