package br.com.xpinc.antifraud.controller.model;

import br.com.xpinc.antifraud.MFABehavior;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJX\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010*R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0016R\u001a\u0010\n\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b-\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b\u000b\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u001a"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudMFAEnrollmentInputData;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;", "", "fingerprintSessionId", "Lbr/com/xpinc/antifraud/MFABehavior;", "behavior", "", "mfaProductId", "", "showMFAStatusScreen", "showMFALoadingScreen", "isLoggedIn", "shouldChangeMfaProductId", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/MFABehavior;IZZZLjava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/antifraud/MFABehavior;", "component3", "()I", "component4", "()Z", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/MFABehavior;IZZZLjava/lang/Boolean;)Lbr/com/xpinc/antifraud/controller/model/AntifraudMFAEnrollmentInputData;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getFingerprintSessionId", "Lbr/com/xpinc/antifraud/MFABehavior;", "getBehavior", "I", "getMfaProductId", "setMfaProductId", "(I)V", "Z", "getShowMFAStatusScreen", "getShowMFALoadingScreen", "Ljava/lang/Boolean;", "getShouldChangeMfaProductId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudMFAEnrollmentInputData implements AntifraudInputData {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final MFABehavior behavior;
    private final String fingerprintSessionId;
    private final boolean isLoggedIn;
    private int mfaProductId;
    private final Boolean shouldChangeMfaProductId;
    private final boolean showMFALoadingScreen;
    private final boolean showMFAStatusScreen;

    public AntifraudMFAEnrollmentInputData(String str, MFABehavior mFABehavior, int i, boolean z, boolean z2, boolean z3, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(mFABehavior, "");
        this.fingerprintSessionId = str;
        this.behavior = mFABehavior;
        this.mfaProductId = i;
        this.showMFAStatusScreen = z;
        this.showMFALoadingScreen = z2;
        this.isLoggedIn = z3;
        this.shouldChangeMfaProductId = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudMFAEnrollmentInputData(String str, MFABehavior mFABehavior, int i, boolean z, boolean z2, boolean z3, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool2;
        Boolean bool3;
        if ((i2 & 64) != 0) {
            int i3 = ColorUtilsCompanion + 91;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                bool3 = Boolean.TRUE;
                int i4 = 99 / 0;
            } else {
                bool3 = Boolean.TRUE;
            }
            int i5 = 2 % 2;
            bool2 = bool3;
        } else {
            bool2 = bool;
        }
        this(str, mFABehavior, i, z, z2, z3, bool2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fingerprintSessionId;
        MFABehavior mFABehavior = this.behavior;
        int i2 = this.mfaProductId;
        boolean z = this.showMFAStatusScreen;
        boolean z2 = this.showMFALoadingScreen;
        boolean z3 = this.isLoggedIn;
        Boolean bool = this.shouldChangeMfaProductId;
        StringBuilder sb = new StringBuilder("AntifraudMFAEnrollmentInputData(fingerprintSessionId=");
        sb.append(str);
        sb.append(", behavior=");
        sb.append(mFABehavior);
        sb.append(", mfaProductId=");
        sb.append(i2);
        sb.append(", showMFAStatusScreen=");
        sb.append(z);
        sb.append(", showMFALoadingScreen=");
        sb.append(z2);
        sb.append(", isLoggedIn=");
        sb.append(z3);
        sb.append(", shouldChangeMfaProductId=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 61;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 5 / 0;
        }
        return string;
    }

    public final void setMfaProductId(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.mfaProductId = i;
        int i6 = i3 + 103;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final boolean isLoggedIn() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isLoggedIn;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.fingerprintSessionId.hashCode();
        int iHashCode2 = this.behavior.hashCode();
        int i5 = this.mfaProductId;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.showMFAStatusScreen);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.showMFALoadingScreen);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.isLoggedIn);
        Boolean bool = this.shouldChangeMfaProductId;
        if (bool == null) {
            i = 0;
        } else {
            int iHashCode3 = bool.hashCode();
            int i6 = FlutterError + 117;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 % 5;
            }
            i = iHashCode3;
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + i5) * 31) + iM) * 31) + iM2) * 31) + iM3) * 31) + i;
    }

    public final boolean getShowMFAStatusScreen() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showMFAStatusScreen;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getShowMFALoadingScreen() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showMFALoadingScreen;
        }
        throw null;
    }

    public final Boolean getShouldChangeMfaProductId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.shouldChangeMfaProductId;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return bool;
    }

    public final int getMfaProductId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.mfaProductId;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MFABehavior getBehavior() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.behavior;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntifraudMFAEnrollmentInputData)) {
            return false;
        }
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData = (AntifraudMFAEnrollmentInputData) other;
        if (!Intrinsics.areEqual(this.fingerprintSessionId, antifraudMFAEnrollmentInputData.fingerprintSessionId)) {
            int i3 = ColorUtilsCompanion + 119;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.behavior != antifraudMFAEnrollmentInputData.behavior) {
            return false;
        }
        if (this.mfaProductId != antifraudMFAEnrollmentInputData.mfaProductId) {
            int i5 = FlutterError + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.showMFAStatusScreen != antifraudMFAEnrollmentInputData.showMFAStatusScreen || this.showMFALoadingScreen != antifraudMFAEnrollmentInputData.showMFALoadingScreen || this.isLoggedIn != antifraudMFAEnrollmentInputData.isLoggedIn) {
            return false;
        }
        if (Intrinsics.areEqual(this.shouldChangeMfaProductId, antifraudMFAEnrollmentInputData.shouldChangeMfaProductId)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 49;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AntifraudMFAEnrollmentInputData copy(String fingerprintSessionId, MFABehavior behavior, int mfaProductId, boolean showMFAStatusScreen, boolean showMFALoadingScreen, boolean isLoggedIn, Boolean shouldChangeMfaProductId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        Intrinsics.checkNotNullParameter(behavior, "");
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData = new AntifraudMFAEnrollmentInputData(fingerprintSessionId, behavior, mfaProductId, showMFAStatusScreen, showMFALoadingScreen, isLoggedIn, shouldChangeMfaProductId);
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudMFAEnrollmentInputData;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.shouldChangeMfaProductId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isLoggedIn;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showMFALoadingScreen;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showMFAStatusScreen;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.mfaProductId;
        int i6 = i3 + 79;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final MFABehavior component2() {
        MFABehavior mFABehavior;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            mFABehavior = this.behavior;
            int i4 = 41 / 0;
        } else {
            mFABehavior = this.behavior;
        }
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mFABehavior;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.fingerprintSessionId;
        }
        throw null;
    }

    public static /* synthetic */ AntifraudMFAEnrollmentInputData copy$default(AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData, String str, MFABehavior mFABehavior, int i, boolean z, boolean z2, boolean z3, Boolean bool, int i2, Object obj) {
        int i3;
        boolean z4;
        boolean z5;
        int i4 = 2 % 2;
        String str2 = (i2 & 1) != 0 ? antifraudMFAEnrollmentInputData.fingerprintSessionId : str;
        MFABehavior mFABehavior2 = (i2 & 2) != 0 ? antifraudMFAEnrollmentInputData.behavior : mFABehavior;
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                i3 = antifraudMFAEnrollmentInputData.mfaProductId;
                int i6 = 93 / 0;
            } else {
                i3 = antifraudMFAEnrollmentInputData.mfaProductId;
            }
        } else {
            i3 = i;
        }
        boolean z6 = (i2 & 8) != 0 ? antifraudMFAEnrollmentInputData.showMFAStatusScreen : z;
        if ((i2 & 16) != 0) {
            z4 = antifraudMFAEnrollmentInputData.showMFALoadingScreen;
            int i7 = ColorUtilsCompanion + 49;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        } else {
            z4 = z2;
        }
        if ((i2 & 32) != 0) {
            int i9 = ColorUtilsCompanion + 29;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                boolean z7 = antifraudMFAEnrollmentInputData.isLoggedIn;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z5 = antifraudMFAEnrollmentInputData.isLoggedIn;
        } else {
            z5 = z3;
        }
        return antifraudMFAEnrollmentInputData.copy(str2, mFABehavior2, i3, z6, z4, z5, (i2 & 64) != 0 ? antifraudMFAEnrollmentInputData.shouldChangeMfaProductId : bool);
    }
}
