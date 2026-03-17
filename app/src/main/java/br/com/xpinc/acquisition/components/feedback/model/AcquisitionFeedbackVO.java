package br.com.xpinc.acquisition.components.feedback.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;", "styles", "title", "formId", "category", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;", "getStyles", "getTitle", "getFormId", "getCategory"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionFeedbackVO implements AcquisitionComponentVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String category;
    private final String formId;
    private final AcquisitionFeedbackStyleVO styles;
    private final String title;
    private final String uniqueId;

    public AcquisitionFeedbackVO(String str, AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVO, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionFeedbackStyleVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.uniqueId = str;
        this.styles = acquisitionFeedbackStyleVO;
        this.title = str2;
        this.formId = str3;
        this.category = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVO = this.styles;
        String str2 = this.title;
        String str3 = this.formId;
        String str4 = this.category;
        StringBuilder sb = new StringBuilder("AcquisitionFeedbackVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionFeedbackStyleVO);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", formId=");
        sb.append(str3);
        sb.append(", category=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.uniqueId.hashCode() * 31) + this.styles.hashCode()) * 31) + this.title.hashCode()) * 31) + this.formId.hashCode()) * 31) + this.category.hashCode();
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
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
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i3 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionFeedbackStyleVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.styles;
        }
        throw null;
    }

    public final String getFormId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.formId;
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        return str;
    }

    public final String getCategory() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.category;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 15;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof AcquisitionFeedbackVO)) {
            return false;
        }
        AcquisitionFeedbackVO acquisitionFeedbackVO = (AcquisitionFeedbackVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionFeedbackVO.uniqueId)) {
            return false;
        }
        if (this.styles != acquisitionFeedbackVO.styles) {
            int i3 = ColorUtils + 81;
            ColorUtilsCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionFeedbackVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.formId, acquisitionFeedbackVO.formId)) {
            return Intrinsics.areEqual(this.category, acquisitionFeedbackVO.category);
        }
        int i4 = ColorUtilsCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionFeedbackVO copy(String uniqueId, AcquisitionFeedbackStyleVO styles, String title, String formId, String category) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(formId, "");
        Intrinsics.checkNotNullParameter(category, "");
        AcquisitionFeedbackVO acquisitionFeedbackVO = new AcquisitionFeedbackVO(uniqueId, styles, title, formId, category);
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFeedbackVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.category;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.formId;
        int i4 = i2 + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionFeedbackStyleVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVO = this.styles;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionFeedbackStyleVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionFeedbackVO copy$default(AcquisitionFeedbackVO acquisitionFeedbackVO, String str, AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVO, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 29;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                str = acquisitionFeedbackVO.uniqueId;
                int i7 = 22 / 0;
            } else {
                str = acquisitionFeedbackVO.uniqueId;
            }
        }
        String str5 = str;
        if ((i & 2) != 0) {
            acquisitionFeedbackStyleVO = acquisitionFeedbackVO.styles;
        }
        AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVO2 = acquisitionFeedbackStyleVO;
        if ((i & 4) != 0) {
            int i8 = i3 + 61;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            str2 = acquisitionFeedbackVO.title;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            int i10 = ColorUtilsCompanion + 29;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            str3 = acquisitionFeedbackVO.formId;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = acquisitionFeedbackVO.category;
        }
        return acquisitionFeedbackVO.copy(str5, acquisitionFeedbackStyleVO2, str6, str7, str4);
    }
}
