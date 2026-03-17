package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/SummaryBankData;", "", "", "name", "branch", "account", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/SummaryBankData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getBranch", "getAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SummaryBankData {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String account;
    private final String branch;
    private final String name;

    public SummaryBankData(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.name = str;
        this.branch = str2;
        this.account = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.branch;
        String str3 = this.account;
        StringBuilder sb = new StringBuilder("SummaryBankData(name=");
        sb.append(str);
        sb.append(", branch=");
        sb.append(str2);
        sb.append(", account=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.name.hashCode() * 31) + this.branch.hashCode()) * 31) + this.account.hashCode();
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return iHashCode;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.branch;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 123;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof SummaryBankData)) {
            return false;
        }
        SummaryBankData summaryBankData = (SummaryBankData) other;
        if (!Intrinsics.areEqual(this.name, summaryBankData.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.branch, summaryBankData.branch)) {
            int i3 = FlutterError + 29;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.account, summaryBankData.account)) {
            return false;
        }
        int i5 = FlutterError + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SummaryBankData copy(String name, String branch, String account) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(account, "");
        SummaryBankData summaryBankData = new SummaryBankData(name, branch, account);
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return summaryBankData;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.account;
        int i4 = i3 + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.branch;
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
        return str;
    }

    public static /* synthetic */ SummaryBankData copy$default(SummaryBankData summaryBankData, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 45;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                str = summaryBankData.name;
                int i7 = 23 / 0;
            } else {
                str = summaryBankData.name;
            }
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 87;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str2 = summaryBankData.branch;
            if (i9 == 0) {
                int i10 = 19 / 0;
            }
        }
        if ((i & 4) != 0) {
            str3 = summaryBankData.account;
        }
        return summaryBankData.copy(str, str2, str3);
    }
}
