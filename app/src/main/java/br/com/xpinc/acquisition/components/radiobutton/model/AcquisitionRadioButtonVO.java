package br.com.xpinc.acquisition.components.radiobutton.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BC\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014JX\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0012R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b*\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\u0019R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b/\u0010\u0014"}, d2 = {"Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;", "", "uniqueId", "", "notifyIds", "sendableData", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;", "rules", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonButtonsVO;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "()Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;", "component5", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component6", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/util/List;)Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Ljava/util/List;", "getNotifyIds", "getSendableData", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;", "getRules", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "getButtons"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRadioButtonVO implements AcquisitionComponentVO, AcquisitionDependencyVO, AcquisitionSendableDataVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final List<AcquisitionRadioButtonButtonsVO> buttons;
    private final List<String> notifyIds;
    private final AcquisitionRadioButtonRulesVO rules;
    private final String sendableData;
    private final AcquisitionComponentStylesVO styles;
    private final String uniqueId;

    public AcquisitionRadioButtonVO(String str, List<String> list, String str2, AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVO, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List<AcquisitionRadioButtonButtonsVO> list2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonRulesVO, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.uniqueId = str;
        this.notifyIds = list;
        this.sendableData = str2;
        this.rules = acquisitionRadioButtonRulesVO;
        this.styles = acquisitionComponentStylesVO;
        this.buttons = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        List<String> list = this.notifyIds;
        String str2 = this.sendableData;
        AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVO = this.rules;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        List<AcquisitionRadioButtonButtonsVO> list2 = this.buttons;
        StringBuilder sb = new StringBuilder("AcquisitionRadioButtonVO(uniqueId=");
        sb.append(str);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", sendableData=");
        sb.append(str2);
        sb.append(", rules=");
        sb.append(acquisitionRadioButtonRulesVO);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", buttons=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.uniqueId.hashCode() * 31) + this.notifyIds.hashCode()) * 31) + this.sendableData.hashCode()) * 31) + this.rules.hashCode()) * 31) + this.styles.hashCode()) * 31) + this.buttons.hashCode();
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return iHashCode;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO
    public final String getSendableData() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sendableData;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionRadioButtonRulesVO getRules() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rules;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.notifyIds;
        }
        throw null;
    }

    public final List<AcquisitionRadioButtonButtonsVO> getButtons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionRadioButtonButtonsVO> list = this.buttons;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionRadioButtonVO)) {
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionRadioButtonVO acquisitionRadioButtonVO = (AcquisitionRadioButtonVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionRadioButtonVO.uniqueId) || !Intrinsics.areEqual(this.notifyIds, acquisitionRadioButtonVO.notifyIds) || !Intrinsics.areEqual(this.sendableData, acquisitionRadioButtonVO.sendableData)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.rules, acquisitionRadioButtonVO.rules))) {
            return Intrinsics.areEqual(this.styles, acquisitionRadioButtonVO.styles) && Intrinsics.areEqual(this.buttons, acquisitionRadioButtonVO.buttons);
        }
        int i4 = IsEnabledMessageCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionRadioButtonVO copy(String uniqueId, List<String> notifyIds, String sendableData, AcquisitionRadioButtonRulesVO rules, AcquisitionComponentStylesVO styles, List<AcquisitionRadioButtonButtonsVO> buttons) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(sendableData, "");
        Intrinsics.checkNotNullParameter(rules, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(buttons, "");
        AcquisitionRadioButtonVO acquisitionRadioButtonVO = new AcquisitionRadioButtonVO(uniqueId, notifyIds, sendableData, rules, styles, buttons);
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionRadioButtonVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AcquisitionRadioButtonButtonsVO> component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttons;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentStylesVO component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return acquisitionComponentStylesVO;
    }

    public final AcquisitionRadioButtonRulesVO component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVO = this.rules;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionRadioButtonRulesVO;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.sendableData;
            int i4 = 93 / 0;
        } else {
            str = this.sendableData;
        }
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.notifyIds;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionRadioButtonVO copy$default(AcquisitionRadioButtonVO acquisitionRadioButtonVO, String str, List list, String str2, AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVO, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List list2, int i, Object obj) {
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = acquisitionRadioButtonVO.uniqueId;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            list = acquisitionRadioButtonVO.notifyIds;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 43;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str4 = acquisitionRadioButtonVO.sendableData;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = acquisitionRadioButtonVO.sendableData;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            int i6 = FlutterError + 13;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            acquisitionRadioButtonRulesVO = acquisitionRadioButtonVO.rules;
        }
        AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVO2 = acquisitionRadioButtonRulesVO;
        if ((i & 16) != 0) {
            int i8 = FlutterError + 19;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                acquisitionComponentStylesVO2 = acquisitionRadioButtonVO.styles;
                int i9 = 19 / 0;
            } else {
                acquisitionComponentStylesVO2 = acquisitionRadioButtonVO.styles;
            }
            acquisitionComponentStylesVO = acquisitionComponentStylesVO2;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVO3 = acquisitionComponentStylesVO;
        if ((i & 32) != 0) {
            list2 = acquisitionRadioButtonVO.buttons;
        }
        return acquisitionRadioButtonVO.copy(str3, list3, str5, acquisitionRadioButtonRulesVO2, acquisitionComponentStylesVO3, list2);
    }
}
