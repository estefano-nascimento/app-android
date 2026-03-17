package br.com.xpinc.stock.home.data.model;

import br.com.xpinc.stock.home.domain.model.SimpleBannerButton;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/SimpleBannerButtonResponse;", "", "", "title", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/home/domain/model/SimpleBannerButton;", "toDomain", "()Lbr/com/xpinc/stock/home/domain/model/SimpleBannerButton;", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/home/data/model/SimpleBannerButtonResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleBannerButtonResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String title;
    private final String url;

    public SimpleBannerButtonResponse(@Json(name = "title") String str, @Json(name = "url") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.url = str2;
    }

    public final SimpleBannerButton toDomain() {
        int i = 2 % 2;
        SimpleBannerButton simpleBannerButton = new SimpleBannerButton(this.title, this.url);
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleBannerButton;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.url;
        StringBuilder sb = new StringBuilder("SimpleBannerButtonResponse(title=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.title.hashCode() >> 30) / this.url.hashCode() : (this.title.hashCode() * 31) + this.url.hashCode();
        int i3 = FlutterError + 51;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.url;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleBannerButtonResponse)) {
            int i5 = i2 + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        SimpleBannerButtonResponse simpleBannerButtonResponse = (SimpleBannerButtonResponse) other;
        if (Intrinsics.areEqual(this.title, simpleBannerButtonResponse.title)) {
            if (Intrinsics.areEqual(this.url, simpleBannerButtonResponse.url)) {
                return true;
            }
            int i7 = FlutterError + 69;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = FlutterError + 95;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SimpleBannerButtonResponse copy(@Json(name = "title") String title, @Json(name = "url") String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(url, "");
        SimpleBannerButtonResponse simpleBannerButtonResponse = new SimpleBannerButtonResponse(title, url);
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleBannerButtonResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SimpleBannerButtonResponse copy$default(SimpleBannerButtonResponse simpleBannerButtonResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = simpleBannerButtonResponse.title;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = simpleBannerButtonResponse.url;
            if (i6 != 0) {
                int i7 = 49 / 0;
            }
        }
        return simpleBannerButtonResponse.copy(str, str2);
    }
}
