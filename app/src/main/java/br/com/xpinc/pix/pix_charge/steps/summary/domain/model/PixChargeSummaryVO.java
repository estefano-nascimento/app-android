package br.com.xpinc.pix.pix_charge.steps.summary.domain.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JX\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\u000eR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010\u0015"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/summary/domain/model/PixChargeSummaryVO;", "", "", "label", "receiverName", Constants.KEY, "bankName", "amount", "description", "", "showDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/pix/pix_charge/steps/summary/domain/model/PixChargeSummaryVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getReceiverName", "getKey", "getBankName", "getAmount", "getDescription", "Z", "getShowDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixChargeSummaryVO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String amount;
    private final String bankName;
    private final String description;
    private final String key;
    private final String label;
    private final String receiverName;
    private final boolean showDescription;

    public PixChargeSummaryVO(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.label = str;
        this.receiverName = str2;
        this.key = str3;
        this.bankName = str4;
        this.amount = str5;
        this.description = str6;
        this.showDescription = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixChargeSummaryVO(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        boolean z2;
        boolean z3 = false;
        if ((i & 32) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 5;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 81 / 0;
            }
            int i5 = i2 + 117;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str7 = null;
        } else {
            str7 = str6;
        }
        if ((i & 64) != 0) {
            String str8 = str7;
            if (str8 == null || StringsKt.isBlank(str8)) {
                int i7 = 2 % 2;
                z3 = true;
            }
            boolean z4 = !z3;
            int i8 = FlutterError + 57;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            z2 = z4;
        } else {
            z2 = z;
        }
        this(str, str2, str3, str4, str5, str7, z2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.receiverName;
        String str3 = this.key;
        String str4 = this.bankName;
        String str5 = this.amount;
        String str6 = this.description;
        boolean z = this.showDescription;
        StringBuilder sb = new StringBuilder("PixChargeSummaryVO(label=");
        sb.append(str);
        sb.append(", receiverName=");
        sb.append(str2);
        sb.append(", key=");
        sb.append(str3);
        sb.append(", bankName=");
        sb.append(str4);
        sb.append(", amount=");
        sb.append(str5);
        sb.append(", description=");
        sb.append(str6);
        sb.append(", showDescription=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.label.hashCode();
        int iHashCode2 = this.receiverName.hashCode();
        int iHashCode3 = this.key.hashCode();
        int iHashCode4 = this.bankName.hashCode();
        int iHashCode5 = this.amount.hashCode();
        String str = this.description;
        if (str == null) {
            int i5 = FlutterError;
            int i6 = i5 + 47;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 85;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            i = 0;
        } else {
            int iHashCode6 = str.hashCode();
            int i10 = ColorUtils + 5;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            i = iHashCode6;
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showDescription);
    }

    public final boolean getShowDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showDescription;
        }
        throw null;
    }

    public final String getReceiverName() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.receiverName;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.key;
        int i4 = i3 + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.amount;
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 45;
            int i6 = i5 % 128;
            FlutterError = i6;
            boolean z = i5 % 2 == 0;
            int i7 = i6 + 55;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return z;
        }
        if (!(other instanceof PixChargeSummaryVO)) {
            int i9 = i2 + 63;
            FlutterError = i9 % 128;
            return i9 % 2 != 0;
        }
        PixChargeSummaryVO pixChargeSummaryVO = (PixChargeSummaryVO) other;
        if (!Intrinsics.areEqual(this.label, pixChargeSummaryVO.label) || !Intrinsics.areEqual(this.receiverName, pixChargeSummaryVO.receiverName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.key, pixChargeSummaryVO.key)) {
            int i10 = FlutterError + 45;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.bankName, pixChargeSummaryVO.bankName)) {
            int i12 = FlutterError + 19;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.amount, pixChargeSummaryVO.amount)) {
            return Intrinsics.areEqual(this.description, pixChargeSummaryVO.description) && this.showDescription == pixChargeSummaryVO.showDescription;
        }
        int i14 = ColorUtils + 31;
        FlutterError = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    public final PixChargeSummaryVO copy(String label, String receiverName, String key, String bankName, String amount, String description, boolean showDescription) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(receiverName, "");
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(amount, "");
        PixChargeSummaryVO pixChargeSummaryVO = new PixChargeSummaryVO(label, receiverName, key, bankName, amount, description, showDescription);
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return pixChargeSummaryVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showDescription;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amount;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.key;
            int i4 = 41 / 0;
        } else {
            str = this.key;
        }
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.receiverName;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.label;
            int i4 = 79 / 0;
        } else {
            str = this.label;
        }
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return str;
    }

    public static /* synthetic */ PixChargeSummaryVO copy$default(PixChargeSummaryVO pixChargeSummaryVO, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        boolean z2;
        int i2 = 2 % 2;
        String str10 = (i & 1) != 0 ? pixChargeSummaryVO.label : str;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str7 = pixChargeSummaryVO.receiverName;
        } else {
            str7 = str2;
        }
        String str11 = (i & 4) != 0 ? pixChargeSummaryVO.key : str3;
        String str12 = (i & 8) != 0 ? pixChargeSummaryVO.bankName : str4;
        if ((i & 16) != 0) {
            int i5 = FlutterError + 115;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                str8 = pixChargeSummaryVO.amount;
                int i6 = 70 / 0;
            } else {
                str8 = pixChargeSummaryVO.amount;
            }
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            str9 = pixChargeSummaryVO.description;
            int i7 = FlutterError + 101;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str9 = str6;
        }
        if ((i & 64) != 0) {
            int i9 = ColorUtils + 89;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            z2 = pixChargeSummaryVO.showDescription;
        } else {
            z2 = z;
        }
        return pixChargeSummaryVO.copy(str10, str7, str11, str12, str8, str9, z2);
    }
}
