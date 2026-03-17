package br.com.xpinc.soma.assetcard.components.vo;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J^\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0013R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0015R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b*\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b-\u0010\u0018"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "", "Lcom/xpinc/soma/view/StateComponent$State;", "state", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "header", "", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;", "bodyItems", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardButtonVO;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "", "action", "footerInfo", "<init>", "(Lcom/xpinc/soma/view/StateComponent$State;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/xpinc/soma/view/StateComponent$State;", "component2", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "component3", "()Ljava/util/List;", "component4", "component5", "()Ljava/lang/String;", "component6", "copy", "(Lcom/xpinc/soma/view/StateComponent$State;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lcom/xpinc/soma/view/StateComponent$State;", "getState", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "getHeader", "Ljava/util/List;", "getBodyItems", "getButtons", "Ljava/lang/String;", "getAction", "getFooterInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssetShelfCardVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String action;
    private final List<SomaAssertCardBodyItemVO> bodyItems;
    private final List<SomaAssertCardButtonVO> buttons;
    private final String footerInfo;
    private final SomaAssetCardActionHeaderVO header;
    private final StateComponent.State state;

    public SomaAssetShelfCardVO(StateComponent.State state, SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO, List<SomaAssertCardBodyItemVO> list, List<SomaAssertCardButtonVO> list2, String str, String str2) {
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.state = state;
        this.header = somaAssetCardActionHeaderVO;
        this.bodyItems = list;
        this.buttons = list2;
        this.action = str;
        this.footerInfo = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetShelfCardVO(StateComponent.State state, SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO, List list, List list2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO2;
        List listEmptyList;
        List listEmptyList2;
        String str3;
        String str4 = null;
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 21;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 123;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            somaAssetCardActionHeaderVO2 = null;
        } else {
            somaAssetCardActionHeaderVO2 = somaAssetCardActionHeaderVO;
        }
        if ((i & 4) != 0) {
            listEmptyList = CollectionsKt.emptyList();
            int i7 = 2 % 2;
        } else {
            listEmptyList = list;
        }
        if ((i & 8) != 0) {
            listEmptyList2 = CollectionsKt.emptyList();
            int i8 = IsEnabledMessage + 105;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
        } else {
            listEmptyList2 = list2;
        }
        if ((i & 16) != 0) {
            int i10 = 2 % 2;
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i & 32) != 0) {
            int i11 = ColorUtils + 117;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
        } else {
            str4 = str2;
        }
        this(state, somaAssetCardActionHeaderVO2, listEmptyList, listEmptyList2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        StateComponent.State state = this.state;
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO = this.header;
        List<SomaAssertCardBodyItemVO> list = this.bodyItems;
        List<SomaAssertCardButtonVO> list2 = this.buttons;
        String str = this.action;
        String str2 = this.footerInfo;
        StringBuilder sb = new StringBuilder("SomaAssetShelfCardVO(state=");
        sb.append(state);
        sb.append(", header=");
        sb.append(somaAssetCardActionHeaderVO);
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
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.state.hashCode();
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO = this.header;
        int iHashCode2 = 0;
        int iHashCode3 = somaAssetCardActionHeaderVO == null ? 0 : somaAssetCardActionHeaderVO.hashCode();
        int iHashCode4 = this.bodyItems.hashCode();
        int iHashCode5 = this.buttons.hashCode();
        String str = this.action;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        String str2 = this.footerInfo;
        if (str2 != null) {
            int i4 = ColorUtils + 103;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                str2.hashCode();
                throw null;
            }
            iHashCode2 = str2.hashCode();
            int i5 = IsEnabledMessage + 73;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return (((((((((iHashCode * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode2;
    }

    public final StateComponent.State getState() {
        StateComponent.State state;
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            state = this.state;
            int i4 = 99 / 0;
        } else {
            state = this.state;
        }
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return state;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaAssetCardActionHeaderVO getHeader() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.header;
        }
        throw null;
    }

    public final String getFooterInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.footerInfo;
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return str;
    }

    public final List<SomaAssertCardButtonVO> getButtons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttons;
        }
        throw null;
    }

    public final List<SomaAssertCardBodyItemVO> getBodyItems() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<SomaAssertCardBodyItemVO> list = this.bodyItems;
        int i4 = i3 + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return list;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r7 = (br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r6.state == r7.state) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        r1 = r1 + 43;
        br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.header, r7.header) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r6.bodyItems, r7.bodyItems)) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r7 = br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.ColorUtils + 61;
        br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.IsEnabledMessage = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.buttons, r7.buttons) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.action, r7.action) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.footerInfo, r7.footerInfo) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 11;
        br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.ColorUtils = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.ColorUtils
            int r2 = r1 + 61
            int r3 = r2 % 128
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.IsEnabledMessage = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 70
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r3 = r3 + 11
            int r7 = r3 % 128
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.ColorUtils = r7
            int r3 = r3 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO
            if (r2 != 0) goto L25
            return r5
        L25:
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO r7 = (br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO) r7
            com.xpinc.soma.view.StateComponent$State r2 = r6.state
            com.xpinc.soma.view.StateComponent$State r3 = r7.state
            if (r2 == r3) goto L35
            int r1 = r1 + 43
            int r7 = r1 % 128
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.IsEnabledMessage = r7
            int r1 = r1 % r0
            return r5
        L35:
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardActionHeaderVO r1 = r6.header
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardActionHeaderVO r2 = r7.header
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L40
            return r5
        L40:
            java.util.List<br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardBodyItemVO> r1 = r6.bodyItems
            java.util.List<br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardBodyItemVO> r2 = r7.bodyItems
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r4
            if (r1 == 0) goto L55
            int r7 = br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.ColorUtils
            int r7 = r7 + 61
            int r1 = r7 % 128
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.IsEnabledMessage = r1
            int r7 = r7 % r0
            return r5
        L55:
            java.util.List<br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO> r0 = r6.buttons
            java.util.List<br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO> r1 = r7.buttons
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L60
            return r5
        L60:
            java.lang.String r0 = r6.action
            java.lang.String r1 = r7.action
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L6b
            return r5
        L6b:
            java.lang.String r0 = r6.footerInfo
            java.lang.String r7 = r7.footerInfo
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r7 != 0) goto L76
            return r5
        L76:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO.equals(java.lang.Object):boolean");
    }

    public final SomaAssetShelfCardVO copy(StateComponent.State state, SomaAssetCardActionHeaderVO header, List<SomaAssertCardBodyItemVO> bodyItems, List<SomaAssertCardButtonVO> buttons, String action, String footerInfo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(bodyItems, "");
        Intrinsics.checkNotNullParameter(buttons, "");
        SomaAssetShelfCardVO somaAssetShelfCardVO = new SomaAssetShelfCardVO(state, header, bodyItems, buttons, action, footerInfo);
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return somaAssetShelfCardVO;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.footerInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SomaAssertCardButtonVO> component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<SomaAssertCardButtonVO> list = this.buttons;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<SomaAssertCardBodyItemVO> component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<SomaAssertCardBodyItemVO> list = this.bodyItems;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaAssetCardActionHeaderVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO = this.header;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaAssetCardActionHeaderVO;
    }

    public final StateComponent.State component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State state = this.state;
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        return state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaAssetShelfCardVO copy$default(SomaAssetShelfCardVO somaAssetShelfCardVO, StateComponent.State state, SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO, List list, List list2, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            state = somaAssetShelfCardVO.state;
        }
        StateComponent.State state2 = state;
        if ((i & 2) != 0) {
            somaAssetCardActionHeaderVO = somaAssetShelfCardVO.header;
        }
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO2 = somaAssetCardActionHeaderVO;
        if ((i & 4) != 0) {
            list = somaAssetShelfCardVO.bodyItems;
        }
        List list3 = list;
        if ((i & 8) != 0) {
            list2 = somaAssetShelfCardVO.buttons;
            int i3 = ColorUtils + 1;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 / 2;
            }
        }
        List list4 = list2;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 89;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            str = somaAssetShelfCardVO.action;
            int i8 = i6 + 45;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 / 5;
            }
        }
        String str3 = str;
        if ((i & 32) != 0) {
            str2 = somaAssetShelfCardVO.footerInfo;
        }
        return somaAssetShelfCardVO.copy(state2, somaAssetCardActionHeaderVO2, list3, list4, str3, str2);
    }
}
