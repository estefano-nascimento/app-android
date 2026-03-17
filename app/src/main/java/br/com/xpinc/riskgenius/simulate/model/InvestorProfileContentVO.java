package br.com.xpinc.riskgenius.simulate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;", "", "", "limit", "", "limitLabel", "name", "icon", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getLimit", "Ljava/lang/String;", "getLimitLabel", "getName", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestorProfileContentVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String icon;
    private final long limit;
    private final String limitLabel;
    private final String name;

    public InvestorProfileContentVO(long j, String str, String str2, String str3) {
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
        StringBuilder sb = new StringBuilder("InvestorProfileContentVO(limit=");
        sb.append(j);
        sb.append(", limitLabel=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.limit);
        int iHashCode = this.limitLabel.hashCode();
        int iHashCode2 = this.name.hashCode();
        String str = this.icon;
        if (str == null) {
            int i3 = ColorUtils + 125;
            FlutterError = i3 % 128;
            i = i3 % 2 == 0 ? 1 : 0;
        } else {
            int iHashCode3 = str.hashCode();
            int i4 = FlutterError + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode3;
        }
        return (((((iM * 31) + iHashCode) * 31) + iHashCode2) * 31) + i;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        throw null;
    }

    public final String getLimitLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.limitLabel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limit;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InvestorProfileContentVO)) {
            int i4 = FlutterError + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        InvestorProfileContentVO investorProfileContentVO = (InvestorProfileContentVO) other;
        if (this.limit != investorProfileContentVO.limit) {
            return false;
        }
        if (!Intrinsics.areEqual(this.limitLabel, investorProfileContentVO.limitLabel)) {
            int i6 = ColorUtils;
            int i7 = i6 + 115;
            FlutterError = i7 % 128;
            boolean z = i7 % 2 == 0;
            int i8 = i6 + 5;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return z;
        }
        if (!Intrinsics.areEqual(this.name, investorProfileContentVO.name)) {
            int i10 = ColorUtils + 95;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.icon, investorProfileContentVO.icon)) {
            return true;
        }
        int i12 = FlutterError;
        int i13 = i12 + 81;
        ColorUtils = i13 % 128;
        int i14 = i13 % 2;
        int i15 = i12 + 89;
        ColorUtils = i15 % 128;
        if (i15 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final InvestorProfileContentVO copy(long limit, String limitLabel, String name, String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitLabel, "");
        Intrinsics.checkNotNullParameter(name, "");
        InvestorProfileContentVO investorProfileContentVO = new InvestorProfileContentVO(limit, limitLabel, name, icon);
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return investorProfileContentVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.icon;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.limitLabel;
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long component1() {
        long j;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            j = this.limit;
            int i4 = 95 / 0;
        } else {
            j = this.limit;
        }
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestorProfileContentVO copy$default(InvestorProfileContentVO investorProfileContentVO, long j, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            j = investorProfileContentVO.limit;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 75;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str4 = investorProfileContentVO.limitLabel;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = investorProfileContentVO.limitLabel;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = investorProfileContentVO.name;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = investorProfileContentVO.icon;
            int i4 = ColorUtils + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return investorProfileContentVO.copy(j2, str5, str6, str3);
    }
}
