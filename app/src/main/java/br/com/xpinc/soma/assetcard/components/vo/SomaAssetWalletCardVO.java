package br.com.xpinc.soma.assetcard.components.vo;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J^\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0013R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0015R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b*\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b-\u0010\u0018"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "", "Lcom/xpinc/soma/view/StateComponent$State;", "state", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "header", "", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;", "bodyItems", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardButtonVO;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "", "action", "footerInfo", "<init>", "(Lcom/xpinc/soma/view/StateComponent$State;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/xpinc/soma/view/StateComponent$State;", "component2", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "component3", "()Ljava/util/List;", "component4", "component5", "()Ljava/lang/String;", "component6", "copy", "(Lcom/xpinc/soma/view/StateComponent$State;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lcom/xpinc/soma/view/StateComponent$State;", "getState", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "getHeader", "Ljava/util/List;", "getBodyItems", "getButtons", "Ljava/lang/String;", "getAction", "getFooterInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssetWalletCardVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final List<SomaAssertCardBodyItemVO> bodyItems;
    private final List<SomaAssertCardButtonVO> buttons;
    private final String footerInfo;
    private final SomaAssetCardSimpleHeaderVO header;
    private final StateComponent.State state;

    public SomaAssetWalletCardVO(StateComponent.State state, SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO, List<SomaAssertCardBodyItemVO> list, List<SomaAssertCardButtonVO> list2, String str, String str2) {
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.state = state;
        this.header = somaAssetCardSimpleHeaderVO;
        this.bodyItems = list;
        this.buttons = list2;
        this.action = str;
        this.footerInfo = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetWalletCardVO(StateComponent.State state, SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO, List list, List list2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO2;
        List listEmptyList;
        List listEmptyList2;
        String str3;
        String str4 = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            somaAssetCardSimpleHeaderVO2 = null;
        } else {
            somaAssetCardSimpleHeaderVO2 = somaAssetCardSimpleHeaderVO;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            listEmptyList2 = list2;
        }
        if ((i & 16) != 0) {
            int i8 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i & 32) != 0) {
            int i9 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
        } else {
            str4 = str2;
        }
        this(state, somaAssetCardSimpleHeaderVO2, listEmptyList, listEmptyList2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        StateComponent.State state = this.state;
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = this.header;
        List<SomaAssertCardBodyItemVO> list = this.bodyItems;
        List<SomaAssertCardButtonVO> list2 = this.buttons;
        String str = this.action;
        String str2 = this.footerInfo;
        StringBuilder sb = new StringBuilder("SomaAssetWalletCardVO(state=");
        sb.append(state);
        sb.append(", header=");
        sb.append(somaAssetCardSimpleHeaderVO);
        sb.append(", bodyItems=");
        sb.append(list);
        sb.append(", buttons=");
        sb.append(list2);
        sb.append(", action=");
        sb.append(str);
        sb.append(", footerInfo=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.state.hashCode();
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = this.header;
        if (somaAssetCardSimpleHeaderVO == null) {
            int i2 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = somaAssetCardSimpleHeaderVO.hashCode();
            int i4 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        int iHashCode3 = this.bodyItems.hashCode();
        int iHashCode4 = this.buttons.hashCode();
        String str = this.action;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.footerInfo;
        return (((((((((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final StateComponent.State getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.state;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return state;
    }

    public final SomaAssetCardSimpleHeaderVO getHeader() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = this.header;
        int i5 = i3 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaAssetCardSimpleHeaderVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFooterInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.footerInfo;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SomaAssertCardButtonVO> getButtons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<SomaAssertCardButtonVO> list = this.buttons;
        int i4 = i3 + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<SomaAssertCardBodyItemVO> getBodyItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<SomaAssertCardBodyItemVO> list = this.bodyItems;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaAssetWalletCardVO)) {
            return false;
        }
        SomaAssetWalletCardVO somaAssetWalletCardVO = (SomaAssetWalletCardVO) other;
        if (this.state != somaAssetWalletCardVO.state) {
            int i2 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.header, somaAssetWalletCardVO.header)) {
            int i3 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.bodyItems, somaAssetWalletCardVO.bodyItems)) {
            int i4 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.buttons, somaAssetWalletCardVO.buttons) || !Intrinsics.areEqual(this.action, somaAssetWalletCardVO.action)) {
            return false;
        }
        if (Intrinsics.areEqual(this.footerInfo, somaAssetWalletCardVO.footerInfo)) {
            return true;
        }
        int i6 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final SomaAssetWalletCardVO copy(StateComponent.State state, SomaAssetCardSimpleHeaderVO header, List<SomaAssertCardBodyItemVO> bodyItems, List<SomaAssertCardButtonVO> list, String action, String footerInfo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(bodyItems, "");
        Intrinsics.checkNotNullParameter(list, "");
        SomaAssetWalletCardVO somaAssetWalletCardVO = new SomaAssetWalletCardVO(state, header, bodyItems, list, action, footerInfo);
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaAssetWalletCardVO;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.footerInfo;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SomaAssertCardButtonVO> component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<SomaAssertCardButtonVO> list = this.buttons;
        int i4 = i3 + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<SomaAssertCardBodyItemVO> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<SomaAssertCardBodyItemVO> list = this.bodyItems;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final SomaAssetCardSimpleHeaderVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = this.header;
        int i4 = i3 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardSimpleHeaderVO;
    }

    public final StateComponent.State component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.state;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaAssetWalletCardVO copy$default(SomaAssetWalletCardVO somaAssetWalletCardVO, StateComponent.State state, SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO, List list, List list2, String str, String str2, int i, Object obj) {
        List list3;
        List list4;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 39;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        StateComponent.State state2 = (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? state : somaAssetWalletCardVO.state;
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO2 = (i & 2) != 0 ? somaAssetWalletCardVO.header : somaAssetCardSimpleHeaderVO;
        if ((i & 4) != 0) {
            list3 = somaAssetWalletCardVO.bodyItems;
            int i5 = i4 + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            list3 = list;
        }
        if ((i & 8) != 0) {
            int i7 = i4 + 75;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                List<SomaAssertCardButtonVO> list5 = somaAssetWalletCardVO.buttons;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list4 = somaAssetWalletCardVO.buttons;
        } else {
            list4 = list2;
        }
        return somaAssetWalletCardVO.copy(state2, somaAssetCardSimpleHeaderVO2, list3, list4, (i & 16) != 0 ? somaAssetWalletCardVO.action : str, (i & 32) != 0 ? somaAssetWalletCardVO.footerInfo : str2);
    }
}
