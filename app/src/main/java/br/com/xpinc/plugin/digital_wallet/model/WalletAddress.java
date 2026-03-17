package br.com.xpinc.plugin.digital_wallet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJd\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b!\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b#\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b$\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/model/WalletAddress;", "", "", "city", "federatedState", "area", "zipCode", "street", "number", "complement", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/plugin/digital_wallet/model/WalletAddress;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getArea", "getCity", "getComplement", "getFederatedState", "getNumber", "getStreet", "getZipCode"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WalletAddress {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String area;
    private final String city;
    private final String complement;
    private final String federatedState;
    private final String number;
    private final String street;
    private final String zipCode;

    public WalletAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.city = str;
        this.federatedState = str2;
        this.area = str3;
        this.zipCode = str4;
        this.street = str5;
        this.number = str6;
        this.complement = str7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WalletAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            str8 = null;
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            int i4 = 2 % 2;
            str9 = null;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 111;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 75 / 0;
            }
            str10 = null;
        } else {
            str10 = str4;
        }
        String str13 = (i & 16) != 0 ? null : str5;
        if ((i & 32) != 0) {
            int i7 = ColorUtilsCompanion + 23;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str11 = null;
        } else {
            str11 = str6;
        }
        this(str12, str8, str9, str10, str13, str11, (i & 64) != 0 ? null : str7);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.city;
        String str2 = this.federatedState;
        String str3 = this.area;
        String str4 = this.zipCode;
        String str5 = this.street;
        String str6 = this.number;
        String str7 = this.complement;
        StringBuilder sb = new StringBuilder("WalletAddress(city=");
        sb.append(str);
        sb.append(", federatedState=");
        sb.append(str2);
        sb.append(", area=");
        sb.append(str3);
        sb.append(", zipCode=");
        sb.append(str4);
        sb.append(", street=");
        sb.append(str5);
        sb.append(", number=");
        sb.append(str6);
        sb.append(", complement=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.city;
        int iHashCode5 = 1;
        int iHashCode6 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 79;
            FlutterError = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.federatedState;
        if (str2 == null) {
            int i3 = FlutterError + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.area;
        if (str3 == null) {
            int i5 = FlutterError + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        String str4 = this.zipCode;
        if (str4 == null) {
            int i7 = ColorUtilsCompanion + 79;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str4.hashCode();
        }
        String str5 = this.street;
        if (str5 == null) {
            int i9 = ColorUtilsCompanion + 41;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                iHashCode5 = 0;
            }
        } else {
            iHashCode5 = str5.hashCode();
        }
        String str6 = this.number;
        int iHashCode7 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.complement;
        if (str7 != null) {
            iHashCode6 = str7.hashCode();
            int i10 = FlutterError + 49;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 3 / 3;
            }
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode7) * 31) + iHashCode6;
    }

    public final String getZipCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.zipCode;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStreet() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.street;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNumber() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.number;
            int i4 = 69 / 0;
        } else {
            str = this.number;
        }
        int i5 = i3 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getFederatedState() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.federatedState;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getComplement() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.complement;
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getCity() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.city;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final String getArea() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.area;
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError;
            int i3 = i2 + 23;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 3;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof WalletAddress)) {
            int i7 = FlutterError + 87;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 103;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 99 / 0;
            }
            return false;
        }
        WalletAddress walletAddress = (WalletAddress) other;
        if (!Intrinsics.areEqual(this.city, walletAddress.city)) {
            int i12 = ColorUtilsCompanion + 7;
            FlutterError = i12 % 128;
            return i12 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.federatedState, walletAddress.federatedState) || !Intrinsics.areEqual(this.area, walletAddress.area)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.zipCode, walletAddress.zipCode)) {
            int i13 = ColorUtilsCompanion + 73;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.street, walletAddress.street)) {
            return false;
        }
        if (Intrinsics.areEqual(this.number, walletAddress.number)) {
            return Intrinsics.areEqual(this.complement, walletAddress.complement);
        }
        int i15 = FlutterError + 117;
        ColorUtilsCompanion = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    public final WalletAddress copy(String city, String federatedState, String area, String zipCode, String street, String number, String complement) {
        int i = 2 % 2;
        WalletAddress walletAddress = new WalletAddress(city, federatedState, area, zipCode, street, number, complement);
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return walletAddress;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.complement;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.number;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.street;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.zipCode;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.area;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.federatedState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.city;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ WalletAddress copy$default(WalletAddress walletAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 13;
        ColorUtilsCompanion = i4 % 128;
        String str12 = (i4 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : walletAddress.city;
        if ((i & 2) != 0) {
            int i5 = i3 + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str13 = walletAddress.federatedState;
                throw null;
            }
            str8 = walletAddress.federatedState;
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtilsCompanion + 15;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str9 = walletAddress.area;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = ColorUtilsCompanion;
            int i9 = i8 + 33;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            str10 = walletAddress.zipCode;
            int i11 = i8 + 9;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
        } else {
            str10 = str4;
        }
        if ((i & 16) != 0) {
            int i13 = FlutterError + 107;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            str11 = walletAddress.street;
        } else {
            str11 = str5;
        }
        return walletAddress.copy(str12, str8, str9, str10, str11, (i & 32) != 0 ? walletAddress.number : str6, (i & 64) != 0 ? walletAddress.complement : str7);
    }

    public WalletAddress() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
