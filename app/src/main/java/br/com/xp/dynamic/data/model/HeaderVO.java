package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010"}, d2 = {"Lbr/com/xp/dynamic/data/model/HeaderVO;", "", "", "Lbr/com/xp/dynamic/data/model/IconVO;", "icons", "", "favoriteIcon", "Lbr/com/xp/dynamic/data/model/HeaderDetailVO;", "detail", "<init>", "(Ljava/util/List;Ljava/lang/String;Lbr/com/xp/dynamic/data/model/HeaderDetailVO;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xp/dynamic/data/model/HeaderDetailVO;", "copy", "(Ljava/util/List;Ljava/lang/String;Lbr/com/xp/dynamic/data/model/HeaderDetailVO;)Lbr/com/xp/dynamic/data/model/HeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getIcons", "Ljava/lang/String;", "getFavoriteIcon", "Lbr/com/xp/dynamic/data/model/HeaderDetailVO;", "getDetail"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HeaderVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final HeaderDetailVO detail;
    private final String favoriteIcon;
    private final List<IconVO> icons;

    @JsonCreator
    public HeaderVO(@JsonProperty("icons") List<IconVO> list, @JsonProperty("favoriteIcon") String str, @JsonProperty("detail") HeaderDetailVO headerDetailVO) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(headerDetailVO, "");
        this.icons = list;
        this.favoriteIcon = str;
        this.detail = headerDetailVO;
    }

    public /* synthetic */ HeaderVO(List list, String str, HeaderDetailVO headerDetailVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 41;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                list = CollectionsKt.emptyList();
                int i3 = 56 / 0;
            } else {
                list = CollectionsKt.emptyList();
            }
        }
        Object obj = null;
        if ((i & 2) != 0) {
            int i4 = FlutterError + 67;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str = "";
        }
        if ((i & 4) != 0) {
            headerDetailVO = new HeaderDetailVO(null, null, 3, null);
            int i5 = FlutterError + 103;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        this(list, str, headerDetailVO);
    }

    public final String toString() {
        int i = 2 % 2;
        List<IconVO> list = this.icons;
        String str = this.favoriteIcon;
        HeaderDetailVO headerDetailVO = this.detail;
        StringBuilder sb = new StringBuilder("HeaderVO(icons=");
        sb.append(list);
        sb.append(", favoriteIcon=");
        sb.append(str);
        sb.append(", detail=");
        sb.append(headerDetailVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.icons.hashCode() * 31) + this.favoriteIcon.hashCode()) * 31) + this.detail.hashCode();
        int i4 = FlutterError + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<IconVO> getIcons() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icons;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFavoriteIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.favoriteIcon;
        }
        throw null;
    }

    public final HeaderDetailVO getDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.detail;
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
        if (!(other instanceof HeaderVO)) {
            int i2 = FlutterError + 81;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        HeaderVO headerVO = (HeaderVO) other;
        if (Intrinsics.areEqual(this.icons, headerVO.icons)) {
            return Intrinsics.areEqual(this.favoriteIcon, headerVO.favoriteIcon) && Intrinsics.areEqual(this.detail, headerVO.detail);
        }
        int i4 = FlutterError;
        int i5 = i4 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 99;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final HeaderVO copy(@JsonProperty("icons") List<IconVO> icons, @JsonProperty("favoriteIcon") String favoriteIcon, @JsonProperty("detail") HeaderDetailVO detail) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icons, "");
        Intrinsics.checkNotNullParameter(favoriteIcon, "");
        Intrinsics.checkNotNullParameter(detail, "");
        HeaderVO headerVO = new HeaderVO(icons, favoriteIcon, detail);
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return headerVO;
    }

    public final HeaderDetailVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        HeaderDetailVO headerDetailVO = this.detail;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return headerDetailVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.favoriteIcon;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<IconVO> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<IconVO> list = this.icons;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HeaderVO copy$default(HeaderVO headerVO, List list, String str, HeaderDetailVO headerDetailVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = headerVO.icons;
            int i3 = IsEnabledMessage + 3;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            str = headerVO.favoriteIcon;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 75;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            HeaderDetailVO headerDetailVO2 = headerVO.detail;
            int i8 = i5 + 5;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            headerDetailVO = headerDetailVO2;
        }
        HeaderVO headerVOCopy = headerVO.copy(list, str, headerDetailVO);
        int i10 = IsEnabledMessage + 13;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return headerVOCopy;
    }

    @JsonCreator
    public HeaderVO() {
        this(null, null, null, 7, null);
    }
}
