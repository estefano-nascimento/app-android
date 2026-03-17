package br.com.xpinc.stock.services.feedback.data.model;

import br.com.xpinc.stock.services.feedback.domain.model.Link;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", "", "", "text", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", "toDomain", "()Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LinkResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String text;
    private final String url;

    public LinkResponse(@Json(name = "text") String str, @Json(name = "url") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.text = str;
        this.url = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LinkResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 33;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 87 / 0;
            }
            int i5 = i2 + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 43;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str2 = "";
        }
        this(str, str2);
    }

    public final Link toDomain() {
        int i = 2 % 2;
        Object obj = null;
        Link link = new Link(this.text, this.url, null);
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return link;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.url;
        StringBuilder sb = new StringBuilder("LinkResponse(text=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.text.hashCode() - 39) >>> this.url.hashCode() : (this.text.hashCode() * 31) + this.url.hashCode();
        int i3 = ColorUtils + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 1;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof LinkResponse)) {
            return false;
        }
        LinkResponse linkResponse = (LinkResponse) other;
        if (!Intrinsics.areEqual(this.text, linkResponse.text)) {
            int i3 = ColorUtils + 17;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.url, linkResponse.url)) {
            return true;
        }
        int i5 = FlutterError + 91;
        ColorUtils = i5 % 128;
        return i5 % 2 != 0;
    }

    public final LinkResponse copy(@Json(name = "text") String text, @Json(name = "url") String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        LinkResponse linkResponse = new LinkResponse(text, url);
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return linkResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ LinkResponse copy$default(LinkResponse linkResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = linkResponse.text;
            int i3 = FlutterError + 15;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            str2 = linkResponse.url;
            int i5 = ColorUtils + 115;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return linkResponse.copy(str, str2);
    }

    public LinkResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
