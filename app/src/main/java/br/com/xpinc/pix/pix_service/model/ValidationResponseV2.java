package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ValidationResponseV2;", "", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionStatusResponseEnum;", "transactionStatus", "", "id", "title", "description", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/PixTransactionStatusResponseEnum;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/PixTransactionStatusResponseEnum;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lbr/com/xpinc/pix/pix_service/model/PixTransactionStatusResponseEnum;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/ValidationResponseV2;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionStatusResponseEnum;", "getTransactionStatus", "Ljava/lang/String;", "getId", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ValidationResponseV2 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String id;
    private final String title;
    private final PixTransactionStatusResponseEnum transactionStatus;

    public ValidationResponseV2(PixTransactionStatusResponseEnum pixTransactionStatusResponseEnum, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(pixTransactionStatusResponseEnum, "");
        this.transactionStatus = pixTransactionStatusResponseEnum;
        this.id = str;
        this.title = str2;
        this.description = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ValidationResponseV2(PixTransactionStatusResponseEnum pixTransactionStatusResponseEnum, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 17 / 0;
            }
            str2 = null;
        }
        if ((i & 8) != 0) {
            int i7 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str3 = null;
        }
        this(pixTransactionStatusResponseEnum, str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        PixTransactionStatusResponseEnum pixTransactionStatusResponseEnum = this.transactionStatus;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("ValidationResponseV2(transactionStatus=");
        sb.append(pixTransactionStatusResponseEnum);
        sb.append(", id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.transactionStatus.hashCode();
        String str = this.id;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.title;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.description;
        if (str3 != null) {
            int i3 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode3 = str3.hashCode();
            int i5 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return (((((iHashCode2 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode3;
    }

    public final PixTransactionStatusResponseEnum getTransactionStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixTransactionStatusResponseEnum pixTransactionStatusResponseEnum = this.transactionStatus;
        int i4 = i2 + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixTransactionStatusResponseEnum;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return str;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 22 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationResponseV2)) {
            return false;
        }
        ValidationResponseV2 validationResponseV2 = (ValidationResponseV2) other;
        if (this.transactionStatus != validationResponseV2.transactionStatus) {
            int i2 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.id, validationResponseV2.id)) {
            int i4 = ColorUtilsCompanion + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.title, validationResponseV2.title)) {
            return Intrinsics.areEqual(this.description, validationResponseV2.description);
        }
        int i6 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i6 % 128;
        return i6 % 2 != 0;
    }

    public final ValidationResponseV2 copy(PixTransactionStatusResponseEnum transactionStatus, String id, String title, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transactionStatus, "");
        ValidationResponseV2 validationResponseV2 = new ValidationResponseV2(transactionStatus, id, title, description);
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return validationResponseV2;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 99 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 54 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final PixTransactionStatusResponseEnum component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixTransactionStatusResponseEnum pixTransactionStatusResponseEnum = this.transactionStatus;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixTransactionStatusResponseEnum;
    }

    public static /* synthetic */ ValidationResponseV2 copy$default(ValidationResponseV2 validationResponseV2, PixTransactionStatusResponseEnum pixTransactionStatusResponseEnum, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            pixTransactionStatusResponseEnum = validationResponseV2.transactionStatus;
            int i3 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            str = validationResponseV2.id;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 17;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = validationResponseV2.title;
        }
        if ((i & 8) != 0) {
            str3 = validationResponseV2.description;
        }
        return validationResponseV2.copy(pixTransactionStatusResponseEnum, str, str2, str3);
    }
}
