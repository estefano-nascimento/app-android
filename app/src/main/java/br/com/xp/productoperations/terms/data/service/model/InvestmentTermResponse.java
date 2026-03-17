package br.com.xp.productoperations.terms.data.service.model;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/terms/data/service/model/InvestmentTermResponse;", "", "", "id", "", PendingItemContent.TYPE_HTML, "<init>", "(Ljava/lang/Long;Ljava/lang/String;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lbr/com/xp/productoperations/terms/data/service/model/InvestmentTermResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Long;", "getId", "Ljava/lang/String;", "getHtml"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentTermResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String html;
    private final Long id;

    public InvestmentTermResponse(@Json(name = "fund") Long l, @Json(name = "contract") String str) {
        this.id = l;
        this.html = str;
    }

    public final String toString() {
        int i = 2 % 2;
        Long l = this.id;
        String str = this.html;
        StringBuilder sb = new StringBuilder("InvestmentTermResponse(id=");
        sb.append(l);
        sb.append(", html=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 31 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse.ColorUtils
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            java.lang.Long r1 = r5.id
            r3 = 1
            if (r1 != 0) goto L15
            goto L31
        L15:
            r2 = r3
            goto L1d
        L17:
            java.lang.Long r1 = r5.id
            if (r1 != 0) goto L1d
            r3 = r2
            goto L31
        L1d:
            int r1 = r1.hashCode()
            int r3 = br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse.FlutterError
            int r3 = r3 + 53
            int r4 = r3 % 128
            br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse.ColorUtils = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L2f
            r0 = 4
            int r0 = r0 / 3
        L2f:
            r3 = r2
            r2 = r1
        L31:
            java.lang.String r0 = r5.html
            if (r0 == 0) goto L39
            int r3 = r0.hashCode()
        L39:
            int r2 = r2 * 31
            int r2 = r2 + r3
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse.hashCode():int");
    }

    public final Long getId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.id;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return l;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHtml() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.html;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentTermResponse)) {
            int i2 = FlutterError + 27;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        InvestmentTermResponse investmentTermResponse = (InvestmentTermResponse) other;
        if (!Intrinsics.areEqual(this.id, investmentTermResponse.id)) {
            int i4 = ColorUtils + 121;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.html, investmentTermResponse.html)) {
            return false;
        }
        int i5 = ColorUtils + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final InvestmentTermResponse copy(@Json(name = "fund") Long id, @Json(name = "contract") String html) {
        int i = 2 % 2;
        InvestmentTermResponse investmentTermResponse = new InvestmentTermResponse(id, html);
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentTermResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.html;
        }
        throw null;
    }

    public final Long component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.id;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public static /* synthetic */ InvestmentTermResponse copy$default(InvestmentTermResponse investmentTermResponse, Long l, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 111;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            l = investmentTermResponse.id;
            int i5 = i4 + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 91;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                String str2 = investmentTermResponse.html;
                throw null;
            }
            str = investmentTermResponse.html;
        }
        return investmentTermResponse.copy(l, str);
    }
}
