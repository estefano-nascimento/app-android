package br.com.xpinc.antifraud.controller.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJD\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\b\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\"\u0010\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;", "", "productId", "", "productAggregateId", "fingerprintSessionId", "", "isLoggedIn", "userCode", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getProductId", "Ljava/lang/String;", "getProductAggregateId", "getFingerprintSessionId", "Z", "getUserCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudAnalysisInputData implements AntifraudInputData {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String fingerprintSessionId;
    private final boolean isLoggedIn;
    private final String productAggregateId;
    private final int productId;
    private final String userCode;

    public AntifraudAnalysisInputData(int i, String str, String str2, boolean z, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.productId = i;
        this.productAggregateId = str;
        this.fingerprintSessionId = str2;
        this.isLoggedIn = z;
        this.userCode = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudAnalysisInputData(int i, String str, String str2, boolean z, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 8) != 0) {
            int i3 = FlutterError + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            int i6 = ColorUtilsCompanion + 3;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str3 = null;
        }
        this(i, str, str2, z2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.productId;
        String str = this.productAggregateId;
        String str2 = this.fingerprintSessionId;
        boolean z = this.isLoggedIn;
        String str3 = this.userCode;
        StringBuilder sb = new StringBuilder("AntifraudAnalysisInputData(productId=");
        sb.append(i2);
        sb.append(", productAggregateId=");
        sb.append(str);
        sb.append(", fingerprintSessionId=");
        sb.append(str2);
        sb.append(", isLoggedIn=");
        sb.append(z);
        sb.append(", userCode=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final boolean isLoggedIn() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isLoggedIn;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.productId;
        int iHashCode = this.productAggregateId.hashCode();
        int iHashCode2 = this.fingerprintSessionId.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isLoggedIn);
        String str = this.userCode;
        if (str == null) {
            int i6 = ColorUtilsCompanion + 77;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        } else {
            int iHashCode3 = str.hashCode();
            int i8 = ColorUtilsCompanion + 121;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            i = iHashCode3;
        }
        return (((((((i5 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iM) * 31) + i;
    }

    public final String getUserCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.userCode;
        int i4 = i2 + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getProductId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.productId;
        int i6 = i3 + 53;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 22 / 0;
        }
        return i5;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.productAggregateId;
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return str;
    }

    public final String getFingerprintSessionId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.fingerprintSessionId;
            int i4 = 90 / 0;
        } else {
            str = this.fingerprintSessionId;
        }
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AntifraudAnalysisInputData)) {
            return false;
        }
        AntifraudAnalysisInputData antifraudAnalysisInputData = (AntifraudAnalysisInputData) other;
        if (this.productId != antifraudAnalysisInputData.productId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.productAggregateId, antifraudAnalysisInputData.productAggregateId)) {
            int i3 = ColorUtilsCompanion + 73;
            FlutterError = i3 % 128;
            return i3 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.fingerprintSessionId, antifraudAnalysisInputData.fingerprintSessionId)) {
            return false;
        }
        if (this.isLoggedIn != antifraudAnalysisInputData.isLoggedIn) {
            int i4 = FlutterError + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.userCode, antifraudAnalysisInputData.userCode)) {
            return true;
        }
        int i6 = FlutterError + 7;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AntifraudAnalysisInputData copy(int productId, String productAggregateId, String fingerprintSessionId, boolean isLoggedIn, String userCode) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        AntifraudAnalysisInputData antifraudAnalysisInputData = new AntifraudAnalysisInputData(productId, productAggregateId, fingerprintSessionId, isLoggedIn, userCode);
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudAnalysisInputData;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userCode;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isLoggedIn;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return z;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.fingerprintSessionId;
            int i4 = 41 / 0;
        } else {
            str = this.fingerprintSessionId;
        }
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.productAggregateId;
        int i4 = i3 + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 81;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            i = this.productId;
            int i5 = 84 / 0;
        } else {
            i = this.productId;
        }
        int i6 = i4 + 89;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudAnalysisInputData copy$default(AntifraudAnalysisInputData antifraudAnalysisInputData, int i, String str, String str2, boolean z, String str3, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = antifraudAnalysisInputData.productId;
            int i4 = FlutterError + 37;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = i;
        if ((i2 & 2) != 0) {
            int i7 = FlutterError + 101;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str = antifraudAnalysisInputData.productAggregateId;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            int i9 = ColorUtilsCompanion + 5;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            str2 = antifraudAnalysisInputData.fingerprintSessionId;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            z = antifraudAnalysisInputData.isLoggedIn;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            str3 = antifraudAnalysisInputData.userCode;
            int i11 = ColorUtilsCompanion + 17;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
        }
        return antifraudAnalysisInputData.copy(i6, str4, str5, z2, str3);
    }
}
