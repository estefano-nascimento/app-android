package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\u0007\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "", "", "hasLimit", "", "title", "description", "isTransferForTomorrow", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Boolean;", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "getHasLimit", "Ljava/lang/String;", "getTitle", "getDescription", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountLimitResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final boolean hasLimit;
    private final Boolean isTransferForTomorrow;
    private final String title;

    public DigitalAccountLimitResponse(boolean z, String str, String str2, Boolean bool) {
        this.hasLimit = z;
        this.title = str;
        this.description = str2;
        this.isTransferForTomorrow = bool;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.hasLimit;
        String str = this.title;
        String str2 = this.description;
        Boolean bool = this.isTransferForTomorrow;
        StringBuilder sb = new StringBuilder("DigitalAccountLimitResponse(hasLimit=");
        sb.append(z);
        sb.append(", title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", isTransferForTomorrow=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean isTransferForTomorrow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.isTransferForTomorrow;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasLimit);
        String str = this.title;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.description;
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        Boolean bool = this.isTransferForTomorrow;
        return (((((iM * 31) + iHashCode) * 31) + iHashCode2) * 31) + (bool != null ? bool.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        return str;
    }

    public final boolean getHasLimit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalAccountLimitResponse)) {
            return false;
        }
        DigitalAccountLimitResponse digitalAccountLimitResponse = (DigitalAccountLimitResponse) other;
        if (this.hasLimit != digitalAccountLimitResponse.hasLimit) {
            int i4 = i3 + 1;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, digitalAccountLimitResponse.title) || !Intrinsics.areEqual(this.description, digitalAccountLimitResponse.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.isTransferForTomorrow, digitalAccountLimitResponse.isTransferForTomorrow)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final DigitalAccountLimitResponse copy(boolean hasLimit, String title, String description, Boolean isTransferForTomorrow) {
        int i = 2 % 2;
        DigitalAccountLimitResponse digitalAccountLimitResponse = new DigitalAccountLimitResponse(hasLimit, title, description, isTransferForTomorrow);
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 58 / 0;
        }
        return digitalAccountLimitResponse;
    }

    public final Boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isTransferForTomorrow;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasLimit;
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return z;
    }

    public static /* synthetic */ DigitalAccountLimitResponse copy$default(DigitalAccountLimitResponse digitalAccountLimitResponse, boolean z, String str, String str2, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 109;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            z = digitalAccountLimitResponse.hasLimit;
            int i8 = i4 + 103;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 2) != 0) {
            str = digitalAccountLimitResponse.title;
        }
        if ((i & 4) != 0) {
            str2 = digitalAccountLimitResponse.description;
        }
        if ((i & 8) != 0) {
            int i10 = IsEnabledMessage + 39;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                bool = digitalAccountLimitResponse.isTransferForTomorrow;
                int i11 = 1 / 0;
            } else {
                bool = digitalAccountLimitResponse.isTransferForTomorrow;
            }
        }
        return digitalAccountLimitResponse.copy(z, str, str2, bool);
    }
}
