package br.com.xpinc.stock.dynamic.data.model;

import br.com.xpinc.stock.dynamic.domain.DynamicComparable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bm\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0010\b\u0001\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0001\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b'\u0010(Jt\u0010)\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0003\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010!R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010#R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u0010%R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b7\u0010%R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b\u0010\u0010("}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/CardVO;", "Lbr/com/xpinc/stock/dynamic/domain/DynamicComparable;", "", "id", "action", "Lbr/com/xpinc/stock/dynamic/data/model/HeaderVO;", "header", "Lbr/com/xpinc/stock/dynamic/data/model/BodyVO;", "body", "Lbr/com/xpinc/stock/dynamic/data/model/FooterVO;", "footer", "", "Lbr/com/xpinc/stock/dynamic/data/model/ButtonVO;", "rigthActions", "leftActions", "", "isFavorite", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/dynamic/data/model/HeaderVO;Lbr/com/xpinc/stock/dynamic/data/model/BodyVO;Lbr/com/xpinc/stock/dynamic/data/model/FooterVO;Ljava/util/List;Ljava/util/List;Z)V", "", "other", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/stock/dynamic/data/model/HeaderVO;", "component4", "()Lbr/com/xpinc/stock/dynamic/data/model/BodyVO;", "component5", "()Lbr/com/xpinc/stock/dynamic/data/model/FooterVO;", "component6", "()Ljava/util/List;", "component7", "component8", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/dynamic/data/model/HeaderVO;Lbr/com/xpinc/stock/dynamic/data/model/BodyVO;Lbr/com/xpinc/stock/dynamic/data/model/FooterVO;Ljava/util/List;Ljava/util/List;Z)Lbr/com/xpinc/stock/dynamic/data/model/CardVO;", "toString", "Ljava/lang/String;", "getId", "getAction", "Lbr/com/xpinc/stock/dynamic/data/model/HeaderVO;", "getHeader", "Lbr/com/xpinc/stock/dynamic/data/model/BodyVO;", "getBody", "Lbr/com/xpinc/stock/dynamic/data/model/FooterVO;", "getFooter", "Ljava/util/List;", "getRigthActions", "getLeftActions", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardVO implements DynamicComparable {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final BodyVO body;
    private final FooterVO footer;
    private final HeaderVO header;
    private final String id;
    private final boolean isFavorite;
    private final List<ButtonVO> leftActions;
    private final List<ButtonVO> rigthActions;

    @JsonCreator
    public CardVO(@JsonProperty("id") String str, @JsonProperty("action") String str2, @JsonProperty("header") HeaderVO headerVO, @JsonProperty("body") BodyVO bodyVO, @JsonProperty("footer") FooterVO footerVO, @JsonProperty("rigthActions") List<ButtonVO> list, @JsonProperty("leftActions") List<ButtonVO> list2, @JsonProperty("isFavorite") boolean z) {
        Intrinsics.checkNotNullParameter(headerVO, "");
        Intrinsics.checkNotNullParameter(bodyVO, "");
        Intrinsics.checkNotNullParameter(footerVO, "");
        this.id = str;
        this.action = str2;
        this.header = headerVO;
        this.body = bodyVO;
        this.footer = footerVO;
        this.rigthActions = list;
        this.leftActions = list2;
        this.isFavorite = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CardVO(String str, String str2, HeaderVO headerVO, BodyVO bodyVO, FooterVO footerVO, List list, List list2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        boolean z2;
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 77;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 35 / 0;
            }
            int i5 = i2 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str3 = "";
        } else {
            str3 = str;
        }
        if ((i & 128) != 0) {
            int i8 = IsEnabledMessageCompanion + 97;
            ColorUtilsCompanion = i8 % 128;
            z2 = i8 % 2 != 0;
        } else {
            z2 = z;
        }
        this(str3, str2, headerVO, bodyVO, footerVO, list, list2, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009f  */
    @Override // br.com.xpinc.stock.dynamic.domain.DynamicComparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean contentEquals(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.data.model.CardVO.contentEquals(java.lang.Object):boolean");
    }

    public final boolean equals(Object other) {
        Class<?> cls;
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (other != null) {
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            cls = other.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            int i4 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        if (!(!Intrinsics.areEqual(this.id, ((CardVO) other).id))) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        if (str != null) {
            int i5 = i2 + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = str.hashCode();
        } else {
            int i7 = i2 + 107;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        }
        int i9 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 14 / 0;
        }
        return iHashCode;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.action;
        HeaderVO headerVO = this.header;
        BodyVO bodyVO = this.body;
        FooterVO footerVO = this.footer;
        List<ButtonVO> list = this.rigthActions;
        List<ButtonVO> list2 = this.leftActions;
        boolean z = this.isFavorite;
        StringBuilder sb = new StringBuilder("CardVO(id=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", header=");
        sb.append(headerVO);
        sb.append(", body=");
        sb.append(bodyVO);
        sb.append(", footer=");
        sb.append(footerVO);
        sb.append(", rigthActions=");
        sb.append(list);
        sb.append(", leftActions=");
        sb.append(list2);
        sb.append(", isFavorite=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isFavorite() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isFavorite;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final List<ButtonVO> getRigthActions() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<ButtonVO> list = this.rigthActions;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return list;
    }

    public final List<ButtonVO> getLeftActions() {
        List<ButtonVO> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.leftActions;
            int i4 = 73 / 0;
        } else {
            list = this.leftActions;
        }
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 78 / 0;
        }
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final HeaderVO getHeader() {
        HeaderVO headerVO;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            headerVO = this.header;
            int i4 = 69 / 0;
        } else {
            headerVO = this.header;
        }
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return headerVO;
    }

    public final FooterVO getFooter() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FooterVO footerVO = this.footer;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return footerVO;
    }

    public final BodyVO getBody() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        BodyVO bodyVO = this.body;
        int i4 = i2 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bodyVO;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.action;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final CardVO copy(@JsonProperty("id") String id, @JsonProperty("action") String action, @JsonProperty("header") HeaderVO header, @JsonProperty("body") BodyVO body, @JsonProperty("footer") FooterVO footer, @JsonProperty("rigthActions") List<ButtonVO> rigthActions, @JsonProperty("leftActions") List<ButtonVO> leftActions, @JsonProperty("isFavorite") boolean isFavorite) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(body, "");
        Intrinsics.checkNotNullParameter(footer, "");
        CardVO cardVO = new CardVO(id, action, header, body, footer, rigthActions, leftActions, isFavorite);
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cardVO;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isFavorite;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final List<ButtonVO> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<ButtonVO> list = this.leftActions;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<ButtonVO> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<ButtonVO> list = this.rigthActions;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final FooterVO component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        FooterVO footerVO = this.footer;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return footerVO;
    }

    public final BodyVO component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.body;
        }
        int i3 = 2 / 0;
        return this.body;
    }

    public final HeaderVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        HeaderVO headerVO = this.header;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return headerVO;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardVO copy$default(CardVO cardVO, String str, String str2, HeaderVO headerVO, BodyVO bodyVO, FooterVO footerVO, List list, List list2, boolean z, int i, Object obj) {
        FooterVO footerVO2;
        List list3;
        boolean z2;
        int i2 = 2 % 2;
        String str3 = (i & 1) != 0 ? cardVO.id : str;
        String str4 = (i & 2) != 0 ? cardVO.action : str2;
        HeaderVO headerVO2 = (i & 4) != 0 ? cardVO.header : headerVO;
        BodyVO bodyVO2 = (i & 8) != 0 ? cardVO.body : bodyVO;
        if ((i & 16) != 0) {
            int i3 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            footerVO2 = cardVO.footer;
        } else {
            footerVO2 = footerVO;
        }
        List list4 = (i & 32) != 0 ? cardVO.rigthActions : list;
        if ((i & 64) != 0) {
            int i5 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            list3 = cardVO.leftActions;
        } else {
            list3 = list2;
        }
        if ((i & 128) != 0) {
            int i7 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            z2 = cardVO.isFavorite;
        } else {
            z2 = z;
        }
        return cardVO.copy(str3, str4, headerVO2, bodyVO2, footerVO2, list4, list3, z2);
    }
}
