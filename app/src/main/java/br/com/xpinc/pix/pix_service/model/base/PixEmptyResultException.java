package br.com.xpinc.pix.pix_service.model.base;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/base/PixEmptyResultException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "id", "<init>", "(J)V", "component1", "()J", "copy", "(J)Lbr/com/xpinc/pix/pix_service/model/base/PixEmptyResultException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixEmptyResultException extends Exception {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final long id;

    public PixEmptyResultException(long j) {
        StringBuilder sb = new StringBuilder("You shall not pass! Null is not allowed here ");
        sb.append(j);
        super(sb.toString());
        this.id = j;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        long j = this.id;
        StringBuilder sb = new StringBuilder("PixEmptyResultException(id=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 28 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.id);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.id);
        int i3 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iM;
    }

    public final long getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.id;
        int i4 = i2 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixEmptyResultException)) {
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (this.id == ((PixEmptyResultException) other).id) {
            return true;
        }
        int i3 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i3 % 128;
        return i3 % 2 == 0;
    }

    public final PixEmptyResultException copy(long id) {
        int i = 2 % 2;
        PixEmptyResultException pixEmptyResultException = new PixEmptyResultException(id);
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixEmptyResultException;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        long j = this.id;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixEmptyResultException copy$default(PixEmptyResultException pixEmptyResultException, long j, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            long j2 = pixEmptyResultException.id;
            int i6 = i3 + 63;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            j = j2;
        }
        return pixEmptyResultException.copy(j);
    }
}
