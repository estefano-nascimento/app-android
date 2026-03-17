package br.com.xpinc.acquisition.components.step.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import com.xpinc.soma.stepper.models.SomaStepVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "data", "icon", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lcom/xpinc/soma/stepper/models/SomaStepVO;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component3", "()Lcom/xpinc/soma/stepper/models/SomaStepVO;", "component4", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lcom/xpinc/soma/stepper/models/SomaStepVO;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "getData", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionStepVO implements AcquisitionComponentVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final SomaStepVO data;
    private final String icon;
    private final AcquisitionComponentStylesVO styles;
    private final String uniqueId;

    public AcquisitionStepVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, SomaStepVO somaStepVO, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(somaStepVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.data = somaStepVO;
        this.icon = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        SomaStepVO somaStepVO = this.data;
        String str2 = this.icon;
        StringBuilder sb = new StringBuilder("AcquisitionStepVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", data=");
        sb.append(somaStepVO);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.uniqueId.hashCode() * 31) + this.styles.hashCode()) * 31) + this.data.hashCode()) * 31) + this.icon.hashCode();
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i2 + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaStepVO getData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaStepVO somaStepVO = this.data;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return somaStepVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 119;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof AcquisitionStepVO) {
            AcquisitionStepVO acquisitionStepVO = (AcquisitionStepVO) other;
            return Intrinsics.areEqual(this.uniqueId, acquisitionStepVO.uniqueId) && Intrinsics.areEqual(this.styles, acquisitionStepVO.styles) && !(Intrinsics.areEqual(this.data, acquisitionStepVO.data) ^ true) && Intrinsics.areEqual(this.icon, acquisitionStepVO.icon);
        }
        int i7 = i3 + 119;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AcquisitionStepVO copy(String uniqueId, AcquisitionComponentStylesVO styles, SomaStepVO data, String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(data, "");
        Intrinsics.checkNotNullParameter(icon, "");
        AcquisitionStepVO acquisitionStepVO = new AcquisitionStepVO(uniqueId, styles, data, icon);
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionStepVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaStepVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaStepVO somaStepVO = this.data;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return somaStepVO;
        }
        throw null;
    }

    public final AcquisitionComponentStylesVO component2() {
        AcquisitionComponentStylesVO acquisitionComponentStylesVO;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            acquisitionComponentStylesVO = this.styles;
            int i4 = 44 / 0;
        } else {
            acquisitionComponentStylesVO = this.styles;
        }
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionStepVO copy$default(AcquisitionStepVO acquisitionStepVO, String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, SomaStepVO somaStepVO, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 35;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = acquisitionStepVO.uniqueId;
            int i5 = i4 + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            acquisitionComponentStylesVO = acquisitionStepVO.styles;
        }
        if ((i & 4) != 0) {
            somaStepVO = acquisitionStepVO.data;
        }
        if ((i & 8) != 0) {
            str2 = acquisitionStepVO.icon;
        }
        return acquisitionStepVO.copy(str, acquisitionComponentStylesVO, somaStepVO, str2);
    }
}
