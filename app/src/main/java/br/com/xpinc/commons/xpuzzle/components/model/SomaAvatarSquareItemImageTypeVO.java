package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeVO;", "", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;", "type", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeDataVO;", "data", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeDataVO;)V", "component1", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeDataVO;", "copy", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeDataVO;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;", "getType", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeDataVO;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAvatarSquareItemImageTypeVO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final SomaAvatarSquareItemImageTypeDataVO data;
    private final SomaAvatarSquareItemImageTypeEnumVO type;

    public SomaAvatarSquareItemImageTypeVO(@JsonProperty("type") SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO, @JsonProperty("data") SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO) {
        this.type = somaAvatarSquareItemImageTypeEnumVO;
        this.data = somaAvatarSquareItemImageTypeDataVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAvatarSquareItemImageTypeVO(SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO, SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            somaAvatarSquareItemImageTypeEnumVO = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 26 / 0;
            }
            int i6 = 2 % 2;
            somaAvatarSquareItemImageTypeDataVO = null;
        }
        this(somaAvatarSquareItemImageTypeEnumVO, somaAvatarSquareItemImageTypeDataVO);
    }

    public final String toString() {
        int i = 2 % 2;
        SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO = this.type;
        SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO = this.data;
        StringBuilder sb = new StringBuilder("SomaAvatarSquareItemImageTypeVO(type=");
        sb.append(somaAvatarSquareItemImageTypeEnumVO);
        sb.append(", data=");
        sb.append(somaAvatarSquareItemImageTypeDataVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO = this.type;
        int iHashCode = somaAvatarSquareItemImageTypeEnumVO == null ? 0 : somaAvatarSquareItemImageTypeEnumVO.hashCode();
        SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO = this.data;
        int iHashCode2 = (iHashCode * 31) + (somaAvatarSquareItemImageTypeDataVO != null ? somaAvatarSquareItemImageTypeDataVO.hashCode() : 0);
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode2;
        }
        throw null;
    }

    public final SomaAvatarSquareItemImageTypeEnumVO getType() {
        SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO;
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            somaAvatarSquareItemImageTypeEnumVO = this.type;
            int i4 = 36 / 0;
        } else {
            somaAvatarSquareItemImageTypeEnumVO = this.type;
        }
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return somaAvatarSquareItemImageTypeEnumVO;
    }

    public final SomaAvatarSquareItemImageTypeDataVO getData() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO = this.data;
        int i4 = i3 + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return somaAvatarSquareItemImageTypeDataVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(!(other instanceof SomaAvatarSquareItemImageTypeVO))) {
            SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO = (SomaAvatarSquareItemImageTypeVO) other;
            return this.type == somaAvatarSquareItemImageTypeVO.type && !(Intrinsics.areEqual(this.data, somaAvatarSquareItemImageTypeVO.data) ^ true);
        }
        int i4 = ColorUtils + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final SomaAvatarSquareItemImageTypeVO copy(@JsonProperty("type") SomaAvatarSquareItemImageTypeEnumVO type, @JsonProperty("data") SomaAvatarSquareItemImageTypeDataVO data) {
        int i = 2 % 2;
        SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO = new SomaAvatarSquareItemImageTypeVO(type, data);
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return somaAvatarSquareItemImageTypeVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaAvatarSquareItemImageTypeDataVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.data;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaAvatarSquareItemImageTypeEnumVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO = this.type;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return somaAvatarSquareItemImageTypeEnumVO;
    }

    public static /* synthetic */ SomaAvatarSquareItemImageTypeVO copy$default(SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO, SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO, SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            somaAvatarSquareItemImageTypeEnumVO = somaAvatarSquareItemImageTypeVO.type;
            int i3 = ColorUtils + 79;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 % 4;
            }
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 7;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO2 = somaAvatarSquareItemImageTypeVO.data;
                throw null;
            }
            somaAvatarSquareItemImageTypeDataVO = somaAvatarSquareItemImageTypeVO.data;
        }
        return somaAvatarSquareItemImageTypeVO.copy(somaAvatarSquareItemImageTypeEnumVO, somaAvatarSquareItemImageTypeDataVO);
    }

    public SomaAvatarSquareItemImageTypeVO() {
        this(null, null, 3, null);
    }
}
