package br.com.xpinc.mobile.facialbiometrics.core.data.models;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0019J\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010(R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010(R\"\u0010\u0005\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "Landroid/os/Parcelable;", "", "source", "productAggregateId", "antifraudId", "", "signup", "", "otp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "()Z", "component5", "()J", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSource", "setSource", "(Ljava/lang/String;)V", "getProductAggregateId", "setProductAggregateId", "getAntifraudId", "setAntifraudId", "Z", "getSignup", "J", "getOtp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserFlow implements Parcelable {
    public static final Parcelable.Creator<UserFlow> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private String antifraudId;
    private final long otp;
    private String productAggregateId;
    private final boolean signup;
    private String source;

    public UserFlow(String str, String str2, String str3, boolean z, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.source = str;
        this.productAggregateId = str2;
        this.antifraudId = str3;
        this.signup = z;
        this.otp = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserFlow(String str, String str2, String str3, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5 = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str4 = "";
        } else {
            str4 = str2;
        }
        String str6 = (i & 4) == 0 ? str3 : "";
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessageCompanion + 67;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 9;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            int i10 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            j = Long.MIN_VALUE;
        }
        this(str5, str4, str6, z2, j);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.source;
        String str2 = this.productAggregateId;
        String str3 = this.antifraudId;
        boolean z = this.signup;
        long j = this.otp;
        StringBuilder sb = new StringBuilder("source: ");
        sb.append(str);
        sb.append(", productAggregateId: ");
        sb.append(str2);
        sb.append(", antifraudId: ");
        sb.append(str3);
        sb.append(", signup: ");
        sb.append(z);
        sb.append(", otp: ");
        sb.append(j);
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.source);
        dest.writeString(this.productAggregateId);
        dest.writeString(this.antifraudId);
        dest.writeInt(this.signup ? 1 : 0);
        if (i3 == 0) {
            dest.writeLong(this.otp);
        } else {
            dest.writeLong(this.otp);
            throw null;
        }
    }

    public final void setSource(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.source = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setProductAggregateId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(str, "");
        this.productAggregateId = str;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setAntifraudId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.antifraudId = str;
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.source.hashCode() * 31) + this.productAggregateId.hashCode()) * 31) + this.antifraudId.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.signup)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.otp);
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getSource() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.source;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return str;
    }

    public final boolean getSignup() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.signup;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.productAggregateId;
        int i5 = i2 + 19;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    public final long getOtp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.otp;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAntifraudId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.antifraudId;
        int i4 = i2 + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r8 instanceof br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r8 = (br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.source, r8.source) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r8 = br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion + 123;
        br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.ColorUtilsCompanion = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if ((r8 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.productAggregateId, r8.productAggregateId) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.antifraudId, r8.antifraudId) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.signup == r8.signup) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        if (r7.otp == r8.otp) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r8 = br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion + 49;
        br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.ColorUtilsCompanion = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        r8 = br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion + 1;
        br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.ColorUtilsCompanion = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 31;
        br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.ColorUtilsCompanion
            int r2 = r1 + 73
            int r3 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 40
            int r2 = r2 / r4
            if (r7 != r8) goto L20
            goto L18
        L16:
            if (r7 != r8) goto L20
        L18:
            int r1 = r1 + 31
            int r8 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion = r8
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r8 instanceof br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow r8 = (br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow) r8
            java.lang.String r1 = r7.source
            java.lang.String r2 = r8.source
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3e
            int r8 = br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion
            int r8 = r8 + 123
            int r1 = r8 % 128
            br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.ColorUtilsCompanion = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L3d
            return r3
        L3d:
            return r4
        L3e:
            java.lang.String r1 = r7.productAggregateId
            java.lang.String r2 = r8.productAggregateId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L6d
            java.lang.String r1 = r7.antifraudId
            java.lang.String r2 = r8.antifraudId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L53
            return r4
        L53:
            boolean r1 = r7.signup
            boolean r2 = r8.signup
            if (r1 == r2) goto L5a
            return r4
        L5a:
            long r1 = r7.otp
            long r5 = r8.otp
            int r8 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r8 == 0) goto L6c
            int r8 = br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion
            int r8 = r8 + 49
            int r1 = r8 % 128
            br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.ColorUtilsCompanion = r1
            int r8 = r8 % r0
            return r4
        L6c:
            return r3
        L6d:
            int r8 = br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.IsEnabledMessageCompanion
            int r8 = r8 + r3
            int r1 = r8 % 128
            br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.ColorUtilsCompanion = r1
            int r8 = r8 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return 0;
    }

    public final UserFlow copy(String source, String productAggregateId, String antifraudId, boolean signup, long otp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(source, "");
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        Intrinsics.checkNotNullParameter(antifraudId, "");
        UserFlow userFlow = new UserFlow(source, productAggregateId, antifraudId, signup, otp);
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userFlow;
    }

    public final long component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.otp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.signup;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UserFlow> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ UserFlow[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            UserFlow[] userFlowArrColorUtils = ColorUtils(i);
            int i5 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return userFlowArrColorUtils;
        }

        private static UserFlow[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 35;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            UserFlow[] userFlowArr = new UserFlow[i];
            int i6 = i3 + 57;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return userFlowArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ UserFlow createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return FlutterError(parcel);
            }
            FlutterError(parcel);
            throw null;
        }

        private static UserFlow FlutterError(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i4 = ColorUtilsCompanion + 33;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 33;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                z = true;
            } else {
                z = false;
            }
            UserFlow userFlow = new UserFlow(string, string2, string3, z, parcel.readLong());
            int i9 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return userFlow;
        }
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.antifraudId;
            int i4 = 73 / 0;
        } else {
            str = this.antifraudId;
        }
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.productAggregateId;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.source;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ UserFlow copy$default(UserFlow userFlow, String str, String str2, String str3, boolean z, long j, int i, Object obj) {
        String str4;
        boolean z2;
        long j2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) {
            str4 = str;
        } else {
            int i5 = i3 + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str4 = userFlow.source;
            int i7 = i3 + 27;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        String str5 = (i & 2) != 0 ? userFlow.productAggregateId : str2;
        String str6 = (i & 4) != 0 ? userFlow.antifraudId : str3;
        if ((i & 8) != 0) {
            int i9 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                boolean z3 = userFlow.signup;
                throw null;
            }
            z2 = userFlow.signup;
        } else {
            z2 = z;
        }
        if ((i & 16) != 0) {
            int i10 = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            j2 = userFlow.otp;
        } else {
            j2 = j;
        }
        return userFlow.copy(str4, str5, str6, z2, j2);
    }

    public UserFlow() {
        this(null, null, null, false, 0L, 31, null);
    }

    static {
        int i = FlutterError + 107;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
