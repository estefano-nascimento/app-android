package br.com.xpinc.mobile.commons.session.customer.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;", "", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "type", "", "description", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "component2", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "getType", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SuitabilityData {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String description;
    private final SuitabilityType type;

    public SuitabilityData(SuitabilityType suitabilityType, String str) {
        Intrinsics.checkNotNullParameter(suitabilityType, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.type = suitabilityType;
        this.description = str;
    }

    public final String toString() {
        int i = 2 % 2;
        SuitabilityType suitabilityType = this.type;
        String str = this.description;
        StringBuilder sb = new StringBuilder("SuitabilityData(type=");
        sb.append(suitabilityType);
        sb.append(", description=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.type.hashCode();
        return i3 != 0 ? (iHashCode - 56) / this.description.hashCode() : (iHashCode * 31) + this.description.hashCode();
    }

    public final SuitabilityType getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityType = this.type;
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return suitabilityType;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r8 instanceof br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r8 = (br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData) r8;
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r7.type == r8.type) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r1 = r1 + 117;
        r8 = r1 % 128;
        br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.ColorUtilsCompanion = r8;
        r1 = r1 % 2;
        r8 = r8 + 115;
        br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.FlutterError = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if ((r8 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.description, r8.description) == true) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r8 = br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.FlutterError + 99;
        br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.ColorUtilsCompanion = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if ((r8 % 2) != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        r8 = br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.ColorUtilsCompanion + 49;
        br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.FlutterError = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if ((r8 % 2) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.FlutterError
            int r2 = r1 + 3
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 76
            int r2 = r2 / r4
            if (r7 != r8) goto L19
            goto L18
        L16:
            if (r7 != r8) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r8 instanceof br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData
            if (r2 != 0) goto L1e
            return r4
        L1e:
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData r8 = (br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData) r8
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType r2 = r7.type
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType r5 = r8.type
            r6 = 0
            if (r2 == r5) goto L3c
            int r1 = r1 + 117
            int r8 = r1 % 128
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.ColorUtilsCompanion = r8
            int r1 = r1 % r0
            int r8 = r8 + 115
            int r1 = r8 % 128
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.FlutterError = r1
            int r8 = r8 % r0
            if (r8 != 0) goto L38
            return r4
        L38:
            r6.hashCode()
            throw r6
        L3c:
            java.lang.String r1 = r7.description
            java.lang.String r8 = r8.description
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 == r3) goto L54
            int r8 = br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.FlutterError
            int r8 = r8 + 99
            int r1 = r8 % 128
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.ColorUtilsCompanion = r1
            int r8 = r8 % r0
            if (r8 != 0) goto L52
            goto L53
        L52:
            r3 = r4
        L53:
            return r3
        L54:
            int r8 = br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.ColorUtilsCompanion
            int r8 = r8 + 49
            int r1 = r8 % 128
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.FlutterError = r1
            int r8 = r8 % r0
            if (r8 != 0) goto L60
            return r3
        L60:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData.equals(java.lang.Object):boolean");
    }

    public final SuitabilityData copy(SuitabilityType type, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(description, "");
        SuitabilityData suitabilityData = new SuitabilityData(type, description);
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return suitabilityData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final SuitabilityType component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityType = this.type;
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        return suitabilityType;
    }

    public static /* synthetic */ SuitabilityData copy$default(SuitabilityData suitabilityData, SuitabilityType suitabilityType, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 109;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            suitabilityType = suitabilityData.type;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = i4 + 69;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str2 = suitabilityData.description;
                obj2.hashCode();
                throw null;
            }
            str = suitabilityData.description;
        }
        SuitabilityData suitabilityDataCopy = suitabilityData.copy(suitabilityType, str);
        int i6 = FlutterError + 31;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return suitabilityDataCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
