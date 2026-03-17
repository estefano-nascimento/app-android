package br.com.xpinc.acquisition.components.radiobutton.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\\\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b)\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b*\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b\n\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010\u001a"}, d2 = {"Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonButtonsVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "", "uniqueId", "", "notifyIds", "optionId", "title", "", "isSelected", "showDivider", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonSubtitleVO;", "subtitleValue", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZLbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonSubtitleVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "()Z", "component6", "component7", "()Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonSubtitleVO;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZLbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonSubtitleVO;)Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonButtonsVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Ljava/util/List;", "getNotifyIds", "getOptionId", "getTitle", "Z", "getShowDivider", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonSubtitleVO;", "getSubtitleValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRadioButtonButtonsVO implements AcquisitionComponentVO, AcquisitionDependencyVO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final boolean isSelected;
    private final List<String> notifyIds;
    private final String optionId;
    private final boolean showDivider;
    private final AcquisitionRadioButtonSubtitleVO subtitleValue;
    private final String title;
    private final String uniqueId;

    public AcquisitionRadioButtonButtonsVO(String str, List<String> list, String str2, String str3, boolean z, boolean z2, AcquisitionRadioButtonSubtitleVO acquisitionRadioButtonSubtitleVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonSubtitleVO, "");
        this.uniqueId = str;
        this.notifyIds = list;
        this.optionId = str2;
        this.title = str3;
        this.isSelected = z;
        this.showDivider = z2;
        this.subtitleValue = acquisitionRadioButtonSubtitleVO;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        List<String> list = this.notifyIds;
        String str2 = this.optionId;
        String str3 = this.title;
        boolean z = this.isSelected;
        boolean z2 = this.showDivider;
        AcquisitionRadioButtonSubtitleVO acquisitionRadioButtonSubtitleVO = this.subtitleValue;
        StringBuilder sb = new StringBuilder("AcquisitionRadioButtonButtonsVO(uniqueId=");
        sb.append(str);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", optionId=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(", showDivider=");
        sb.append(z2);
        sb.append(", subtitleValue=");
        sb.append(acquisitionRadioButtonSubtitleVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isSelected;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.uniqueId.hashCode() * 31) + this.notifyIds.hashCode()) * 31) + this.optionId.hashCode()) * 31) + this.title.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSelected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showDivider)) * 31) + this.subtitleValue.hashCode();
        int i4 = ColorUtils + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return iHashCode;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionRadioButtonSubtitleVO getSubtitleValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRadioButtonSubtitleVO acquisitionRadioButtonSubtitleVO = this.subtitleValue;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return acquisitionRadioButtonSubtitleVO;
    }

    public final boolean getShowDivider() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.showDivider;
        int i4 = i2 + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return z;
    }

    public final String getOptionId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.optionId;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<String> list = this.notifyIds;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionRadioButtonButtonsVO)) {
            int i4 = i2 + 65;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        AcquisitionRadioButtonButtonsVO acquisitionRadioButtonButtonsVO = (AcquisitionRadioButtonButtonsVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionRadioButtonButtonsVO.uniqueId) || !Intrinsics.areEqual(this.notifyIds, acquisitionRadioButtonButtonsVO.notifyIds) || !Intrinsics.areEqual(this.optionId, acquisitionRadioButtonButtonsVO.optionId) || !Intrinsics.areEqual(this.title, acquisitionRadioButtonButtonsVO.title)) {
            return false;
        }
        if (this.isSelected != acquisitionRadioButtonButtonsVO.isSelected) {
            int i5 = ColorUtils + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.showDivider != acquisitionRadioButtonButtonsVO.showDivider) {
            return false;
        }
        if (Intrinsics.areEqual(this.subtitleValue, acquisitionRadioButtonButtonsVO.subtitleValue)) {
            return true;
        }
        int i7 = FlutterError + 69;
        int i8 = i7 % 128;
        ColorUtils = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 39;
        FlutterError = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 45 / 0;
        }
        return false;
    }

    public final AcquisitionRadioButtonButtonsVO copy(String uniqueId, List<String> notifyIds, String optionId, String title, boolean isSelected, boolean showDivider, AcquisitionRadioButtonSubtitleVO subtitleValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(optionId, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitleValue, "");
        AcquisitionRadioButtonButtonsVO acquisitionRadioButtonButtonsVO = new AcquisitionRadioButtonButtonsVO(uniqueId, notifyIds, optionId, title, isSelected, showDivider, subtitleValue);
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRadioButtonButtonsVO;
    }

    public final AcquisitionRadioButtonSubtitleVO component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionRadioButtonSubtitleVO acquisitionRadioButtonSubtitleVO = this.subtitleValue;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionRadioButtonSubtitleVO;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showDivider;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isSelected;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.optionId;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.notifyIds;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionRadioButtonButtonsVO copy$default(AcquisitionRadioButtonButtonsVO acquisitionRadioButtonButtonsVO, String str, List list, String str2, String str3, boolean z, boolean z2, AcquisitionRadioButtonSubtitleVO acquisitionRadioButtonSubtitleVO, int i, Object obj) {
        String str4;
        List list2;
        String str5;
        boolean z3;
        boolean z4;
        AcquisitionRadioButtonSubtitleVO acquisitionRadioButtonSubtitleVO2;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 61;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str6 = acquisitionRadioButtonButtonsVO.uniqueId;
                obj2.hashCode();
                throw null;
            }
            str4 = acquisitionRadioButtonButtonsVO.uniqueId;
        } else {
            str4 = str;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 31;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                List<String> list3 = acquisitionRadioButtonButtonsVO.notifyIds;
                obj2.hashCode();
                throw null;
            }
            list2 = acquisitionRadioButtonButtonsVO.notifyIds;
        } else {
            list2 = list;
        }
        String str7 = (i & 4) != 0 ? acquisitionRadioButtonButtonsVO.optionId : str2;
        if ((i & 8) != 0) {
            int i8 = i4 + 37;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str5 = acquisitionRadioButtonButtonsVO.title;
            int i10 = i4 + 43;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str5 = str3;
        }
        if ((i & 16) != 0) {
            int i12 = i4 + 51;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            z3 = acquisitionRadioButtonButtonsVO.isSelected;
        } else {
            z3 = z;
        }
        if ((i & 32) != 0) {
            z4 = acquisitionRadioButtonButtonsVO.showDivider;
            int i14 = i4 + 93;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
        } else {
            z4 = z2;
        }
        if ((i & 64) != 0) {
            int i16 = i4 + 17;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            acquisitionRadioButtonSubtitleVO2 = acquisitionRadioButtonButtonsVO.subtitleValue;
            if (i17 == 0) {
                int i18 = 85 / 0;
            }
        } else {
            acquisitionRadioButtonSubtitleVO2 = acquisitionRadioButtonSubtitleVO;
        }
        return acquisitionRadioButtonButtonsVO.copy(str4, list2, str7, str5, z3, z4, acquisitionRadioButtonSubtitleVO2);
    }
}
