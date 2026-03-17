package br.com.xp.carteira.splash.domain.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b0\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0001>Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b#\u0010\u0015J\u0010\u0010$\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b$\u0010\u0015J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u008a\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b,\u0010\u001cJ\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b4\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b5\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b6\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b7\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b8\u0010\u001cR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b9\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b;\u0010\u0015R\u001a\u0010\u0010\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b<\u0010\u0015R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\b\u0011\u0010&"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/CustomerProfile;", "", "", "customerCode", "", "uniqueId", "", "type", "typeDescription", "officeCode", "officeType", "officeTypeDescription", "suitabilityType", "suitabilityTypeDescription", "", "hasAbs", "hasOffshore", "isBetaUser", "<init>", "(JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;ILjava/lang/String;ZZLjava/lang/Boolean;)V", "isPrivate", "()Z", "isRPPS", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Boolean;", "copy", "(JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;ILjava/lang/String;ZZLjava/lang/Boolean;)Lbr/com/xp/carteira/splash/domain/model/CustomerProfile;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "J", "getCustomerCode", "Ljava/lang/String;", "getUniqueId", "I", "getType", "getTypeDescription", "getOfficeCode", "getOfficeType", "getOfficeTypeDescription", "getSuitabilityType", "getSuitabilityTypeDescription", "Z", "getHasAbs", "getHasOffshore", "Ljava/lang/Boolean;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomerProfile {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final int USER_TYPE_DEFAULT = 1;
    public static final int USER_TYPE_EXCLUSIVE = 4;
    public static final int USER_TYPE_NONE = 0;
    public static final int USER_TYPE_ONDEMAND = 3;
    public static final int USER_TYPE_ONLINE = 2;
    public static final int USER_TYPE_PRIVATE = 5;
    public static final int USER_TYPE_RPPS = 6;
    private static final CustomerProfile empty = new CustomerProfile(0, "", 0, "", 0, 0, "", 0, "", false, false, null, 2048, null);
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
            int i6 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Boolean bool3 = Boolean.FALSE;
            int i8 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            bool2 = bool3;
        } else {
            bool2 = bool;
        }
        this(j, str, i, str2, i2, i3, str3, i4, str4, z, z2, bool2);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\r8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/CustomerProfile$Companion;", "", "<init>", "()V", "", "USER_TYPE_NONE", "I", "USER_TYPE_DEFAULT", "USER_TYPE_ONLINE", "USER_TYPE_ONDEMAND", "USER_TYPE_EXCLUSIVE", "USER_TYPE_PRIVATE", "USER_TYPE_RPPS", "Lbr/com/xp/carteira/splash/domain/model/CustomerProfile;", "empty", "Lbr/com/xp/carteira/splash/domain/model/CustomerProfile;", "getEmpty", "()Lbr/com/xp/carteira/splash/domain/model/CustomerProfile;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public final CustomerProfile getEmpty() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return CustomerProfile.access$getEmpty$cp();
            }
            CustomerProfile.access$getEmpty$cp();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 5;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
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
        int i6 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    public final boolean isRPPS() {
        int i = 2 % 2;
        if (this.type == 6) {
            int i2 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 % 4;
        }
        return false;
    }

    public final boolean isPrivate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        boolean z = i2 % 2 != 0 ? this.type == 5 : this.type == 3;
        int i4 = i3 + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return z;
    }

    public final Boolean isBetaUser() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isBetaUser;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.customerCode);
        int iHashCode2 = this.uniqueId.hashCode();
        int i4 = this.type;
        int iHashCode3 = this.typeDescription.hashCode();
        int i5 = this.officeCode;
        int i6 = this.officeType;
        int iHashCode4 = this.officeTypeDescription.hashCode();
        int i7 = this.suitabilityType;
        int iHashCode5 = this.suitabilityTypeDescription.hashCode();
        int iM2 = ResponseStatus$$ExternalSyntheticBackport0.m(this.hasAbs);
        int iM3 = ResponseStatus$$ExternalSyntheticBackport0.m(this.hasOffshore);
        Boolean bool = this.isBetaUser;
        if (bool == null) {
            int i8 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
        }
        int i10 = (((((((((((((((((((((iM * 31) + iHashCode2) * 31) + i4) * 31) + iHashCode3) * 31) + i5) * 31) + i6) * 31) + iHashCode4) * 31) + i7) * 31) + iHashCode5) * 31) + iM2) * 31) + iM3) * 31) + iHashCode;
        int i11 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i11 % 128;
        int i12 = i11 % 2;
        return i10;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTypeDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.typeDescription;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.type;
        int i6 = i2 + 25;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSuitabilityTypeDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.suitabilityTypeDescription;
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final int getSuitabilityType() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 121;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.suitabilityType;
            int i5 = 92 / 0;
        } else {
            i = this.suitabilityType;
        }
        int i6 = i4 + 81;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final String getOfficeTypeDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.officeTypeDescription;
            int i4 = 59 / 0;
        } else {
            str = this.officeTypeDescription;
        }
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getOfficeType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.officeType;
        int i6 = i3 + 5;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getOfficeCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.officeCode;
        if (i3 == 0) {
            int i5 = 59 / 0;
        }
        return i4;
    }

    public final boolean getHasOffshore() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.hasOffshore;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getHasAbs() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.hasAbs;
            int i4 = 30 / 0;
        } else {
            z = this.hasAbs;
        }
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return z;
    }

    public final long getCustomerCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.customerCode;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof CustomerProfile)) {
            int i3 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        CustomerProfile customerProfile = (CustomerProfile) other;
        if (this.customerCode != customerProfile.customerCode) {
            return false;
        }
        if (!Intrinsics.areEqual(this.uniqueId, customerProfile.uniqueId)) {
            int i4 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.type != customerProfile.type || !Intrinsics.areEqual(this.typeDescription, customerProfile.typeDescription) || this.officeCode != customerProfile.officeCode || this.officeType != customerProfile.officeType || (!Intrinsics.areEqual(this.officeTypeDescription, customerProfile.officeTypeDescription))) {
            return false;
        }
        if (this.suitabilityType != customerProfile.suitabilityType) {
            int i6 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.suitabilityTypeDescription, customerProfile.suitabilityTypeDescription) || this.hasAbs != customerProfile.hasAbs) {
            return false;
        }
        if (this.hasOffshore == customerProfile.hasOffshore) {
            return Intrinsics.areEqual(this.isBetaUser, customerProfile.isBetaUser);
        }
        int i8 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final CustomerProfile copy(long customerCode, String uniqueId, int type, String typeDescription, int officeCode, int officeType, String officeTypeDescription, int suitabilityType, String suitabilityTypeDescription, boolean hasAbs, boolean hasOffshore, Boolean isBetaUser) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(typeDescription, "");
        Intrinsics.checkNotNullParameter(officeTypeDescription, "");
        Intrinsics.checkNotNullParameter(suitabilityTypeDescription, "");
        CustomerProfile customerProfile = new CustomerProfile(customerCode, uniqueId, type, typeDescription, officeCode, officeType, officeTypeDescription, suitabilityType, suitabilityTypeDescription, hasAbs, hasOffshore, isBetaUser);
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return customerProfile;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.suitabilityTypeDescription;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component8() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.suitabilityType;
            int i5 = 41 / 0;
        } else {
            i = this.suitabilityType;
        }
        int i6 = i3 + 65;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.officeTypeDescription;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.officeType;
        int i6 = i2 + 17;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 72 / 0;
        }
        return i5;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.officeCode;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.typeDescription;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.type;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.uniqueId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isBetaUser;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasOffshore;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasAbs;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.customerCode;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public static /* synthetic */ CustomerProfile copy$default(CustomerProfile customerProfile, long j, String str, int i, String str2, int i2, int i3, String str3, int i4, String str4, boolean z, boolean z2, Boolean bool, int i5, Object obj) {
        long j2;
        String str5;
        int i6;
        int i7;
        Boolean bool2;
        int i8 = 2 % 2;
        if ((i5 & 1) != 0) {
            int i9 = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                j2 = customerProfile.customerCode;
                int i10 = 36 / 0;
            } else {
                j2 = customerProfile.customerCode;
            }
        } else {
            j2 = j;
        }
        if ((i5 & 2) != 0) {
            int i11 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                String str6 = customerProfile.uniqueId;
                throw null;
            }
            str5 = customerProfile.uniqueId;
        } else {
            str5 = str;
        }
        int i12 = (i5 & 4) != 0 ? customerProfile.type : i;
        String str7 = (i5 & 8) != 0 ? customerProfile.typeDescription : str2;
        int i13 = (i5 & 16) != 0 ? customerProfile.officeCode : i2;
        if ((i5 & 32) != 0) {
            int i14 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            i6 = customerProfile.officeType;
        } else {
            i6 = i3;
        }
        String str8 = (i5 & 64) != 0 ? customerProfile.officeTypeDescription : str3;
        if ((i5 & 128) != 0) {
            int i16 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i16 % 128;
            int i17 = i16 % 2;
            i7 = customerProfile.suitabilityType;
        } else {
            i7 = i4;
        }
        String str9 = (i5 & 256) != 0 ? customerProfile.suitabilityTypeDescription : str4;
        boolean z3 = (i5 & 512) != 0 ? customerProfile.hasAbs : z;
        boolean z4 = (i5 & 1024) != 0 ? customerProfile.hasOffshore : z2;
        if ((i5 & 2048) != 0) {
            int i18 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i18 % 128;
            if (i18 % 2 != 0) {
                Boolean bool3 = customerProfile.isBetaUser;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            bool2 = customerProfile.isBetaUser;
        } else {
            bool2 = bool;
        }
        return customerProfile.copy(j2, str5, i12, str7, i13, i6, str8, i7, str9, z3, z4, bool2);
    }

    public static final /* synthetic */ CustomerProfile access$getEmpty$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        CustomerProfile customerProfile = empty;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return customerProfile;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
