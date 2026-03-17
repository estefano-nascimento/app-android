package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "", "", "screenName", "attributionFlow", "taggingVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getScreenName", "getAttributionFlow", "getTaggingVersion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ViewAnalytics {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String attributionFlow;
    private final String screenName;
    private final String taggingVersion;

    public ViewAnalytics(@Json(name = FirebaseAnalytics.Param.SCREEN_NAME) String str, @Json(name = "attribution_flow") String str2, @Json(name = "tagging_version") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.screenName = str;
        this.attributionFlow = str2;
        this.taggingVersion = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.screenName;
        String str2 = this.attributionFlow;
        String str3 = this.taggingVersion;
        StringBuilder sb = new StringBuilder("ViewAnalytics(screenName=");
        sb.append(str);
        sb.append(", attributionFlow=");
        sb.append(str2);
        sb.append(", taggingVersion=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 25;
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
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.screenName.hashCode();
        return (i3 != 0 ? ((iHashCode % 50) >> this.attributionFlow.hashCode()) << 120 : ((iHashCode * 31) + this.attributionFlow.hashCode()) * 31) + this.taggingVersion.hashCode();
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.taggingVersion;
        }
        throw null;
    }

    public final String getScreenName() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.screenName;
        }
        throw null;
    }

    public final String getAttributionFlow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.attributionFlow;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r6 = (br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.screenName, r6.screenName) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r6 = br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.FlutterError;
        r1 = r6 + 31;
        br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if ((r1 % 2) != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r6 = r6 + 53;
        br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if ((r6 % 2) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.attributionFlow, r6.attributionFlow) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6 = br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.FlutterError + 17;
        br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.taggingVersion, r6.taggingVersion)) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
    
        r1 = r1 + 5;
        br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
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
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.IsEnabledMessage
            int r2 = r1 + 105
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 74
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics
            if (r2 == 0) goto L63
            br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics r6 = (br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics) r6
            java.lang.String r1 = r5.screenName
            java.lang.String r2 = r6.screenName
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L42
            int r6 = br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.FlutterError
            int r1 = r6 + 31
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L35
            goto L36
        L35:
            r3 = r4
        L36:
            int r6 = r6 + 53
            int r1 = r6 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L40
            return r3
        L40:
            r6 = 0
            throw r6
        L42:
            java.lang.String r1 = r5.attributionFlow
            java.lang.String r2 = r6.attributionFlow
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L56
            int r6 = br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.FlutterError
            int r6 = r6 + 17
            int r1 = r6 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L56:
            java.lang.String r0 = r5.taggingVersion
            java.lang.String r6 = r6.taggingVersion
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            r6 = r6 ^ r3
            if (r6 == 0) goto L62
            return r4
        L62:
            return r3
        L63:
            int r1 = r1 + 5
            int r6 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.FlutterError = r6
            int r1 = r1 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics.equals(java.lang.Object):boolean");
    }

    public final ViewAnalytics copy(@Json(name = FirebaseAnalytics.Param.SCREEN_NAME) String screenName, @Json(name = "attribution_flow") String attributionFlow, @Json(name = "tagging_version") String taggingVersion) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(screenName, "");
        Intrinsics.checkNotNullParameter(attributionFlow, "");
        Intrinsics.checkNotNullParameter(taggingVersion, "");
        ViewAnalytics viewAnalytics = new ViewAnalytics(screenName, attributionFlow, taggingVersion);
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return viewAnalytics;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.taggingVersion;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.attributionFlow;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.screenName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ViewAnalytics copy$default(ViewAnalytics viewAnalytics, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = viewAnalytics.screenName;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 101;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str2 = viewAnalytics.attributionFlow;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str3 = viewAnalytics.taggingVersion;
        }
        return viewAnalytics.copy(str, str2, str3);
    }
}
