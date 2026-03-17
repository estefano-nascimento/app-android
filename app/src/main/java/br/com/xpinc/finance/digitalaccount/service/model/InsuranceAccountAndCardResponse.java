package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/InsuranceAccountAndCardResponse;", "", "", "isAvailable", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/digitalaccount/service/model/InsuranceAccountAndCardResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsuranceAccountAndCardResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final boolean isAvailable;

    public InsuranceAccountAndCardResponse(boolean z) {
        this.isAvailable = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isAvailable;
        StringBuilder sb = new StringBuilder("InsuranceAccountAndCardResponse(isAvailable=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isAvailable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isAvailable;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isAvailable);
        int i4 = FlutterError + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iM;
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
        if (other instanceof InsuranceAccountAndCardResponse) {
            if (this.isAvailable == ((InsuranceAccountAndCardResponse) other).isAvailable) {
                return true;
            }
            int i2 = ColorUtilsCompanion + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = FlutterError;
        int i5 = i4 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 85;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final InsuranceAccountAndCardResponse copy(boolean isAvailable) {
        int i = 2 % 2;
        InsuranceAccountAndCardResponse insuranceAccountAndCardResponse = new InsuranceAccountAndCardResponse(isAvailable);
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return insuranceAccountAndCardResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isAvailable;
        }
        throw null;
    }

    public static /* synthetic */ InsuranceAccountAndCardResponse copy$default(InsuranceAccountAndCardResponse insuranceAccountAndCardResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            z = insuranceAccountAndCardResponse.isAvailable;
            int i6 = i3 + 55;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return insuranceAccountAndCardResponse.copy(z);
    }
}
