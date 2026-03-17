package br.com.xpinc.acquisition.base.model.actioncell;

import br.com.xpinc.acquisition.base.model.analytics.AcquisitionComponentAnalyticsResponse;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/actioncell/AcquisitionActionCellDataResponse;", "", "", "title", "description", "", "hasDivisor", "image", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;)Lbr/com/xpinc/acquisition/base/model/actioncell/AcquisitionActionCellDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Z", "getHasDivisor", "getImage", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionActionCellDataResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionComponentAnalyticsResponse analytics;
    private final String description;
    private final boolean hasDivisor;
    private final String image;
    private final String title;

    public AcquisitionActionCellDataResponse(String str, String str2, boolean z, String str3, AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse) {
        this.title = str;
        this.description = str2;
        this.hasDivisor = z;
        this.image = str3;
        this.analytics = acquisitionComponentAnalyticsResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionActionCellDataResponse(String str, String str2, boolean z, String str3, AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        String str6;
        AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse2;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 93;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 103;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str6 = null;
        } else {
            str6 = str3;
        }
        if ((i & 16) != 0) {
            int i7 = FlutterError + 115;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            acquisitionComponentAnalyticsResponse2 = null;
        } else {
            acquisitionComponentAnalyticsResponse2 = acquisitionComponentAnalyticsResponse;
        }
        this(str4, str5, z, str6, acquisitionComponentAnalyticsResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        boolean z = this.hasDivisor;
        String str3 = this.image;
        AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionActionCellDataResponse(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", hasDivisor=");
        sb.append(z);
        sb.append(", image=");
        sb.append(str3);
        sb.append(", analytics=");
        sb.append(acquisitionComponentAnalyticsResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.title;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = FlutterError + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        String str2 = this.description;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasDivisor);
        String str3 = this.image;
        if (str3 == null) {
            int i4 = FlutterError + 119;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 63;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse = this.analytics;
        int iHashCode4 = (((((((iHashCode * 31) + iHashCode3) * 31) + iM) * 31) + iHashCode2) * 31) + (acquisitionComponentAnalyticsResponse != null ? acquisitionComponentAnalyticsResponse.hashCode() : 0);
        int i9 = FlutterError + 33;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return iHashCode4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return str;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getHasDivisor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.hasDivisor;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentAnalyticsResponse getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse = this.analytics;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentAnalyticsResponse;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 107;
        br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.FlutterError = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.FlutterError + 3;
        br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if ((r6 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r5.hasDivisor == r6.hasDivisor) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.image, r6.image) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        r6 = br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.IsEnabledMessageCompanion + 43;
        br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.analytics, r6.analytics) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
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
            int r1 = br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.FlutterError
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 98
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse
            if (r1 != 0) goto L25
            int r2 = r2 + 107
            int r6 = r2 % 128
            br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.FlutterError = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse r6 = (br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse) r6
            java.lang.String r1 = r5.title
            java.lang.String r2 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3e
            int r6 = br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.FlutterError
            int r6 = r6 + 3
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L3d
            return r3
        L3d:
            return r4
        L3e:
            java.lang.String r1 = r5.description
            java.lang.String r2 = r6.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L49
            return r4
        L49:
            boolean r1 = r5.hasDivisor
            boolean r2 = r6.hasDivisor
            if (r1 == r2) goto L50
            return r4
        L50:
            java.lang.String r1 = r5.image
            java.lang.String r2 = r6.image
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L64
            int r6 = br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.IsEnabledMessageCompanion
            int r6 = r6 + 43
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L64:
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionComponentAnalyticsResponse r0 = r5.analytics
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionComponentAnalyticsResponse r6 = r6.analytics
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L6f
            return r4
        L6f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse.equals(java.lang.Object):boolean");
    }

    public final AcquisitionActionCellDataResponse copy(String title, String description, boolean hasDivisor, String image, AcquisitionComponentAnalyticsResponse analytics) {
        int i = 2 % 2;
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse = new AcquisitionActionCellDataResponse(title, description, hasDivisor, image, analytics);
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionActionCellDataResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentAnalyticsResponse component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse = this.analytics;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionComponentAnalyticsResponse;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasDivisor;
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionActionCellDataResponse copy$default(AcquisitionActionCellDataResponse acquisitionActionCellDataResponse, String str, String str2, boolean z, String str3, AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionActionCellDataResponse.title;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = acquisitionActionCellDataResponse.description;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            int i3 = FlutterError + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = acquisitionActionCellDataResponse.hasDivisor;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessageCompanion + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str3 = acquisitionActionCellDataResponse.image;
            if (i6 == 0) {
                int i7 = 32 / 0;
            }
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            acquisitionComponentAnalyticsResponse = acquisitionActionCellDataResponse.analytics;
        }
        return acquisitionActionCellDataResponse.copy(str4, str5, z2, str6, acquisitionComponentAnalyticsResponse);
    }
}
