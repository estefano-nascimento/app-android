package br.com.xpinc.plugin.facetec.models;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001e\u0010\u000b"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/UserResponse;", "", "", FirebaseAnalytics.Param.SUCCESS, "wasProcessed", "", "scanResultBlob", "transactionId", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Z", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(ZZLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/plugin/facetec/models/UserResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getScanResultBlob", "Z", "getSuccess", "getTransactionId", "getWasProcessed"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UserResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String scanResultBlob;
    private final boolean success;
    private final String transactionId;
    private final boolean wasProcessed;

    public UserResponse(boolean z, boolean z2, String str, String str2) {
        this.success = z;
        this.wasProcessed = z2;
        this.scanResultBlob = str;
        this.transactionId = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserResponse(boolean z, boolean z2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i2 % 128;
            z = i2 % 2 == 0;
        }
        if ((i & 2) != 0) {
            int i3 = 2 % 2;
            z2 = false;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = "";
        }
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessageCompanion + 85;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 69;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 5 / 5;
            } else {
                int i12 = 2 % 2;
            }
            str2 = "";
        }
        this(z, z2, str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        boolean z2 = this.wasProcessed;
        String str = this.scanResultBlob;
        String str2 = this.transactionId;
        StringBuilder sb = new StringBuilder("UserResponse(success=");
        sb.append(z);
        sb.append(", wasProcessed=");
        sb.append(z2);
        sb.append(", scanResultBlob=");
        sb.append(str);
        sb.append(", transactionId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    public final int hashCode() {
        boolean z;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode2 = 0;
        ?? r3 = 1;
        if (i2 % 2 != 0) {
            boolean z2 = this.success;
            boolean z3 = z2 ? true : z2;
            z = false;
            r3 = z3;
        } else {
            boolean z4 = this.success;
            if (!z4) {
                r3 = z4;
                z = true;
            } else {
                z = true;
            }
        }
        boolean z5 = this.wasProcessed;
        ?? r1 = z;
        if (!z5) {
            r1 = z5;
        }
        String str = this.scanResultBlob;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i3 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        String str2 = this.transactionId;
        if (str2 != null) {
            int i5 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = str2.hashCode();
        }
        int i7 = (((((r3 * 31) + r1) * 31) + iHashCode) * 31) + iHashCode2;
        int i8 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return i7;
    }

    public final boolean getWasProcessed() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.wasProcessed;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.transactionId;
        int i4 = i2 + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getSuccess() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.success;
            int i4 = 91 / 0;
        } else {
            z = this.success;
        }
        int i5 = i2 + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getScanResultBlob() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.scanResultBlob;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof UserResponse)) {
            int i4 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 69 / 0;
            }
            return false;
        }
        UserResponse userResponse = (UserResponse) other;
        if (this.success != userResponse.success) {
            int i6 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.wasProcessed != userResponse.wasProcessed) {
            int i8 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 == 0;
        }
        if (!(!Intrinsics.areEqual(this.scanResultBlob, userResponse.scanResultBlob))) {
            return Intrinsics.areEqual(this.transactionId, userResponse.transactionId);
        }
        int i9 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final UserResponse copy(boolean success, boolean wasProcessed, String scanResultBlob, String transactionId) {
        int i = 2 % 2;
        UserResponse userResponse = new UserResponse(success, wasProcessed, scanResultBlob, transactionId);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.transactionId;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scanResultBlob;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.wasProcessed;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ UserResponse copy$default(UserResponse userResponse, boolean z, boolean z2, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 27;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = userResponse.success;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 15;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                z2 = userResponse.wasProcessed;
                int i8 = 83 / 0;
            } else {
                z2 = userResponse.wasProcessed;
            }
        }
        if ((i & 4) != 0) {
            int i9 = i4 + 41;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            str = userResponse.scanResultBlob;
        }
        if ((i & 8) != 0) {
            str2 = userResponse.transactionId;
        }
        return userResponse.copy(z, z2, str, str2);
    }

    public UserResponse() {
        this(false, false, null, null, 15, null);
    }
}
