package br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/MigrateStatusResponse;", "", "", "migrateStatus", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/MigrateStatusResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getMigrateStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MigrateStatusResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final int migrateStatus;

    public MigrateStatusResponse(int i) {
        this.migrateStatus = i;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.migrateStatus;
        StringBuilder sb = new StringBuilder("MigrateStatusResponse(migrateStatus=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.migrateStatus;
        int i6 = i2 + 125;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getMigrateStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.migrateStatus;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof MigrateStatusResponse)) {
            return false;
        }
        if (this.migrateStatus != ((MigrateStatusResponse) other).migrateStatus) {
            int i3 = IsEnabledMessageCompanion + 21;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            z = i3 % 2 == 0;
            int i5 = i4 + 15;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return z;
    }

    public final MigrateStatusResponse copy(int migrateStatus) {
        int i = 2 % 2;
        MigrateStatusResponse migrateStatusResponse = new MigrateStatusResponse(migrateStatus);
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
        return migrateStatusResponse;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.migrateStatus;
        int i6 = i2 + 13;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MigrateStatusResponse copy$default(MigrateStatusResponse migrateStatusResponse, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i2 & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            i = migrateStatusResponse.migrateStatus;
        }
        MigrateStatusResponse migrateStatusResponseCopy = migrateStatusResponse.copy(i);
        int i6 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return migrateStatusResponseCopy;
    }
}
