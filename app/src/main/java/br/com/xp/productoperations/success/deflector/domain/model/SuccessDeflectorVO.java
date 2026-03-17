package br.com.xp.productoperations.success.deflector.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "", "", "assetName", "", "middleValues", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAssetName", "Ljava/util/List;", "getMiddleValues"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SuccessDeflectorVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String assetName;
    private final List<List<String>> middleValues;

    /* JADX WARN: Multi-variable type inference failed */
    public SuccessDeflectorVO(String str, List<? extends List<String>> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.assetName = str;
        this.middleValues = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.assetName;
        List<List<String>> list = this.middleValues;
        StringBuilder sb = new StringBuilder("SuccessDeflectorVO(assetName=");
        sb.append(str);
        sb.append(", middleValues=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.assetName.hashCode();
        return i3 != 0 ? (iHashCode % 98) * this.middleValues.hashCode() : (iHashCode * 31) + this.middleValues.hashCode();
    }

    public final List<List<String>> getMiddleValues() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<List<String>> list = this.middleValues;
        int i5 = i2 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return list;
    }

    public final String getAssetName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetName;
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 71;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SuccessDeflectorVO)) {
            int i7 = i2 + 119;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        SuccessDeflectorVO successDeflectorVO = (SuccessDeflectorVO) other;
        if (Intrinsics.areEqual(this.assetName, successDeflectorVO.assetName)) {
            return Intrinsics.areEqual(this.middleValues, successDeflectorVO.middleValues);
        }
        int i9 = FlutterError + 55;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final SuccessDeflectorVO copy(String assetName, List<? extends List<String>> middleValues) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(assetName, "");
        Intrinsics.checkNotNullParameter(middleValues, "");
        SuccessDeflectorVO successDeflectorVO = new SuccessDeflectorVO(assetName, middleValues);
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorVO;
    }

    public final List<List<String>> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<List<String>> list = this.middleValues;
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetName;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuccessDeflectorVO copy$default(SuccessDeflectorVO successDeflectorVO, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 55;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = successDeflectorVO.assetName;
                int i4 = 72 / 0;
            } else {
                str = successDeflectorVO.assetName;
            }
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 23;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                List<List<String>> list2 = successDeflectorVO.middleValues;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = successDeflectorVO.middleValues;
        }
        return successDeflectorVO.copy(str, list);
    }
}
