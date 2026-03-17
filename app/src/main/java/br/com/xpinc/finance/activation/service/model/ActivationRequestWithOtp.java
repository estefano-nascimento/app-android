package br.com.xpinc.finance.activation.service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;", "", "", "appKey", "otp", "", "hasBankAccount", "fingerPrintSessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAppKey", "getOtp", "Z", "getHasBankAccount", "getFingerPrintSessionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActivationRequestWithOtp {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String appKey;
    private final String fingerPrintSessionId;
    private final boolean hasBankAccount;
    private final String otp;

    public ActivationRequestWithOtp(String str, String str2, boolean z, @Json(name = "fingerPrint") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.appKey = str;
        this.otp = str2;
        this.hasBankAccount = z;
        this.fingerPrintSessionId = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActivationRequestWithOtp(String str, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 27;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str3 = "";
        }
        this(str, str2, z, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.appKey;
        String str2 = this.otp;
        boolean z = this.hasBankAccount;
        String str3 = this.fingerPrintSessionId;
        StringBuilder sb = new StringBuilder("ActivationRequestWithOtp(appKey=");
        sb.append(str);
        sb.append(", otp=");
        sb.append(str2);
        sb.append(", hasBankAccount=");
        sb.append(z);
        sb.append(", fingerPrintSessionId=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        return (i2 % 2 != 0 ? ((((r0 << 64) % this.otp.hashCode()) - 99) >>> UByte$$ExternalSyntheticBackport0.m(this.hasBankAccount)) >> 103 : ((((this.appKey.hashCode() * 31) + this.otp.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasBankAccount)) * 31) + this.fingerPrintSessionId.hashCode();
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.otp;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public final boolean getHasBankAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasBankAccount;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFingerPrintSessionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.fingerPrintSessionId;
        int i4 = i3 + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return str;
    }

    public final String getAppKey() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.appKey;
        int i4 = i2 + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivationRequestWithOtp)) {
            return false;
        }
        ActivationRequestWithOtp activationRequestWithOtp = (ActivationRequestWithOtp) other;
        if (!Intrinsics.areEqual(this.appKey, activationRequestWithOtp.appKey)) {
            int i3 = IsEnabledMessage + 83;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.otp, activationRequestWithOtp.otp)) {
            int i5 = IsEnabledMessage + 51;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.hasBankAccount == activationRequestWithOtp.hasBankAccount) {
            return Intrinsics.areEqual(this.fingerPrintSessionId, activationRequestWithOtp.fingerPrintSessionId);
        }
        int i7 = ColorUtils + 15;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ActivationRequestWithOtp copy(String appKey, String otp, boolean hasBankAccount, @Json(name = "fingerPrint") String fingerPrintSessionId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(appKey, "");
        Intrinsics.checkNotNullParameter(otp, "");
        Intrinsics.checkNotNullParameter(fingerPrintSessionId, "");
        ActivationRequestWithOtp activationRequestWithOtp = new ActivationRequestWithOtp(appKey, otp, hasBankAccount, fingerPrintSessionId);
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return activationRequestWithOtp;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.fingerPrintSessionId;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.hasBankAccount;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otp;
        int i5 = i2 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.appKey;
            int i4 = 93 / 0;
        } else {
            str = this.appKey;
        }
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ActivationRequestWithOtp copy$default(ActivationRequestWithOtp activationRequestWithOtp, String str, String str2, boolean z, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = activationRequestWithOtp.appKey;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 115;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                String str4 = activationRequestWithOtp.otp;
                throw null;
            }
            str2 = activationRequestWithOtp.otp;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 39;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                z = activationRequestWithOtp.hasBankAccount;
                int i7 = 69 / 0;
            } else {
                z = activationRequestWithOtp.hasBankAccount;
            }
        }
        if ((i & 8) != 0) {
            str3 = activationRequestWithOtp.fingerPrintSessionId;
        }
        return activationRequestWithOtp.copy(str, str2, z, str3);
    }
}
