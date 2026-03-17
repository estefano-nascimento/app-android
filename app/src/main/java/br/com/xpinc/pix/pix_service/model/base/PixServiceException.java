package br.com.xpinc.pix.pix_service.model.base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/base/PixServiceException;", "", "", "", "errorMessages", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/pix/pix_service/model/base/PixServiceException;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getErrorMessages"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixServiceException {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final List<String> errorMessages;

    public PixServiceException(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.errorMessages = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.errorMessages;
        StringBuilder sb = new StringBuilder("PixServiceException(errorMessages=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.errorMessages.hashCode();
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<String> getErrorMessages() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<String> list = this.errorMessages;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils;
            int i3 = i2 + 25;
            IsEnabledMessageCompanion = i3 % 128;
            boolean z = i3 % 2 == 0;
            int i4 = i2 + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(other instanceof PixServiceException)) {
            int i6 = IsEnabledMessageCompanion + 75;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.errorMessages, ((PixServiceException) other).errorMessages)) {
            return true;
        }
        int i8 = ColorUtils + 11;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 != 0;
    }

    public final PixServiceException copy(List<String> errorMessages) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(errorMessages, "");
        PixServiceException pixServiceException = new PixServiceException(errorMessages);
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixServiceException;
        }
        throw null;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.errorMessages;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixServiceException copy$default(PixServiceException pixServiceException, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 83;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            list = pixServiceException.errorMessages;
        }
        return pixServiceException.copy(list);
    }
}
