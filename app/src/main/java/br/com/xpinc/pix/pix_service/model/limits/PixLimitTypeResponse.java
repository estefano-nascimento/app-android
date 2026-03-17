package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTypeResponse;", "", "", "description", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitResponse;", "limit", "title", "type", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitResponse;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitResponse;", "component3", "component4", "copy", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitResponse;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTypeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitResponse;", "getLimit", "getTitle", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitTypeResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String description;
    private final PixLimitResponse limit;
    private final String title;
    private final String type;

    public PixLimitTypeResponse(String str, PixLimitResponse pixLimitResponse, String str2, String str3) {
        Intrinsics.checkNotNullParameter(pixLimitResponse, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.description = str;
        this.limit = pixLimitResponse;
        this.title = str2;
        this.type = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        PixLimitResponse pixLimitResponse = this.limit;
        String str2 = this.title;
        String str3 = this.type;
        StringBuilder sb = new StringBuilder("PixLimitTypeResponse(description=");
        sb.append(str);
        sb.append(", limit=");
        sb.append(pixLimitResponse);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        String str = this.description;
        if (str == null) {
            int i3 = ColorUtilsCompanion + 49;
            ColorUtils = i3 % 128;
            i = i3 % 2 != 0 ? 1 : 0;
        } else {
            int iHashCode = str.hashCode();
            int i4 = ColorUtilsCompanion + 99;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode;
        }
        return (((((i * 31) + this.limit.hashCode()) * 31) + this.title.hashCode()) * 31) + this.type.hashCode();
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 35 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
        return str;
    }

    public final PixLimitResponse getLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixLimitResponse pixLimitResponse = this.limit;
        int i4 = i3 + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixLimitResponse;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixLimitTypeResponse)) {
            int i2 = ColorUtilsCompanion + 75;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        PixLimitTypeResponse pixLimitTypeResponse = (PixLimitTypeResponse) other;
        if (!Intrinsics.areEqual(this.description, pixLimitTypeResponse.description)) {
            int i4 = ColorUtils;
            int i5 = i4 + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 15;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.limit, pixLimitTypeResponse.limit)) {
            int i9 = ColorUtils + 59;
            ColorUtilsCompanion = i9 % 128;
            return i9 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.title, pixLimitTypeResponse.title) || !Intrinsics.areEqual(this.type, pixLimitTypeResponse.type)) {
            return false;
        }
        int i10 = ColorUtilsCompanion + 93;
        ColorUtils = i10 % 128;
        if (i10 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitTypeResponse copy(String description, PixLimitResponse limit, String title, String type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limit, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(type, "");
        PixLimitTypeResponse pixLimitTypeResponse = new PixLimitTypeResponse(description, limit, title, type);
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pixLimitTypeResponse;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixLimitResponse pixLimitResponse = this.limit;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return pixLimitResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixLimitTypeResponse copy$default(PixLimitTypeResponse pixLimitTypeResponse, String str, PixLimitResponse pixLimitResponse, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 5;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2;
            String str4 = pixLimitTypeResponse.description;
            int i9 = i7 + 105;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            str = str4;
        }
        if ((i & 2) != 0) {
            int i11 = ColorUtils + 113;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            pixLimitResponse = pixLimitTypeResponse.limit;
        }
        if ((i & 4) != 0) {
            str2 = pixLimitTypeResponse.title;
        }
        if ((i & 8) != 0) {
            str3 = pixLimitTypeResponse.type;
        }
        PixLimitTypeResponse pixLimitTypeResponseCopy = pixLimitTypeResponse.copy(str, pixLimitResponse, str2, str3);
        int i13 = ColorUtils + 91;
        ColorUtilsCompanion = i13 % 128;
        int i14 = i13 % 2;
        return pixLimitTypeResponseCopy;
    }
}
