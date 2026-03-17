package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus;", "Landroid/os/Parcelable;", "<init>", "()V", Card.ACTIVE, "INACTIVE", "PENDING", "NOT_ELIGIBLE", "GENERIC_ERROR", "DENIED", "DISAPPROVED", "Lbr/com/xpinc/antifraud/UserMfaStatus$ACTIVE;", "Lbr/com/xpinc/antifraud/UserMfaStatus$DENIED;", "Lbr/com/xpinc/antifraud/UserMfaStatus$DISAPPROVED;", "Lbr/com/xpinc/antifraud/UserMfaStatus$GENERIC_ERROR;", "Lbr/com/xpinc/antifraud/UserMfaStatus$INACTIVE;", "Lbr/com/xpinc/antifraud/UserMfaStatus$NOT_ELIGIBLE;", "Lbr/com/xpinc/antifraud/UserMfaStatus$PENDING;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class UserMfaStatus implements Parcelable {
    private UserMfaStatus() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus$ACTIVE;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ACTIVE extends UserMfaStatus {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final ACTIVE INSTANCE = new ACTIVE();
        public static final Parcelable.Creator<ACTIVE> CREATOR = new Creator();

        private ACTIVE() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ACTIVE> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ ACTIVE[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    IsEnabledMessage(i);
                    throw null;
                }
                ACTIVE[] activeArrIsEnabledMessage = IsEnabledMessage(i);
                int i4 = IsEnabledMessageCompanion + 19;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return activeArrIsEnabledMessage;
                }
                throw null;
            }

            private static ACTIVE[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessageCompanion = i3 % 128;
                ACTIVE[] activeArr = new ACTIVE[i];
                if (i3 % 2 == 0) {
                    return activeArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ ACTIVE createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 23;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ACTIVE activeIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                if (i3 == 0) {
                    int i4 = 51 / 0;
                }
                return activeIsEnabledMessageCompanion;
            }

            private static ACTIVE IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 117;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                ACTIVE active = ACTIVE.INSTANCE;
                if (i3 == 0) {
                    return active;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = ColorUtils + 99;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 97;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus$INACTIVE;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class INACTIVE extends UserMfaStatus {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final INACTIVE INSTANCE = new INACTIVE();
        public static final Parcelable.Creator<INACTIVE> CREATOR = new Creator();

        private INACTIVE() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<INACTIVE> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ INACTIVE[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return IsEnabledMessageCompanion(i);
                }
                IsEnabledMessageCompanion(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static INACTIVE[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                int i5 = i3 % 2;
                INACTIVE[] inactiveArr = new INACTIVE[i];
                int i6 = i4 + 11;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return inactiveArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ INACTIVE createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessage(parcel);
                }
                IsEnabledMessage(parcel);
                throw null;
            }

            private static INACTIVE IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                INACTIVE inactive = INACTIVE.INSTANCE;
                int i4 = ColorUtilsCompanion + 7;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return inactive;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 23;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 60 / 0;
            }
            return 0;
        }

        static {
            int i = IsEnabledMessage + 123;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus$PENDING;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PENDING extends UserMfaStatus {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        public static final PENDING INSTANCE = new PENDING();
        public static final Parcelable.Creator<PENDING> CREATOR = new Creator();

        private PENDING() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PENDING> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PENDING[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PENDING[] pendingArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = ColorUtils + 81;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return pendingArrIsEnabledMessage;
            }

            private static PENDING[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils;
                int i4 = i3 + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                PENDING[] pendingArr = new PENDING[i];
                int i6 = i3 + 31;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return pendingArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PENDING createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 91;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                PENDING pendingColorUtils = ColorUtils(parcel);
                int i4 = IsEnabledMessage + 73;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return pendingColorUtils;
                }
                throw null;
            }

            private static PENDING ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 43;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                PENDING pending = PENDING.INSTANCE;
                int i4 = ColorUtils + 57;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return pending;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 109;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            throw null;
        }

        static {
            int i = ColorUtils + 123;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 14 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus$NOT_ELIGIBLE;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NOT_ELIGIBLE extends UserMfaStatus {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final NOT_ELIGIBLE INSTANCE = new NOT_ELIGIBLE();
        public static final Parcelable.Creator<NOT_ELIGIBLE> CREATOR = new Creator();

        private NOT_ELIGIBLE() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NOT_ELIGIBLE> {
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ NOT_ELIGIBLE[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                NOT_ELIGIBLE[] not_eligibleArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = ColorUtils + 69;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return not_eligibleArrIsEnabledMessage;
            }

            private static NOT_ELIGIBLE[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                NOT_ELIGIBLE[] not_eligibleArr = new NOT_ELIGIBLE[i];
                if (i3 % 2 == 0) {
                    return not_eligibleArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ NOT_ELIGIBLE createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 11;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                NOT_ELIGIBLE not_eligibleFlutterError = FlutterError(parcel);
                int i4 = ColorUtils + 119;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return not_eligibleFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static NOT_ELIGIBLE FlutterError(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 33;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                NOT_ELIGIBLE not_eligible = NOT_ELIGIBLE.INSTANCE;
                int i4 = FlutterError + 41;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 95 / 0;
                }
                return not_eligible;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        static {
            int i = IsEnabledMessageCompanion + 105;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 21 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus$GENERIC_ERROR;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GENERIC_ERROR extends UserMfaStatus {
        private static int ColorUtils = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final GENERIC_ERROR INSTANCE = new GENERIC_ERROR();
        public static final Parcelable.Creator<GENERIC_ERROR> CREATOR = new Creator();

        private GENERIC_ERROR() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GENERIC_ERROR> {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ GENERIC_ERROR[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return FlutterError(i);
                }
                FlutterError(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static GENERIC_ERROR[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i3 % 128;
                GENERIC_ERROR[] generic_errorArr = new GENERIC_ERROR[i];
                if (i3 % 2 != 0) {
                    return generic_errorArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ GENERIC_ERROR createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                GENERIC_ERROR generic_errorIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                int i4 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return generic_errorIsEnabledMessageCompanion;
            }

            private static GENERIC_ERROR IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                GENERIC_ERROR generic_error = GENERIC_ERROR.INSTANCE;
                if (i3 == 0) {
                    return generic_error;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(i3 == 0 ? 0 : 1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 41;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtils + 101;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus$DENIED;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DENIED extends UserMfaStatus {
        private static int ColorUtils = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final DENIED INSTANCE = new DENIED();
        public static final Parcelable.Creator<DENIED> CREATOR = new Creator();

        private DENIED() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DENIED> {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DENIED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return ColorUtilsCompanion(i);
                }
                ColorUtilsCompanion(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static DENIED[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                ColorUtils = i3 % 128;
                DENIED[] deniedArr = new DENIED[i];
                if (i3 % 2 == 0) {
                    return deniedArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DENIED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 55;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DENIED deniedIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                int i4 = ColorUtils + 35;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return deniedIsEnabledMessageCompanion;
            }

            private static DENIED IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                DENIED denied = DENIED.INSTANCE;
                int i4 = ColorUtilsCompanion + 15;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return denied;
                }
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 9;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 61 / 0;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 125;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessage + 117;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/UserMfaStatus$DISAPPROVED;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DISAPPROVED extends UserMfaStatus {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final DISAPPROVED INSTANCE = new DISAPPROVED();
        public static final Parcelable.Creator<DISAPPROVED> CREATOR = new Creator();

        private DISAPPROVED() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DISAPPROVED> {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DISAPPROVED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DISAPPROVED[] disapprovedArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return disapprovedArrIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static DISAPPROVED[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                int i5 = i3 % 2;
                DISAPPROVED[] disapprovedArr = new DISAPPROVED[i];
                int i6 = i4 + 17;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 41 / 0;
                }
                return disapprovedArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DISAPPROVED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DISAPPROVED disapprovedColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return disapprovedColorUtilsCompanion;
                }
                throw null;
            }

            private static DISAPPROVED ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                DISAPPROVED disapproved = DISAPPROVED.INSTANCE;
                if (i3 == 0) {
                    int i4 = 76 / 0;
                }
                int i5 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 55 / 0;
                }
                return disapproved;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ UserMfaStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
