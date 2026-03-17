package br.com.xpinc.acquisition.components.datepickerinput.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "", "", "type", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getTitle", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDatePickerWarningVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionDatePickerWarningVO DEFAULT = new AcquisitionDatePickerWarningVO("", "");
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String title;
    private final String type;

    public AcquisitionDatePickerWarningVO(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.type = str;
        this.title = str2;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public final AcquisitionDatePickerWarningVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVOAccess$getDEFAULT$cp = AcquisitionDatePickerWarningVO.access$getDEFAULT$cp();
            int i4 = ColorUtils + 37;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return acquisitionDatePickerWarningVOAccess$getDEFAULT$cp;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 75;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.title;
        StringBuilder sb = new StringBuilder("AcquisitionDatePickerWarningVO(type=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.type.hashCode() * 31) + this.title.hashCode();
        int i4 = IsEnabledMessage + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (other instanceof AcquisitionDatePickerWarningVO) {
                AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO = (AcquisitionDatePickerWarningVO) other;
                return Intrinsics.areEqual(this.type, acquisitionDatePickerWarningVO.type) && Intrinsics.areEqual(this.title, acquisitionDatePickerWarningVO.title);
            }
            int i2 = IsEnabledMessage + 39;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        int i3 = IsEnabledMessage + 121;
        int i4 = i3 % 128;
        FlutterError = i4;
        boolean z = i3 % 2 != 0;
        int i5 = i4 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AcquisitionDatePickerWarningVO copy(String type, String title) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(title, "");
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO = new AcquisitionDatePickerWarningVO(type, title);
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return acquisitionDatePickerWarningVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionDatePickerWarningVO copy$default(AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = acquisitionDatePickerWarningVO.type;
            int i5 = i3 + 111;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionDatePickerWarningVO.title;
        }
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVOCopy = acquisitionDatePickerWarningVO.copy(str, str2);
        int i7 = FlutterError + 9;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return acquisitionDatePickerWarningVOCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static final /* synthetic */ AcquisitionDatePickerWarningVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO = DEFAULT;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionDatePickerWarningVO;
        }
        throw null;
    }
}
