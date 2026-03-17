package br.com.xpinc.finance.transference.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "", "", "Lbr/com/xpinc/finance/transference/service/model/TEDBankResponse;", "banks", "mainBanks", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getBanks", "getMainBanks"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TEDBanksResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final List<TEDBankResponse> banks;
    private final List<TEDBankResponse> mainBanks;

    public TEDBanksResponse(List<TEDBankResponse> list, List<TEDBankResponse> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.banks = list;
        this.mainBanks = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<TEDBankResponse> list = this.banks;
        List<TEDBankResponse> list2 = this.mainBanks;
        StringBuilder sb = new StringBuilder("TEDBanksResponse(banks=");
        sb.append(list);
        sb.append(", mainBanks=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.banks.hashCode() << 61) - this.mainBanks.hashCode() : (this.banks.hashCode() * 31) + this.mainBanks.hashCode();
        int i3 = FlutterError + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final List<TEDBankResponse> getMainBanks() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<TEDBankResponse> list = this.mainBanks;
        int i4 = i2 + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<TEDBankResponse> getBanks() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.banks;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 1;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof TEDBanksResponse)) {
            int i3 = ColorUtilsCompanion + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }
        TEDBanksResponse tEDBanksResponse = (TEDBanksResponse) other;
        if (!Intrinsics.areEqual(this.banks, tEDBanksResponse.banks)) {
            int i4 = FlutterError + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.mainBanks, tEDBanksResponse.mainBanks)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 59;
        FlutterError = i6 % 128;
        return i6 % 2 != 0;
    }

    public final TEDBanksResponse copy(List<TEDBankResponse> banks, List<TEDBankResponse> mainBanks) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(banks, "");
        Intrinsics.checkNotNullParameter(mainBanks, "");
        TEDBanksResponse tEDBanksResponse = new TEDBanksResponse(banks, mainBanks);
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return tEDBanksResponse;
    }

    public final List<TEDBankResponse> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<TEDBankResponse> list = this.mainBanks;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<TEDBankResponse> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.banks;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TEDBanksResponse copy$default(TEDBanksResponse tEDBanksResponse, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            list = tEDBanksResponse.banks;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 25;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                List<TEDBankResponse> list3 = tEDBanksResponse.mainBanks;
                throw null;
            }
            list2 = tEDBanksResponse.mainBanks;
        }
        TEDBanksResponse tEDBanksResponseCopy = tEDBanksResponse.copy(list, list2);
        int i6 = ColorUtilsCompanion + 77;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 80 / 0;
        }
        return tEDBanksResponseCopy;
    }
}
