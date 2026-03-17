package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/TwoFactorCodeValidationResponse;", "", "", "validationId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/TwoFactorCodeValidationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValidationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TwoFactorCodeValidationResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String validationId;

    public TwoFactorCodeValidationResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.validationId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.validationId;
        StringBuilder sb = new StringBuilder("TwoFactorCodeValidationResponse(validationId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.validationId;
        if (i3 != 0) {
            return str.hashCode();
        }
        str.hashCode();
        throw null;
    }

    public final String getValidationId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.validationId;
            int i4 = 17 / 0;
        } else {
            str = this.validationId;
        }
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TwoFactorCodeValidationResponse)) {
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.validationId, ((TwoFactorCodeValidationResponse) other).validationId)) {
            return true;
        }
        int i4 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final TwoFactorCodeValidationResponse copy(String validationId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(validationId, "");
        TwoFactorCodeValidationResponse twoFactorCodeValidationResponse = new TwoFactorCodeValidationResponse(validationId);
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return twoFactorCodeValidationResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.validationId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TwoFactorCodeValidationResponse copy$default(TwoFactorCodeValidationResponse twoFactorCodeValidationResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = twoFactorCodeValidationResponse.validationId;
        }
        TwoFactorCodeValidationResponse twoFactorCodeValidationResponseCopy = twoFactorCodeValidationResponse.copy(str);
        int i5 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return twoFactorCodeValidationResponseCopy;
    }
}
