package br.com.xpinc.riskgenius.geniusoffline.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusoffline/data/model/InformativeContentVO;", "", "", "walletRiskState", "title", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/geniusoffline/data/model/InformativeContentVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getWalletRiskState", "getTitle", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InformativeContentVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String icon;
    private final String title;
    private final String walletRiskState;

    public InformativeContentVO(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.walletRiskState = str;
        this.title = str2;
        this.icon = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.walletRiskState;
        String str2 = this.title;
        String str3 = this.icon;
        StringBuilder sb = new StringBuilder("InformativeContentVO(walletRiskState=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.walletRiskState.hashCode() - 125) - this.title.hashCode()) >> 18) - this.icon.hashCode() : (((this.walletRiskState.hashCode() * 31) + this.title.hashCode()) * 31) + this.icon.hashCode();
        int i3 = IsEnabledMessageCompanion + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getWalletRiskState() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.walletRiskState;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof InformativeContentVO)) {
            return false;
        }
        InformativeContentVO informativeContentVO = (InformativeContentVO) other;
        if (!Intrinsics.areEqual(this.walletRiskState, informativeContentVO.walletRiskState)) {
            int i3 = IsEnabledMessageCompanion + 91;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, informativeContentVO.title)) {
            int i5 = FlutterError + 107;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.icon, informativeContentVO.icon)) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 105;
        FlutterError = i7 % 128;
        return i7 % 2 == 0;
    }

    public final InformativeContentVO copy(String walletRiskState, String title, String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(walletRiskState, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(icon, "");
        InformativeContentVO informativeContentVO = new InformativeContentVO(walletRiskState, title, icon);
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 0 / 0;
        }
        return informativeContentVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.walletRiskState;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ InformativeContentVO copy$default(InformativeContentVO informativeContentVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = informativeContentVO.walletRiskState;
        }
        if ((i & 2) != 0) {
            str2 = informativeContentVO.title;
        }
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 115;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str4 = informativeContentVO.icon;
                obj2.hashCode();
                throw null;
            }
            str3 = informativeContentVO.icon;
        }
        InformativeContentVO informativeContentVOCopy = informativeContentVO.copy(str, str2, str3);
        int i4 = FlutterError + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return informativeContentVOCopy;
        }
        throw null;
    }
}
