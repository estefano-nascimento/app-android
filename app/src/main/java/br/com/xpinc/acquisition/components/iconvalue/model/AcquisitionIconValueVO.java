package br.com.xpinc.acquisition.components.iconvalue.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJL\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b'\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "", "uniqueId", "", "notifyIds", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;", "styles", "label", "icon", "<init>", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Ljava/util/List;", "getNotifyIds", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;", "getStyles", "getLabel", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionIconValueVO implements AcquisitionComponentVO, AcquisitionDependencyVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String icon;
    private final String label;
    private final List<String> notifyIds;
    private final AcquisitionIconValueStyleVO styles;
    private final String uniqueId;

    public AcquisitionIconValueVO(String str, List<String> list, AcquisitionIconValueStyleVO acquisitionIconValueStyleVO, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionIconValueStyleVO, "");
        this.uniqueId = str;
        this.notifyIds = list;
        this.styles = acquisitionIconValueStyleVO;
        this.label = str2;
        this.icon = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionIconValueVO(String str, List list, AcquisitionIconValueStyleVO acquisitionIconValueStyleVO, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        if ((i & 8) != 0) {
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 16) != 0) {
            int i4 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 35 / 0;
            }
            int i6 = 2 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        this(str, list, acquisitionIconValueStyleVO, str4, str5);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        List<String> list = this.notifyIds;
        AcquisitionIconValueStyleVO acquisitionIconValueStyleVO = this.styles;
        String str2 = this.label;
        String str3 = this.icon;
        StringBuilder sb = new StringBuilder("AcquisitionIconValueVO(uniqueId=");
        sb.append(str);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", styles=");
        sb.append(acquisitionIconValueStyleVO);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.uniqueId.hashCode();
        int iHashCode3 = this.notifyIds.hashCode();
        int iHashCode4 = this.styles.hashCode();
        String str = this.label;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 / 2;
            }
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.icon;
        int iHashCode5 = (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0);
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionIconValueStyleVO getStyles() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionIconValueStyleVO acquisitionIconValueStyleVO = this.styles;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionIconValueStyleVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        List<String> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.notifyIds;
            int i4 = 76 / 0;
        } else {
            list = this.notifyIds;
        }
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionIconValueVO)) {
            return false;
        }
        AcquisitionIconValueVO acquisitionIconValueVO = (AcquisitionIconValueVO) other;
        if (Intrinsics.areEqual(this.uniqueId, acquisitionIconValueVO.uniqueId)) {
            if (Intrinsics.areEqual(this.notifyIds, acquisitionIconValueVO.notifyIds)) {
                return this.styles == acquisitionIconValueVO.styles && Intrinsics.areEqual(this.label, acquisitionIconValueVO.label) && Intrinsics.areEqual(this.icon, acquisitionIconValueVO.icon);
            }
            int i4 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ColorUtilsCompanion + 97;
        int i7 = i6 % 128;
        IsEnabledMessage = i7;
        boolean z = i6 % 2 != 0;
        int i8 = i7 + 123;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return z;
    }

    public final AcquisitionIconValueVO copy(String uniqueId, List<String> notifyIds, AcquisitionIconValueStyleVO styles, String label, String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(styles, "");
        AcquisitionIconValueVO acquisitionIconValueVO = new AcquisitionIconValueVO(uniqueId, notifyIds, styles, label, icon);
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionIconValueVO;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionIconValueStyleVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionIconValueStyleVO acquisitionIconValueStyleVO = this.styles;
        int i4 = i2 + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionIconValueStyleVO;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.notifyIds;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i2 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionIconValueVO copy$default(AcquisitionIconValueVO acquisitionIconValueVO, String str, List list, AcquisitionIconValueStyleVO acquisitionIconValueStyleVO, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = acquisitionIconValueVO.uniqueId;
            int i6 = i3 + 23;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            list = acquisitionIconValueVO.notifyIds;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            int i8 = i3 + 83;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            acquisitionIconValueStyleVO = acquisitionIconValueVO.styles;
        }
        AcquisitionIconValueStyleVO acquisitionIconValueStyleVO2 = acquisitionIconValueStyleVO;
        if ((i & 8) != 0) {
            str2 = acquisitionIconValueVO.label;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = acquisitionIconValueVO.icon;
        }
        return acquisitionIconValueVO.copy(str4, list2, acquisitionIconValueStyleVO2, str5, str3);
    }
}
