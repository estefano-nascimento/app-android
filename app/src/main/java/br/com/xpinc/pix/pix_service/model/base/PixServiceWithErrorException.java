package br.com.xpinc.pix.pix_service.model.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ.\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/base/PixServiceWithErrorException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "id", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/base/PixServiceWithErrorException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixServiceWithErrorException extends Exception {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String description;
    private final String id;
    private final String title;

    public PixServiceWithErrorException(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.title = str2;
        this.description = str3;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("PixServiceWithErrorException(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.id.hashCode();
        return i3 == 0 ? (((iHashCode >> 28) >> this.title.hashCode()) >> 58) << this.description.hashCode() : (((iHashCode * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 29;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof PixServiceWithErrorException)) {
            return false;
        }
        PixServiceWithErrorException pixServiceWithErrorException = (PixServiceWithErrorException) other;
        if (!Intrinsics.areEqual(this.id, pixServiceWithErrorException.id)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, pixServiceWithErrorException.title)) {
            int i6 = ColorUtils + 11;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, pixServiceWithErrorException.description)) {
            return false;
        }
        int i8 = ColorUtils + 21;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return true;
    }

    public final PixServiceWithErrorException copy(String id, String title, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        PixServiceWithErrorException pixServiceWithErrorException = new PixServiceWithErrorException(id, title, description);
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixServiceWithErrorException;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 92 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixServiceWithErrorException copy$default(PixServiceWithErrorException pixServiceWithErrorException, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = pixServiceWithErrorException.id;
        }
        if ((i & 2) != 0) {
            str2 = pixServiceWithErrorException.title;
        }
        if ((i & 4) != 0) {
            str3 = pixServiceWithErrorException.description;
        }
        PixServiceWithErrorException pixServiceWithErrorExceptionCopy = pixServiceWithErrorException.copy(str, str2, str3);
        int i4 = ColorUtils + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pixServiceWithErrorExceptionCopy;
        }
        throw null;
    }
}
