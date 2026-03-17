package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0014J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0014J\u008c\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b-\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b5\u0010\u0014R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b6\u0010\u0014R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b7\u0010\u0014R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b8\u0010\u0014"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/KeyUserDataInfoResponse;", "", "", "correlationId", "fullName", "taxIdNumber", "bankName", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "keyType", "", "antiFraudProductId", "", "useAntiFraudSDK", "thirdPartyAccount", "thirdPartyTaxIdNumber", "endToEndId", "taxIdNumberNotAnonymized", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "component6", "()Ljava/lang/Integer;", "component7", "()Ljava/lang/Boolean;", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/KeyUserDataInfoResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId", "getFullName", "getTaxIdNumber", "getBankName", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getKeyType", "Ljava/lang/Integer;", "getAntiFraudProductId", "Ljava/lang/Boolean;", "getUseAntiFraudSDK", "getThirdPartyAccount", "getThirdPartyTaxIdNumber", "getEndToEndId", "getTaxIdNumberNotAnonymized"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class KeyUserDataInfoResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Integer antiFraudProductId;
    private final String bankName;
    private final String correlationId;
    private final String endToEndId;
    private final String fullName;
    private final KeyOptionTypes keyType;
    private final String taxIdNumber;
    private final String taxIdNumberNotAnonymized;
    private final String thirdPartyAccount;
    private final String thirdPartyTaxIdNumber;
    private final Boolean useAntiFraudSDK;

    public KeyUserDataInfoResponse(String str, String str2, String str3, String str4, KeyOptionTypes keyOptionTypes, Integer num, Boolean bool, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.correlationId = str;
        this.fullName = str2;
        this.taxIdNumber = str3;
        this.bankName = str4;
        this.keyType = keyOptionTypes;
        this.antiFraudProductId = num;
        this.useAntiFraudSDK = bool;
        this.thirdPartyAccount = str5;
        this.thirdPartyTaxIdNumber = str6;
        this.endToEndId = str7;
        this.taxIdNumberNotAnonymized = str8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyUserDataInfoResponse(String str, String str2, String str3, String str4, KeyOptionTypes keyOptionTypes, Integer num, Boolean bool, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        String str9;
        String str10;
        KeyOptionTypes keyOptionTypes2 = (i & 16) != 0 ? null : keyOptionTypes;
        if ((i & 32) != 0) {
            int i2 = IsEnabledMessageCompanion + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            num2 = null;
        } else {
            num2 = num;
        }
        Boolean bool2 = (i & 64) != 0 ? null : bool;
        String str11 = (i & 128) != 0 ? null : str5;
        String str12 = (i & 256) != 0 ? null : str6;
        if ((i & 512) != 0) {
            int i4 = ColorUtils + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str9 = null;
        } else {
            str9 = str7;
        }
        if ((i & 1024) != 0) {
            int i7 = IsEnabledMessageCompanion + 73;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 22 / 0;
            }
            int i9 = 2 % 2;
            str10 = null;
        } else {
            str10 = str8;
        }
        this(str, str2, str3, str4, keyOptionTypes2, num2, bool2, str11, str12, str9, str10);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        String str2 = this.fullName;
        String str3 = this.taxIdNumber;
        String str4 = this.bankName;
        KeyOptionTypes keyOptionTypes = this.keyType;
        Integer num = this.antiFraudProductId;
        Boolean bool = this.useAntiFraudSDK;
        String str5 = this.thirdPartyAccount;
        String str6 = this.thirdPartyTaxIdNumber;
        String str7 = this.endToEndId;
        String str8 = this.taxIdNumberNotAnonymized;
        StringBuilder sb = new StringBuilder("KeyUserDataInfoResponse(correlationId=");
        sb.append(str);
        sb.append(", fullName=");
        sb.append(str2);
        sb.append(", taxIdNumber=");
        sb.append(str3);
        sb.append(", bankName=");
        sb.append(str4);
        sb.append(", keyType=");
        sb.append(keyOptionTypes);
        sb.append(", antiFraudProductId=");
        sb.append(num);
        sb.append(", useAntiFraudSDK=");
        sb.append(bool);
        sb.append(", thirdPartyAccount=");
        sb.append(str5);
        sb.append(", thirdPartyTaxIdNumber=");
        sb.append(str6);
        sb.append(", endToEndId=");
        sb.append(str7);
        sb.append(", taxIdNumberNotAnonymized=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int iHashCode4 = this.correlationId.hashCode();
        int iHashCode5 = this.fullName.hashCode();
        int iHashCode6 = this.taxIdNumber.hashCode();
        int iHashCode7 = this.bankName.hashCode();
        KeyOptionTypes keyOptionTypes = this.keyType;
        if (keyOptionTypes == null) {
            int i2 = IsEnabledMessageCompanion + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = keyOptionTypes.hashCode();
            int i4 = ColorUtils + 93;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Integer num = this.antiFraudProductId;
        int iHashCode8 = num == null ? 0 : num.hashCode();
        Boolean bool = this.useAntiFraudSDK;
        if (bool == null) {
            int i6 = IsEnabledMessageCompanion + 51;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = bool.hashCode();
        }
        String str = this.thirdPartyAccount;
        int iHashCode9 = str == null ? 0 : str.hashCode();
        String str2 = this.thirdPartyTaxIdNumber;
        int iHashCode10 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.endToEndId;
        if (str3 == null) {
            int i8 = IsEnabledMessageCompanion + 59;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        String str4 = this.taxIdNumberNotAnonymized;
        return (((((((((((((((((((iHashCode4 * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode) * 31) + iHashCode8) * 31) + iHashCode2) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode3) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final Boolean getUseAntiFraudSDK() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.useAntiFraudSDK;
            int i4 = 85 / 0;
        } else {
            bool = this.useAntiFraudSDK;
        }
        int i5 = i2 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getThirdPartyTaxIdNumber() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.thirdPartyTaxIdNumber;
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getThirdPartyAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.thirdPartyAccount;
        }
        throw null;
    }

    public final String getTaxIdNumberNotAnonymized() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taxIdNumberNotAnonymized;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTaxIdNumber() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.taxIdNumber;
            int i4 = 20 / 0;
        } else {
            str = this.taxIdNumber;
        }
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KeyOptionTypes getKeyType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        KeyOptionTypes keyOptionTypes = this.keyType;
        int i4 = i2 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return keyOptionTypes;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.fullName;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getEndToEndId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.endToEndId;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.correlationId;
            int i4 = 43 / 0;
        } else {
            str = this.correlationId;
        }
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return str;
    }

    public final Integer getAntiFraudProductId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.antiFraudProductId;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyUserDataInfoResponse)) {
            int i5 = i2 + 69;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        KeyUserDataInfoResponse keyUserDataInfoResponse = (KeyUserDataInfoResponse) other;
        if (!Intrinsics.areEqual(this.correlationId, keyUserDataInfoResponse.correlationId)) {
            int i7 = ColorUtils + 47;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if ((!Intrinsics.areEqual(this.fullName, keyUserDataInfoResponse.fullName)) || (!Intrinsics.areEqual(this.taxIdNumber, keyUserDataInfoResponse.taxIdNumber)) || !Intrinsics.areEqual(this.bankName, keyUserDataInfoResponse.bankName) || this.keyType != keyUserDataInfoResponse.keyType) {
            return false;
        }
        if (!Intrinsics.areEqual(this.antiFraudProductId, keyUserDataInfoResponse.antiFraudProductId)) {
            int i8 = ColorUtils + 115;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 98 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.useAntiFraudSDK, keyUserDataInfoResponse.useAntiFraudSDK)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.thirdPartyAccount, keyUserDataInfoResponse.thirdPartyAccount)) {
            int i10 = IsEnabledMessageCompanion + 15;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.thirdPartyTaxIdNumber, keyUserDataInfoResponse.thirdPartyTaxIdNumber)) {
            int i11 = IsEnabledMessageCompanion + 61;
            ColorUtils = i11 % 128;
            return i11 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.endToEndId, keyUserDataInfoResponse.endToEndId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.taxIdNumberNotAnonymized, keyUserDataInfoResponse.taxIdNumberNotAnonymized)) {
            return true;
        }
        int i12 = IsEnabledMessageCompanion + 85;
        ColorUtils = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final KeyUserDataInfoResponse copy(String correlationId, String fullName, String taxIdNumber, String bankName, KeyOptionTypes keyType, Integer antiFraudProductId, Boolean useAntiFraudSDK, String thirdPartyAccount, String thirdPartyTaxIdNumber, String endToEndId, String taxIdNumberNotAnonymized) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        KeyUserDataInfoResponse keyUserDataInfoResponse = new KeyUserDataInfoResponse(correlationId, fullName, taxIdNumber, bankName, keyType, antiFraudProductId, useAntiFraudSDK, thirdPartyAccount, thirdPartyTaxIdNumber, endToEndId, taxIdNumberNotAnonymized);
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return keyUserDataInfoResponse;
        }
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.thirdPartyTaxIdNumber;
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.thirdPartyAccount;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return str;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.useAntiFraudSDK;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
        return bool;
    }

    public final Integer component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.antiFraudProductId;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final KeyOptionTypes component5() {
        KeyOptionTypes keyOptionTypes;
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            keyOptionTypes = this.keyType;
            int i4 = 85 / 0;
        } else {
            keyOptionTypes = this.keyType;
        }
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return keyOptionTypes;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.taxIdNumber;
            int i4 = 40 / 0;
        } else {
            str = this.taxIdNumber;
        }
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fullName;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 93 / 0;
        }
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taxIdNumberNotAnonymized;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return str;
    }

    public final String component10() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.endToEndId;
            int i4 = 18 / 0;
        } else {
            str = this.endToEndId;
        }
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ KeyUserDataInfoResponse copy$default(KeyUserDataInfoResponse keyUserDataInfoResponse, String str, String str2, String str3, String str4, KeyOptionTypes keyOptionTypes, Integer num, Boolean bool, String str5, String str6, String str7, String str8, int i, Object obj) {
        Integer num2;
        String str9;
        String str10;
        int i2 = 2 % 2;
        String str11 = (i & 1) != 0 ? keyUserDataInfoResponse.correlationId : str;
        String str12 = (i & 2) != 0 ? keyUserDataInfoResponse.fullName : str2;
        String str13 = (i & 4) != 0 ? keyUserDataInfoResponse.taxIdNumber : str3;
        String str14 = (i & 8) != 0 ? keyUserDataInfoResponse.bankName : str4;
        KeyOptionTypes keyOptionTypes2 = (i & 16) != 0 ? keyUserDataInfoResponse.keyType : keyOptionTypes;
        if ((i & 32) != 0) {
            int i3 = ColorUtils + 53;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            num2 = keyUserDataInfoResponse.antiFraudProductId;
        } else {
            num2 = num;
        }
        Boolean bool2 = (i & 64) != 0 ? keyUserDataInfoResponse.useAntiFraudSDK : bool;
        String str15 = (i & 128) != 0 ? keyUserDataInfoResponse.thirdPartyAccount : str5;
        String str16 = (i & 256) != 0 ? keyUserDataInfoResponse.thirdPartyTaxIdNumber : str6;
        if ((i & 512) != 0) {
            str9 = keyUserDataInfoResponse.endToEndId;
            int i5 = IsEnabledMessageCompanion + 27;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 % 5;
            }
        } else {
            str9 = str7;
        }
        if ((i & 1024) != 0) {
            int i7 = IsEnabledMessageCompanion + 113;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str10 = keyUserDataInfoResponse.taxIdNumberNotAnonymized;
        } else {
            str10 = str8;
        }
        return keyUserDataInfoResponse.copy(str11, str12, str13, str14, keyOptionTypes2, num2, bool2, str15, str16, str9, str10);
    }
}
