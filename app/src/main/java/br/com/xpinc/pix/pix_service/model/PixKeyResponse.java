package br.com.xpinc.pix.pix_service.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJZ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u0010\u001b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "", "", "keyValue", "label", "registrationDate", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "keyType", "Lbr/com/xpinc/pix/pix_service/model/PixKeyStatus;", "status", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Lbr/com/xpinc/pix/pix_service/model/PixKeyClaimResponse;", "claim", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Lbr/com/xpinc/pix/pix_service/model/PixKeyStatus;ZLbr/com/xpinc/pix/pix_service/model/PixKeyClaimResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "component5", "()Lbr/com/xpinc/pix/pix_service/model/PixKeyStatus;", "component6", "()Z", "component7", "()Lbr/com/xpinc/pix/pix_service/model/PixKeyClaimResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Lbr/com/xpinc/pix/pix_service/model/PixKeyStatus;ZLbr/com/xpinc/pix/pix_service/model/PixKeyClaimResponse;)Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKeyValue", "getLabel", "getRegistrationDate", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getKeyType", "Lbr/com/xpinc/pix/pix_service/model/PixKeyStatus;", "getStatus", "Z", "getActive", "Lbr/com/xpinc/pix/pix_service/model/PixKeyClaimResponse;", "getClaim"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixKeyResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final boolean active;
    private final PixKeyClaimResponse claim;
    private final KeyOptionTypes keyType;
    private final String keyValue;
    private final String label;
    private final String registrationDate;
    private final PixKeyStatus status;

    public PixKeyResponse(String str, String str2, String str3, KeyOptionTypes keyOptionTypes, PixKeyStatus pixKeyStatus, boolean z, PixKeyClaimResponse pixKeyClaimResponse) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(keyOptionTypes, "");
        Intrinsics.checkNotNullParameter(pixKeyStatus, "");
        this.keyValue = str;
        this.label = str2;
        this.registrationDate = str3;
        this.keyType = keyOptionTypes;
        this.status = pixKeyStatus;
        this.active = z;
        this.claim = pixKeyClaimResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixKeyResponse(String str, String str2, String str3, KeyOptionTypes keyOptionTypes, PixKeyStatus pixKeyStatus, boolean z, PixKeyClaimResponse pixKeyClaimResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        PixKeyClaimResponse pixKeyClaimResponse2;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i & 64) != 0) {
            int i5 = ColorUtils + 23;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i6 = 2 % 2;
            pixKeyClaimResponse2 = null;
        } else {
            pixKeyClaimResponse2 = pixKeyClaimResponse;
        }
        this(str4, str2, str3, keyOptionTypes, pixKeyStatus, z, pixKeyClaimResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.keyValue;
        String str2 = this.label;
        String str3 = this.registrationDate;
        KeyOptionTypes keyOptionTypes = this.keyType;
        PixKeyStatus pixKeyStatus = this.status;
        boolean z = this.active;
        PixKeyClaimResponse pixKeyClaimResponse = this.claim;
        StringBuilder sb = new StringBuilder("PixKeyResponse(keyValue=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", registrationDate=");
        sb.append(str3);
        sb.append(", keyType=");
        sb.append(keyOptionTypes);
        sb.append(", status=");
        sb.append(pixKeyStatus);
        sb.append(", active=");
        sb.append(z);
        sb.append(", claim=");
        sb.append(pixKeyClaimResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 28 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.keyValue;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int iHashCode3 = this.label.hashCode();
        int iHashCode4 = this.registrationDate.hashCode();
        int iHashCode5 = this.keyType.hashCode();
        int iHashCode6 = this.status.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.active);
        PixKeyClaimResponse pixKeyClaimResponse = this.claim;
        if (pixKeyClaimResponse != null) {
            int i4 = ColorUtils + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = pixKeyClaimResponse.hashCode();
            int i6 = FlutterError + 47;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iM) * 31) + iHashCode;
    }

    public final PixKeyStatus getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixKeyStatus pixKeyStatus = this.status;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return pixKeyStatus;
        }
        throw null;
    }

    public final String getRegistrationDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.registrationDate;
        int i4 = i3 + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getLabel() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.label;
            int i4 = 24 / 0;
        } else {
            str = this.label;
        }
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getKeyValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.keyValue;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KeyOptionTypes getKeyType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.keyType;
        }
        throw null;
    }

    public final PixKeyClaimResponse getClaim() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixKeyClaimResponse pixKeyClaimResponse = this.claim;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return pixKeyClaimResponse;
        }
        throw null;
    }

    public final boolean getActive() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.active;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.pix.pix_service.model.PixKeyResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.pix.pix_service.model.PixKeyResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.keyValue, r6.keyValue)) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils + 81;
        br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if ((r6 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.label, r6.label) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError;
        r1 = r6 + 115;
        br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if ((r1 % 2) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        r6 = r6 + 95;
        br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if ((r6 % 2) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        r6 = 85 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.registrationDate, r6.registrationDate) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils + 95;
        br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
    
        if (r5.keyType == r6.keyType) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils + 107;
        br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        if ((r6 % 2) != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        if (r5.status == r6.status) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008f, code lost:
    
        if (r5.active == r6.active) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0091, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.claim, r6.claim) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009c, code lost:
    
        r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils + 109;
        br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a5, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a6, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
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
            int r1 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 54
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.model.PixKeyResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.pix.pix_service.model.PixKeyResponse r6 = (br.com.xpinc.pix.pix_service.model.PixKeyResponse) r6
            java.lang.String r1 = r5.keyValue
            java.lang.String r4 = r6.keyValue
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r2
            if (r1 == 0) goto L38
            int r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils
            int r6 = r6 + 81
            int r1 = r6 % 128
            br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L37
            return r2
        L37:
            return r3
        L38:
            java.lang.String r1 = r5.label
            java.lang.String r4 = r6.label
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L5c
            int r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError
            int r1 = r6 + 115
            int r4 = r1 % 128
            br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L4e
            goto L4f
        L4e:
            r2 = r3
        L4f:
            int r6 = r6 + 95
            int r1 = r6 % 128
            br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L5b
            r6 = 85
            int r6 = r6 / r3
        L5b:
            return r2
        L5c:
            java.lang.String r1 = r5.registrationDate
            java.lang.String r4 = r6.registrationDate
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L70
            int r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils
            int r6 = r6 + 95
            int r1 = r6 % 128
            br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r1
            int r6 = r6 % r0
            return r3
        L70:
            br.com.xpinc.pix.pix_service.model.KeyOptionTypes r1 = r5.keyType
            br.com.xpinc.pix.pix_service.model.KeyOptionTypes r4 = r6.keyType
            if (r1 == r4) goto L84
            int r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils
            int r6 = r6 + 107
            int r1 = r6 % 128
            br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L82
            goto L83
        L82:
            r2 = r3
        L83:
            return r2
        L84:
            br.com.xpinc.pix.pix_service.model.PixKeyStatus r1 = r5.status
            br.com.xpinc.pix.pix_service.model.PixKeyStatus r4 = r6.status
            if (r1 == r4) goto L8b
            return r3
        L8b:
            boolean r1 = r5.active
            boolean r4 = r6.active
            if (r1 == r4) goto L92
            return r3
        L92:
            br.com.xpinc.pix.pix_service.model.PixKeyClaimResponse r1 = r5.claim
            br.com.xpinc.pix.pix_service.model.PixKeyClaimResponse r6 = r6.claim
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto La6
            int r6 = br.com.xpinc.pix.pix_service.model.PixKeyResponse.ColorUtils
            int r6 = r6 + 109
            int r1 = r6 % 128
            br.com.xpinc.pix.pix_service.model.PixKeyResponse.FlutterError = r1
            int r6 = r6 % r0
            return r3
        La6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.PixKeyResponse.equals(java.lang.Object):boolean");
    }

    public final PixKeyResponse copy(String keyValue, String label, String registrationDate, KeyOptionTypes keyType, PixKeyStatus status, boolean active, PixKeyClaimResponse claim) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(registrationDate, "");
        Intrinsics.checkNotNullParameter(keyType, "");
        Intrinsics.checkNotNullParameter(status, "");
        PixKeyResponse pixKeyResponse = new PixKeyResponse(keyValue, label, registrationDate, keyType, status, active, claim);
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixKeyResponse;
    }

    public final PixKeyClaimResponse component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixKeyClaimResponse pixKeyClaimResponse = this.claim;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return pixKeyClaimResponse;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.active;
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        return z;
    }

    public final PixKeyStatus component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixKeyStatus pixKeyStatus = this.status;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return pixKeyStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final KeyOptionTypes component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.keyType;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.registrationDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.keyValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixKeyResponse copy$default(PixKeyResponse pixKeyResponse, String str, String str2, String str3, KeyOptionTypes keyOptionTypes, PixKeyStatus pixKeyStatus, boolean z, PixKeyClaimResponse pixKeyClaimResponse, int i, Object obj) {
        String str4;
        PixKeyStatus pixKeyStatus2;
        boolean z2;
        PixKeyClaimResponse pixKeyClaimResponse2;
        int i2 = 2 % 2;
        String str5 = (i & 1) != 0 ? pixKeyResponse.keyValue : str;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 79;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str4 = pixKeyResponse.label;
                int i4 = 27 / 0;
            } else {
                str4 = pixKeyResponse.label;
            }
        } else {
            str4 = str2;
        }
        String str6 = (i & 4) != 0 ? pixKeyResponse.registrationDate : str3;
        KeyOptionTypes keyOptionTypes2 = (i & 8) != 0 ? pixKeyResponse.keyType : keyOptionTypes;
        if ((i & 16) != 0) {
            int i5 = FlutterError + 27;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            pixKeyStatus2 = pixKeyResponse.status;
        } else {
            pixKeyStatus2 = pixKeyStatus;
        }
        if ((i & 32) != 0) {
            int i7 = ColorUtils + 69;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                z2 = pixKeyResponse.active;
                int i8 = 97 / 0;
            } else {
                z2 = pixKeyResponse.active;
            }
        } else {
            z2 = z;
        }
        if ((i & 64) != 0) {
            int i9 = ColorUtils;
            int i10 = i9 + 93;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            pixKeyClaimResponse2 = pixKeyResponse.claim;
            int i12 = i9 + 113;
            FlutterError = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 2 / 5;
            }
        } else {
            pixKeyClaimResponse2 = pixKeyClaimResponse;
        }
        return pixKeyResponse.copy(str5, str4, str6, keyOptionTypes2, pixKeyStatus2, z2, pixKeyClaimResponse2);
    }
}
