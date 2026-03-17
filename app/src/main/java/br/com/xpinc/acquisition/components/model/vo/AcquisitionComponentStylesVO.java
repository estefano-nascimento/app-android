package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentThemeType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;", "theme", "<init>", "(Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;", "copy", "(Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;", "getTheme", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionComponentStylesVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionComponentStylesVO DEFAULT = new AcquisitionComponentStylesVO(AcquisitionComponentThemeType.DEFAULT);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionComponentThemeType theme;

    public AcquisitionComponentStylesVO(AcquisitionComponentThemeType acquisitionComponentThemeType) {
        Intrinsics.checkNotNullParameter(acquisitionComponentThemeType, "");
        this.theme = acquisitionComponentThemeType;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public final AcquisitionComponentStylesVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionComponentStylesVO acquisitionComponentStylesVOAccess$getDEFAULT$cp = AcquisitionComponentStylesVO.access$getDEFAULT$cp();
            int i4 = ColorUtils + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionComponentStylesVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionComponentThemeType acquisitionComponentThemeType = this.theme;
        StringBuilder sb = new StringBuilder("AcquisitionComponentStylesVO(theme=");
        sb.append(acquisitionComponentThemeType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.theme.hashCode();
            int i3 = 50 / 0;
        } else {
            iHashCode = this.theme.hashCode();
        }
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final AcquisitionComponentThemeType getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentThemeType acquisitionComponentThemeType = this.theme;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionComponentThemeType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 105;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AcquisitionComponentStylesVO)) {
            return false;
        }
        if (this.theme == ((AcquisitionComponentStylesVO) other).theme) {
            return true;
        }
        int i6 = i3 + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionComponentStylesVO copy(AcquisitionComponentThemeType theme) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(theme, "");
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = new AcquisitionComponentStylesVO(theme);
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionComponentStylesVO;
    }

    public final AcquisitionComponentThemeType component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentThemeType acquisitionComponentThemeType = this.theme;
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return acquisitionComponentThemeType;
    }

    public static /* synthetic */ AcquisitionComponentStylesVO copy$default(AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionComponentThemeType acquisitionComponentThemeType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 95;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 121;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            acquisitionComponentThemeType = acquisitionComponentStylesVO.theme;
            if (i7 != 0) {
                int i8 = 75 / 0;
            }
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVOCopy = acquisitionComponentStylesVO.copy(acquisitionComponentThemeType);
        int i9 = ColorUtils + 71;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return acquisitionComponentStylesVOCopy;
    }

    public static final /* synthetic */ AcquisitionComponentStylesVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = DEFAULT;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionComponentStylesVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
