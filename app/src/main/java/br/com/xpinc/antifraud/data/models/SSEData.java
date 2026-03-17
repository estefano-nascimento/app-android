package br.com.xpinc.antifraud.data.models;

import br.com.xpinc.antifraud.domain.models.AntifraudOperationAction;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJT\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b#\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/antifraud/data/models/SSEData;", "", "", "antifraudId", "", "status", "action", "customerMessage", "productAction", "stamp", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "component2", "()I", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lbr/com/xpinc/antifraud/data/models/SSEData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Ljava/lang/String;", "getAntifraudId", "I", "getStatus", "Ljava/lang/Integer;", "getAction", "getCustomerMessage", "getProductAction", "getStamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SSEData {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @SerializedName("action")
    private final Integer action;

    @SerializedName("antifraudId")
    private final String antifraudId;

    @SerializedName("customerMessage")
    private final String customerMessage;

    @SerializedName("productAction")
    private final Integer productAction;

    @SerializedName("stamp")
    private final String stamp;

    @SerializedName("status")
    private final int status;

    public SSEData(String str, int i, Integer num, String str2, Integer num2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        this.antifraudId = str;
        this.status = i;
        this.action = num;
        this.customerMessage = str2;
        this.productAction = num2;
        this.stamp = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SSEData(String str, int i, Integer num, String str2, Integer num2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        Integer num3;
        String str5;
        str = (i2 & 1) != 0 ? "" : str;
        int i3 = (i2 & 2) != 0 ? -1 : i;
        Integer num4 = (i2 & 4) != 0 ? -1 : num;
        if ((i2 & 8) != 0) {
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i2 & 16) != 0) {
            int i7 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            num3 = null;
        } else {
            num3 = num2;
        }
        if ((i2 & 32) != 0) {
            int i9 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 2 % 2;
            }
            str5 = null;
        } else {
            str5 = str3;
        }
        this(str, i3, num4, str4, num3, str5);
    }

    public final String toString() {
        int i = 2 % 2;
        AntifraudOperationStatus.Companion companion = AntifraudOperationStatus.INSTANCE;
        String string = AntifraudOperationStatus.Companion.ColorUtils(this.status).toString();
        AntifraudOperationAction.Companion companion2 = AntifraudOperationAction.INSTANCE;
        String strIsEnabledMessageCompanion = AntifraudOperationAction.Companion.IsEnabledMessageCompanion(this.action);
        String str = this.antifraudId;
        String str2 = this.customerMessage;
        StringBuilder sb = new StringBuilder("[SSEData]Action=");
        sb.append(strIsEnabledMessageCompanion);
        sb.append(" AntifraudId=");
        sb.append(str);
        sb.append(" Status=");
        sb.append(string);
        sb.append(" CustomerMessage=");
        sb.append(str2);
        String string2 = sb.toString();
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode3 = this.antifraudId.hashCode();
        int i4 = this.status;
        Integer num = this.action;
        if (num == null) {
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
            int i5 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        String str = this.customerMessage;
        if (str == null) {
            int i7 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i7 % 128;
            iHashCode2 = i7 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        Integer num2 = this.productAction;
        int iHashCode4 = num2 == null ? 0 : num2.hashCode();
        String str2 = this.stamp;
        int iHashCode5 = (((((((((iHashCode3 * 31) + i4) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + (str2 != null ? str2.hashCode() : 0);
        int i8 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return iHashCode5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStatus() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.status;
            int i5 = 2 / 0;
        } else {
            i = this.status;
        }
        int i6 = i3 + 61;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStamp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stamp;
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer getProductAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.productAction;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return num;
    }

    public final String getCustomerMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.customerMessage;
        int i4 = i2 + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAntifraudId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.antifraudId;
            int i4 = 32 / 0;
        } else {
            str = this.antifraudId;
        }
        int i5 = i3 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.action;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SSEData)) {
            int i5 = i2 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        SSEData sSEData = (SSEData) other;
        if (!Intrinsics.areEqual(this.antifraudId, sSEData.antifraudId)) {
            return false;
        }
        if (this.status != sSEData.status) {
            int i7 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.action, sSEData.action) || !Intrinsics.areEqual(this.customerMessage, sSEData.customerMessage) || !Intrinsics.areEqual(this.productAction, sSEData.productAction)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.stamp, sSEData.stamp)) {
            int i9 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        int i11 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i11 % 128;
        if (i11 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SSEData copy(String antifraudId, int status, Integer action, String customerMessage, Integer productAction, String stamp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudId, "");
        SSEData sSEData = new SSEData(antifraudId, status, action, customerMessage, productAction, stamp);
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sSEData;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.stamp;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final Integer component5() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            num = this.productAction;
            int i4 = 26 / 0;
        } else {
            num = this.productAction;
        }
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.customerMessage;
        int i4 = i3 + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.action;
        int i4 = i3 + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.status;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.antifraudId;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SSEData copy$default(SSEData sSEData, String str, int i, Integer num, String str2, Integer num2, String str3, int i2, Object obj) {
        String str4;
        int i3;
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 105;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0 || (i2 & 1) == 0) {
            str4 = str;
        } else {
            str4 = sSEData.antifraudId;
            int i7 = i5 + 47;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i2 & 2) != 0) {
            int i9 = i5 + 63;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            i3 = sSEData.status;
            int i11 = i5 + 49;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            i3 = i;
        }
        return sSEData.copy(str4, i3, (i2 & 4) != 0 ? sSEData.action : num, (i2 & 8) != 0 ? sSEData.customerMessage : str2, (i2 & 16) != 0 ? sSEData.productAction : num2, (i2 & 32) != 0 ? sSEData.stamp : str3);
    }

    public SSEData() {
        this(null, 0, null, null, null, null, 63, null);
    }
}
