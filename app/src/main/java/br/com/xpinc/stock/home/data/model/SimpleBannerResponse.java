package br.com.xpinc.stock.home.data.model;

import br.com.xpinc.stock.home.domain.model.SimpleBanner;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/SimpleBannerResponse;", "", "", "description", "Lbr/com/xpinc/stock/home/data/model/SimpleBannerButtonResponse;", "button", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/home/data/model/SimpleBannerButtonResponse;)V", "Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "toDomain", "()Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/home/data/model/SimpleBannerButtonResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/home/data/model/SimpleBannerButtonResponse;)Lbr/com/xpinc/stock/home/data/model/SimpleBannerResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "Lbr/com/xpinc/stock/home/data/model/SimpleBannerButtonResponse;", "getButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleBannerResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final SimpleBannerButtonResponse button;
    private final String description;

    public SimpleBannerResponse(@Json(name = "description") String str, @Json(name = "button") SimpleBannerButtonResponse simpleBannerButtonResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(simpleBannerButtonResponse, "");
        this.description = str;
        this.button = simpleBannerButtonResponse;
    }

    public final SimpleBanner toDomain() {
        int i = 2 % 2;
        SimpleBanner simpleBanner = new SimpleBanner(this.description, this.button.toDomain());
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return simpleBanner;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        SimpleBannerButtonResponse simpleBannerButtonResponse = this.button;
        StringBuilder sb = new StringBuilder("SimpleBannerResponse(description=");
        sb.append(str);
        sb.append(", button=");
        sb.append(simpleBannerButtonResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            str.hashCode();
            return 0 / this.button.hashCode();
        }
        return this.button.hashCode() + (str.hashCode() * 31);
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final SimpleBannerButtonResponse getButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SimpleBannerButtonResponse simpleBannerButtonResponse = this.button;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return simpleBannerButtonResponse;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.home.data.model.SimpleBannerResponse) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r6 = (br.com.xpinc.stock.home.data.model.SimpleBannerResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.button, r6.button) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r6 = br.com.xpinc.stock.home.data.model.SimpleBannerResponse.IsEnabledMessage + 95;
        br.com.xpinc.stock.home.data.model.SimpleBannerResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r1 = r1 + 37;
        r6 = r1 % 128;
        br.com.xpinc.stock.home.data.model.SimpleBannerResponse.FlutterError = r6;
        r1 = r1 % 2;
        r6 = r6 + 117;
        br.com.xpinc.stock.home.data.model.SimpleBannerResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.data.model.SimpleBannerResponse.IsEnabledMessage
            int r2 = r1 + 1
            int r3 = r2 % 128
            br.com.xpinc.stock.home.data.model.SimpleBannerResponse.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 52
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.stock.home.data.model.SimpleBannerResponse
            if (r2 == 0) goto L3f
            br.com.xpinc.stock.home.data.model.SimpleBannerResponse r6 = (br.com.xpinc.stock.home.data.model.SimpleBannerResponse) r6
            java.lang.String r1 = r5.description
            java.lang.String r2 = r6.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L2a
            return r4
        L2a:
            br.com.xpinc.stock.home.data.model.SimpleBannerButtonResponse r1 = r5.button
            br.com.xpinc.stock.home.data.model.SimpleBannerButtonResponse r6 = r6.button
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L3e
            int r6 = br.com.xpinc.stock.home.data.model.SimpleBannerResponse.IsEnabledMessage
            int r6 = r6 + 95
            int r1 = r6 % 128
            br.com.xpinc.stock.home.data.model.SimpleBannerResponse.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L3e:
            return r3
        L3f:
            int r1 = r1 + 37
            int r6 = r1 % 128
            br.com.xpinc.stock.home.data.model.SimpleBannerResponse.FlutterError = r6
            int r1 = r1 % r0
            int r6 = r6 + 117
            int r1 = r6 % 128
            br.com.xpinc.stock.home.data.model.SimpleBannerResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.data.model.SimpleBannerResponse.equals(java.lang.Object):boolean");
    }

    public final SimpleBannerResponse copy(@Json(name = "description") String description, @Json(name = "button") SimpleBannerButtonResponse button) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(button, "");
        SimpleBannerResponse simpleBannerResponse = new SimpleBannerResponse(description, button);
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return simpleBannerResponse;
    }

    public final SimpleBannerButtonResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.button;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SimpleBannerResponse copy$default(SimpleBannerResponse simpleBannerResponse, String str, SimpleBannerButtonResponse simpleBannerButtonResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 81;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                String str2 = simpleBannerResponse.description;
                throw null;
            }
            str = simpleBannerResponse.description;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 27;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                SimpleBannerButtonResponse simpleBannerButtonResponse2 = simpleBannerResponse.button;
                throw null;
            }
            simpleBannerButtonResponse = simpleBannerResponse.button;
        }
        return simpleBannerResponse.copy(str, simpleBannerButtonResponse);
    }
}
