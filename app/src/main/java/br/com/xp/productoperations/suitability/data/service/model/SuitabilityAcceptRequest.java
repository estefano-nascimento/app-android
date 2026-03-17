package br.com.xp.productoperations.suitability.data.service.model;

import com.squareup.moshi.Json;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013\"\u0004\b\u0016\u0010\u0017R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "", "", "initials", Constants.KEY, "ip", "", "signatureKeys", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getInitials", "()Ljava/lang/String;", "getKey", "getIp", "setIp", "(Ljava/lang/String;)V", "Ljava/util/List;", "getSignatureKeys", "()Ljava/util/List;", "setSignatureKeys", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityAcceptRequest {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String initials;
    private String ip;
    private final String key;
    private List<String> signatureKeys;

    public SuitabilityAcceptRequest(@Json(name = "Initials") String str, @Json(name = "AcceptType") String str2, @Json(name = "IP") String str3, @Json(name = "SignatureKeys") List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.initials = str;
        this.key = str2;
        this.ip = str3;
        this.signatureKeys = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SuitabilityAcceptRequest(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 37;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str3 = "";
        }
        this(str, str2, str3, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[PHI: r5
      0x002f: PHI (r5v3 br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest) = 
      (r5v2 br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest)
      (r5v9 br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest)
     binds: [B:10:0x002d, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r5 instanceof br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest
            if (r1 == 0) goto L44
            int r1 = br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest.FlutterError
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L23
            java.lang.String r1 = r4.initials
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest r5 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest) r5
            java.lang.String r3 = r5.initials
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            r3 = 51
            int r3 = r3 / r2
            if (r1 == 0) goto L3a
            goto L2f
        L23:
            java.lang.String r1 = r4.initials
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest r5 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest) r5
            java.lang.String r3 = r5.initials
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L3a
        L2f:
            java.lang.String r1 = r4.key
            java.lang.String r5 = r5.key
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 == 0) goto L3a
            r2 = 1
        L3a:
            int r5 = br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest.ColorUtils
            int r5 = r5 + 23
            int r1 = r5 % 128
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest.FlutterError = r1
            int r5 = r5 % r0
            return r2
        L44:
            boolean r5 = super.equals(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.initials.hashCode();
            this.key.hashCode();
            this.ip.hashCode();
            throw null;
        }
        int iHashCode2 = this.initials.hashCode();
        int iHashCode3 = this.key.hashCode();
        int iHashCode4 = this.ip.hashCode();
        List<String> list = this.signatureKeys;
        if (list != null) {
            iHashCode = list.hashCode();
            int i3 = ColorUtils + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            int i5 = FlutterError + 45;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 % 2;
            }
            iHashCode = 0;
        }
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
    }

    public final void setSignatureKeys(List<String> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.signatureKeys = list;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIp(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ip = str;
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final List<String> getSignatureKeys() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.signatureKeys;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ip;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInitials() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.initials;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
