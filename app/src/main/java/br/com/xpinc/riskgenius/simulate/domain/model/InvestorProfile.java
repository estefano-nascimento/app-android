package br.com.xpinc.riskgenius.simulate.domain.model;

import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;", "", "Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;", "policy", Scopes.PROFILE, "<init>", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;)V", "component1", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;", "component2", "copy", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;)Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;", "getPolicy", "getProfile"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestorProfile {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final InvestorProfileContent policy;
    private final InvestorProfileContent profile;

    public InvestorProfile(InvestorProfileContent investorProfileContent, InvestorProfileContent investorProfileContent2) {
        Intrinsics.checkNotNullParameter(investorProfileContent, "");
        Intrinsics.checkNotNullParameter(investorProfileContent2, "");
        this.policy = investorProfileContent;
        this.profile = investorProfileContent2;
    }

    public final String toString() {
        int i = 2 % 2;
        InvestorProfileContent investorProfileContent = this.policy;
        InvestorProfileContent investorProfileContent2 = this.profile;
        StringBuilder sb = new StringBuilder("InvestorProfile(policy=");
        sb.append(investorProfileContent);
        sb.append(", profile=");
        sb.append(investorProfileContent2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.policy.hashCode();
        return i3 == 0 ? (iHashCode - 21) << this.profile.hashCode() : (iHashCode * 31) + this.profile.hashCode();
    }

    public final InvestorProfileContent getProfile() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.profile;
        }
        throw null;
    }

    public final InvestorProfileContent getPolicy() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        InvestorProfileContent investorProfileContent = this.policy;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
        return investorProfileContent;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof InvestorProfile)) {
            return false;
        }
        InvestorProfile investorProfile = (InvestorProfile) other;
        if (!Intrinsics.areEqual(this.policy, investorProfile.policy)) {
            return false;
        }
        if (Intrinsics.areEqual(this.profile, investorProfile.profile)) {
            return true;
        }
        int i6 = ColorUtils + 79;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final InvestorProfile copy(InvestorProfileContent policy, InvestorProfileContent profile) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(policy, "");
        Intrinsics.checkNotNullParameter(profile, "");
        InvestorProfile investorProfile = new InvestorProfile(policy, profile);
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investorProfile;
    }

    public final InvestorProfileContent component2() {
        InvestorProfileContent investorProfileContent;
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            investorProfileContent = this.profile;
            int i4 = 26 / 0;
        } else {
            investorProfileContent = this.profile;
        }
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return investorProfileContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InvestorProfileContent component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.policy;
        }
        throw null;
    }

    public static /* synthetic */ InvestorProfile copy$default(InvestorProfile investorProfile, InvestorProfileContent investorProfileContent, InvestorProfileContent investorProfileContent2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 1;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                InvestorProfileContent investorProfileContent3 = investorProfile.policy;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            investorProfileContent = investorProfile.policy;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            investorProfileContent2 = investorProfile.profile;
        }
        return investorProfile.copy(investorProfileContent, investorProfileContent2);
    }
}
