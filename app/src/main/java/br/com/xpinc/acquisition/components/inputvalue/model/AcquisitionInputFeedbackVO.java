package br.com.xpinc.acquisition.components.inputvalue.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "", "", "warning", "minimum", "minimumDiscounted", "maximum", "informative", "overBalance", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getWarning", "getMinimum", "getMinimumDiscounted", "getMaximum", "getInformative", "getOverBalance", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputFeedbackVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionInputFeedbackVO DEFAULT = new AcquisitionInputFeedbackVO("", "", "", "", "", "");
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String informative;
    private final String maximum;
    private final String minimum;
    private final String minimumDiscounted;
    private final String overBalance;
    private final String warning;

    public AcquisitionInputFeedbackVO(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.warning = str;
        this.minimum = str2;
        this.minimumDiscounted = str3;
        this.maximum = str4;
        this.informative = str5;
        this.overBalance = str6;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public final AcquisitionInputFeedbackVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionInputFeedbackVO acquisitionInputFeedbackVOAccess$getDEFAULT$cp = AcquisitionInputFeedbackVO.access$getDEFAULT$cp();
            if (i3 == 0) {
                int i4 = 40 / 0;
            }
            return acquisitionInputFeedbackVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.warning;
        String str2 = this.minimum;
        String str3 = this.minimumDiscounted;
        String str4 = this.maximum;
        String str5 = this.informative;
        String str6 = this.overBalance;
        StringBuilder sb = new StringBuilder("AcquisitionInputFeedbackVO(warning=");
        sb.append(str);
        sb.append(", minimum=");
        sb.append(str2);
        sb.append(", minimumDiscounted=");
        sb.append(str3);
        sb.append(", maximum=");
        sb.append(str4);
        sb.append(", informative=");
        sb.append(str5);
        sb.append(", overBalance=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.warning.hashCode() * 31) + this.minimum.hashCode()) * 31) + this.minimumDiscounted.hashCode()) * 31) + this.maximum.hashCode()) * 31) + this.informative.hashCode()) * 31) + this.overBalance.hashCode();
        int i4 = ColorUtils + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getWarning() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.warning;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return str;
    }

    public final String getOverBalance() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.overBalance;
            int i4 = 94 / 0;
        } else {
            str = this.overBalance;
        }
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMinimumDiscounted() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.minimumDiscounted;
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        return str;
    }

    public final String getMinimum() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.minimum;
        int i4 = i3 + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getMaximum() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.maximum;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getInformative() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.informative;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionInputFeedbackVO)) {
            return false;
        }
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVO = (AcquisitionInputFeedbackVO) other;
        if (!Intrinsics.areEqual(this.warning, acquisitionInputFeedbackVO.warning)) {
            int i2 = IsEnabledMessage + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.minimum, acquisitionInputFeedbackVO.minimum) || (!Intrinsics.areEqual(this.minimumDiscounted, acquisitionInputFeedbackVO.minimumDiscounted))) {
            return false;
        }
        if (Intrinsics.areEqual(this.maximum, acquisitionInputFeedbackVO.maximum)) {
            return Intrinsics.areEqual(this.informative, acquisitionInputFeedbackVO.informative) && Intrinsics.areEqual(this.overBalance, acquisitionInputFeedbackVO.overBalance);
        }
        int i4 = ColorUtils + 77;
        IsEnabledMessage = i4 % 128;
        return i4 % 2 == 0;
    }

    public final AcquisitionInputFeedbackVO copy(String warning, String minimum, String minimumDiscounted, String maximum, String informative, String overBalance) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(warning, "");
        Intrinsics.checkNotNullParameter(minimum, "");
        Intrinsics.checkNotNullParameter(minimumDiscounted, "");
        Intrinsics.checkNotNullParameter(maximum, "");
        Intrinsics.checkNotNullParameter(informative, "");
        Intrinsics.checkNotNullParameter(overBalance, "");
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVO = new AcquisitionInputFeedbackVO(warning, minimum, minimumDiscounted, maximum, informative, overBalance);
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionInputFeedbackVO;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.overBalance;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.informative;
            int i4 = 28 / 0;
        } else {
            str = this.informative;
        }
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.maximum;
        int i4 = i3 + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.minimumDiscounted;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.minimum;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.warning;
            int i4 = 28 / 0;
        } else {
            str = this.warning;
        }
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionInputFeedbackVO copy$default(AcquisitionInputFeedbackVO acquisitionInputFeedbackVO, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 89;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str7 = acquisitionInputFeedbackVO.warning;
                throw null;
            }
            str = acquisitionInputFeedbackVO.warning;
        }
        String str8 = str;
        if ((i & 2) != 0) {
            str2 = acquisitionInputFeedbackVO.minimum;
        }
        String str9 = str2;
        if ((i & 4) != 0) {
            str3 = acquisitionInputFeedbackVO.minimumDiscounted;
            int i4 = ColorUtils + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        String str10 = str3;
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage;
            int i7 = i6 + 59;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str4 = acquisitionInputFeedbackVO.maximum;
            int i9 = i6 + 11;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        }
        String str11 = str4;
        if ((i & 16) != 0) {
            int i11 = IsEnabledMessage + 93;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            str5 = acquisitionInputFeedbackVO.informative;
        }
        String str12 = str5;
        if ((i & 32) != 0) {
            str6 = acquisitionInputFeedbackVO.overBalance;
            int i13 = IsEnabledMessage + 65;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
        }
        return acquisitionInputFeedbackVO.copy(str8, str9, str10, str11, str12, str6);
    }

    public static final /* synthetic */ AcquisitionInputFeedbackVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVO = DEFAULT;
        int i4 = i2 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionInputFeedbackVO;
        }
        obj.hashCode();
        throw null;
    }
}
