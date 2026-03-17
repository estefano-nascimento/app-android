package br.com.xpinc.riskgenius.simulate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;", "", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;", "policy", Scopes.PROFILE, "<init>", "(Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;)V", "component1", "()Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;", "component2", "copy", "(Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;)Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;", "getPolicy", "getProfile"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestorProfileVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final InvestorProfileContentVO policy;
    private final InvestorProfileContentVO profile;

    public InvestorProfileVO(InvestorProfileContentVO investorProfileContentVO, InvestorProfileContentVO investorProfileContentVO2) {
        Intrinsics.checkNotNullParameter(investorProfileContentVO, "");
        Intrinsics.checkNotNullParameter(investorProfileContentVO2, "");
        this.policy = investorProfileContentVO;
        this.profile = investorProfileContentVO2;
    }

    public final String toString() {
        int i = 2 % 2;
        InvestorProfileContentVO investorProfileContentVO = this.policy;
        InvestorProfileContentVO investorProfileContentVO2 = this.profile;
        StringBuilder sb = new StringBuilder("InvestorProfileVO(policy=");
        sb.append(investorProfileContentVO);
        sb.append(", profile=");
        sb.append(investorProfileContentVO2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.policy.hashCode() * 31) + this.profile.hashCode();
        int i4 = IsEnabledMessageCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return iHashCode;
    }

    public final InvestorProfileContentVO getProfile() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InvestorProfileContentVO investorProfileContentVO = this.profile;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return investorProfileContentVO;
    }

    public final InvestorProfileContentVO getPolicy() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        InvestorProfileContentVO investorProfileContentVO = this.policy;
        int i4 = i3 + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return investorProfileContentVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestorProfileVO)) {
            return false;
        }
        InvestorProfileVO investorProfileVO = (InvestorProfileVO) other;
        if (!Intrinsics.areEqual(this.policy, investorProfileVO.policy)) {
            int i4 = FlutterError + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.profile, investorProfileVO.profile)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 35;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final InvestorProfileVO copy(InvestorProfileContentVO policy, InvestorProfileContentVO profile) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(policy, "");
        Intrinsics.checkNotNullParameter(profile, "");
        InvestorProfileVO investorProfileVO = new InvestorProfileVO(policy, profile);
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return investorProfileVO;
    }

    public final InvestorProfileContentVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.profile;
        }
        throw null;
    }

    public final InvestorProfileContentVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.policy;
        }
        throw null;
    }

    public static /* synthetic */ InvestorProfileVO copy$default(InvestorProfileVO investorProfileVO, InvestorProfileContentVO investorProfileContentVO, InvestorProfileContentVO investorProfileContentVO2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 19;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 19;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                InvestorProfileContentVO investorProfileContentVO3 = investorProfileVO.policy;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            investorProfileContentVO = investorProfileVO.policy;
            int i7 = i4 + 11;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 4 % 4;
            }
        }
        if ((i & 2) != 0) {
            investorProfileContentVO2 = investorProfileVO.profile;
        }
        InvestorProfileVO investorProfileVOCopy = investorProfileVO.copy(investorProfileContentVO, investorProfileContentVO2);
        int i9 = IsEnabledMessageCompanion + 47;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return investorProfileVOCopy;
    }
}
