package br.com.xpinc.acquisition.components.inputvalue.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0099\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0010\u0010&\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0010\u0010(\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010 J\u0010\u0010/\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u00180\bHÆ\u0003¢\u0006\u0004\b3\u0010$J\u0010\u00104\u001a\u00020\u001aHÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b6\u0010+J¶\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b7\u00108J\u001a\u0010;\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u000109HÖ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010>\u001a\u00020=HÖ\u0001¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b@\u0010 R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010\"R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010E\u001a\u0004\bF\u0010$R\u001a\u0010\n\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bG\u0010 R\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bH\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bI\u0010 R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\bK\u0010)R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\b\u0010\u0010+R\u001a\u0010\u0012\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010M\u001a\u0004\bN\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010A\u001a\u0004\bO\u0010 R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010P\u001a\u0004\bQ\u00100R\u001a\u0010\u0017\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010R\u001a\u0004\bS\u00102R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010E\u001a\u0004\bT\u0010$R\u001a\u0010\u001b\u001a\u00020\u001a8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010U\u001a\u0004\bV\u00105R\u001a\u0010\u001c\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010L\u001a\u0004\bW\u0010+"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "", "notifyIds", "sendableData", "title", "label", "", "initialValue", "", "isHidden", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "rules", "inputType", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "inputFeedback", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "carouselOptions", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;", "actionsOptions", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "roundType", "disabled", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;Ljava/util/List;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "component7", "()D", "component8", "()Z", "component9", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "component10", "component11", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "component12", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "component13", "component14", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "component15", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;Ljava/util/List;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;Z)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Ljava/util/List;", "getNotifyIds", "getSendableData", "getTitle", "getLabel", "D", "getInitialValue", "Z", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "getRules", "getInputType", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "getInputFeedback", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "getCarouselOptions", "getActionsOptions", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "getRoundType", "getDisabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputValueVO implements AcquisitionComponentVO, AcquisitionDependencyVO, AcquisitionSendableDataVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final List<AcquisitionInputActionsOptionsVO> actionsOptions;
    private final AcquisitionInputCarouselOptionsVO carouselOptions;
    private final boolean disabled;
    private final double initialValue;
    private final AcquisitionInputFeedbackVO inputFeedback;
    private final String inputType;
    private final boolean isHidden;
    private final String label;
    private final List<String> notifyIds;
    private final AcquisitionQuantityRoundType roundType;
    private final AcquisitionInputValueRulesVO rules;
    private final String sendableData;
    private final AcquisitionComponentStylesVO styles;
    private final String title;
    private final String uniqueId;

    public AcquisitionInputValueVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List<String> list, String str2, String str3, String str4, double d, boolean z, AcquisitionInputValueRulesVO acquisitionInputValueRulesVO, String str5, AcquisitionInputFeedbackVO acquisitionInputFeedbackVO, AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO, List<AcquisitionInputActionsOptionsVO> list2, AcquisitionQuantityRoundType acquisitionQuantityRoundType, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(acquisitionInputValueRulesVO, "");
        Intrinsics.checkNotNullParameter(acquisitionInputFeedbackVO, "");
        Intrinsics.checkNotNullParameter(acquisitionInputCarouselOptionsVO, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(acquisitionQuantityRoundType, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.notifyIds = list;
        this.sendableData = str2;
        this.title = str3;
        this.label = str4;
        this.initialValue = d;
        this.isHidden = z;
        this.rules = acquisitionInputValueRulesVO;
        this.inputType = str5;
        this.inputFeedback = acquisitionInputFeedbackVO;
        this.carouselOptions = acquisitionInputCarouselOptionsVO;
        this.actionsOptions = list2;
        this.roundType = acquisitionQuantityRoundType;
        this.disabled = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionInputValueVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List list, String str2, String str3, String str4, double d, boolean z, AcquisitionInputValueRulesVO acquisitionInputValueRulesVO, String str5, AcquisitionInputFeedbackVO acquisitionInputFeedbackVO, AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO, List list2, AcquisitionQuantityRoundType acquisitionQuantityRoundType, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        boolean z3;
        String str7;
        boolean z4;
        if ((i & 32) != 0) {
            int i2 = 2 % 2;
            str6 = null;
        } else {
            str6 = str4;
        }
        if ((i & 128) != 0) {
            int i3 = 2 % 2;
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i & 512) != 0) {
            int i4 = ColorUtilsCompanion + 49;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str7 = null;
        } else {
            str7 = str5;
        }
        AcquisitionQuantityRoundType acquisitionQuantityRoundType2 = (i & 8192) != 0 ? AcquisitionQuantityRoundType.FLOOR : acquisitionQuantityRoundType;
        if ((i & 16384) != 0) {
            int i7 = ColorUtilsCompanion + 25;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            z4 = false;
        } else {
            z4 = z2;
        }
        this(str, acquisitionComponentStylesVO, list, str2, str3, str6, d, z3, acquisitionInputValueRulesVO, str7, acquisitionInputFeedbackVO, acquisitionInputCarouselOptionsVO, list2, acquisitionQuantityRoundType2, z4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        List<String> list = this.notifyIds;
        String str2 = this.sendableData;
        String str3 = this.title;
        String str4 = this.label;
        double d = this.initialValue;
        boolean z = this.isHidden;
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = this.rules;
        String str5 = this.inputType;
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVO = this.inputFeedback;
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO = this.carouselOptions;
        List<AcquisitionInputActionsOptionsVO> list2 = this.actionsOptions;
        AcquisitionQuantityRoundType acquisitionQuantityRoundType = this.roundType;
        boolean z2 = this.disabled;
        StringBuilder sb = new StringBuilder("AcquisitionInputValueVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", sendableData=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", label=");
        sb.append(str4);
        sb.append(", initialValue=");
        sb.append(d);
        sb.append(", isHidden=");
        sb.append(z);
        sb.append(", rules=");
        sb.append(acquisitionInputValueRulesVO);
        sb.append(", inputType=");
        sb.append(str5);
        sb.append(", inputFeedback=");
        sb.append(acquisitionInputFeedbackVO);
        sb.append(", carouselOptions=");
        sb.append(acquisitionInputCarouselOptionsVO);
        sb.append(", actionsOptions=");
        sb.append(list2);
        sb.append(", roundType=");
        sb.append(acquisitionQuantityRoundType);
        sb.append(", disabled=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isHidden() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isHidden;
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.uniqueId.hashCode();
        int iHashCode3 = this.styles.hashCode();
        int iHashCode4 = this.notifyIds.hashCode();
        int iHashCode5 = this.sendableData.hashCode();
        int iHashCode6 = this.title.hashCode();
        String str = this.label;
        int iHashCode7 = 0;
        if (str == null) {
            int i4 = FlutterError + 99;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.initialValue);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.isHidden);
        int iHashCode8 = this.rules.hashCode();
        String str2 = this.inputType;
        if (str2 != null) {
            iHashCode7 = str2.hashCode();
            int i6 = ColorUtilsCompanion + 107;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((((((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iM) * 31) + iM2) * 31) + iHashCode8) * 31) + iHashCode7) * 31) + this.inputFeedback.hashCode()) * 31) + this.carouselOptions.hashCode()) * 31) + this.actionsOptions.hashCode()) * 31) + this.roundType.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.disabled);
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.uniqueId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 11 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i4 = i3 + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionComponentStylesVO;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO
    public final String getSendableData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.sendableData;
        int i4 = i3 + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionInputValueRulesVO getRules() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = this.rules;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return acquisitionInputValueRulesVO;
    }

    public final AcquisitionQuantityRoundType getRoundType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionQuantityRoundType acquisitionQuantityRoundType = this.roundType;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionQuantityRoundType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.notifyIds;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public final String getInputType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.inputType;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionInputFeedbackVO getInputFeedback() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVO = this.inputFeedback;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionInputFeedbackVO;
    }

    public final double getInitialValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.initialValue;
        int i4 = i2 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean getDisabled() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.disabled;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AcquisitionInputCarouselOptionsVO getCarouselOptions() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO = this.carouselOptions;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionInputCarouselOptionsVO;
    }

    public final List<AcquisitionInputActionsOptionsVO> getActionsOptions() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionInputActionsOptionsVO> list = this.actionsOptions;
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionInputValueVO)) {
            return false;
        }
        AcquisitionInputValueVO acquisitionInputValueVO = (AcquisitionInputValueVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionInputValueVO.uniqueId)) {
            int i2 = ColorUtilsCompanion + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.styles, acquisitionInputValueVO.styles)) {
            int i4 = ColorUtilsCompanion + 67;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.notifyIds, acquisitionInputValueVO.notifyIds) || !Intrinsics.areEqual(this.sendableData, acquisitionInputValueVO.sendableData)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionInputValueVO.title)) {
            int i6 = FlutterError + 67;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.label, acquisitionInputValueVO.label)) {
            int i8 = ColorUtilsCompanion + 95;
            FlutterError = i8 % 128;
            return i8 % 2 != 0;
        }
        if (Double.compare(this.initialValue, acquisitionInputValueVO.initialValue) != 0) {
            int i9 = ColorUtilsCompanion + 19;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.isHidden != acquisitionInputValueVO.isHidden) {
            return false;
        }
        if (!Intrinsics.areEqual(this.rules, acquisitionInputValueVO.rules)) {
            int i11 = FlutterError + 87;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.inputType, acquisitionInputValueVO.inputType)) {
            int i13 = ColorUtilsCompanion + 9;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.inputFeedback, acquisitionInputValueVO.inputFeedback)) {
            int i15 = ColorUtilsCompanion + 83;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.carouselOptions, acquisitionInputValueVO.carouselOptions))) {
            if (!(!Intrinsics.areEqual(this.actionsOptions, acquisitionInputValueVO.actionsOptions))) {
                if (this.roundType == acquisitionInputValueVO.roundType) {
                    return this.disabled == acquisitionInputValueVO.disabled;
                }
                int i17 = FlutterError + 13;
                ColorUtilsCompanion = i17 % 128;
                int i18 = i17 % 2;
                return false;
            }
            int i19 = ColorUtilsCompanion + 13;
            FlutterError = i19 % 128;
            int i20 = i19 % 2;
        }
        return false;
    }

    public final AcquisitionInputValueVO copy(String uniqueId, AcquisitionComponentStylesVO styles, List<String> notifyIds, String sendableData, String title, String label, double initialValue, boolean isHidden, AcquisitionInputValueRulesVO rules, String inputType, AcquisitionInputFeedbackVO inputFeedback, AcquisitionInputCarouselOptionsVO carouselOptions, List<AcquisitionInputActionsOptionsVO> actionsOptions, AcquisitionQuantityRoundType roundType, boolean disabled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(sendableData, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(rules, "");
        Intrinsics.checkNotNullParameter(inputFeedback, "");
        Intrinsics.checkNotNullParameter(carouselOptions, "");
        Intrinsics.checkNotNullParameter(actionsOptions, "");
        Intrinsics.checkNotNullParameter(roundType, "");
        AcquisitionInputValueVO acquisitionInputValueVO = new AcquisitionInputValueVO(uniqueId, styles, notifyIds, sendableData, title, label, initialValue, isHidden, rules, inputType, inputFeedback, carouselOptions, actionsOptions, roundType, disabled);
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionInputValueVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionInputValueRulesVO component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rules;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isHidden;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.initialValue;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 20 / 0;
        }
        return d;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sendableData;
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.notifyIds;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return list;
    }

    public final AcquisitionComponentStylesVO component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    public final boolean component15() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.disabled;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AcquisitionQuantityRoundType component14() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionQuantityRoundType acquisitionQuantityRoundType = this.roundType;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionQuantityRoundType;
    }

    public final List<AcquisitionInputActionsOptionsVO> component13() {
        List<AcquisitionInputActionsOptionsVO> list;
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            list = this.actionsOptions;
            int i4 = 93 / 0;
        } else {
            list = this.actionsOptions;
        }
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final AcquisitionInputCarouselOptionsVO component12() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO = this.carouselOptions;
        int i4 = i2 + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return acquisitionInputCarouselOptionsVO;
    }

    public final AcquisitionInputFeedbackVO component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVO = this.inputFeedback;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return acquisitionInputFeedbackVO;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.inputType;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionInputValueVO copy$default(AcquisitionInputValueVO acquisitionInputValueVO, String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List list, String str2, String str3, String str4, double d, boolean z, AcquisitionInputValueRulesVO acquisitionInputValueRulesVO, String str5, AcquisitionInputFeedbackVO acquisitionInputFeedbackVO, AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO, List list2, AcquisitionQuantityRoundType acquisitionQuantityRoundType, boolean z2, int i, Object obj) {
        List list3;
        String str6;
        String str7;
        double d2;
        boolean z3;
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO2;
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO2;
        List list4;
        AcquisitionQuantityRoundType acquisitionQuantityRoundType2;
        boolean z4;
        int i2 = 2 % 2;
        int i3 = FlutterError + 93;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        String str8 = (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : acquisitionInputValueVO.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2 = (i & 2) != 0 ? acquisitionInputValueVO.styles : acquisitionComponentStylesVO;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i5 = i4 + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                List<String> list5 = acquisitionInputValueVO.notifyIds;
                throw null;
            }
            list3 = acquisitionInputValueVO.notifyIds;
        } else {
            list3 = list;
        }
        if ((i & 8) != 0) {
            int i6 = FlutterError + 59;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str6 = acquisitionInputValueVO.sendableData;
        } else {
            str6 = str2;
        }
        if ((i & 16) != 0) {
            int i8 = ColorUtilsCompanion + 103;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                str7 = acquisitionInputValueVO.title;
                int i9 = 19 / 0;
            } else {
                str7 = acquisitionInputValueVO.title;
            }
        } else {
            str7 = str3;
        }
        String str9 = (i & 32) != 0 ? acquisitionInputValueVO.label : str4;
        if ((i & 64) != 0) {
            int i10 = ColorUtilsCompanion + 67;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            d2 = acquisitionInputValueVO.initialValue;
        } else {
            d2 = d;
        }
        if ((i & 128) != 0) {
            int i12 = FlutterError + 35;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                boolean z5 = acquisitionInputValueVO.isHidden;
                obj2.hashCode();
                throw null;
            }
            z3 = acquisitionInputValueVO.isHidden;
        } else {
            z3 = z;
        }
        if ((i & 256) != 0) {
            acquisitionInputValueRulesVO2 = acquisitionInputValueVO.rules;
            int i13 = FlutterError + 61;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
        } else {
            acquisitionInputValueRulesVO2 = acquisitionInputValueRulesVO;
        }
        String str10 = (i & 512) != 0 ? acquisitionInputValueVO.inputType : str5;
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVO2 = (i & 1024) != 0 ? acquisitionInputValueVO.inputFeedback : acquisitionInputFeedbackVO;
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO3 = (i & 2048) != 0 ? acquisitionInputValueVO.carouselOptions : acquisitionInputCarouselOptionsVO;
        if ((i & 4096) != 0) {
            int i15 = ColorUtilsCompanion + 123;
            acquisitionInputCarouselOptionsVO2 = acquisitionInputCarouselOptionsVO3;
            FlutterError = i15 % 128;
            if (i15 % 2 != 0) {
                List<AcquisitionInputActionsOptionsVO> list6 = acquisitionInputValueVO.actionsOptions;
                throw null;
            }
            list4 = acquisitionInputValueVO.actionsOptions;
        } else {
            acquisitionInputCarouselOptionsVO2 = acquisitionInputCarouselOptionsVO3;
            list4 = list2;
        }
        AcquisitionQuantityRoundType acquisitionQuantityRoundType3 = (i & 8192) != 0 ? acquisitionInputValueVO.roundType : acquisitionQuantityRoundType;
        if ((i & 16384) != 0) {
            int i16 = ColorUtilsCompanion + 89;
            acquisitionQuantityRoundType2 = acquisitionQuantityRoundType3;
            FlutterError = i16 % 128;
            if (i16 % 2 != 0) {
                z4 = acquisitionInputValueVO.disabled;
                int i17 = 16 / 0;
            } else {
                z4 = acquisitionInputValueVO.disabled;
            }
        } else {
            acquisitionQuantityRoundType2 = acquisitionQuantityRoundType3;
            z4 = z2;
        }
        return acquisitionInputValueVO.copy(str8, acquisitionComponentStylesVO2, list3, str6, str7, str9, d2, z3, acquisitionInputValueRulesVO2, str10, acquisitionInputFeedbackVO2, acquisitionInputCarouselOptionsVO2, list4, acquisitionQuantityRoundType2, z4);
    }
}
