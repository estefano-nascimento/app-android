package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyResponse;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferPixKeyResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String id;

    public TransferPixKeyResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        StringBuilder sb = new StringBuilder("TransferPixKeyResponse(id=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.id.hashCode();
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 117;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof TransferPixKeyResponse)) {
            int i6 = i3 + 1;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.id, ((TransferPixKeyResponse) other).id)) {
            int i8 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        int i10 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 89 / 0;
        }
        return true;
    }

    public final TransferPixKeyResponse copy(String id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        TransferPixKeyResponse transferPixKeyResponse = new TransferPixKeyResponse(id);
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return transferPixKeyResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        return str;
    }

    public static /* synthetic */ TransferPixKeyResponse copy$default(TransferPixKeyResponse transferPixKeyResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                str = transferPixKeyResponse.id;
                int i4 = 91 / 0;
            } else {
                str = transferPixKeyResponse.id;
            }
        }
        TransferPixKeyResponse transferPixKeyResponseCopy = transferPixKeyResponse.copy(str);
        int i5 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return transferPixKeyResponseCopy;
    }
}
