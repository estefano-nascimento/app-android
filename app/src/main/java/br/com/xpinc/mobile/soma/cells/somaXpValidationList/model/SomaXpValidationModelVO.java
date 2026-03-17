package br.com.xpinc.mobile.soma.cells.somaXpValidationList.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModelVO;", "", "", "imageId", "colorId", "", "message", "<init>", "(IILjava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "copy", "(IILjava/lang/String;)Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModelVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getImageId", "getColorId", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpValidationModelVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final int colorId;
    private final int imageId;
    private final String message;

    public SomaXpValidationModelVO(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.imageId = i;
        this.colorId = i2;
        this.message = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.imageId;
        int i3 = this.colorId;
        String str = this.message;
        StringBuilder sb = new StringBuilder("SomaXpValidationModelVO(imageId=");
        sb.append(i2);
        sb.append(", colorId=");
        sb.append(i3);
        sb.append(", message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtilsCompanion + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.imageId;
        return i3 != 0 ? (((i4 - 75) * this.colorId) >>> 114) >> this.message.hashCode() : (((i4 * 31) + this.colorId) * 31) + this.message.hashCode();
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getImageId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.imageId;
        int i6 = i3 + 109;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 53 / 0;
        }
        return i5;
    }

    public final int getColorId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.colorId;
        int i6 = i3 + 55;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaXpValidationModelVO)) {
            return false;
        }
        SomaXpValidationModelVO somaXpValidationModelVO = (SomaXpValidationModelVO) other;
        if (this.imageId != somaXpValidationModelVO.imageId) {
            int i6 = i4 + 1;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.colorId == somaXpValidationModelVO.colorId) {
            return Intrinsics.areEqual(this.message, somaXpValidationModelVO.message);
        }
        int i8 = i2 + 23;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final SomaXpValidationModelVO copy(int imageId, int colorId, String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        SomaXpValidationModelVO somaXpValidationModelVO = new SomaXpValidationModelVO(imageId, colorId, message);
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return somaXpValidationModelVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 != 0) {
            int i4 = 65 / 0;
        }
        return str;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.colorId;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.imageId;
        int i6 = i2 + 71;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ SomaXpValidationModelVO copy$default(SomaXpValidationModelVO somaXpValidationModelVO, int i, int i2, String str, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion + 103;
        int i6 = i5 % 128;
        ColorUtils = i6;
        if (i5 % 2 != 0 && (i3 & 1) != 0) {
            i = somaXpValidationModelVO.imageId;
            int i7 = i6 + 37;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i3 & 2) != 0) {
            i2 = somaXpValidationModelVO.colorId;
        }
        if ((i3 & 4) != 0) {
            str = somaXpValidationModelVO.message;
        }
        SomaXpValidationModelVO somaXpValidationModelVOCopy = somaXpValidationModelVO.copy(i, i2, str);
        int i9 = ColorUtilsCompanion + 67;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return somaXpValidationModelVOCopy;
    }
}
