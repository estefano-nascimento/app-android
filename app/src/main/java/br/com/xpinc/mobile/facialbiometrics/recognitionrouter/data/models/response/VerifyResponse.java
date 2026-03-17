package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J<\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "", "", "transactionId", "", FirebaseAnalytics.Param.SUCCESS, "scanResultBlob", "wasProcessed", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTransactionId", "Ljava/lang/Boolean;", "getSuccess", "getScanResultBlob", "Z", "getWasProcessed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VerifyResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String scanResultBlob;
    private final Boolean success;
    private final String transactionId;
    private final boolean wasProcessed;

    public VerifyResponse(String str, Boolean bool, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.transactionId = str;
        this.success = bool;
        this.scanResultBlob = str2;
        this.wasProcessed = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.transactionId;
        Boolean bool = this.success;
        String str2 = this.scanResultBlob;
        boolean z = this.wasProcessed;
        StringBuilder sb = new StringBuilder("VerifyResponse(transactionId=");
        sb.append(str);
        sb.append(", success=");
        sb.append(bool);
        sb.append(", scanResultBlob=");
        sb.append(str2);
        sb.append(", wasProcessed=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.transactionId.hashCode();
        Boolean bool = this.success;
        int iHashCode3 = bool == null ? 0 : bool.hashCode();
        String str = this.scanResultBlob;
        if (str != null) {
            iHashCode = str.hashCode();
            int i4 = ColorUtilsCompanion + 101;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 / 3;
            }
        } else {
            iHashCode = 0;
        }
        int iM = (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.wasProcessed);
        int i6 = ColorUtils + 59;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 82 / 0;
        }
        return iM;
    }

    public final boolean getWasProcessed() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.wasProcessed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transactionId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean getSuccess() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.success;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getScanResultBlob() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.scanResultBlob;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 7 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 113;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 44 / 0;
            }
            return true;
        }
        if (!(other instanceof VerifyResponse)) {
            return false;
        }
        VerifyResponse verifyResponse = (VerifyResponse) other;
        if (!Intrinsics.areEqual(this.transactionId, verifyResponse.transactionId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.success, verifyResponse.success)) {
            int i7 = ColorUtilsCompanion + 13;
            ColorUtils = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.scanResultBlob, verifyResponse.scanResultBlob)) {
            int i8 = ColorUtils + 19;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.wasProcessed == verifyResponse.wasProcessed) {
            return true;
        }
        int i10 = ColorUtils + 59;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final VerifyResponse copy(String transactionId, Boolean success, String scanResultBlob, boolean wasProcessed) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transactionId, "");
        VerifyResponse verifyResponse = new VerifyResponse(transactionId, success, scanResultBlob, wasProcessed);
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return verifyResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.wasProcessed;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.scanResultBlob;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        return str;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.success;
        }
        int i3 = 2 / 0;
        return this.success;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ VerifyResponse copy$default(VerifyResponse verifyResponse, String str, Boolean bool, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 125;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = verifyResponse.transactionId;
        }
        if ((i & 2) != 0) {
            bool = verifyResponse.success;
        }
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i5 = i4 + 123;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = verifyResponse.scanResultBlob;
                obj2.hashCode();
                throw null;
            }
            str2 = verifyResponse.scanResultBlob;
        }
        if ((i & 8) != 0) {
            int i6 = ColorUtilsCompanion + 89;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                boolean z2 = verifyResponse.wasProcessed;
                throw null;
            }
            z = verifyResponse.wasProcessed;
        }
        return verifyResponse.copy(str, bool, str2, z);
    }
}
