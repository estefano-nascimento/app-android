package br.com.xpinc.acquisition.components.divider.model;

import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JL\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b(\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0017"}, d2 = {"Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", TtmlNode.ATTR_TTS_COLOR, "", "dp", "barHeight", "Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "bounds", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/lang/String;IILbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component3", "component4", "()I", "component5", "component6", "()Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/lang/String;IILbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;)Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "getColor", "I", "getDp", "getBarHeight", "Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "getBounds", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDividerVO implements AcquisitionComponentVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final int barHeight;
    private final AcquisitionBoundsVO bounds;
    private final String color;
    private final int dp;
    private final AcquisitionComponentStylesVO styles;
    private final String uniqueId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEFAULT_COLOR = "soma_color_neutral_light_2";
    private static final AcquisitionDividerVO DEFAULT = new AcquisitionDividerVO("", AcquisitionComponentStylesVO.INSTANCE.getDEFAULT(), DEFAULT_COLOR, R.dimen.Messages_gKt, R.dimen.IsEnabledMessage, AcquisitionBoundsVO.INSTANCE.getDEFAULT());

    public AcquisitionDividerVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, String str2, int i, int i2, AcquisitionBoundsVO acquisitionBoundsVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(acquisitionBoundsVO, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.color = str2;
        this.dp = i;
        this.barHeight = i2;
        this.bounds = acquisitionBoundsVO;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO$Companion;", "", "<init>", "()V", "", "DEFAULT_COLOR", "Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public final AcquisitionDividerVO getDEFAULT() {
            AcquisitionDividerVO acquisitionDividerVOAccess$getDEFAULT$cp;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                acquisitionDividerVOAccess$getDEFAULT$cp = AcquisitionDividerVO.access$getDEFAULT$cp();
                int i3 = 62 / 0;
            } else {
                acquisitionDividerVOAccess$getDEFAULT$cp = AcquisitionDividerVO.access$getDEFAULT$cp();
            }
            int i4 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionDividerVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 109;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        String str2 = this.color;
        int i2 = this.dp;
        int i3 = this.barHeight;
        AcquisitionBoundsVO acquisitionBoundsVO = this.bounds;
        StringBuilder sb = new StringBuilder("AcquisitionDividerVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", color=");
        sb.append(str2);
        sb.append(", dp=");
        sb.append(i2);
        sb.append(", barHeight=");
        sb.append(i3);
        sb.append(", bounds=");
        sb.append(acquisitionBoundsVO);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtilsCompanion + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.uniqueId.hashCode() * 31) + this.styles.hashCode()) * 31) + this.color.hashCode()) * 31) + this.dp) * 31) + this.barHeight) * 31) + this.bounds.hashCode();
        int i4 = ColorUtilsCompanion + 1;
        FlutterError = i4 % 128;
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
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    public final int getDp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.dp;
        int i6 = i2 + 79;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 80 / 0;
        }
        return i5;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionBoundsVO getBounds() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionBoundsVO acquisitionBoundsVO = this.bounds;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionBoundsVO;
    }

    public final int getBarHeight() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.barHeight;
        int i6 = i3 + 121;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 119;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof AcquisitionDividerVO)) {
            int i3 = FlutterError + 51;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        AcquisitionDividerVO acquisitionDividerVO = (AcquisitionDividerVO) other;
        if (Intrinsics.areEqual(this.uniqueId, acquisitionDividerVO.uniqueId)) {
            if (!Intrinsics.areEqual(this.styles, acquisitionDividerVO.styles)) {
                int i5 = ColorUtilsCompanion + 109;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if ((!Intrinsics.areEqual(this.color, acquisitionDividerVO.color)) || this.dp != acquisitionDividerVO.dp || this.barHeight != acquisitionDividerVO.barHeight) {
                return false;
            }
            if (Intrinsics.areEqual(this.bounds, acquisitionDividerVO.bounds)) {
                return true;
            }
            int i7 = FlutterError + 5;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        return false;
    }

    public final AcquisitionDividerVO copy(String uniqueId, AcquisitionComponentStylesVO styles, String color, int dp, int barHeight, AcquisitionBoundsVO bounds) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(color, "");
        Intrinsics.checkNotNullParameter(bounds, "");
        AcquisitionDividerVO acquisitionDividerVO = new AcquisitionDividerVO(uniqueId, styles, color, dp, barHeight, bounds);
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionDividerVO;
    }

    public final AcquisitionBoundsVO component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bounds;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.barHeight;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.dp;
        int i6 = i2 + 31;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionComponentStylesVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i4 = i2 + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionComponentStylesVO;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.uniqueId;
            int i4 = 26 / 0;
        } else {
            str = this.uniqueId;
        }
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionDividerVO copy$default(AcquisitionDividerVO acquisitionDividerVO, String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, String str2, int i, int i2, AcquisitionBoundsVO acquisitionBoundsVO, int i3, Object obj) {
        String str3;
        int i4;
        int i5 = 2 % 2;
        int i6 = FlutterError + 51;
        int i7 = i6 % 128;
        ColorUtilsCompanion = i7;
        String str4 = (i6 % 2 != 0 ? (i3 & 1) == 0 : (i3 & 1) == 0) ? str : acquisitionDividerVO.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2 = (i3 & 2) != 0 ? acquisitionDividerVO.styles : acquisitionComponentStylesVO;
        if ((i3 & 4) != 0) {
            int i8 = i7 + 111;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str3 = acquisitionDividerVO.color;
        } else {
            str3 = str2;
        }
        int i10 = (i3 & 8) != 0 ? acquisitionDividerVO.dp : i;
        if ((i3 & 16) != 0) {
            int i11 = FlutterError + 67;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            i4 = acquisitionDividerVO.barHeight;
            if (i12 == 0) {
                int i13 = 52 / 0;
            }
        } else {
            i4 = i2;
        }
        return acquisitionDividerVO.copy(str4, acquisitionComponentStylesVO2, str3, i10, i4, (i3 & 32) != 0 ? acquisitionDividerVO.bounds : acquisitionBoundsVO);
    }

    public static final /* synthetic */ AcquisitionDividerVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionDividerVO acquisitionDividerVO = DEFAULT;
        int i4 = i3 + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDividerVO;
    }
}
