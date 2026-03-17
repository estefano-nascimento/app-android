package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response;

import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsProviderEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserProviderResponse;", "", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsProviderEnum;", "provider", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsProviderEnum;)V", "component1", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsProviderEnum;", "copy", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsProviderEnum;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserProviderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsProviderEnum;", "getProvider"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserProviderResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FacialBiometricsProviderEnum provider;

    public UserProviderResponse(FacialBiometricsProviderEnum facialBiometricsProviderEnum) {
        Intrinsics.checkNotNullParameter(facialBiometricsProviderEnum, "");
        this.provider = facialBiometricsProviderEnum;
    }

    public final String toString() {
        int i = 2 % 2;
        FacialBiometricsProviderEnum facialBiometricsProviderEnum = this.provider;
        StringBuilder sb = new StringBuilder("UserProviderResponse(provider=");
        sb.append(facialBiometricsProviderEnum);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.provider.hashCode();
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final FacialBiometricsProviderEnum getProvider() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        FacialBiometricsProviderEnum facialBiometricsProviderEnum = this.provider;
        int i4 = i3 + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricsProviderEnum;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof UserProviderResponse))) {
            return this.provider == ((UserProviderResponse) other).provider;
        }
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final UserProviderResponse copy(FacialBiometricsProviderEnum provider) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(provider, "");
        UserProviderResponse userProviderResponse = new UserProviderResponse(provider);
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userProviderResponse;
    }

    public final FacialBiometricsProviderEnum component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        FacialBiometricsProviderEnum facialBiometricsProviderEnum = this.provider;
        int i4 = i2 + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricsProviderEnum;
        }
        throw null;
    }

    public static /* synthetic */ UserProviderResponse copy$default(UserProviderResponse userProviderResponse, FacialBiometricsProviderEnum facialBiometricsProviderEnum, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 119;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            facialBiometricsProviderEnum = userProviderResponse.provider;
            int i6 = i4 + 99;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return userProviderResponse.copy(facialBiometricsProviderEnum);
    }
}
