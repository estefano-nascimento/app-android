package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponse;", "", "", "correlationId", "", "antiFraudProductId", "", "useAntiFraudSDK", "<init>", "(Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Z", "copy", "(Ljava/lang/String;IZ)Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getCorrelationId", "I", "getAntiFraudProductId", "Z", "getUseAntiFraudSDK"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateByBankAccountResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final int antiFraudProductId;
    private final String correlationId;
    private final boolean useAntiFraudSDK;

    public CreateByBankAccountResponse(String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.correlationId = str;
        this.antiFraudProductId = i;
        this.useAntiFraudSDK = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        int i2 = this.antiFraudProductId;
        boolean z = this.useAntiFraudSDK;
        StringBuilder sb = new StringBuilder("CreateByBankAccountResponse(correlationId=");
        sb.append(str);
        sb.append(", antiFraudProductId=");
        sb.append(i2);
        sb.append(", useAntiFraudSDK=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.correlationId.hashCode() * 31) + this.antiFraudProductId) * 31) + UByte$$ExternalSyntheticBackport0.m(this.useAntiFraudSDK);
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean getUseAntiFraudSDK() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.useAntiFraudSDK;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.correlationId;
        }
        throw null;
    }

    public final int getAntiFraudProductId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.antiFraudProductId;
        int i6 = i3 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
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
        if (!(other instanceof CreateByBankAccountResponse)) {
            int i2 = ColorUtils + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        CreateByBankAccountResponse createByBankAccountResponse = (CreateByBankAccountResponse) other;
        if (!Intrinsics.areEqual(this.correlationId, createByBankAccountResponse.correlationId)) {
            int i4 = IsEnabledMessageCompanion + 69;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.antiFraudProductId != createByBankAccountResponse.antiFraudProductId) {
            return false;
        }
        if (this.useAntiFraudSDK == createByBankAccountResponse.useAntiFraudSDK) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 9;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final CreateByBankAccountResponse copy(String correlationId, int antiFraudProductId, boolean useAntiFraudSDK) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        CreateByBankAccountResponse createByBankAccountResponse = new CreateByBankAccountResponse(correlationId, antiFraudProductId, useAntiFraudSDK);
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return createByBankAccountResponse;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.useAntiFraudSDK;
        int i4 = i2 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.antiFraudProductId;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
        return i4;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CreateByBankAccountResponse copy$default(CreateByBankAccountResponse createByBankAccountResponse, String str, int i, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils;
        int i5 = i4 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 53;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str = createByBankAccountResponse.correlationId;
        }
        if ((i2 & 2) != 0) {
            int i9 = i4 + 109;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            i = createByBankAccountResponse.antiFraudProductId;
        }
        if ((i2 & 4) != 0) {
            z = createByBankAccountResponse.useAntiFraudSDK;
        }
        CreateByBankAccountResponse createByBankAccountResponseCopy = createByBankAccountResponse.copy(str, i, z);
        int i11 = ColorUtils + 45;
        IsEnabledMessageCompanion = i11 % 128;
        int i12 = i11 % 2;
        return createByBankAccountResponseCopy;
    }
}
