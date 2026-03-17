package br.com.xpinc.stock.services.cancellation.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationBannerResponse;", "", "", "title", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationBannerResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationBannerResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String text;
    private final String title;

    public CancellationBannerResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.text = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.text;
        StringBuilder sb = new StringBuilder("CancellationBannerResponse(title=");
        sb.append(str);
        sb.append(", text=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.text.hashCode();
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getText() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.text;
            int i4 = 26 / 0;
        } else {
            str = this.text;
        }
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.text, r6.text) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        r6 = br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse.FlutterError + 25;
        br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if ((r6 % 2) != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r6 = 39 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        return true;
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
            int r1 = br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse.FlutterError
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 84
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse r6 = (br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse) r6
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2b
            return r3
        L2b:
            java.lang.String r1 = r5.text
            java.lang.String r6 = r6.text
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L36
            return r3
        L36:
            int r6 = br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse.FlutterError
            int r6 = r6 + 25
            int r1 = r6 % 128
            br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L44
            r6 = 39
            int r6 = r6 / r3
        L44:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse.equals(java.lang.Object):boolean");
    }

    public final CancellationBannerResponse copy(String title, String text) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(text, "");
        CancellationBannerResponse cancellationBannerResponse = new CancellationBannerResponse(title, text);
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return cancellationBannerResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.text;
        int i4 = i3 + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ CancellationBannerResponse copy$default(CancellationBannerResponse cancellationBannerResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 41;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 79;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = cancellationBannerResponse.title;
            if (i7 != 0) {
                int i8 = 15 / 0;
            }
        }
        if ((i & 2) != 0) {
            str2 = cancellationBannerResponse.text;
            int i9 = FlutterError + 37;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        return cancellationBannerResponse.copy(str, str2);
    }
}
