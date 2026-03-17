package br.com.xpinc.acquisition.components.bottomsheet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "", "", "title", "description", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;", "styles", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;)Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;", "getStyles", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionTitleDescriptionVO {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionTitleDescriptionVO DEFAULT = new AcquisitionTitleDescriptionVO("", "", AcquisitionTitleDescriptionStyleVO.DEFAULT);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final AcquisitionTitleDescriptionStyleVO styles;
    private final String title;

    public AcquisitionTitleDescriptionVO(String str, String str2, AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(acquisitionTitleDescriptionStyleVO, "");
        this.title = str;
        this.description = str2;
        this.styles = acquisitionTitleDescriptionStyleVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionTitleDescriptionVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVOAccess$getDEFAULT$cp = AcquisitionTitleDescriptionVO.access$getDEFAULT$cp();
            int i4 = ColorUtils + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionTitleDescriptionVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 59;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO = this.styles;
        StringBuilder sb = new StringBuilder("AcquisitionTitleDescriptionVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", styles=");
        sb.append(acquisitionTitleDescriptionStyleVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.title;
        if (str == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 87;
            ColorUtilsCompanion = i3 % 128;
            iHashCode = i3 % 2 != 0 ? 1 : 0;
            int i4 = i2 + 79;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 2;
            }
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode2 = (((iHashCode * 31) + this.description.hashCode()) * 31) + this.styles.hashCode();
        int i6 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionTitleDescriptionStyleVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO = this.styles;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return acquisitionTitleDescriptionStyleVO;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionTitleDescriptionVO)) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 99;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 33;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVO = (AcquisitionTitleDescriptionVO) other;
        if (!Intrinsics.areEqual(this.title, acquisitionTitleDescriptionVO.title) || !Intrinsics.areEqual(this.description, acquisitionTitleDescriptionVO.description)) {
            return false;
        }
        if (this.styles != acquisitionTitleDescriptionVO.styles) {
            int i9 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        int i11 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }

    public final AcquisitionTitleDescriptionVO copy(String title, String description, AcquisitionTitleDescriptionStyleVO styles) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(styles, "");
        AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVO = new AcquisitionTitleDescriptionVO(title, description, styles);
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionTitleDescriptionVO;
    }

    public final AcquisitionTitleDescriptionStyleVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO = this.styles;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return acquisitionTitleDescriptionStyleVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionTitleDescriptionVO copy$default(AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVO, String str, String str2, AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionTitleDescriptionVO.title;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = acquisitionTitleDescriptionVO.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = acquisitionTitleDescriptionVO.description;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            acquisitionTitleDescriptionStyleVO = acquisitionTitleDescriptionVO.styles;
        }
        return acquisitionTitleDescriptionVO.copy(str, str2, acquisitionTitleDescriptionStyleVO);
    }

    public static final /* synthetic */ AcquisitionTitleDescriptionVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVO = DEFAULT;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionTitleDescriptionVO;
    }
}
