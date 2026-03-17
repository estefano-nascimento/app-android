package br.com.xp.shared.repositories.auth.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b0\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0001>Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b#\u0010\u0015J\u0010\u0010$\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b$\u0010\u0015J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u008a\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b,\u0010\u001cJ\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b4\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b5\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b6\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b7\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b8\u0010\u001cR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b9\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b;\u0010\u0015R\u001a\u0010\u0010\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b<\u0010\u0015R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\b\u0011\u0010&"}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/CustomerProfile;", "", "", "customerCode", "", "uniqueId", "", "type", "typeDescription", "officeCode", "officeType", "officeTypeDescription", "suitabilityType", "suitabilityTypeDescription", "", "hasAbs", "hasOffshore", "isBetaUser", "<init>", "(JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;ILjava/lang/String;ZZLjava/lang/Boolean;)V", "isPrivate", "()Z", "isRPPS", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Boolean;", "copy", "(JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;ILjava/lang/String;ZZLjava/lang/Boolean;)Lbr/com/xp/shared/repositories/auth/model/CustomerProfile;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "J", "getCustomerCode", "Ljava/lang/String;", "getUniqueId", "I", "getType", "getTypeDescription", "getOfficeCode", "getOfficeType", "getOfficeTypeDescription", "getSuitabilityType", "getSuitabilityTypeDescription", "Z", "getHasAbs", "getHasOffshore", "Ljava/lang/Boolean;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomerProfile {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final int USER_TYPE_DEFAULT = 1;
    public static final int USER_TYPE_EXCLUSIVE = 4;
    public static final int USER_TYPE_NONE = 0;
    public static final int USER_TYPE_ONDEMAND = 3;
    public static final int USER_TYPE_ONLINE = 2;
    public static final int USER_TYPE_PRIVATE = 5;
    public static final int USER_TYPE_RPPS = 6;
    private final long customerCode;
    private final boolean hasAbs;
    private final boolean hasOffshore;
    private final Boolean isBetaUser;
    private final int officeCode;
    private final int officeType;
    private final String officeTypeDescription;
    private final int suitabilityType;
    private final String suitabilityTypeDescription;
    private final int type;
    private final String typeDescription;
    private final String uniqueId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CustomerProfile empty = new CustomerProfile(0, "", 0, "", 0, 0, "", 0, "", false, false, null, 2048, null);

    public CustomerProfile(long j, String str, int i, String str2, int i2, int i3, String str3, int i4, String str4, boolean z, boolean z2, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.customerCode = j;
        this.uniqueId = str;
        this.type = i;
        this.typeDescription = str2;
        this.officeCode = i2;
        this.officeType = i3;
        this.officeTypeDescription = str3;
        this.suitabilityType = i4;
        this.suitabilityTypeDescription = str4;
        this.hasAbs = z;
        this.hasOffshore = z2;
        this.isBetaUser = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CustomerProfile(long j, String str, int i, String str2, int i2, int i3, String str3, int i4, String str4, boolean z, boolean z2, Boolean bool, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool2;
        if ((i5 & 2048) != 0) {
            int i6 = FlutterError + 63;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Boolean bool3 = Boolean.FALSE;
            int i8 = FlutterError + 35;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
            bool2 = bool3;
        } else {
            bool2 = bool;
        }
        this(j, str, i, str2, i2, i3, str3, i4, str4, z, z2, bool2);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\r8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/CustomerProfile$Companion;", "", "<init>", "()V", "", "USER_TYPE_NONE", "I", "USER_TYPE_DEFAULT", "USER_TYPE_ONLINE", "USER_TYPE_ONDEMAND", "USER_TYPE_EXCLUSIVE", "USER_TYPE_PRIVATE", "USER_TYPE_RPPS", "Lbr/com/xp/shared/repositories/auth/model/CustomerProfile;", "empty", "Lbr/com/xp/shared/repositories/auth/model/CustomerProfile;", "getEmpty", "()Lbr/com/xp/shared/repositories/auth/model/CustomerProfile;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public final CustomerProfile getEmpty() {
            CustomerProfile customerProfileAccess$getEmpty$cp;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                customerProfileAccess$getEmpty$cp = CustomerProfile.access$getEmpty$cp();
                int i3 = 46 / 0;
            } else {
                customerProfileAccess$getEmpty$cp = CustomerProfile.access$getEmpty$cp();
            }
            int i4 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return customerProfileAccess$getEmpty$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.customerCode;
        String str = this.uniqueId;
        int i2 = this.type;
        String str2 = this.typeDescription;
        int i3 = this.officeCode;
        int i4 = this.officeType;
        String str3 = this.officeTypeDescription;
        int i5 = this.suitabilityType;
        String str4 = this.suitabilityTypeDescription;
        boolean z = this.hasAbs;
        boolean z2 = this.hasOffshore;
        Boolean bool = this.isBetaUser;
        StringBuilder sb = new StringBuilder("CustomerProfile(customerCode=");
        sb.append(j);
        sb.append(", uniqueId=");
        sb.append(str);
        sb.append(", type=");
        sb.append(i2);
        sb.append(", typeDescription=");
        sb.append(str2);
        sb.append(", officeCode=");
        sb.append(i3);
        sb.append(", officeType=");
        sb.append(i4);
        sb.append(", officeTypeDescription=");
        sb.append(str3);
        sb.append(", suitabilityType=");
        sb.append(i5);
        sb.append(", suitabilityTypeDescription=");
        sb.append(str4);
        sb.append(", hasAbs=");
        sb.append(z);
        sb.append(", hasOffshore=");
        sb.append(z2);
        sb.append(", isBetaUser=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i6 = FlutterError + 23;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isRPPS() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0 ? this.type != 6 : this.type != 73) {
            return false;
        }
        int i4 = i3 + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 5;
        }
        return true;
    }

    public final boolean isPrivate() {
        boolean z;
        int i = 2 % 2;
        if (this.type == 5) {
            int i2 = FlutterError + 65;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        int i4 = IsEnabledMessage + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final Boolean isBetaUser() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isBetaUser;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.customerCode);
        int iHashCode = this.uniqueId.hashCode();
        int i4 = this.type;
        int iHashCode2 = this.typeDescription.hashCode();
        int i5 = this.officeCode;
        int i6 = this.officeType;
        int iHashCode3 = this.officeTypeDescription.hashCode();
        int i7 = this.suitabilityType;
        int iHashCode4 = this.suitabilityTypeDescription.hashCode();
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.hasAbs);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.hasOffshore);
        Boolean bool = this.isBetaUser;
        int iHashCode5 = (((((((((((((((((((((iM * 31) + iHashCode) * 31) + i4) * 31) + iHashCode2) * 31) + i5) * 31) + i6) * 31) + iHashCode3) * 31) + i7) * 31) + iHashCode4) * 31) + iM2) * 31) + iM3) * 31) + (bool == null ? 0 : bool.hashCode());
        int i8 = FlutterError + 5;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return iHashCode5;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTypeDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.typeDescription;
        int i4 = i2 + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.type;
        if (i3 == 0) {
            int i5 = 49 / 0;
        }
        return i4;
    }

    public final String getSuitabilityTypeDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.suitabilityTypeDescription;
        int i4 = i2 + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getSuitabilityType() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.suitabilityType;
        int i6 = i3 + 123;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOfficeTypeDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.officeTypeDescription;
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        return str;
    }

    public final int getOfficeType() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.officeType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getOfficeCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.officeCode;
        int i6 = i2 + 87;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 14 / 0;
        }
        return i5;
    }

    public final boolean getHasOffshore() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasOffshore;
        }
        throw null;
    }

    public final boolean getHasAbs() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasAbs;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getCustomerCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.customerCode;
        if (i4 == 0) {
            int i5 = 60 / 0;
        }
        int i6 = i3 + 91;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return j;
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
        if (!(other instanceof CustomerProfile)) {
            return false;
        }
        CustomerProfile customerProfile = (CustomerProfile) other;
        if (this.customerCode != customerProfile.customerCode) {
            return false;
        }
        if (!Intrinsics.areEqual(this.uniqueId, customerProfile.uniqueId)) {
            int i2 = FlutterError + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.type != customerProfile.type) {
            int i4 = FlutterError + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.typeDescription, customerProfile.typeDescription)) {
            return false;
        }
        if (this.officeCode != customerProfile.officeCode) {
            int i6 = FlutterError;
            int i7 = i6 + 3;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 51;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.officeType != customerProfile.officeType) {
            int i11 = FlutterError + 21;
            IsEnabledMessage = i11 % 128;
            return i11 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.officeTypeDescription, customerProfile.officeTypeDescription)) {
            return false;
        }
        if (this.suitabilityType != customerProfile.suitabilityType) {
            int i12 = FlutterError + 123;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if ((!Intrinsics.areEqual(this.suitabilityTypeDescription, customerProfile.suitabilityTypeDescription)) || this.hasAbs != customerProfile.hasAbs || this.hasOffshore != customerProfile.hasOffshore) {
            return false;
        }
        if (Intrinsics.areEqual(this.isBetaUser, customerProfile.isBetaUser)) {
            return true;
        }
        int i13 = FlutterError + 47;
        IsEnabledMessage = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final CustomerProfile copy(long customerCode, String uniqueId, int type, String typeDescription, int officeCode, int officeType, String officeTypeDescription, int suitabilityType, String suitabilityTypeDescription, boolean hasAbs, boolean hasOffshore, Boolean isBetaUser) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(typeDescription, "");
        Intrinsics.checkNotNullParameter(officeTypeDescription, "");
        Intrinsics.checkNotNullParameter(suitabilityTypeDescription, "");
        CustomerProfile customerProfile = new CustomerProfile(customerCode, uniqueId, type, typeDescription, officeCode, officeType, officeTypeDescription, suitabilityType, suitabilityTypeDescription, hasAbs, hasOffshore, isBetaUser);
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return customerProfile;
        }
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.suitabilityTypeDescription;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.suitabilityType;
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.officeTypeDescription;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.officeType;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.officeCode;
        if (i3 != 0) {
            int i5 = 92 / 0;
        }
        return i4;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.typeDescription;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.type;
        int i6 = i3 + 5;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component12() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            bool = this.isBetaUser;
            int i4 = 34 / 0;
        } else {
            bool = this.isBetaUser;
        }
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasOffshore;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.hasAbs;
        int i5 = i3 + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.customerCode;
        int i4 = i3 + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public static /* synthetic */ CustomerProfile copy$default(CustomerProfile customerProfile, long j, String str, int i, String str2, int i2, int i3, String str3, int i4, String str4, boolean z, boolean z2, Boolean bool, int i5, Object obj) {
        long j2;
        int i6;
        String str5;
        int i7;
        boolean z3;
        Boolean bool2;
        int i8 = 2 % 2;
        if ((i5 & 1) != 0) {
            j2 = customerProfile.customerCode;
            int i9 = IsEnabledMessage + 97;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        } else {
            j2 = j;
        }
        String str6 = (i5 & 2) != 0 ? customerProfile.uniqueId : str;
        if ((i5 & 4) != 0) {
            int i11 = FlutterError + 13;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            i6 = customerProfile.type;
        } else {
            i6 = i;
        }
        if ((i5 & 8) != 0) {
            int i13 = IsEnabledMessage + 105;
            FlutterError = i13 % 128;
            if (i13 % 2 == 0) {
                String str7 = customerProfile.typeDescription;
                throw null;
            }
            str5 = customerProfile.typeDescription;
        } else {
            str5 = str2;
        }
        int i14 = (i5 & 16) != 0 ? customerProfile.officeCode : i2;
        if ((i5 & 32) != 0) {
            int i15 = IsEnabledMessage + 61;
            FlutterError = i15 % 128;
            if (i15 % 2 == 0) {
                int i16 = customerProfile.officeType;
                throw null;
            }
            i7 = customerProfile.officeType;
        } else {
            i7 = i3;
        }
        String str8 = (i5 & 64) != 0 ? customerProfile.officeTypeDescription : str3;
        int i17 = (i5 & 128) != 0 ? customerProfile.suitabilityType : i4;
        String str9 = (i5 & 256) != 0 ? customerProfile.suitabilityTypeDescription : str4;
        boolean z4 = (i5 & 512) != 0 ? customerProfile.hasAbs : z;
        if ((i5 & 1024) != 0) {
            int i18 = IsEnabledMessage + 11;
            FlutterError = i18 % 128;
            int i19 = i18 % 2;
            z3 = customerProfile.hasOffshore;
        } else {
            z3 = z2;
        }
        if ((i5 & 2048) != 0) {
            int i20 = IsEnabledMessage + 57;
            FlutterError = i20 % 128;
            int i21 = i20 % 2;
            bool2 = customerProfile.isBetaUser;
        } else {
            bool2 = bool;
        }
        return customerProfile.copy(j2, str6, i6, str5, i14, i7, str8, i17, str9, z4, z3, bool2);
    }

    public static final /* synthetic */ CustomerProfile access$getEmpty$cp() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        CustomerProfile customerProfile = empty;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return customerProfile;
    }
}
