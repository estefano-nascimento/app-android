package br.com.xpinc.finance.navigations.model.schedules.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformation;", "Landroid/os/Parcelable;", "", "institutionType", "identification", "Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformationCTA;", "scheduleInformationCTA", "", "positionInRecycler", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformationCTA;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformationCTA;", "component4", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformationCTA;I)Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformation;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getInstitutionType", "getIdentification", "Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformationCTA;", "getScheduleInformationCTA", "I", "getPositionInRecycler"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScheduleInformation implements Parcelable {
    public static final Parcelable.Creator<ScheduleInformation> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String identification;
    private final String institutionType;
    private final int positionInRecycler;
    private final ScheduleInformationCTA scheduleInformationCTA;

    public ScheduleInformation(String str, String str2, ScheduleInformationCTA scheduleInformationCTA, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.institutionType = str;
        this.identification = str2;
        this.scheduleInformationCTA = scheduleInformationCTA;
        this.positionInRecycler = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.institutionType);
        dest.writeString(this.identification);
        ScheduleInformationCTA scheduleInformationCTA = this.scheduleInformationCTA;
        if (scheduleInformationCTA == null) {
            int i4 = ColorUtilsCompanion + 95;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            scheduleInformationCTA.writeToParcel(dest, flags);
            int i6 = ColorUtils + 53;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        dest.writeInt(this.positionInRecycler);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.institutionType;
        String str2 = this.identification;
        ScheduleInformationCTA scheduleInformationCTA = this.scheduleInformationCTA;
        int i2 = this.positionInRecycler;
        StringBuilder sb = new StringBuilder("ScheduleInformation(institutionType=");
        sb.append(str);
        sb.append(", identification=");
        sb.append(str2);
        sb.append(", scheduleInformationCTA=");
        sb.append(scheduleInformationCTA);
        sb.append(", positionInRecycler=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.institutionType.hashCode();
            this.identification.hashCode();
            throw null;
        }
        int iHashCode2 = this.institutionType.hashCode();
        int iHashCode3 = this.identification.hashCode();
        ScheduleInformationCTA scheduleInformationCTA = this.scheduleInformationCTA;
        if (scheduleInformationCTA == null) {
            int i3 = ColorUtils + 95;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = scheduleInformationCTA.hashCode();
        }
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + this.positionInRecycler;
    }

    public final ScheduleInformationCTA getScheduleInformationCTA() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ScheduleInformationCTA scheduleInformationCTA = this.scheduleInformationCTA;
        int i5 = i3 + 113;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return scheduleInformationCTA;
    }

    public final int getPositionInRecycler() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.positionInRecycler;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInstitutionType() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.institutionType;
            int i4 = 30 / 0;
        } else {
            str = this.institutionType;
        }
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIdentification() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.identification;
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 7;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof ScheduleInformation)) {
            int i3 = ColorUtilsCompanion + 65;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        ScheduleInformation scheduleInformation = (ScheduleInformation) other;
        if (!Intrinsics.areEqual(this.institutionType, scheduleInformation.institutionType)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.identification, scheduleInformation.identification)) {
            int i4 = ColorUtils + 75;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.scheduleInformationCTA, scheduleInformation.scheduleInformationCTA)) {
            return false;
        }
        if (this.positionInRecycler != scheduleInformation.positionInRecycler) {
            int i6 = ColorUtilsCompanion + 63;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = ColorUtils + 73;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final ScheduleInformation copy(String institutionType, String identification, ScheduleInformationCTA scheduleInformationCTA, int positionInRecycler) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(institutionType, "");
        Intrinsics.checkNotNullParameter(identification, "");
        ScheduleInformation scheduleInformation = new ScheduleInformation(institutionType, identification, scheduleInformationCTA, positionInRecycler);
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return scheduleInformation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScheduleInformation> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ScheduleInformation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ScheduleInformation[] scheduleInformationArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return scheduleInformationArrIsEnabledMessage;
            }
            throw null;
        }

        private static ScheduleInformation[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 59;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            ScheduleInformation[] scheduleInformationArr = new ScheduleInformation[i];
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 67;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 74 / 0;
            }
            return scheduleInformationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ScheduleInformation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ScheduleInformation scheduleInformationFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 17;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return scheduleInformationFlutterError;
            }
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0036 A[PHI: r1 r2
          0x0036: PHI (r1v8 java.lang.String) = (r1v4 java.lang.String), (r1v9 java.lang.String) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x0036: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[PHI: r1 r2
          0x0034: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v9 java.lang.String) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x0034: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation FlutterError(android.os.Parcel r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation.Creator.IsEnabledMessage
                int r1 = r1 + 51
                int r2 = r1 % 128
                br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation.Creator.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                if (r1 == 0) goto L26
                java.lang.String r1 = r5.readString()
                java.lang.String r2 = r5.readString()
                int r3 = r5.readInt()
                r4 = 60
                int r4 = r4 / 0
                if (r3 != 0) goto L36
                goto L34
            L26:
                java.lang.String r1 = r5.readString()
                java.lang.String r2 = r5.readString()
                int r3 = r5.readInt()
                if (r3 != 0) goto L36
            L34:
                r3 = 0
                goto L3c
            L36:
                android.os.Parcelable$Creator<br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformationCTA> r3 = br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformationCTA.CREATOR
                java.lang.Object r3 = r3.createFromParcel(r5)
            L3c:
                br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation r4 = new br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation
                br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformationCTA r3 = (br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformationCTA) r3
                int r5 = r5.readInt()
                r4.<init>(r1, r2, r3, r5)
                int r5 = br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation.Creator.ColorUtilsCompanion
                int r5 = r5 + 81
                int r1 = r5 % 128
                br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation.Creator.IsEnabledMessage = r1
                int r5 = r5 % r0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation.Creator.FlutterError(android.os.Parcel):br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation");
        }
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.positionInRecycler;
        int i6 = i3 + 113;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ScheduleInformationCTA component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ScheduleInformationCTA scheduleInformationCTA = this.scheduleInformationCTA;
        int i4 = i3 + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return scheduleInformationCTA;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.identification;
        int i4 = i2 + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.institutionType;
            int i4 = 93 / 0;
        } else {
            str = this.institutionType;
        }
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ScheduleInformation copy$default(ScheduleInformation scheduleInformation, String str, String str2, ScheduleInformationCTA scheduleInformationCTA, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils;
        int i5 = i4 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 81;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str = scheduleInformation.institutionType;
        }
        if ((i2 & 2) != 0) {
            str2 = scheduleInformation.identification;
            int i9 = i4 + 3;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 3 % 5;
            }
        }
        if ((i2 & 4) != 0) {
            scheduleInformationCTA = scheduleInformation.scheduleInformationCTA;
            int i11 = ColorUtilsCompanion + 93;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
        }
        if ((i2 & 8) != 0) {
            i = scheduleInformation.positionInRecycler;
        }
        return scheduleInformation.copy(str, str2, scheduleInformationCTA, i);
    }

    static {
        int i = FlutterError + 49;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
