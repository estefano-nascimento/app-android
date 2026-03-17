package br.com.xpinc.acquisition.components.dialog.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJp\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b(\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0013R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b/\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b0\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b1\u0010\u0013R\u001a\u0010\f\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b2\u0010\u0013R\u001a\u0010\r\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b3\u0010\u0013R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b\u000f\u0010\u001e"}, d2 = {"Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "", "uniqueId", "", "notifyIds", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "title", "message", "actionIcon", "infoIcon", "infoIconColor", "", "isHidden", "<init>", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component4", "component5", "component6", "component7", "component8", "component9", "()Z", "copy", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Ljava/util/List;", "getNotifyIds", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "getTitle", "getMessage", "getActionIcon", "getInfoIcon", "getInfoIconColor", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDialogVO implements AcquisitionComponentVO, AcquisitionDependencyVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String actionIcon;
    private final String infoIcon;
    private final String infoIconColor;
    private final boolean isHidden;
    private final String message;
    private final List<String> notifyIds;
    private final AcquisitionComponentStylesVO styles;
    private final String title;
    private final String uniqueId;

    public AcquisitionDialogVO(String str, List<String> list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, String str2, String str3, String str4, String str5, String str6, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.uniqueId = str;
        this.notifyIds = list;
        this.styles = acquisitionComponentStylesVO;
        this.title = str2;
        this.message = str3;
        this.actionIcon = str4;
        this.infoIcon = str5;
        this.infoIconColor = str6;
        this.isHidden = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        List<String> list = this.notifyIds;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        String str2 = this.title;
        String str3 = this.message;
        String str4 = this.actionIcon;
        String str5 = this.infoIcon;
        String str6 = this.infoIconColor;
        boolean z = this.isHidden;
        StringBuilder sb = new StringBuilder("AcquisitionDialogVO(uniqueId=");
        sb.append(str);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", message=");
        sb.append(str3);
        sb.append(", actionIcon=");
        sb.append(str4);
        sb.append(", infoIcon=");
        sb.append(str5);
        sb.append(", infoIconColor=");
        sb.append(str6);
        sb.append(", isHidden=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 50 / 0;
        }
        return string;
    }

    public final boolean isHidden() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isHidden;
            int i4 = 84 / 0;
        } else {
            z = this.isHidden;
        }
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((this.uniqueId.hashCode() * 31) + this.notifyIds.hashCode()) * 31) + this.styles.hashCode()) * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.actionIcon.hashCode()) * 31) + this.infoIcon.hashCode()) * 31) + this.infoIconColor.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isHidden);
        int i4 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return acquisitionComponentStylesVO;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.notifyIds;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfoIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.infoIconColor;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfoIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.infoIcon;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getActionIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.actionIcon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionDialogVO)) {
            return false;
        }
        AcquisitionDialogVO acquisitionDialogVO = (AcquisitionDialogVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionDialogVO.uniqueId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.notifyIds, acquisitionDialogVO.notifyIds)) {
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.styles, acquisitionDialogVO.styles)) {
            int i4 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionDialogVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.message, acquisitionDialogVO.message)) {
            int i5 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.actionIcon, acquisitionDialogVO.actionIcon)) {
            int i6 = ColorUtilsCompanion + 103;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.infoIcon, acquisitionDialogVO.infoIcon)) {
            return Intrinsics.areEqual(this.infoIconColor, acquisitionDialogVO.infoIconColor) && this.isHidden == acquisitionDialogVO.isHidden;
        }
        int i7 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i7 % 128;
        return i7 % 2 == 0;
    }

    public final AcquisitionDialogVO copy(String uniqueId, List<String> notifyIds, AcquisitionComponentStylesVO styles, String title, String message, String actionIcon, String infoIcon, String infoIconColor, boolean isHidden) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(actionIcon, "");
        Intrinsics.checkNotNullParameter(infoIcon, "");
        Intrinsics.checkNotNullParameter(infoIconColor, "");
        AcquisitionDialogVO acquisitionDialogVO = new AcquisitionDialogVO(uniqueId, notifyIds, styles, title, message, actionIcon, infoIcon, infoIconColor, isHidden);
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionDialogVO;
        }
        throw null;
    }

    public final boolean component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isHidden;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.infoIconColor;
        int i4 = i2 + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.infoIcon;
        int i5 = i3 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    public final String component6() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.actionIcon;
            int i4 = 38 / 0;
        } else {
            str = this.actionIcon;
        }
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public final AcquisitionComponentStylesVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.styles;
        }
        throw null;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<String> list = this.notifyIds;
        int i4 = i3 + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionDialogVO copy$default(AcquisitionDialogVO acquisitionDialogVO, String str, List list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
        String str7;
        String str8;
        int i2 = 2 % 2;
        String str9 = (i & 1) != 0 ? acquisitionDialogVO.uniqueId : str;
        List list2 = (i & 2) != 0 ? acquisitionDialogVO.notifyIds : list;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2 = (i & 4) != 0 ? acquisitionDialogVO.styles : acquisitionComponentStylesVO;
        if ((i & 8) != 0) {
            str7 = acquisitionDialogVO.title;
            int i3 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str7 = str2;
        }
        String str10 = (i & 16) != 0 ? acquisitionDialogVO.message : str3;
        String str11 = (i & 32) != 0 ? acquisitionDialogVO.actionIcon : str4;
        String str12 = (i & 64) != 0 ? acquisitionDialogVO.infoIcon : str5;
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str8 = acquisitionDialogVO.infoIconColor;
        } else {
            str8 = str6;
        }
        return acquisitionDialogVO.copy(str9, list2, acquisitionComponentStylesVO2, str7, str10, str11, str12, str8, (i & 256) != 0 ? acquisitionDialogVO.isHidden : z);
    }
}
