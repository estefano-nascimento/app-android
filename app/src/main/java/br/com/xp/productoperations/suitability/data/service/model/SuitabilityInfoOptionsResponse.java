package br.com.xp.productoperations.suitability.data.service.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOptionsResponse;", "", "", "title", Constants.KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOptionsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SuitabilityInfoOptionsResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String key;
    private final String title;

    public SuitabilityInfoOptionsResponse(String str, String str2) {
        this.title = str;
        this.key = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.key;
        StringBuilder sb = new StringBuilder("SuitabilityInfoOptionsResponse(title=");
        sb.append(str);
        sb.append(", key=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 33 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        if (str == null) {
            int i5 = i2 + 5;
            ColorUtilsCompanion = i5 % 128;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.key;
        int iHashCode2 = (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
        int i6 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return iHashCode2;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r6 = br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.IsEnabledMessage + 25;
        br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.key, r6.key) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r6 = br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.ColorUtilsCompanion + 13;
        br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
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
            int r1 = br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.ColorUtilsCompanion
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 45
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse r6 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse) r6
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L34
            int r6 = br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.IsEnabledMessage
            int r6 = r6 + 25
            int r1 = r6 % 128
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r3
        L34:
            java.lang.String r1 = r5.key
            java.lang.String r6 = r6.key
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L48
            int r6 = br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.ColorUtilsCompanion
            int r6 = r6 + 13
            int r1 = r6 % 128
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r3
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse.equals(java.lang.Object):boolean");
    }

    public final SuitabilityInfoOptionsResponse copy(String title, String key) {
        int i = 2 % 2;
        SuitabilityInfoOptionsResponse suitabilityInfoOptionsResponse = new SuitabilityInfoOptionsResponse(title, key);
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return suitabilityInfoOptionsResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public static /* synthetic */ SuitabilityInfoOptionsResponse copy$default(SuitabilityInfoOptionsResponse suitabilityInfoOptionsResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = suitabilityInfoOptionsResponse.title;
        }
        if ((i & 2) != 0) {
            str2 = suitabilityInfoOptionsResponse.key;
        }
        SuitabilityInfoOptionsResponse suitabilityInfoOptionsResponseCopy = suitabilityInfoOptionsResponse.copy(str, str2);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return suitabilityInfoOptionsResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
