package br.com.xpinc.riskgenius.simulate.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;", "", "", "limit", "", "limitLabel", "name", "icon", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getLimit", "Ljava/lang/String;", "getLimitLabel", "getName", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestorProfileContent {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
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
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r1 r3 r4 r5
      0x003e: PHI (r1v12 int) = (r1v4 int), (r1v13 int) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r3v4 int) = (r3v2 int), (r3v6 int) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r4v3 int) = (r4v1 int), (r4v5 int) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.simulate.domain.model.InvestorProfileContent.FlutterError
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.domain.model.InvestorProfileContent.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            long r3 = r7.limit
            if (r1 == 0) goto L29
            int r1 = kotlin.UByte$$ExternalSyntheticBackport0.m(r3)
            java.lang.String r3 = r7.limitLabel
            int r3 = r3.hashCode()
            java.lang.String r4 = r7.name
            int r4 = r4.hashCode()
            java.lang.String r5 = r7.icon
            r6 = 38
            int r6 = r6 / r2
            if (r5 != 0) goto L3e
            goto L4b
        L29:
            int r1 = kotlin.UByte$$ExternalSyntheticBackport0.m(r3)
            java.lang.String r3 = r7.limitLabel
            int r3 = r3.hashCode()
            java.lang.String r4 = r7.name
            int r4 = r4.hashCode()
            java.lang.String r5 = r7.icon
            if (r5 != 0) goto L3e
            goto L4b
        L3e:
            int r2 = r5.hashCode()
            int r5 = br.com.xpinc.riskgenius.simulate.domain.model.InvestorProfileContent.ColorUtilsCompanion
            int r5 = r5 + 87
            int r6 = r5 % 128
            br.com.xpinc.riskgenius.simulate.domain.model.InvestorProfileContent.FlutterError = r6
            int r5 = r5 % r0
        L4b:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.domain.model.InvestorProfileContent.hashCode():int");
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        throw null;
    }

    public final String getLimitLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limitLabel;
        }
        throw null;
    }

    public final long getLimit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestorProfileContent)) {
            int i4 = i3 + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        InvestorProfileContent investorProfileContent = (InvestorProfileContent) other;
        if (this.limit != investorProfileContent.limit) {
            int i6 = i3 + 75;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.limitLabel, investorProfileContent.limitLabel)) {
            int i8 = FlutterError + 111;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, investorProfileContent.name) || !Intrinsics.areEqual(this.icon, investorProfileContent.icon)) {
            return false;
        }
        int i10 = FlutterError + 75;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 90 / 0;
        }
        return true;
    }

    public final InvestorProfileContent copy(long limit, String limitLabel, String name, String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitLabel, "");
        Intrinsics.checkNotNullParameter(name, "");
        InvestorProfileContent investorProfileContent = new InvestorProfileContent(limit, limitLabel, name, icon);
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 86 / 0;
        }
        return investorProfileContent;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.limitLabel;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        long j = this.limit;
        int i4 = i3 + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return j;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestorProfileContent copy$default(InvestorProfileContent investorProfileContent, long j, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            j = investorProfileContent.limit;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = investorProfileContent.limitLabel;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 115;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            str2 = investorProfileContent.name;
            int i6 = i4 + 71;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            int i8 = ColorUtilsCompanion + 65;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                String str6 = investorProfileContent.icon;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = investorProfileContent.icon;
        }
        return investorProfileContent.copy(j2, str4, str5, str3);
    }
}
