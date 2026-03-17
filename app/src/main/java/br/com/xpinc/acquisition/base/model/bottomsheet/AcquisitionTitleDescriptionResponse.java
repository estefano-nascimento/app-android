package br.com.xpinc.acquisition.base.model.bottomsheet;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionTitleDescriptionResponse;", "", "", "title", "description", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "styles", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;)Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionTitleDescriptionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "getStyles"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionTitleDescriptionResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final AcquisitionComponentStyleResponse styles;
    private final String title;

    public AcquisitionTitleDescriptionResponse(String str, String str2, AcquisitionComponentStyleResponse acquisitionComponentStyleResponse) {
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
        this.styles = acquisitionComponentStyleResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionTitleDescriptionResponse(String str, String str2, AcquisitionComponentStyleResponse acquisitionComponentStyleResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 41;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = i2 + 29;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            acquisitionComponentStyleResponse = null;
        }
        this(str, str2, acquisitionComponentStyleResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponse = this.styles;
        StringBuilder sb = new StringBuilder("AcquisitionTitleDescriptionResponse(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", styles=");
        sb.append(acquisitionComponentStyleResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int iHashCode2 = 0;
        if (str == null) {
            int i5 = i3 + 109;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i7 = IsEnabledMessageCompanion + 13;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        int iHashCode3 = this.description.hashCode();
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponse = this.styles;
        if (acquisitionComponentStyleResponse != null) {
            int i9 = IsEnabledMessageCompanion + 87;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                acquisitionComponentStyleResponse.hashCode();
                throw null;
            }
            iHashCode2 = acquisitionComponentStyleResponse.hashCode();
        }
        return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AcquisitionComponentStyleResponse getStyles() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.styles;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        r6 = br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.FlutterError + 33;
        br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.styles, r6.styles)) == true) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 61;
        br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.FlutterError
            int r2 = r1 + 109
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 20
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 61
            int r6 = r1 % 128
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse r6 = (br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse) r6
            java.lang.String r1 = r5.title
            java.lang.String r2 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            java.lang.String r1 = r5.description
            java.lang.String r2 = r6.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L46
            int r6 = br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.FlutterError
            int r6 = r6 + 33
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r4
        L46:
            br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse r0 = r5.styles
            br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse r6 = r6.styles
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            r6 = r6 ^ r3
            if (r6 == r3) goto L52
            return r3
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse.equals(java.lang.Object):boolean");
    }

    public final AcquisitionTitleDescriptionResponse copy(String title, String description, AcquisitionComponentStyleResponse styles) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        AcquisitionTitleDescriptionResponse acquisitionTitleDescriptionResponse = new AcquisitionTitleDescriptionResponse(title, description, styles);
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionTitleDescriptionResponse;
    }

    public final AcquisitionComponentStyleResponse component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.styles;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionTitleDescriptionResponse copy$default(AcquisitionTitleDescriptionResponse acquisitionTitleDescriptionResponse, String str, String str2, AcquisitionComponentStyleResponse acquisitionComponentStyleResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 41;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            str = acquisitionTitleDescriptionResponse.title;
            int i6 = i4 + 75;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 103;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                String str3 = acquisitionTitleDescriptionResponse.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = acquisitionTitleDescriptionResponse.description;
        }
        if ((i & 4) != 0) {
            int i9 = IsEnabledMessageCompanion + 97;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            acquisitionComponentStyleResponse = acquisitionTitleDescriptionResponse.styles;
        }
        return acquisitionTitleDescriptionResponse.copy(str, str2, acquisitionComponentStyleResponse);
    }
}
