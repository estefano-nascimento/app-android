package br.com.xpinc.acquisition.components.cellwithicon.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "title", "description", "", "showDivider", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "getTitle", "getDescription", "Z", "getShowDivider", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionCellWithIconVO implements AcquisitionComponentVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionActionVO action;
    private final String description;
    private final boolean showDivider;
    private final String title;
    private final String uniqueId;

    public AcquisitionCellWithIconVO(String str, String str2, String str3, boolean z, AcquisitionActionVO acquisitionActionVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        this.uniqueId = str;
        this.title = str2;
        this.description = str3;
        this.showDivider = z;
        this.action = acquisitionActionVO;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        String str2 = this.title;
        String str3 = this.description;
        boolean z = this.showDivider;
        AcquisitionActionVO acquisitionActionVO = this.action;
        StringBuilder sb = new StringBuilder("AcquisitionCellWithIconVO(uniqueId=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", showDivider=");
        sb.append(z);
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.uniqueId.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showDivider)) * 31) + this.action.hashCode();
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.uniqueId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return str;
    }

    public final boolean getShowDivider() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showDivider;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i4 = i3 + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionActionVO;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionCellWithIconVO)) {
            int i4 = ColorUtils + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionCellWithIconVO acquisitionCellWithIconVO = (AcquisitionCellWithIconVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionCellWithIconVO.uniqueId) || !Intrinsics.areEqual(this.title, acquisitionCellWithIconVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, acquisitionCellWithIconVO.description)) {
            int i6 = ColorUtils + 7;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (this.showDivider != acquisitionCellWithIconVO.showDivider || !Intrinsics.areEqual(this.action, acquisitionCellWithIconVO.action)) {
            return false;
        }
        int i7 = IsEnabledMessageCompanion + 109;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 73 / 0;
        }
        return true;
    }

    public final AcquisitionCellWithIconVO copy(String uniqueId, String title, String description, boolean showDivider, AcquisitionActionVO action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(action, "");
        AcquisitionCellWithIconVO acquisitionCellWithIconVO = new AcquisitionCellWithIconVO(uniqueId, title, description, showDivider, action);
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return acquisitionCellWithIconVO;
    }

    public final AcquisitionActionVO component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.showDivider;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionCellWithIconVO copy$default(AcquisitionCellWithIconVO acquisitionCellWithIconVO, String str, String str2, String str3, boolean z, AcquisitionActionVO acquisitionActionVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 87;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = acquisitionCellWithIconVO.uniqueId;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            int i8 = i3 + 25;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str2 = acquisitionCellWithIconVO.title;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = acquisitionCellWithIconVO.description;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            z = acquisitionCellWithIconVO.showDivider;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            int i10 = IsEnabledMessageCompanion + 37;
            ColorUtils = i10 % 128;
            if (i10 % 2 != 0) {
                AcquisitionActionVO acquisitionActionVO2 = acquisitionCellWithIconVO.action;
                throw null;
            }
            acquisitionActionVO = acquisitionCellWithIconVO.action;
        }
        return acquisitionCellWithIconVO.copy(str4, str5, str6, z2, acquisitionActionVO);
    }
}
