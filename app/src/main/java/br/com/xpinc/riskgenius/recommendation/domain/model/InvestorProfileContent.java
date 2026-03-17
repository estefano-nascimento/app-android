package br.com.xpinc.riskgenius.recommendation.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfileContent;", "", "", "limit", "", "limitLabel", "name", "icon", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfileContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getLimit", "Ljava/lang/String;", "getLimitLabel", "getName", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestorProfileContent {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String icon;
    private final long limit;
    private final String limitLabel;
    private final String name;

    public InvestorProfileContent(long j, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.limit = j;
        this.limitLabel = str;
        this.name = str2;
        this.icon = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.limit;
        String str = this.limitLabel;
        String str2 = this.name;
        String str3 = this.icon;
        StringBuilder sb = new StringBuilder("InvestorProfileContent(limit=");
        sb.append(j);
        sb.append(", limitLabel=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            UByte$$ExternalSyntheticBackport0.m(this.limit);
            this.limitLabel.hashCode();
            this.name.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.limit);
        int iHashCode = this.limitLabel.hashCode();
        int iHashCode2 = this.name.hashCode();
        String str = this.icon;
        int iHashCode3 = (((((iM * 31) + iHashCode) * 31) + iHashCode2) * 31) + (str == null ? 0 : str.hashCode());
        int i3 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode3;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getLimitLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.limitLabel;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getLimit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        long j = this.limit;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof InvestorProfileContent)) {
            return false;
        }
        InvestorProfileContent investorProfileContent = (InvestorProfileContent) other;
        if (this.limit != investorProfileContent.limit || (!Intrinsics.areEqual(this.limitLabel, investorProfileContent.limitLabel))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, investorProfileContent.name)) {
            int i3 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.icon, investorProfileContent.icon)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final InvestorProfileContent copy(long limit, String limitLabel, String name, String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitLabel, "");
        Intrinsics.checkNotNullParameter(name, "");
        InvestorProfileContent investorProfileContent = new InvestorProfileContent(limit, limitLabel, name, icon);
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return investorProfileContent;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.limitLabel;
        int i4 = i3 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.limit;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public static /* synthetic */ InvestorProfileContent copy$default(InvestorProfileContent investorProfileContent, long j, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 125;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            j = investorProfileContent.limit;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = investorProfileContent.limitLabel;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            int i5 = i4 + 75;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str5 = investorProfileContent.name;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = investorProfileContent.name;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = investorProfileContent.icon;
        }
        return investorProfileContent.copy(j2, str4, str6, str3);
    }
}
