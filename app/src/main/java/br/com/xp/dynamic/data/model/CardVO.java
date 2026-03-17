package br.com.xp.dynamic.data.model;

import br.com.xp.dynamic.domain.DynamicComparable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bm\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b'\u0010(Jt\u0010)\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0003\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010!R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010#R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u0010%R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b7\u0010%R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b\u0010\u0010("}, d2 = {"Lbr/com/xp/dynamic/data/model/CardVO;", "Lbr/com/xp/dynamic/domain/DynamicComparable;", "", "id", "action", "Lbr/com/xp/dynamic/data/model/HeaderVO;", "header", "Lbr/com/xp/dynamic/data/model/BodyVO;", "body", "Lbr/com/xp/dynamic/data/model/FooterVO;", "footer", "", "Lbr/com/xp/dynamic/data/model/ButtonVO;", "rigthActions", "leftActions", "", "isFavorite", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/dynamic/data/model/HeaderVO;Lbr/com/xp/dynamic/data/model/BodyVO;Lbr/com/xp/dynamic/data/model/FooterVO;Ljava/util/List;Ljava/util/List;Z)V", "", "other", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xp/dynamic/data/model/HeaderVO;", "component4", "()Lbr/com/xp/dynamic/data/model/BodyVO;", "component5", "()Lbr/com/xp/dynamic/data/model/FooterVO;", "component6", "()Ljava/util/List;", "component7", "component8", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/dynamic/data/model/HeaderVO;Lbr/com/xp/dynamic/data/model/BodyVO;Lbr/com/xp/dynamic/data/model/FooterVO;Ljava/util/List;Ljava/util/List;Z)Lbr/com/xp/dynamic/data/model/CardVO;", "toString", "Ljava/lang/String;", "getId", "getAction", "Lbr/com/xp/dynamic/data/model/HeaderVO;", "getHeader", "Lbr/com/xp/dynamic/data/model/BodyVO;", "getBody", "Lbr/com/xp/dynamic/data/model/FooterVO;", "getFooter", "Ljava/util/List;", "getRigthActions", "getLeftActions", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardVO implements DynamicComparable {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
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

    public /* synthetic */ CardVO(String str, String str2, HeaderVO headerVO, BodyVO bodyVO, FooterVO footerVO, List list, List list2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        BodyVO bodyVO2;
        List list3;
        List list4 = null;
        String str4 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 29;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            str3 = null;
        } else {
            str3 = str2;
        }
        HeaderVO headerVO2 = (i & 4) != 0 ? new HeaderVO(null, null, null, 7, null) : headerVO;
        if ((i & 8) != 0) {
            bodyVO2 = new BodyVO(null, null, null, 7, null);
            int i3 = 2 % 2;
        } else {
            bodyVO2 = bodyVO;
        }
        FooterVO footerVO2 = (i & 16) != 0 ? new FooterVO(null, null, null, null, null, 31, null) : footerVO;
        boolean z2 = false;
        if ((i & 32) != 0) {
            int i4 = ColorUtils + 81;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 83 / 0;
            }
            list3 = null;
        } else {
            list3 = list;
        }
        if ((i & 64) != 0) {
            int i6 = 2 % 2;
        } else {
            list4 = list2;
        }
        if ((i & 128) != 0) {
            int i7 = ColorUtils + 75;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                z2 = true;
            }
        } else {
            z2 = z;
        }
        this(str4, str3, headerVO2, bodyVO2, footerVO2, list3, list4, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    @Override // br.com.xp.dynamic.domain.DynamicComparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean contentEquals(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.CardVO.contentEquals(java.lang.Object):boolean");
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            cls.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        if (Intrinsics.areEqual(this.id, ((CardVO) other).id)) {
            return true;
        }
        int i6 = ColorUtils + 67;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        if (str == null) {
            return 0;
        }
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        int iHashCode = str.hashCode();
        int i7 = ColorUtils + 125;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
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
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isFavorite() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isFavorite;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final List<ButtonVO> getRigthActions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<ButtonVO> list = this.rigthActions;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<ButtonVO> getLeftActions() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.leftActions;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final HeaderVO getHeader() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        HeaderVO headerVO = this.header;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return headerVO;
    }

    public final FooterVO getFooter() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FooterVO footerVO = this.footer;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return footerVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BodyVO getBody() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        BodyVO bodyVO = this.body;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
        return bodyVO;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CardVO copy(@JsonProperty("id") String id, @JsonProperty("action") String action, @JsonProperty("header") HeaderVO header, @JsonProperty("body") BodyVO body, @JsonProperty("footer") FooterVO footer, @JsonProperty("rigthActions") List<ButtonVO> rigthActions, @JsonProperty("leftActions") List<ButtonVO> leftActions, @JsonProperty("isFavorite") boolean isFavorite) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(body, "");
        Intrinsics.checkNotNullParameter(footer, "");
        CardVO cardVO = new CardVO(id, action, header, body, footer, rigthActions, leftActions, isFavorite);
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return cardVO;
        }
        throw null;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isFavorite;
        int i4 = i3 + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return z;
    }

    public final List<ButtonVO> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<ButtonVO> list = this.leftActions;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return list;
    }

    public final List<ButtonVO> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<ButtonVO> list = this.rigthActions;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return list;
    }

    public final FooterVO component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FooterVO footerVO = this.footer;
        int i4 = i3 + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return footerVO;
        }
        throw null;
    }

    public final BodyVO component4() {
        BodyVO bodyVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            bodyVO = this.body;
            int i4 = 53 / 0;
        } else {
            bodyVO = this.body;
        }
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bodyVO;
    }

    public final HeaderVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.header;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardVO copy$default(CardVO cardVO, String str, String str2, HeaderVO headerVO, BodyVO bodyVO, FooterVO footerVO, List list, List list2, boolean z, int i, Object obj) {
        String str3;
        String str4;
        HeaderVO headerVO2;
        List list3;
        boolean z2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 7;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str3 = cardVO.id;
        } else {
            str3 = str;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 7;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                str4 = cardVO.action;
                int i6 = 28 / 0;
            } else {
                str4 = cardVO.action;
            }
        } else {
            str4 = str2;
        }
        if ((i & 4) != 0) {
            headerVO2 = cardVO.header;
            int i7 = ColorUtils + 85;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            headerVO2 = headerVO;
        }
        BodyVO bodyVO2 = (i & 8) != 0 ? cardVO.body : bodyVO;
        FooterVO footerVO2 = (i & 16) != 0 ? cardVO.footer : footerVO;
        Object obj2 = null;
        if ((i & 32) != 0) {
            int i9 = IsEnabledMessage + 121;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                List<ButtonVO> list4 = cardVO.rigthActions;
                throw null;
            }
            list3 = cardVO.rigthActions;
        } else {
            list3 = list;
        }
        List list5 = (i & 64) != 0 ? cardVO.leftActions : list2;
        if ((i & 128) != 0) {
            int i10 = ColorUtils + 13;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                boolean z3 = cardVO.isFavorite;
                obj2.hashCode();
                throw null;
            }
            z2 = cardVO.isFavorite;
        } else {
            z2 = z;
        }
        return cardVO.copy(str3, str4, headerVO2, bodyVO2, footerVO2, list3, list5, z2);
    }

    @JsonCreator
    public CardVO() {
        this(null, null, null, null, null, null, null, false, 255, null);
    }
}
