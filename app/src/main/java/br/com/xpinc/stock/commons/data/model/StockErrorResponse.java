package br.com.xpinc.stock.commons.data.model;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JJ\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\rR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;", "", "", "code", "environment", "message", "title", "", "Lbr/com/xpinc/stock/commons/data/model/StockErrorDomain;", "errorDomain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode", "getEnvironment", "getMessage", "getTitle", "Ljava/util/List;", "getErrorDomain"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockErrorResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String code;
    private final String environment;
    private final List<StockErrorDomain> errorDomain;
    private final String message;
    private final String title;

    public StockErrorResponse(String str, String str2, String str3, String str4, List<StockErrorDomain> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.code = str;
        this.environment = str2;
        this.message = str3;
        this.title = str4;
        this.errorDomain = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockErrorResponse(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        String str7 = "";
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            str = "";
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 91;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                list.hashCode();
                throw null;
            }
            str5 = "";
        } else {
            str5 = str2;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str6 = "";
        } else {
            str6 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = FlutterError + 25;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        } else {
            str7 = str4;
        }
        this(str, str5, str6, str7, (i & 16) == 0 ? list : null);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        String str2 = this.environment;
        String str3 = this.message;
        String str4 = this.title;
        List<StockErrorDomain> list = this.errorDomain;
        StringBuilder sb = new StringBuilder("StockErrorResponse(code=");
        sb.append(str);
        sb.append(", environment=");
        sb.append(str2);
        sb.append(", message=");
        sb.append(str3);
        sb.append(", title=");
        sb.append(str4);
        sb.append(", errorDomain=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.code.hashCode();
            this.environment.hashCode();
            this.message.hashCode();
            this.title.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.code.hashCode();
        int iHashCode3 = this.environment.hashCode();
        int iHashCode4 = this.message.hashCode();
        int iHashCode5 = this.title.hashCode();
        List<StockErrorDomain> list = this.errorDomain;
        if (list == null) {
            int i3 = ColorUtils + 33;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i2 + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<StockErrorDomain> getErrorDomain() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<StockErrorDomain> list = this.errorDomain;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEnvironment() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.environment;
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockErrorResponse)) {
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockErrorResponse stockErrorResponse = (StockErrorResponse) other;
        if (!Intrinsics.areEqual(this.code, stockErrorResponse.code) || !Intrinsics.areEqual(this.environment, stockErrorResponse.environment) || (!Intrinsics.areEqual(this.message, stockErrorResponse.message)) || !Intrinsics.areEqual(this.title, stockErrorResponse.title)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.errorDomain, stockErrorResponse.errorDomain))) {
            return true;
        }
        int i4 = FlutterError + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final StockErrorResponse copy(String code, String environment, String message, String title, List<StockErrorDomain> errorDomain) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(code, "");
        Intrinsics.checkNotNullParameter(environment, "");
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(title, "");
        StockErrorResponse stockErrorResponse = new StockErrorResponse(code, environment, message, title, errorDomain);
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockErrorResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<StockErrorDomain> component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<StockErrorDomain> list = this.errorDomain;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 48 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.environment;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.code;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockErrorResponse copy$default(StockErrorResponse stockErrorResponse, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 39;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = stockErrorResponse.code;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i6 = i4 + 79;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            String str6 = stockErrorResponse.environment;
            if (i7 != 0) {
                int i8 = 74 / 0;
            }
            str2 = str6;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = stockErrorResponse.message;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = stockErrorResponse.title;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            list = stockErrorResponse.errorDomain;
        }
        return stockErrorResponse.copy(str5, str7, str8, str9, list);
    }

    public StockErrorResponse() {
        this(null, null, null, null, null, 31, null);
    }
}
