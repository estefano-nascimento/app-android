package br.com.xpinc.acquisition.components.inputvalue.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "", "", "first", "second", "third", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFirst", "getSecond", "getThird", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputCarouselOptionsVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionInputCarouselOptionsVO DEFAULT = new AcquisitionInputCarouselOptionsVO("", "", "");
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String first;
    private final String second;
    private final String third;

    public AcquisitionInputCarouselOptionsVO(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.first = str;
        this.second = str2;
        this.third = str3;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final AcquisitionInputCarouselOptionsVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                AcquisitionInputCarouselOptionsVO.access$getDEFAULT$cp();
                throw null;
            }
            AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVOAccess$getDEFAULT$cp = AcquisitionInputCarouselOptionsVO.access$getDEFAULT$cp();
            int i3 = IsEnabledMessageCompanion + 123;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return acquisitionInputCarouselOptionsVOAccess$getDEFAULT$cp;
            }
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 89;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.first;
        String str2 = this.second;
        String str3 = this.third;
        StringBuilder sb = new StringBuilder("AcquisitionInputCarouselOptionsVO(first=");
        sb.append(str);
        sb.append(", second=");
        sb.append(str2);
        sb.append(", third=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.first.hashCode() * 31) + this.second.hashCode()) * 31) + this.third.hashCode();
        int i4 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getThird() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.third;
        int i4 = i2 + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getSecond() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.second;
            int i4 = 85 / 0;
        } else {
            str = this.second;
        }
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getFirst() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.first;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof AcquisitionInputCarouselOptionsVO) {
            AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO = (AcquisitionInputCarouselOptionsVO) other;
            return Intrinsics.areEqual(this.first, acquisitionInputCarouselOptionsVO.first) && Intrinsics.areEqual(this.second, acquisitionInputCarouselOptionsVO.second) && !(Intrinsics.areEqual(this.third, acquisitionInputCarouselOptionsVO.third) ^ true);
        }
        int i4 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionInputCarouselOptionsVO copy(String first, String second, String third) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(first, "");
        Intrinsics.checkNotNullParameter(second, "");
        Intrinsics.checkNotNullParameter(third, "");
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO = new AcquisitionInputCarouselOptionsVO(first, second, third);
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionInputCarouselOptionsVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.third;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.second;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.first;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionInputCarouselOptionsVO copy$default(AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionInputCarouselOptionsVO.first;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            String str4 = acquisitionInputCarouselOptionsVO.second;
            int i6 = i3 + 85;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = str4;
        }
        if ((i & 4) != 0) {
            str3 = acquisitionInputCarouselOptionsVO.third;
        }
        return acquisitionInputCarouselOptionsVO.copy(str, str2, str3);
    }

    public static final /* synthetic */ AcquisitionInputCarouselOptionsVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO = DEFAULT;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionInputCarouselOptionsVO;
        }
        throw null;
    }
}
