package br.com.xpinc.antifraud.domain.models;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \t2\u00020\u0001:\u0007\n\u000b\f\r\u000e\u000f\tB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0006\u0010\u0011\u0012\u0013\u0014\u0015"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "Landroid/os/Parcelable;", "", "value", "<init>", "(I)V", "I", "getValue", "()I", "Companion", "V2_STARTER", "HEALTH_CHECK", "BIOMETRICS", "OTP", "SEND_CONFIRMATION_SMS", "NOTIFY_MANUAL_ANALYSIS", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$BIOMETRICS;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$HEALTH_CHECK;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$NOTIFY_MANUAL_ANALYSIS;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$OTP;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$SEND_CONFIRMATION_SMS;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$V2_STARTER;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AntifraudOperationAction implements Parcelable {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final int value;

    private AntifraudOperationAction(int i) {
        this.value = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudOperationAction(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            int i3 = IsEnabledMessage + 113;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 != 0) {
                int i5 = 82 / 0;
            }
            int i6 = i4 + 27;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            i = -1;
        }
        this(i, null);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$V2_STARTER;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class V2_STARTER extends AntifraudOperationAction {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final V2_STARTER INSTANCE = new V2_STARTER();
        public static final Parcelable.Creator<V2_STARTER> CREATOR = new Creator();

        private V2_STARTER() {
            super(-2, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<V2_STARTER> {
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ V2_STARTER[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ColorUtils(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                V2_STARTER[] v2_starterArrColorUtils = ColorUtils(i);
                int i4 = IsEnabledMessage + 91;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return v2_starterArrColorUtils;
            }

            private static V2_STARTER[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 9;
                IsEnabledMessage = i4 % 128;
                V2_STARTER[] v2_starterArr = new V2_STARTER[i];
                if (i4 % 2 != 0) {
                    int i5 = 22 / 0;
                }
                int i6 = i3 + 115;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return v2_starterArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ V2_STARTER createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 5;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                V2_STARTER v2_starterColorUtilsCompanion = ColorUtilsCompanion(parcel);
                if (i3 != 0) {
                    int i4 = 84 / 0;
                }
                return v2_starterColorUtilsCompanion;
            }

            private static V2_STARTER ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 55;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                V2_STARTER v2_starter = V2_STARTER.INSTANCE;
                if (i3 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i4 = FlutterError + 117;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 32 / 0;
                }
                return v2_starter;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(i3 == 0 ? 0 : 1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            return 1 ^ (i2 % 2 != 0 ? 0 : 1);
        }

        static {
            int i = ColorUtilsCompanion + 67;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 65 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$HEALTH_CHECK;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HEALTH_CHECK extends AntifraudOperationAction {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final HEALTH_CHECK INSTANCE = new HEALTH_CHECK();
        public static final Parcelable.Creator<HEALTH_CHECK> CREATOR = new Creator();

        private HEALTH_CHECK() {
            super(-1, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<HEALTH_CHECK> {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ HEALTH_CHECK[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return FlutterError(i);
                }
                FlutterError(i);
                throw null;
            }

            private static HEALTH_CHECK[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                int i4 = i3 % 128;
                FlutterError = i4;
                int i5 = i3 % 2;
                HEALTH_CHECK[] health_checkArr = new HEALTH_CHECK[i];
                int i6 = i4 + 9;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return health_checkArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ HEALTH_CHECK createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 95;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                HEALTH_CHECK health_checkColorUtilsCompanion = ColorUtilsCompanion(parcel);
                if (i3 == 0) {
                    int i4 = 48 / 0;
                }
                int i5 = FlutterError + 107;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return health_checkColorUtilsCompanion;
            }

            private static HEALTH_CHECK ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 9;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                HEALTH_CHECK health_check = HEALTH_CHECK.INSTANCE;
                int i4 = FlutterError + 103;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return health_check;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 21;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        static {
            int i = ColorUtils + 89;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$BIOMETRICS;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BIOMETRICS extends AntifraudOperationAction {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final BIOMETRICS INSTANCE = new BIOMETRICS();
        public static final Parcelable.Creator<BIOMETRICS> CREATOR = new Creator();

        private BIOMETRICS() {
            super(1, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BIOMETRICS> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BIOMETRICS[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                BIOMETRICS[] biometricsArrColorUtils = ColorUtils(i);
                int i5 = ColorUtils + 27;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return biometricsArrColorUtils;
            }

            private static BIOMETRICS[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessage = i3 % 128;
                BIOMETRICS[] biometricsArr = new BIOMETRICS[i];
                if (i3 % 2 == 0) {
                    int i4 = 33 / 0;
                }
                return biometricsArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BIOMETRICS createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 61;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                BIOMETRICS biometricsColorUtils = ColorUtils(parcel);
                int i4 = ColorUtils + 91;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return biometricsColorUtils;
            }

            private static BIOMETRICS ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                BIOMETRICS biometrics = BIOMETRICS.INSTANCE;
                int i4 = IsEnabledMessage + 67;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return biometrics;
                }
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 123;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessage + 109;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$OTP;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OTP extends AntifraudOperationAction {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final OTP INSTANCE = new OTP();
        public static final Parcelable.Creator<OTP> CREATOR = new Creator();

        private OTP() {
            super(3, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OTP> {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ OTP[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                OTP[] otpArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = ColorUtilsCompanion + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return otpArrIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static OTP[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                int i5 = i3 % 2;
                OTP[] otpArr = new OTP[i];
                int i6 = i4 + 37;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 66 / 0;
                }
                return otpArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ OTP createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 63;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                OTP otpFlutterError = FlutterError(parcel);
                int i4 = ColorUtilsCompanion + 29;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return otpFlutterError;
            }

            private static OTP FlutterError(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 35;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                OTP otp = OTP.INSTANCE;
                int i4 = ColorUtils + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return otp;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 15;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 40 / 0;
            }
            return 0;
        }

        static {
            int i = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$SEND_CONFIRMATION_SMS;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SEND_CONFIRMATION_SMS extends AntifraudOperationAction {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final SEND_CONFIRMATION_SMS INSTANCE = new SEND_CONFIRMATION_SMS();
        public static final Parcelable.Creator<SEND_CONFIRMATION_SMS> CREATOR = new Creator();

        private SEND_CONFIRMATION_SMS() {
            super(6, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SEND_CONFIRMATION_SMS> {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SEND_CONFIRMATION_SMS[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SEND_CONFIRMATION_SMS[] send_confirmation_smsArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = FlutterError + 61;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return send_confirmation_smsArrIsEnabledMessage;
                }
                throw null;
            }

            private static SEND_CONFIRMATION_SMS[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                SEND_CONFIRMATION_SMS[] send_confirmation_smsArr = new SEND_CONFIRMATION_SMS[i];
                int i6 = i4 + 83;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return send_confirmation_smsArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SEND_CONFIRMATION_SMS createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SEND_CONFIRMATION_SMS send_confirmation_smsIsEnabledMessage = IsEnabledMessage(parcel);
                int i4 = FlutterError + 77;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 85 / 0;
                }
                return send_confirmation_smsIsEnabledMessage;
            }

            private static SEND_CONFIRMATION_SMS IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 65;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                SEND_CONFIRMATION_SMS send_confirmation_sms = SEND_CONFIRMATION_SMS.INSTANCE;
                int i4 = FlutterError + 81;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return send_confirmation_sms;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(i3 == 0 ? 0 : 1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            FlutterError = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }

        static {
            int i = ColorUtils + 27;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$NOTIFY_MANUAL_ANALYSIS;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NOTIFY_MANUAL_ANALYSIS extends AntifraudOperationAction {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final NOTIFY_MANUAL_ANALYSIS INSTANCE = new NOTIFY_MANUAL_ANALYSIS();
        public static final Parcelable.Creator<NOTIFY_MANUAL_ANALYSIS> CREATOR = new Creator();

        private NOTIFY_MANUAL_ANALYSIS() {
            super(4, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NOTIFY_MANUAL_ANALYSIS> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ NOTIFY_MANUAL_ANALYSIS[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                NOTIFY_MANUAL_ANALYSIS[] notify_manual_analysisArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = IsEnabledMessage + 45;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return notify_manual_analysisArrIsEnabledMessageCompanion;
                }
                throw null;
            }

            private static NOTIFY_MANUAL_ANALYSIS[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                int i4 = i3 % 128;
                ColorUtils = i4;
                Object obj = null;
                NOTIFY_MANUAL_ANALYSIS[] notify_manual_analysisArr = new NOTIFY_MANUAL_ANALYSIS[i];
                if (i3 % 2 == 0) {
                    throw null;
                }
                int i5 = i4 + 41;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return notify_manual_analysisArr;
                }
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ NOTIFY_MANUAL_ANALYSIS createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 15;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                NOTIFY_MANUAL_ANALYSIS notify_manual_analysisColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtils + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return notify_manual_analysisColorUtilsCompanion;
            }

            private static NOTIFY_MANUAL_ANALYSIS ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 79;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                NOTIFY_MANUAL_ANALYSIS notify_manual_analysis = NOTIFY_MANUAL_ANALYSIS.INSTANCE;
                int i4 = IsEnabledMessage + 105;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 0 / 0;
                }
                return notify_manual_analysis;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 69;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 99;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 3;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        static {
            int i = ColorUtilsCompanion + 75;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction$Companion;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/Integer;)Ljava/lang/String;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "FlutterError", "(Ljava/lang/Integer;)Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static String IsEnabledMessageCompanion(Integer p0) {
            int i = 2 % 2;
            int value = HEALTH_CHECK.INSTANCE.getValue();
            if (p0 != null && p0.intValue() == value) {
                return Reflection.getOrCreateKotlinClass(HEALTH_CHECK.class).getSimpleName();
            }
            int value2 = BIOMETRICS.INSTANCE.getValue();
            if (p0 != null && p0.intValue() == value2) {
                return Reflection.getOrCreateKotlinClass(BIOMETRICS.class).getSimpleName();
            }
            int value3 = OTP.INSTANCE.getValue();
            if (p0 != null && p0.intValue() == value3) {
                return Reflection.getOrCreateKotlinClass(OTP.class).getSimpleName();
            }
            int value4 = NOTIFY_MANUAL_ANALYSIS.INSTANCE.getValue();
            if (p0 == null || p0.intValue() != value4) {
                String strValueOf = String.valueOf(p0);
                int i2 = FlutterError + 21;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return strValueOf;
            }
            int i4 = IsEnabledMessageCompanion + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return Reflection.getOrCreateKotlinClass(NOTIFY_MANUAL_ANALYSIS.class).getSimpleName();
        }

        public static AntifraudOperationAction FlutterError(Integer p0) {
            int i = 2 % 2;
            int value = HEALTH_CHECK.INSTANCE.getValue();
            if (p0 != null && p0.intValue() == value) {
                return HEALTH_CHECK.INSTANCE;
            }
            int value2 = BIOMETRICS.INSTANCE.getValue();
            if (p0 != null && p0.intValue() == value2) {
                return BIOMETRICS.INSTANCE;
            }
            int value3 = OTP.INSTANCE.getValue();
            Object obj = null;
            if (p0 != null && p0.intValue() == value3) {
                int i2 = IsEnabledMessageCompanion + 57;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return OTP.INSTANCE;
                }
                OTP otp = OTP.INSTANCE;
                obj.hashCode();
                throw null;
            }
            int value4 = NOTIFY_MANUAL_ANALYSIS.INSTANCE.getValue();
            if (p0 != null) {
                int i3 = IsEnabledMessageCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                if (p0.intValue() == value4) {
                    return NOTIFY_MANUAL_ANALYSIS.INSTANCE;
                }
            }
            int value5 = SEND_CONFIRMATION_SMS.INSTANCE.getValue();
            if (p0 == null || p0.intValue() != value5) {
                return null;
            }
            return SEND_CONFIRMATION_SMS.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.value;
        int i6 = i2 + 57;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 71 / 0;
        }
        return i5;
    }

    public /* synthetic */ AntifraudOperationAction(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    static {
        int i = ColorUtilsCompanion + 83;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
