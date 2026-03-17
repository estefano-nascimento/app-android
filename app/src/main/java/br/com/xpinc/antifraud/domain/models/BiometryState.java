package br.com.xpinc.antifraud.domain.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\b\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "Landroid/os/Parcelable;", "", "code", "", "message", "<init>", "(ILjava/lang/String;)V", "I", "getCode", "()I", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Active", AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, "Disapproved", "Inactive", "NotEligible", "UserCancelled", "Error", "Denied", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$Active;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$Denied;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$Disapproved;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$Error;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$Inactive;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$NotEligible;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$Pending;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState$UserCancelled;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BiometryState implements Parcelable {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final int code;
    private final String message;

    private BiometryState(int i, String str) {
        this.code = i;
        this.message = str;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$Active;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Active extends BiometryState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final Active INSTANCE = new Active();
        public static final Parcelable.Creator<Active> CREATOR = new Creator();

        private Active() {
            super(1, "Active", null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Active> {
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Active[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    IsEnabledMessageCompanion(i);
                    throw null;
                }
                Active[] activeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i4 = IsEnabledMessage + 5;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 6 / 0;
                }
                return activeArrIsEnabledMessageCompanion;
            }

            private static Active[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 119;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Active[] activeArr = new Active[i];
                int i6 = i3 + 1;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return activeArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Active createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 85;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Active activeIsEnabledMessage = IsEnabledMessage(parcel);
                int i4 = IsEnabledMessage + 99;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return activeIsEnabledMessage;
            }

            private static Active IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 57;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Object obj = null;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Active active = Active.INSTANCE;
                if (i3 == 0) {
                    obj.hashCode();
                    throw null;
                }
                int i4 = FlutterError + 119;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return active;
                }
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 103;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 1;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessage + 109;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$Pending;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Pending extends BiometryState {
        private static int ColorUtils = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final Pending INSTANCE = new Pending();
        public static final Parcelable.Creator<Pending> CREATOR = new Creator();

        private Pending() {
            super(2, AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Pending> {
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Pending[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return FlutterError(i);
                }
                FlutterError(i);
                throw null;
            }

            private static Pending[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                int i5 = i3 % 2;
                Pending[] pendingArr = new Pending[i];
                int i6 = i4 + 83;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return pendingArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Pending createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 49;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtils(parcel);
                }
                ColorUtils(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static Pending ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 3;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Object obj = null;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Pending pending = Pending.INSTANCE;
                if (i3 != 0) {
                    obj.hashCode();
                    throw null;
                }
                int i4 = IsEnabledMessage + 73;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return pending;
                }
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 == 0) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
            }
            int i4 = ColorUtils + 73;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 27 / 0;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 3;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 19 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$Disapproved;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disapproved extends BiometryState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final Disapproved INSTANCE = new Disapproved();
        public static final Parcelable.Creator<Disapproved> CREATOR = new Creator();

        private Disapproved() {
            super(3, "Disapproved", null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Disapproved> {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Disapproved[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return ColorUtilsCompanion(i);
                }
                ColorUtilsCompanion(i);
                throw null;
            }

            private static Disapproved[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 103;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Disapproved[] disapprovedArr = new Disapproved[i];
                int i6 = i3 + 37;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 22 / 0;
                }
                return disapprovedArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Disapproved createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 31;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    FlutterError(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Disapproved disapprovedFlutterError = FlutterError(parcel);
                int i3 = FlutterError + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return disapprovedFlutterError;
            }

            private static Disapproved FlutterError(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 21;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Disapproved disapproved = Disapproved.INSTANCE;
                if (i3 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i4 = FlutterError + 93;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return disapproved;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtilsCompanion + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        static {
            int i = ColorUtils + 41;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$Inactive;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Inactive extends BiometryState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final Inactive INSTANCE = new Inactive();
        public static final Parcelable.Creator<Inactive> CREATOR = new Creator();

        private Inactive() {
            super(4, "Inactive", null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Inactive> {
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Inactive[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Inactive[] inactiveArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = FlutterError + 95;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return inactiveArrIsEnabledMessage;
            }

            private static Inactive[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage;
                int i4 = i3 + 77;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Inactive[] inactiveArr = new Inactive[i];
                int i6 = i3 + 23;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 7 / 0;
                }
                return inactiveArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Inactive createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 75;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Inactive inactiveColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = IsEnabledMessage + 119;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return inactiveColorUtilsCompanion;
                }
                throw null;
            }

            private static Inactive ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 41;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Inactive inactive = Inactive.INSTANCE;
                if (i3 == 0) {
                    int i4 = 81 / 0;
                }
                int i5 = FlutterError + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return inactive;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 7;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 121;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 27;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        static {
            int i = ColorUtilsCompanion + 45;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 67 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$NotEligible;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotEligible extends BiometryState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final NotEligible INSTANCE = new NotEligible();
        public static final Parcelable.Creator<NotEligible> CREATOR = new Creator();

        private NotEligible() {
            super(5, "Not Eligible", null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NotEligible> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ NotEligible[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                NotEligible[] notEligibleArrColorUtils = ColorUtils(i);
                int i5 = IsEnabledMessage + 51;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 8 / 0;
                }
                return notEligibleArrColorUtils;
            }

            private static NotEligible[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                NotEligible[] notEligibleArr = new NotEligible[i];
                int i6 = i4 + 109;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return notEligibleArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ NotEligible createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 27;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                NotEligible notEligibleColorUtils = ColorUtils(parcel);
                int i4 = ColorUtils + 41;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return notEligibleColorUtils;
                }
                throw null;
            }

            private static NotEligible ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 105;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                NotEligible notEligible = NotEligible.INSTANCE;
                if (i3 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i4 = ColorUtils + 69;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return notEligible;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(i3 == 0 ? 0 : 1);
            int i4 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 29;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2 == 0 ? 1 : 0;
            int i5 = i3 + 25;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        static {
            int i = IsEnabledMessageCompanion + 57;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$UserCancelled;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UserCancelled extends BiometryState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final UserCancelled INSTANCE = new UserCancelled();
        public static final Parcelable.Creator<UserCancelled> CREATOR = new Creator();

        private UserCancelled() {
            super(6, "User Cancelled", null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UserCancelled> {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ UserCancelled[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                UserCancelled[] userCancelledArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = FlutterError + 123;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return userCancelledArrIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static UserCancelled[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 3;
                ColorUtilsCompanion = i4 % 128;
                UserCancelled[] userCancelledArr = new UserCancelled[i];
                if (i4 % 2 == 0) {
                    int i5 = 88 / 0;
                }
                int i6 = i3 + 107;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return userCancelledArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ UserCancelled createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 55;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return ColorUtilsCompanion(parcel);
                }
                ColorUtilsCompanion(parcel);
                throw null;
            }

            private static UserCancelled ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 31;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                UserCancelled userCancelled = UserCancelled.INSTANCE;
                int i4 = ColorUtilsCompanion + 13;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return userCancelled;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 7;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            throw null;
        }

        static {
            int i = IsEnabledMessage + 89;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$Error;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends BiometryState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final Error INSTANCE = new Error();
        public static final Parcelable.Creator<Error> CREATOR = new Creator();

        private Error() {
            super(6, "Error", null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Error> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Error[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Error[] errorArrColorUtils = ColorUtils(i);
                int i5 = IsEnabledMessageCompanion + 107;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return errorArrColorUtils;
            }

            private static Error[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                ColorUtils = i3 % 128;
                Error[] errorArr = new Error[i];
                if (i3 % 2 == 0) {
                    return errorArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Error createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 121;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessageCompanion(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Error errorIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                int i3 = ColorUtils + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return errorIsEnabledMessageCompanion;
            }

            private static Error IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 45;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Error error = Error.INSTANCE;
                int i4 = IsEnabledMessageCompanion + 27;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return error;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = FlutterError + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 45;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 5;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtils + 57;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/BiometryState$Denied;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Denied extends BiometryState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        public static final Denied INSTANCE = new Denied();
        public static final Parcelable.Creator<Denied> CREATOR = new Creator();

        private Denied() {
            super(8, "Denied", null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Denied> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Denied[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Denied[] deniedArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = IsEnabledMessage + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 37 / 0;
                }
                return deniedArrIsEnabledMessage;
            }

            private static Denied[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage;
                int i4 = i3 + 119;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Denied[] deniedArr = new Denied[i];
                int i6 = i3 + 5;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return deniedArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Denied createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 83;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Denied deniedIsEnabledMessage = IsEnabledMessage(parcel);
                int i4 = IsEnabledMessage + 125;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 98 / 0;
                }
                return deniedIsEnabledMessage;
            }

            private static Denied IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 109;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Denied denied = Denied.INSTANCE;
                int i4 = ColorUtils + 105;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return denied;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = FlutterError + 87;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 99 / 0;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 31;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtilsCompanion + 19;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 3 / 0;
            }
        }
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i2 + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.code;
        int i6 = i3 + 31;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ BiometryState(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str);
    }
}
