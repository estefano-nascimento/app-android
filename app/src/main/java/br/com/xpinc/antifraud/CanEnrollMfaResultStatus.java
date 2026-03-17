package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus;", "Landroid/os/Parcelable;", "<init>", "()V", "SUCCESS", "FAILED", "Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus$FAILED;", "Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus$SUCCESS;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CanEnrollMfaResultStatus implements Parcelable {
    private CanEnrollMfaResultStatus() {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus$SUCCESS;", "Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SUCCESS extends CanEnrollMfaResultStatus {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        public static final SUCCESS INSTANCE = new SUCCESS();
        public static final Parcelable.Creator<SUCCESS> CREATOR = new Creator();

        private SUCCESS() {
            super(null);
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SUCCESS> {
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SUCCESS[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 125;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    ColorUtilsCompanion(i);
                    throw null;
                }
                SUCCESS[] successArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i4 = IsEnabledMessageCompanion + 81;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return successArrColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }

            private static SUCCESS[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion;
                int i4 = i3 + 99;
                FlutterError = i4 % 128;
                SUCCESS[] successArr = new SUCCESS[i];
                if (i4 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = i3 + 25;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return successArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SUCCESS createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 51;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SUCCESS successIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                int i4 = FlutterError + 55;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return successIsEnabledMessageCompanion;
                }
                throw null;
            }

            private static SUCCESS IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 107;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                SUCCESS success = SUCCESS.INSTANCE;
                if (i3 != 0) {
                    return success;
                }
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 37;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 103;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessageCompanion + 63;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus$FAILED;", "Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus;", "Lbr/com/xpinc/antifraud/CanEnrollMfaFailStatus;", "failStatus", "<init>", "(Lbr/com/xpinc/antifraud/CanEnrollMfaFailStatus;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/antifraud/CanEnrollMfaFailStatus;", "getFailStatus", "()Lbr/com/xpinc/antifraud/CanEnrollMfaFailStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FAILED extends CanEnrollMfaResultStatus {
        public static final Parcelable.Creator<FAILED> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final CanEnrollMfaFailStatus failStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FAILED(CanEnrollMfaFailStatus canEnrollMfaFailStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(canEnrollMfaFailStatus, "");
            this.failStatus = canEnrollMfaFailStatus;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeString(this.failStatus.name());
            int i4 = ColorUtils + 81;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FAILED> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FAILED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FAILED[] failedArrIsEnabledMessage = IsEnabledMessage(i);
                if (i4 != 0) {
                    int i5 = 96 / 0;
                }
                int i6 = ColorUtils + 17;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return failedArrIsEnabledMessage;
            }

            private static FAILED[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                FAILED[] failedArr = new FAILED[i];
                if (i3 % 2 == 0) {
                    throw null;
                }
                int i5 = i4 + 69;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return failedArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FAILED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                FAILED failedIsEnabledMessage = IsEnabledMessage(parcel);
                int i4 = IsEnabledMessage + 61;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return failedIsEnabledMessage;
            }

            private static FAILED IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                FAILED failed = new FAILED(CanEnrollMfaFailStatus.valueOf(parcel.readString()));
                int i2 = ColorUtils + 43;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return failed;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            CanEnrollMfaFailStatus canEnrollMfaFailStatus = this.failStatus;
            StringBuilder sb = new StringBuilder("FAILED(failStatus=");
            sb.append(canEnrollMfaFailStatus);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.failStatus.hashCode();
            int i4 = ColorUtilsCompanion + 33;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final CanEnrollMfaFailStatus getFailStatus() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            CanEnrollMfaFailStatus canEnrollMfaFailStatus = this.failStatus;
            int i4 = i3 + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 23 / 0;
            }
            return canEnrollMfaFailStatus;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof FAILED)) {
                int i2 = ColorUtils + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (this.failStatus == ((FAILED) p0).failStatus) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 55;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 125;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 44 / 0;
            }
        }
    }

    public /* synthetic */ CanEnrollMfaResultStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
