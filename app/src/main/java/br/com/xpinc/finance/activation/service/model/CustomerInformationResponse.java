package br.com.xpinc.finance.activation.service.model;

import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J`\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/CustomerInformationResponse;", "", "", "name", "taxIdDocument", Scopes.EMAIL, "phoneNumber", "identityDocument", "birthDate", "maritalStatus", "Lbr/com/xpinc/finance/activation/service/model/AddressResponse;", "address", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/activation/service/model/AddressResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lbr/com/xpinc/finance/activation/service/model/AddressResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/activation/service/model/AddressResponse;)Lbr/com/xpinc/finance/activation/service/model/CustomerInformationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getTaxIdDocument", "getEmail", "getPhoneNumber", "getIdentityDocument", "getBirthDate", "getMaritalStatus", "Lbr/com/xpinc/finance/activation/service/model/AddressResponse;", "getAddress"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomerInformationResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AddressResponse address;
    private final String birthDate;
    private final String email;
    private final String identityDocument;
    private final String maritalStatus;
    private final String name;
    private final String phoneNumber;
    private final String taxIdDocument;

    public CustomerInformationResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, AddressResponse addressResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(addressResponse, "");
        this.name = str;
        this.taxIdDocument = str2;
        this.email = str3;
        this.phoneNumber = str4;
        this.identityDocument = str5;
        this.birthDate = str6;
        this.maritalStatus = str7;
        this.address = addressResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.taxIdDocument;
        String str3 = this.email;
        String str4 = this.phoneNumber;
        String str5 = this.identityDocument;
        String str6 = this.birthDate;
        String str7 = this.maritalStatus;
        AddressResponse addressResponse = this.address;
        StringBuilder sb = new StringBuilder("CustomerInformationResponse(name=");
        sb.append(str);
        sb.append(", taxIdDocument=");
        sb.append(str2);
        sb.append(", email=");
        sb.append(str3);
        sb.append(", phoneNumber=");
        sb.append(str4);
        sb.append(", identityDocument=");
        sb.append(str5);
        sb.append(", birthDate=");
        sb.append(str6);
        sb.append(", maritalStatus=");
        sb.append(str7);
        sb.append(", address=");
        sb.append(addressResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.name.hashCode() * 31) + this.taxIdDocument.hashCode()) * 31) + this.email.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31) + this.identityDocument.hashCode()) * 31) + this.birthDate.hashCode()) * 31) + this.maritalStatus.hashCode()) * 31) + this.address.hashCode();
        int i4 = ColorUtils + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTaxIdDocument() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.taxIdDocument;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPhoneNumber() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.phoneNumber;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    public final String getMaritalStatus() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.maritalStatus;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIdentityDocument() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.identityDocument;
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return str;
    }

    public final String getEmail() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.email;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getBirthDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.birthDate;
        int i4 = i3 + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AddressResponse getAddress() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AddressResponse addressResponse = this.address;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return addressResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerInformationResponse)) {
            return false;
        }
        CustomerInformationResponse customerInformationResponse = (CustomerInformationResponse) other;
        if (!Intrinsics.areEqual(this.name, customerInformationResponse.name) || !Intrinsics.areEqual(this.taxIdDocument, customerInformationResponse.taxIdDocument) || !Intrinsics.areEqual(this.email, customerInformationResponse.email) || !Intrinsics.areEqual(this.phoneNumber, customerInformationResponse.phoneNumber) || !Intrinsics.areEqual(this.identityDocument, customerInformationResponse.identityDocument)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.birthDate, customerInformationResponse.birthDate)) {
            int i2 = FlutterError + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.maritalStatus, customerInformationResponse.maritalStatus)) {
            return false;
        }
        if (Intrinsics.areEqual(this.address, customerInformationResponse.address)) {
            return true;
        }
        int i4 = FlutterError + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final CustomerInformationResponse copy(String name, String taxIdDocument, String email, String phoneNumber, String identityDocument, String birthDate, String maritalStatus, AddressResponse address) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(taxIdDocument, "");
        Intrinsics.checkNotNullParameter(email, "");
        Intrinsics.checkNotNullParameter(phoneNumber, "");
        Intrinsics.checkNotNullParameter(identityDocument, "");
        Intrinsics.checkNotNullParameter(birthDate, "");
        Intrinsics.checkNotNullParameter(maritalStatus, "");
        Intrinsics.checkNotNullParameter(address, "");
        CustomerInformationResponse customerInformationResponse = new CustomerInformationResponse(name, taxIdDocument, email, phoneNumber, identityDocument, birthDate, maritalStatus, address);
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return customerInformationResponse;
    }

    public final AddressResponse component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AddressResponse addressResponse = this.address;
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return addressResponse;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.maritalStatus;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.birthDate;
            int i4 = 82 / 0;
        } else {
            str = this.birthDate;
        }
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.identityDocument;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.phoneNumber;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.email;
        int i4 = i2 + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.taxIdDocument;
        int i4 = i3 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CustomerInformationResponse copy$default(CustomerInformationResponse customerInformationResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, AddressResponse addressResponse, int i, Object obj) {
        String str8;
        String str9;
        AddressResponse addressResponse2;
        int i2 = 2 % 2;
        String str10 = (i & 1) != 0 ? customerInformationResponse.name : str;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 3;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                str8 = customerInformationResponse.taxIdDocument;
                int i4 = 54 / 0;
            } else {
                str8 = customerInformationResponse.taxIdDocument;
            }
        } else {
            str8 = str2;
        }
        String str11 = (i & 4) != 0 ? customerInformationResponse.email : str3;
        String str12 = (i & 8) != 0 ? customerInformationResponse.phoneNumber : str4;
        if ((i & 16) != 0) {
            int i5 = ColorUtils + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                str9 = customerInformationResponse.identityDocument;
                int i6 = 93 / 0;
            } else {
                str9 = customerInformationResponse.identityDocument;
            }
        } else {
            str9 = str5;
        }
        String str13 = (i & 32) != 0 ? customerInformationResponse.birthDate : str6;
        String str14 = (i & 64) != 0 ? customerInformationResponse.maritalStatus : str7;
        if ((i & 128) != 0) {
            int i7 = ColorUtils + 73;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                AddressResponse addressResponse3 = customerInformationResponse.address;
                throw null;
            }
            addressResponse2 = customerInformationResponse.address;
        } else {
            addressResponse2 = addressResponse;
        }
        return customerInformationResponse.copy(str10, str8, str11, str12, str9, str13, str14, addressResponse2);
    }
}
