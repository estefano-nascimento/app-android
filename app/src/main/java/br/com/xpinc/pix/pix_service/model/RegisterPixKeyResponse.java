package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyResponse;", "", "", "operationId", "Lbr/com/xpinc/pix/pix_service/model/OperationStatusResponse;", "operationStatus", "keyValue", "ownerBrand", "", "ownerTradingAccount", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/OperationStatusResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/OperationStatusResponse;", "component3", "component4", "component5", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/OperationStatusResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOperationId", "Lbr/com/xpinc/pix/pix_service/model/OperationStatusResponse;", "getOperationStatus", "getKeyValue", "getOwnerBrand", "Ljava/lang/Integer;", "getOwnerTradingAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RegisterPixKeyResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String keyValue;
    private final String operationId;
    private final OperationStatusResponse operationStatus;
    private final String ownerBrand;
    private final Integer ownerTradingAccount;

    public RegisterPixKeyResponse(String str, OperationStatusResponse operationStatusResponse, String str2, String str3, Integer num) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(operationStatusResponse, "");
        this.operationId = str;
        this.operationStatus = operationStatusResponse;
        this.keyValue = str2;
        this.ownerBrand = str3;
        this.ownerTradingAccount = num;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.operationId;
        OperationStatusResponse operationStatusResponse = this.operationStatus;
        String str2 = this.keyValue;
        String str3 = this.ownerBrand;
        Integer num = this.ownerTradingAccount;
        StringBuilder sb = new StringBuilder("RegisterPixKeyResponse(operationId=");
        sb.append(str);
        sb.append(", operationStatus=");
        sb.append(operationStatusResponse);
        sb.append(", keyValue=");
        sb.append(str2);
        sb.append(", ownerBrand=");
        sb.append(str3);
        sb.append(", ownerTradingAccount=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.operationId.hashCode();
        int iHashCode3 = this.operationStatus.hashCode();
        String str = this.keyValue;
        int iHashCode4 = 0;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.ownerBrand;
        if (str2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
            int i4 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        Integer num = this.ownerTradingAccount;
        if (num != null) {
            int i6 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                num.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode4 = num.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode4;
    }

    public final Integer getOwnerTradingAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.ownerTradingAccount;
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return num;
    }

    public final String getOwnerBrand() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.ownerBrand;
            int i4 = 35 / 0;
        } else {
            str = this.ownerBrand;
        }
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public final OperationStatusResponse getOperationStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        OperationStatusResponse operationStatusResponse = this.operationStatus;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return operationStatusResponse;
    }

    public final String getOperationId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.operationId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKeyValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.keyValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterPixKeyResponse)) {
            return false;
        }
        RegisterPixKeyResponse registerPixKeyResponse = (RegisterPixKeyResponse) other;
        if (!Intrinsics.areEqual(this.operationId, registerPixKeyResponse.operationId)) {
            return false;
        }
        if (this.operationStatus != registerPixKeyResponse.operationStatus) {
            int i4 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.keyValue, registerPixKeyResponse.keyValue)) {
            int i6 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ownerBrand, registerPixKeyResponse.ownerBrand)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ownerTradingAccount, registerPixKeyResponse.ownerTradingAccount)) {
            int i8 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }
        int i10 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final RegisterPixKeyResponse copy(String operationId, OperationStatusResponse operationStatus, String keyValue, String ownerBrand, Integer ownerTradingAccount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(operationId, "");
        Intrinsics.checkNotNullParameter(operationStatus, "");
        RegisterPixKeyResponse registerPixKeyResponse = new RegisterPixKeyResponse(operationId, operationStatus, keyValue, ownerBrand, ownerTradingAccount);
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return registerPixKeyResponse;
    }

    public final Integer component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.ownerTradingAccount;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ownerBrand;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.keyValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OperationStatusResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.operationStatus;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.operationId;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RegisterPixKeyResponse copy$default(RegisterPixKeyResponse registerPixKeyResponse, String str, OperationStatusResponse operationStatusResponse, String str2, String str3, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 65;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = registerPixKeyResponse.operationId;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            operationStatusResponse = registerPixKeyResponse.operationStatus;
        }
        OperationStatusResponse operationStatusResponse2 = operationStatusResponse;
        if ((i & 4) != 0) {
            int i6 = i4 + 57;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = registerPixKeyResponse.keyValue;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            int i8 = i4 + 89;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                String str6 = registerPixKeyResponse.ownerBrand;
                throw null;
            }
            str3 = registerPixKeyResponse.ownerBrand;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            int i9 = i4 + 117;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            num = registerPixKeyResponse.ownerTradingAccount;
        }
        return registerPixKeyResponse.copy(str4, operationStatusResponse2, str5, str7, num);
    }
}
