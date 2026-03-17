package br.com.xpinc.acquisition.base.model.welcomeinfo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/welcomeinfo/AcquisitionWelcomeInfoResponse;", "", "", "image", "title", "message", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/welcomeinfo/AcquisitionWelcomeInfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImage", "getTitle", "getMessage", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionWelcomeInfoResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String image;
    private final String message;
    private final String title;
    private final String type;

    public AcquisitionWelcomeInfoResponse(String str, String str2, String str3, String str4) {
        this.image = str;
        this.title = str2;
        this.message = str3;
        this.type = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.image;
        String str2 = this.title;
        String str3 = this.message;
        String str4 = this.type;
        StringBuilder sb = new StringBuilder("AcquisitionWelcomeInfoResponse(image=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", message=");
        sb.append(str3);
        sb.append(", type=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse.ColorUtils
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L18
            java.lang.String r1 = r8.image
            if (r1 != 0) goto L16
            r1 = r3
            goto L1d
        L16:
            r2 = r3
            goto L2b
        L18:
            java.lang.String r1 = r8.image
            if (r1 != 0) goto L2a
            r1 = r4
        L1d:
            int r2 = r2 + 27
            int r5 = r2 % 128
            br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse.ColorUtils = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L28
            r2 = r3
            goto L32
        L28:
            r2 = r4
            goto L32
        L2a:
            r2 = r4
        L2b:
            int r1 = r1.hashCode()
            r7 = r2
            r2 = r1
            r1 = r7
        L32:
            java.lang.String r5 = r8.title
            if (r5 != 0) goto L38
            r5 = r4
            goto L3c
        L38:
            int r5 = r5.hashCode()
        L3c:
            java.lang.String r6 = r8.message
            if (r6 != 0) goto L41
            goto L45
        L41:
            int r4 = r6.hashCode()
        L45:
            java.lang.String r6 = r8.type
            if (r6 == 0) goto L55
            int r1 = br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse.ColorUtils
            int r1 = r1 + r3
            int r3 = r1 % 128
            br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            int r1 = r6.hashCode()
        L55:
            int r2 = r2 * 31
            int r2 = r2 + r5
            int r2 = r2 * 31
            int r2 = r2 + r4
            int r2 = r2 * 31
            int r2 = r2 + r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse.hashCode():int");
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.image;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionWelcomeInfoResponse)) {
            int i2 = ColorUtils + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse = (AcquisitionWelcomeInfoResponse) other;
        if (!(!Intrinsics.areEqual(this.image, acquisitionWelcomeInfoResponse.image))) {
            if (!Intrinsics.areEqual(this.title, acquisitionWelcomeInfoResponse.title)) {
                int i4 = IsEnabledMessageCompanion + 39;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.message, acquisitionWelcomeInfoResponse.message)) {
                int i6 = IsEnabledMessageCompanion + 25;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.type, acquisitionWelcomeInfoResponse.type)) {
                return true;
            }
        }
        return false;
    }

    public final AcquisitionWelcomeInfoResponse copy(String image, String title, String message, String type) {
        int i = 2 % 2;
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse = new AcquisitionWelcomeInfoResponse(image, title, message, type);
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionWelcomeInfoResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.image;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionWelcomeInfoResponse copy$default(AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = acquisitionWelcomeInfoResponse.image;
            int i5 = i4 + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionWelcomeInfoResponse.title;
        }
        if ((i & 4) != 0) {
            str3 = acquisitionWelcomeInfoResponse.message;
            int i7 = ColorUtils + 113;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 8) != 0) {
            int i9 = ColorUtils + 79;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            str4 = acquisitionWelcomeInfoResponse.type;
        }
        return acquisitionWelcomeInfoResponse.copy(str, str2, str3, str4);
    }
}
