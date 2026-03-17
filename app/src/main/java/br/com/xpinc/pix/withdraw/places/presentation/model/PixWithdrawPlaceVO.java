package br.com.xpinc.pix.withdraw.places.presentation.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\\\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b%\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u000fR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0017"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/model/PixWithdrawPlaceVO;", "", "", "id", "", "name", "subtitle", "description", "subtitleIconRes", "descriptionIconRes", "", "tagStringResList", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;)Lbr/com/xpinc/pix/withdraw/places/presentation/model/PixWithdrawPlaceVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getName", "getSubtitle", "getDescription", "getSubtitleIconRes", "getDescriptionIconRes", "Ljava/util/List;", "getTagStringResList"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixWithdrawPlaceVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String description;
    private final int descriptionIconRes;
    private final int id;
    private final String name;
    private final String subtitle;
    private final int subtitleIconRes;
    private final List<Integer> tagStringResList;

    public PixWithdrawPlaceVO(int i, String str, String str2, String str3, int i2, int i3, List<Integer> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = i;
        this.name = str;
        this.subtitle = str2;
        this.description = str3;
        this.subtitleIconRes = i2;
        this.descriptionIconRes = i3;
        this.tagStringResList = list;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        String str2 = this.subtitle;
        String str3 = this.description;
        int i3 = this.subtitleIconRes;
        int i4 = this.descriptionIconRes;
        List<Integer> list = this.tagStringResList;
        StringBuilder sb = new StringBuilder("PixWithdrawPlaceVO(id=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", subtitleIconRes=");
        sb.append(i3);
        sb.append(", descriptionIconRes=");
        sb.append(i4);
        sb.append(", tagStringResList=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtilsCompanion + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.id * 31) + this.name.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.description.hashCode()) * 31) + this.subtitleIconRes) * 31) + this.descriptionIconRes) * 31) + this.tagStringResList.hashCode();
        int i4 = FlutterError + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<Integer> getTagStringResList() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<Integer> list = this.tagStringResList;
        int i4 = i2 + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return list;
    }

    public final int getSubtitleIconRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.subtitleIconRes;
        int i6 = i2 + 13;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.subtitle;
        int i4 = i3 + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 65;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getDescriptionIconRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.descriptionIconRes;
        int i6 = i3 + 61;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 4 / 0;
        }
        return i5;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixWithdrawPlaceVO)) {
            return false;
        }
        PixWithdrawPlaceVO pixWithdrawPlaceVO = (PixWithdrawPlaceVO) other;
        if (this.id != pixWithdrawPlaceVO.id) {
            int i2 = ColorUtilsCompanion + 15;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.name, pixWithdrawPlaceVO.name)) {
            int i3 = ColorUtilsCompanion + 1;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, pixWithdrawPlaceVO.subtitle)) {
            int i5 = ColorUtilsCompanion + 99;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, pixWithdrawPlaceVO.description)) {
            int i7 = FlutterError + 29;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (this.subtitleIconRes != pixWithdrawPlaceVO.subtitleIconRes || this.descriptionIconRes != pixWithdrawPlaceVO.descriptionIconRes) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.tagStringResList, pixWithdrawPlaceVO.tagStringResList))) {
            return true;
        }
        int i8 = FlutterError + 113;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final PixWithdrawPlaceVO copy(int id, String name, String subtitle, String description, int subtitleIconRes, int descriptionIconRes, List<Integer> tagStringResList) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(tagStringResList, "");
        PixWithdrawPlaceVO pixWithdrawPlaceVO = new PixWithdrawPlaceVO(id, name, subtitle, description, subtitleIconRes, descriptionIconRes, tagStringResList);
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlaceVO;
    }

    public final List<Integer> component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.tagStringResList;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.descriptionIconRes;
        int i6 = i2 + 83;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.subtitleIconRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.subtitle;
        int i4 = i2 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixWithdrawPlaceVO copy$default(PixWithdrawPlaceVO pixWithdrawPlaceVO, int i, String str, String str2, String str3, int i2, int i3, List list, int i4, Object obj) {
        int i5 = 2 % 2;
        if ((i4 & 1) != 0) {
            int i6 = FlutterError + 33;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = pixWithdrawPlaceVO.id;
                throw null;
            }
            i = pixWithdrawPlaceVO.id;
        }
        int i8 = i;
        if ((i4 & 2) != 0) {
            str = pixWithdrawPlaceVO.name;
            int i9 = FlutterError + 37;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            int i11 = FlutterError + 19;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            str2 = pixWithdrawPlaceVO.subtitle;
            if (i12 == 0) {
                int i13 = 90 / 0;
            }
        }
        String str5 = str2;
        if ((i4 & 8) != 0) {
            str3 = pixWithdrawPlaceVO.description;
        }
        String str6 = str3;
        if ((i4 & 16) != 0) {
            i2 = pixWithdrawPlaceVO.subtitleIconRes;
        }
        int i14 = i2;
        if ((i4 & 32) != 0) {
            i3 = pixWithdrawPlaceVO.descriptionIconRes;
        }
        int i15 = i3;
        if ((i4 & 64) != 0) {
            list = pixWithdrawPlaceVO.tagStringResList;
        }
        return pixWithdrawPlaceVO.copy(i8, str4, str5, str6, i14, i15, list);
    }
}
