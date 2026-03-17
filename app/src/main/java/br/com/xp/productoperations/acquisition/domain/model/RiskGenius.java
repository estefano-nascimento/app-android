package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/RiskGenius;", "Landroid/os/Parcelable;", "", "ticker", "termClass", "classOrAsset", "", "shouldAuthorize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xp/productoperations/acquisition/domain/model/RiskGenius;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTicker", "getTermClass", "getClassOrAsset", "Ljava/lang/Boolean;", "getShouldAuthorize"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RiskGenius implements Parcelable {
    public static final Parcelable.Creator<RiskGenius> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String classOrAsset;
    private final Boolean shouldAuthorize;
    private final String termClass;
    private final String ticker;

    public RiskGenius(String str, String str2, String str3, Boolean bool) {
        this.ticker = str;
        this.termClass = str2;
        this.classOrAsset = str3;
        this.shouldAuthorize = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.os.Parcel, java.lang.Object] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        ?? BooleanValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.ticker);
        dest.writeString(this.termClass);
        dest.writeString(this.classOrAsset);
        Boolean bool = this.shouldAuthorize;
        if (bool == null) {
            int i4 = IsEnabledMessage + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            BooleanValue = 0;
        } else {
            dest.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        dest.writeInt(BooleanValue);
        int i6 = ColorUtils + 9;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ticker;
        String str2 = this.termClass;
        String str3 = this.classOrAsset;
        Boolean bool = this.shouldAuthorize;
        StringBuilder sb = new StringBuilder("RiskGenius(ticker=");
        sb.append(str);
        sb.append(", termClass=");
        sb.append(str2);
        sb.append(", classOrAsset=");
        sb.append(str3);
        sb.append(", shouldAuthorize=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int iHashCode3 = 0;
        if (i2 % 2 == 0 ? (str = this.ticker) != null : (str = this.ticker) != null) {
            iHashCode = str.hashCode();
        } else {
            int i4 = i3 + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        String str2 = this.termClass;
        if (str2 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
            int i6 = IsEnabledMessage + 63;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        String str3 = this.classOrAsset;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        Boolean bool = this.shouldAuthorize;
        if (bool != null) {
            int i8 = ColorUtils + 83;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = bool.hashCode();
            int i10 = ColorUtils + 115;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode3;
    }

    public final String getTicker() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.ticker;
            int i4 = 55 / 0;
        } else {
            str = this.ticker;
        }
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTermClass() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.termClass;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getShouldAuthorize() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.shouldAuthorize;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return bool;
    }

    public final String getClassOrAsset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.classOrAsset;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 49;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof RiskGenius)) {
            int i3 = IsEnabledMessage + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        RiskGenius riskGenius = (RiskGenius) other;
        if (!Intrinsics.areEqual(this.ticker, riskGenius.ticker) || (!Intrinsics.areEqual(this.termClass, riskGenius.termClass))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.classOrAsset, riskGenius.classOrAsset)) {
            int i5 = IsEnabledMessage + 27;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.shouldAuthorize, riskGenius.shouldAuthorize)) {
            return true;
        }
        int i7 = IsEnabledMessage + 89;
        ColorUtils = i7 % 128;
        return i7 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final RiskGenius copy(String ticker, String termClass, String classOrAsset, Boolean shouldAuthorize) {
        int i = 2 % 2;
        RiskGenius riskGenius = new RiskGenius(ticker, termClass, classOrAsset, shouldAuthorize);
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return riskGenius;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RiskGenius> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RiskGenius[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 41;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            RiskGenius[] riskGeniusArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessage + 41;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return riskGeniusArrColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static RiskGenius[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 39;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            RiskGenius[] riskGeniusArr = new RiskGenius[i];
            int i6 = i4 + 5;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return riskGeniusArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RiskGenius createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            RiskGenius riskGeniusIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = ColorUtils + 37;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return riskGeniusIsEnabledMessageCompanion;
            }
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r1 r2 r4
          0x003e: PHI (r1v7 java.lang.String) = (r1v4 java.lang.String), (r1v8 java.lang.String) binds: [B:8:0x003a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x003e: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x003a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x003e: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:8:0x003a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[PHI: r1 r2 r4
          0x003c: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v8 java.lang.String) binds: [B:8:0x003a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x003c: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x003a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x003c: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:8:0x003a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xp.productoperations.acquisition.domain.model.RiskGenius IsEnabledMessageCompanion(android.os.Parcel r7) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.productoperations.acquisition.domain.model.RiskGenius.Creator.IsEnabledMessage
                int r1 = r1 + 51
                int r2 = r1 % 128
                br.com.xp.productoperations.acquisition.domain.model.RiskGenius.Creator.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                r3 = 0
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
                if (r1 != 0) goto L2a
                java.lang.String r1 = r7.readString()
                java.lang.String r2 = r7.readString()
                java.lang.String r4 = r7.readString()
                int r5 = r7.readInt()
                r6 = 41
                int r6 = r6 / r3
                if (r5 != 0) goto L3e
                goto L3c
            L2a:
                java.lang.String r1 = r7.readString()
                java.lang.String r2 = r7.readString()
                java.lang.String r4 = r7.readString()
                int r5 = r7.readInt()
                if (r5 != 0) goto L3e
            L3c:
                r7 = 0
                goto L55
            L3e:
                int r7 = r7.readInt()
                if (r7 == 0) goto L51
                int r7 = br.com.xp.productoperations.acquisition.domain.model.RiskGenius.Creator.IsEnabledMessage
                int r7 = r7 + 125
                int r5 = r7 % 128
                br.com.xp.productoperations.acquisition.domain.model.RiskGenius.Creator.ColorUtils = r5
                int r7 = r7 % r0
                if (r7 != 0) goto L50
                goto L51
            L50:
                r3 = 1
            L51:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            L55:
                br.com.xp.productoperations.acquisition.domain.model.RiskGenius r0 = new br.com.xp.productoperations.acquisition.domain.model.RiskGenius
                r0.<init>(r1, r2, r4, r7)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.model.RiskGenius.Creator.IsEnabledMessageCompanion(android.os.Parcel):br.com.xp.productoperations.acquisition.domain.model.RiskGenius");
        }
    }

    public final Boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.shouldAuthorize;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.classOrAsset;
        int i4 = i2 + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.termClass;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ticker;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RiskGenius copy$default(RiskGenius riskGenius, String str, String str2, String str3, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = riskGenius.ticker;
            int i3 = IsEnabledMessage + 109;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            str2 = riskGenius.termClass;
        }
        if ((i & 4) != 0) {
            str3 = riskGenius.classOrAsset;
        }
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessage + 55;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                Boolean bool2 = riskGenius.shouldAuthorize;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            bool = riskGenius.shouldAuthorize;
        }
        return riskGenius.copy(str, str2, str3, bool);
    }

    static {
        int i = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
