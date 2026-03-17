package br.com.xpinc.mobile.facialbiometrics.configuration.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000f\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "Landroid/os/Parcelable;", "<init>", "()V", "BiometrySuccess", "UserCancelled", "UserNotEligible", "BiometryException", "BiometryUnknownException", "FacetecInitializationException", "ChallengeError", "FacetecError", "DataError", "Camera", "UserStatus", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometryException;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometrySuccess;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometryUnknownException;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecInitializationException;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$Biometry;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$Generic;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$RecognitionDetails;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$Signup;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserNotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FacialBiometricsResult implements Parcelable {
    private FacialBiometricsResult() {
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometrySuccess;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "", "codId", "", "transactionId", "<init>", "(DLjava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getCodId", "()D", "Ljava/lang/String;", "getTransactionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BiometrySuccess extends FacialBiometricsResult {
        public static final Parcelable.Creator<BiometrySuccess> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final double codId;
        private final String transactionId;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ BiometrySuccess(double d, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = IsEnabledMessage;
                int i3 = i2 + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            if ((i & 2) != 0) {
                int i8 = 2 % 2;
                str = "";
            }
            this(d, str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BiometrySuccess(double d, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.codId = d;
            this.transactionId = str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeDouble(this.codId);
            p0.writeString(this.transactionId);
            int i4 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.codId;
            String str = this.transactionId;
            StringBuilder sb = new StringBuilder("BiometrySuccess(codId=");
            sb.append(d);
            sb.append(", transactionId=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0 ? UByte$$ExternalSyntheticBackport0.m(this.codId) * 8 * this.transactionId.hashCode() : (UByte$$ExternalSyntheticBackport0.m(this.codId) * 31) + this.transactionId.hashCode();
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BiometrySuccess> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BiometrySuccess[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    FlutterError(i);
                    throw null;
                }
                BiometrySuccess[] biometrySuccessArrFlutterError = FlutterError(i);
                int i4 = ColorUtils + 81;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return biometrySuccessArrFlutterError;
                }
                obj.hashCode();
                throw null;
            }

            private static BiometrySuccess[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                BiometrySuccess[] biometrySuccessArr = new BiometrySuccess[i];
                int i6 = i4 + 55;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    return biometrySuccessArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BiometrySuccess createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 1;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                BiometrySuccess biometrySuccessColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtils + 47;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 49 / 0;
                }
                return biometrySuccessColorUtilsCompanion;
            }

            private static BiometrySuccess ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                BiometrySuccess biometrySuccess = new BiometrySuccess(parcel.readDouble(), parcel.readString());
                int i2 = IsEnabledMessageCompanion + 9;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return biometrySuccess;
                }
                throw null;
            }
        }

        public final String getTransactionId() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.transactionId;
            int i5 = i3 + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final double getCodId() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 101;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            double d = this.codId;
            int i5 = i3 + 39;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return d;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 5;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof BiometrySuccess) {
                BiometrySuccess biometrySuccess = (BiometrySuccess) p0;
                return Double.compare(this.codId, biometrySuccess.codId) == 0 && !(Intrinsics.areEqual(this.transactionId, biometrySuccess.transactionId) ^ true);
            }
            int i5 = i2 + 41;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 39;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            throw null;
        }

        public BiometrySuccess() {
            this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 3, null);
        }

        static {
            int i = FlutterError + 91;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "Signup", "RecognitionDetails", "Biometry", "Generic"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class UserCancelled extends FacialBiometricsResult {
        private UserCancelled() {
            super(null);
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$Signup;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Signup extends FacialBiometricsResult {
            private static int ColorUtils = 1;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            private static int IsEnabledMessageCompanion;
            public static final Signup INSTANCE = new Signup();
            public static final Parcelable.Creator<Signup> CREATOR = new Creator();

            private Signup() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Signup> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Signup[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 125;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return IsEnabledMessageCompanion(i);
                    }
                    IsEnabledMessageCompanion(i);
                    throw null;
                }

                private static Signup[] IsEnabledMessageCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 51;
                    ColorUtilsCompanion = i3 % 128;
                    Signup[] signupArr = new Signup[i];
                    if (i3 % 2 == 0) {
                        int i4 = 30 / 0;
                    }
                    return signupArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Signup createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 21;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    Signup signupIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                    int i4 = IsEnabledMessage + 87;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return signupIsEnabledMessageCompanion;
                }

                private static Signup IsEnabledMessageCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 7;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    Signup signup = Signup.INSTANCE;
                    if (i3 != 0) {
                        return signup;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 105;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i3 == 0) {
                    p0.writeInt(0);
                } else {
                    p0.writeInt(1);
                }
                int i4 = FlutterError + 3;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 72 / 0;
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = FlutterError + 81;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }

            static {
                int i = IsEnabledMessageCompanion + 107;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$RecognitionDetails;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class RecognitionDetails extends FacialBiometricsResult {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;
            public static final RecognitionDetails INSTANCE = new RecognitionDetails();
            public static final Parcelable.Creator<RecognitionDetails> CREATOR = new Creator();

            private RecognitionDetails() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<RecognitionDetails> {
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ RecognitionDetails[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 73;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    RecognitionDetails[] recognitionDetailsArrColorUtils = ColorUtils(i);
                    int i5 = ColorUtilsCompanion + 87;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return recognitionDetailsArrColorUtils;
                }

                private static RecognitionDetails[] ColorUtils(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 37;
                    int i4 = i3 % 128;
                    IsEnabledMessageCompanion = i4;
                    int i5 = i3 % 2;
                    RecognitionDetails[] recognitionDetailsArr = new RecognitionDetails[i];
                    int i6 = i4 + 65;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        return recognitionDetailsArr;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ RecognitionDetails createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 11;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    RecognitionDetails recognitionDetailsIsEnabledMessage = IsEnabledMessage(parcel);
                    int i4 = ColorUtilsCompanion + 107;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return recognitionDetailsIsEnabledMessage;
                }

                private static RecognitionDetails IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 125;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    if (i3 == 0) {
                        return RecognitionDetails.INSTANCE;
                    }
                    RecognitionDetails recognitionDetails = RecognitionDetails.INSTANCE;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 85;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = ColorUtilsCompanion + 117;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtils + 71;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            static {
                int i = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$Biometry;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Biometry extends FacialBiometricsResult {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion = 1;
            public static final Biometry INSTANCE = new Biometry();
            public static final Parcelable.Creator<Biometry> CREATOR = new Creator();

            private Biometry() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Biometry> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Biometry[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 79;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        ColorUtilsCompanion(i);
                        throw null;
                    }
                    Biometry[] biometryArrColorUtilsCompanion = ColorUtilsCompanion(i);
                    int i4 = ColorUtilsCompanion + 15;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return biometryArrColorUtilsCompanion;
                }

                private static Biometry[] ColorUtilsCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage;
                    int i4 = i3 + 117;
                    ColorUtilsCompanion = i4 % 128;
                    Object obj = null;
                    Biometry[] biometryArr = new Biometry[i];
                    if (i4 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    int i5 = i3 + 93;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return biometryArr;
                    }
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Biometry createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 1;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Biometry biometryIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                    int i4 = ColorUtilsCompanion + 123;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        return biometryIsEnabledMessageCompanion;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static Biometry IsEnabledMessageCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 7;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    if (i3 != 0) {
                        return Biometry.INSTANCE;
                    }
                    Biometry biometry = Biometry.INSTANCE;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 71;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            static {
                int i = ColorUtils + 125;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserCancelled$Generic;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "", "transactionId", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTransactionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Generic extends FacialBiometricsResult {
            public static final Parcelable.Creator<Generic> CREATOR = new Creator();
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;
            private final String transactionId;

            public Generic(String str) {
                super(null);
                this.transactionId = str;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 81;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeString(this.transactionId);
                int i4 = FlutterError + 113;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Generic> {
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Generic[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 37;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Generic[] genericArrColorUtils = ColorUtils(i);
                    int i5 = ColorUtils + 1;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    return genericArrColorUtils;
                }

                private static Generic[] ColorUtils(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 81;
                    int i4 = i3 % 128;
                    FlutterError = i4;
                    int i5 = i3 % 2;
                    Generic[] genericArr = new Generic[i];
                    int i6 = i4 + 21;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 62 / 0;
                    }
                    return genericArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Generic createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 125;
                    FlutterError = i2 % 128;
                    if (i2 % 2 == 0) {
                        ColorUtils(parcel);
                        throw null;
                    }
                    Generic genericColorUtils = ColorUtils(parcel);
                    int i3 = ColorUtils + 125;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    return genericColorUtils;
                }

                private static Generic ColorUtils(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    Generic generic = new Generic(parcel.readString());
                    int i2 = FlutterError + 111;
                    ColorUtils = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 17 / 0;
                    }
                    return generic;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.transactionId;
                StringBuilder sb = new StringBuilder("Generic(transactionId=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 99;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 101;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                String str = this.transactionId;
                if (str != null) {
                    return str.hashCode();
                }
                int i5 = i3 + 81;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 == 0 ? 1 : 0;
            }

            public final String getTransactionId() {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = this.transactionId;
                int i5 = i2 + 9;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return str;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 111;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    int i5 = i3 + 59;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (!(p0 instanceof Generic)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.transactionId, ((Generic) p0).transactionId)) {
                    int i7 = FlutterError + 103;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return false;
                }
                int i9 = ColorUtilsCompanion + 81;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = FlutterError + 123;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 == 0 ? 1 : 0;
            }

            static {
                int i = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 81 / 0;
                }
            }
        }

        public /* synthetic */ UserCancelled(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserNotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UserNotEligible extends FacialBiometricsResult {
        private static int ColorUtils = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        public static final UserNotEligible INSTANCE = new UserNotEligible();
        public static final Parcelable.Creator<UserNotEligible> CREATOR = new Creator();

        private UserNotEligible() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UserNotEligible> {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ UserNotEligible[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                UserNotEligible[] userNotEligibleArrColorUtils = ColorUtils(i);
                if (i4 == 0) {
                    int i5 = 95 / 0;
                }
                return userNotEligibleArrColorUtils;
            }

            private static UserNotEligible[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                ColorUtilsCompanion = i3 % 128;
                UserNotEligible[] userNotEligibleArr = new UserNotEligible[i];
                if (i3 % 2 != 0) {
                    return userNotEligibleArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ UserNotEligible createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 31;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessage(parcel);
                }
                IsEnabledMessage(parcel);
                throw null;
            }

            private static UserNotEligible IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 35;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                UserNotEligible userNotEligible = UserNotEligible.INSTANCE;
                int i4 = ColorUtils + 29;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 60 / 0;
                }
                return userNotEligible;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(i3 == 0 ? 0 : 1);
            int i4 = FlutterError + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }

        static {
            int i = ColorUtils + 41;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometryException;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "", "code", "", "cause", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Integer;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BiometryException extends FacialBiometricsResult {
        public static final Parcelable.Creator<BiometryException> CREATOR = new Creator();
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String cause;
        private final Integer code;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ BiometryException(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = FlutterError + 19;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                num = null;
            }
            if ((i & 2) != 0) {
                int i4 = FlutterError + 85;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
                str = null;
            }
            this(num, str);
        }

        public BiometryException(Integer num, String str) {
            super(null);
            this.code = num;
            this.cause = str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int iIntValue;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (i3 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Integer num = this.code;
            if (num == null) {
                int i4 = IsEnabledMessage + 97;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                iIntValue = 0;
            } else {
                p0.writeInt(1);
                iIntValue = num.intValue();
            }
            p0.writeInt(iIntValue);
            p0.writeString(this.cause);
        }

        public final String toString() {
            int i = 2 % 2;
            Integer num = this.code;
            String str = this.cause;
            StringBuilder sb = new StringBuilder("BiometryException(code=");
            sb.append(num);
            sb.append(", cause=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 86 / 0;
            }
            return string;
        }

        public final int hashCode() {
            Integer num;
            int iHashCode;
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int iHashCode2 = 0;
            if (i2 % 2 == 0 ? (num = this.code) != null : (num = this.code) != null) {
                iHashCode = num.hashCode();
                int i4 = IsEnabledMessage + 87;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else {
                int i6 = i3 + 31;
                FlutterError = i6 % 128;
                iHashCode = i6 % 2 == 0 ? 1 : 0;
            }
            String str = this.cause;
            if (str != null) {
                int i7 = IsEnabledMessage + 53;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    str.hashCode();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                iHashCode2 = str.hashCode();
            }
            return (iHashCode * 31) + iHashCode2;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BiometryException> {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BiometryException[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BiometryException[] biometryExceptionArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return biometryExceptionArrIsEnabledMessageCompanion;
            }

            private static BiometryException[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                BiometryException[] biometryExceptionArr = new BiometryException[i];
                if (i3 % 2 != 0) {
                    int i5 = 18 / 0;
                }
                int i6 = i4 + 109;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return biometryExceptionArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BiometryException createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                BiometryException biometryExceptionColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i3 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 33 / 0;
                }
                return biometryExceptionColorUtilsCompanion;
            }

            private static BiometryException ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                BiometryException biometryException = new BiometryException(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
                int i4 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return biometryException;
            }
        }

        public final Integer getCode() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 57;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Integer num = this.code;
            int i5 = i2 + 33;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return num;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getCause() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 101;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.cause;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 29;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof BiometryException)) {
                return false;
            }
            BiometryException biometryException = (BiometryException) p0;
            if (!Intrinsics.areEqual(this.code, biometryException.code)) {
                int i3 = FlutterError + 89;
                IsEnabledMessage = i3 % 128;
                return i3 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.cause, biometryException.cause)) {
                return false;
            }
            int i4 = IsEnabledMessage + 113;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2 == 0 ? 1 : 0;
            int i5 = i3 + 17;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public BiometryException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        static {
            int i = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometryUnknownException;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BiometryUnknownException extends FacialBiometricsResult {
        private static int ColorUtils = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final BiometryUnknownException INSTANCE = new BiometryUnknownException();
        public static final Parcelable.Creator<BiometryUnknownException> CREATOR = new Creator();

        private BiometryUnknownException() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BiometryUnknownException> {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BiometryUnknownException[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BiometryUnknownException[] biometryUnknownExceptionArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                if (i4 == 0) {
                    int i5 = 33 / 0;
                }
                return biometryUnknownExceptionArrIsEnabledMessageCompanion;
            }

            private static BiometryUnknownException[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion;
                int i4 = i3 + 53;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                BiometryUnknownException[] biometryUnknownExceptionArr = new BiometryUnknownException[i];
                int i6 = i3 + 41;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    return biometryUnknownExceptionArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BiometryUnknownException createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 73;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                BiometryUnknownException biometryUnknownExceptionIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                if (i3 == 0) {
                    int i4 = 47 / 0;
                }
                return biometryUnknownExceptionIsEnabledMessageCompanion;
            }

            private static BiometryUnknownException IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 1;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                if (i3 == 0) {
                    BiometryUnknownException biometryUnknownException = BiometryUnknownException.INSTANCE;
                    throw null;
                }
                BiometryUnknownException biometryUnknownException2 = BiometryUnknownException.INSTANCE;
                int i4 = ColorUtilsCompanion + 101;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return biometryUnknownException2;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        static {
            int i = FlutterError + 101;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecInitializationException;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FacetecInitializationException extends FacialBiometricsResult {
        private static int ColorUtils = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final FacetecInitializationException INSTANCE = new FacetecInitializationException();
        public static final Parcelable.Creator<FacetecInitializationException> CREATOR = new Creator();

        private FacetecInitializationException() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FacetecInitializationException> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FacetecInitializationException[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FacetecInitializationException[] facetecInitializationExceptionArrFlutterError = FlutterError(i);
                int i5 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return facetecInitializationExceptionArrFlutterError;
            }

            private static FacetecInitializationException[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion;
                int i4 = i3 + 43;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                FacetecInitializationException[] facetecInitializationExceptionArr = new FacetecInitializationException[i];
                int i6 = i3 + 113;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return facetecInitializationExceptionArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FacetecInitializationException createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtilsCompanion(parcel);
                }
                ColorUtilsCompanion(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static FacetecInitializationException ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 51;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                FacetecInitializationException facetecInitializationException = FacetecInitializationException.INSTANCE;
                if (i3 == 0) {
                    int i4 = 53 / 0;
                }
                return facetecInitializationException;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(i3 != 0 ? 0 : 1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 105;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessage + 89;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "Failed", "Blocked", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError$Blocked;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError$Failed;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ChallengeError extends FacialBiometricsResult {
        private ChallengeError() {
            super(null);
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError$Failed;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError;", "", "codeId", "", "transactionId", "<init>", "(DLjava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getCodeId", "()D", "Ljava/lang/String;", "getTransactionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Failed extends ChallengeError {
            public static final Parcelable.Creator<Failed> CREATOR = new Creator();
            private static int ColorUtils = 0;
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion = 1;
            private final double codeId;
            private final String transactionId;

            public Failed(double d, String str) {
                super(null);
                this.codeId = d;
                this.transactionId = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Failed(double d, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    int i2 = FlutterError;
                    int i3 = i2 + 125;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    int i5 = i2 + 89;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    int i7 = 2 % 2;
                    str = null;
                }
                this(d, str);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = FlutterError + 43;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i3 != 0) {
                    p0.writeDouble(this.codeId);
                    p0.writeString(this.transactionId);
                } else {
                    p0.writeDouble(this.codeId);
                    p0.writeString(this.transactionId);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                double d = this.codeId;
                String str = this.transactionId;
                StringBuilder sb = new StringBuilder("Failed(codeId=");
                sb.append(d);
                sb.append(", transactionId=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 47;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Failed> {
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Failed[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 33;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Failed[] failedArrColorUtilsCompanion = ColorUtilsCompanion(i);
                    int i5 = FlutterError + 119;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 20 / 0;
                    }
                    return failedArrColorUtilsCompanion;
                }

                private static Failed[] ColorUtilsCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 81;
                    int i4 = i3 % 128;
                    FlutterError = i4;
                    Failed[] failedArr = new Failed[i];
                    if (i3 % 2 == 0) {
                        int i5 = 88 / 0;
                    }
                    int i6 = i4 + 13;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    return failedArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Failed createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 75;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    Failed failedIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                    int i4 = IsEnabledMessage + 7;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return failedIsEnabledMessageCompanion;
                }

                private static Failed IsEnabledMessageCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    Failed failed = new Failed(parcel.readDouble(), parcel.readString());
                    int i2 = IsEnabledMessage + 55;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    return failed;
                }
            }

            public final int hashCode() {
                int i;
                int i2 = 2 % 2;
                int iM = UByte$$ExternalSyntheticBackport0.m(this.codeId);
                String str = this.transactionId;
                if (str == null) {
                    int i3 = IsEnabledMessage + 81;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    i = 0;
                } else {
                    int iHashCode = str.hashCode();
                    int i5 = FlutterError + 103;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 5 / 4;
                    }
                    i = iHashCode;
                }
                return (iM * 31) + i;
            }

            public final String getTransactionId() {
                String str;
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 39;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    str = this.transactionId;
                    int i4 = 69 / 0;
                } else {
                    str = this.transactionId;
                }
                int i5 = i2 + 93;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return str;
                }
                throw null;
            }

            public final double getCodeId() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                double d = this.codeId;
                int i5 = i2 + 55;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return d;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 107;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Failed)) {
                    int i4 = i2 + 77;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                Failed failed = (Failed) p0;
                if (Double.compare(this.codeId, failed.codeId) != 0) {
                    int i6 = FlutterError + 119;
                    IsEnabledMessage = i6 % 128;
                    return i6 % 2 == 0;
                }
                if (Intrinsics.areEqual(this.transactionId, failed.transactionId)) {
                    return true;
                }
                int i7 = IsEnabledMessage + 39;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 43;
                FlutterError = i2 % 128;
                return 1 ^ (i2 % 2 != 0 ? 0 : 1);
            }

            static {
                int i = ColorUtils + 121;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError$Blocked;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError;", "", "codeId", "", "transactionId", "<init>", "(DLjava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getCodeId", "()D", "Ljava/lang/String;", "getTransactionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Blocked extends ChallengeError {
            public static final Parcelable.Creator<Blocked> CREATOR = new Creator();
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;
            private final double codeId;
            private final String transactionId;

            public Blocked(double d, String str) {
                super(null);
                this.codeId = d;
                this.transactionId = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Blocked(double d, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    int i2 = IsEnabledMessage + 97;
                    ColorUtils = i2 % 128;
                    Object obj = null;
                    if (i2 % 2 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    int i3 = 2 % 2;
                    str = null;
                }
                this(d, str);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 65;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeDouble(this.codeId);
                p0.writeString(this.transactionId);
                int i4 = ColorUtils + 63;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final String toString() {
                int i = 2 % 2;
                double d = this.codeId;
                String str = this.transactionId;
                StringBuilder sb = new StringBuilder("Blocked(codeId=");
                sb.append(d);
                sb.append(", transactionId=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 47;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 50 / 0;
                }
                return string;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Blocked> {
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Blocked[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 61;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return ColorUtils(i);
                    }
                    ColorUtils(i);
                    throw null;
                }

                private static Blocked[] ColorUtils(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion;
                    int i4 = i3 + 29;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    Blocked[] blockedArr = new Blocked[i];
                    int i6 = i3 + 45;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return blockedArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Blocked createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 43;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Blocked blockedColorUtils = ColorUtils(parcel);
                    if (i3 == 0) {
                        int i4 = 8 / 0;
                    }
                    int i5 = ColorUtilsCompanion + 61;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 76 / 0;
                    }
                    return blockedColorUtils;
                }

                private static Blocked ColorUtils(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    Blocked blocked = new Blocked(parcel.readDouble(), parcel.readString());
                    int i2 = ColorUtils + 115;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return blocked;
                }
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = ColorUtils + 17;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    UByte$$ExternalSyntheticBackport0.m(this.codeId);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int iM = UByte$$ExternalSyntheticBackport0.m(this.codeId);
                String str = this.transactionId;
                if (str == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                    int i3 = IsEnabledMessage + 107;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                }
                int i5 = (iM * 31) + iHashCode;
                int i6 = ColorUtils + 9;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return i5;
            }

            public final String getTransactionId() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 43;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                String str = this.transactionId;
                int i4 = i2 + 117;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return str;
                }
                obj.hashCode();
                throw null;
            }

            public final double getCodeId() {
                int i = 2 % 2;
                int i2 = ColorUtils + 69;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                double d = this.codeId;
                int i5 = i3 + 39;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return d;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 25;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                if (this == p0) {
                    int i6 = i2 + 47;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return true;
                }
                if (p0 instanceof Blocked) {
                    Blocked blocked = (Blocked) p0;
                    return Double.compare(this.codeId, blocked.codeId) == 0 && !(Intrinsics.areEqual(this.transactionId, blocked.transactionId) ^ true);
                }
                int i8 = i4 + 87;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 39;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 55;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            static {
                int i = FlutterError + 73;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ ChallengeError(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "Timout", "ContextSwitch", "CameraInitializationIssue", "LockOut", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$CameraInitializationIssue;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$ContextSwitch;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$LockOut;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$Timout;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class FacetecError extends FacialBiometricsResult {
        private FacetecError() {
            super(null);
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$Timout;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError;", "", "description", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Timout extends FacetecError {
            public static final Parcelable.Creator<Timout> CREATOR = new Creator();
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            private final String description;

            public Timout(String str) {
                super(null);
                this.description = str;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 123;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                String str = this.description;
                if (i3 != 0) {
                    p0.writeString(str);
                } else {
                    p0.writeString(str);
                    throw null;
                }
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Timout> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Timout[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 93;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Timout[] timoutArrColorUtils = ColorUtils(i);
                    int i5 = ColorUtilsCompanion + 71;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return timoutArrColorUtils;
                    }
                    throw null;
                }

                private static Timout[] ColorUtils(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 75;
                    int i4 = i3 % 128;
                    IsEnabledMessageCompanion = i4;
                    Object obj = null;
                    Timout[] timoutArr = new Timout[i];
                    if (i3 % 2 != 0) {
                        throw null;
                    }
                    int i5 = i4 + 37;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return timoutArr;
                    }
                    obj.hashCode();
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Timout createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 39;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Timout timoutIsEnabledMessage = IsEnabledMessage(parcel);
                    int i4 = ColorUtilsCompanion + 35;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return timoutIsEnabledMessage;
                }

                private static Timout IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    Timout timout = new Timout(parcel.readString());
                    int i2 = ColorUtilsCompanion + 97;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        return timout;
                    }
                    throw null;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.description;
                StringBuilder sb = new StringBuilder("Timout(description=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtils + 27;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = ColorUtils + 91;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                String str = this.description;
                if (str == null) {
                    int i5 = i3 + 97;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                }
                int i7 = ColorUtils + 83;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return iHashCode;
            }

            public final String getDescription() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 109;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.description;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Timout)) {
                    int i2 = ColorUtils + 75;
                    ColorUtilsCompanion = i2 % 128;
                    return i2 % 2 != 0;
                }
                if (Intrinsics.areEqual(this.description, ((Timout) p0).description)) {
                    return true;
                }
                int i3 = ColorUtils + 63;
                ColorUtilsCompanion = i3 % 128;
                return i3 % 2 != 0;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 73;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 55;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return 0;
                }
                throw null;
            }

            static {
                int i = FlutterError + 113;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$ContextSwitch;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError;", "", "description", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ContextSwitch extends FacetecError {
            public static final Parcelable.Creator<ContextSwitch> CREATOR = new Creator();
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion = 1;
            private final String description;

            public ContextSwitch(String str) {
                super(null);
                this.description = str;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 9;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeString(this.description);
                int i4 = ColorUtils + 109;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ContextSwitch> {
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ ContextSwitch[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 107;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    ContextSwitch[] contextSwitchArrIsEnabledMessage = IsEnabledMessage(i);
                    int i5 = ColorUtils + 71;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return contextSwitchArrIsEnabledMessage;
                }

                private static ContextSwitch[] IsEnabledMessage(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 87;
                    int i4 = i3 % 128;
                    ColorUtilsCompanion = i4;
                    int i5 = i3 % 2;
                    ContextSwitch[] contextSwitchArr = new ContextSwitch[i];
                    int i6 = i4 + 31;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return contextSwitchArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ ContextSwitch createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 113;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    ContextSwitch contextSwitchIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                    int i4 = ColorUtils + 35;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return contextSwitchIsEnabledMessageCompanion;
                }

                private static ContextSwitch IsEnabledMessageCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    ContextSwitch contextSwitch = new ContextSwitch(parcel.readString());
                    int i2 = ColorUtilsCompanion + 83;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return contextSwitch;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.description;
                StringBuilder sb = new StringBuilder("ContextSwitch(description=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 79;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 21;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                String str = this.description;
                if (str != null) {
                    return str.hashCode();
                }
                int i5 = i3 + 99;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            public final String getDescription() {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = this.description;
                int i5 = i2 + 49;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtils + 97;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                if (i2 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (p0 instanceof ContextSwitch) {
                    return Intrinsics.areEqual(this.description, ((ContextSwitch) p0).description);
                }
                int i4 = i3 + 45;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 55;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            static {
                int i = IsEnabledMessage + 97;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$CameraInitializationIssue;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError;", "", "description", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class CameraInitializationIssue extends FacetecError {
            public static final Parcelable.Creator<CameraInitializationIssue> CREATOR = new Creator();
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;
            private static int IsEnabledMessage;
            private final String description;

            public CameraInitializationIssue(String str) {
                super(null);
                this.description = str;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 113;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeString(this.description);
                int i4 = FlutterError + 39;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CameraInitializationIssue> {
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ CameraInitializationIssue[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 65;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        ColorUtils(i);
                        throw null;
                    }
                    CameraInitializationIssue[] cameraInitializationIssueArrColorUtils = ColorUtils(i);
                    int i4 = IsEnabledMessageCompanion + 97;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        return cameraInitializationIssueArrColorUtils;
                    }
                    throw null;
                }

                private static CameraInitializationIssue[] ColorUtils(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 39;
                    FlutterError = i3 % 128;
                    CameraInitializationIssue[] cameraInitializationIssueArr = new CameraInitializationIssue[i];
                    if (i3 % 2 != 0) {
                        return cameraInitializationIssueArr;
                    }
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ CameraInitializationIssue createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 11;
                    FlutterError = i2 % 128;
                    if (i2 % 2 != 0) {
                        return FlutterError(parcel);
                    }
                    FlutterError(parcel);
                    throw null;
                }

                private static CameraInitializationIssue FlutterError(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    CameraInitializationIssue cameraInitializationIssue = new CameraInitializationIssue(parcel.readString());
                    int i2 = FlutterError + 69;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return cameraInitializationIssue;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.description;
                StringBuilder sb = new StringBuilder("CameraInitializationIssue(description=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtils + 9;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = FlutterError + 17;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String str = this.description;
                if (str == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                    int i3 = FlutterError + 105;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                }
                int i5 = ColorUtils + 67;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return iHashCode;
            }

            public final String getDescription() {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 39;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                String str = this.description;
                int i4 = i2 + 91;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return str;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = FlutterError + 93;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof CameraInitializationIssue)) {
                    int i5 = i3 + 33;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        return false;
                    }
                    throw null;
                }
                if (Intrinsics.areEqual(this.description, ((CameraInitializationIssue) p0).description)) {
                    return true;
                }
                int i6 = FlutterError + 81;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = FlutterError + 119;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }

            static {
                int i = IsEnabledMessage + 101;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 49 / 0;
                }
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError$LockOut;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$FacetecError;", "", "description", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class LockOut extends FacetecError {
            public static final Parcelable.Creator<LockOut> CREATOR = new Creator();
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            private final String description;

            public LockOut(String str) {
                super(null);
                this.description = str;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 47;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i3 != 0) {
                    p0.writeString(this.description);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                p0.writeString(this.description);
                int i4 = ColorUtils + 31;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LockOut> {
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ LockOut[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 69;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    LockOut[] lockOutArrIsEnabledMessage = IsEnabledMessage(i);
                    int i5 = IsEnabledMessageCompanion + 109;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        return lockOutArrIsEnabledMessage;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static LockOut[] IsEnabledMessage(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 109;
                    int i4 = i3 % 128;
                    IsEnabledMessageCompanion = i4;
                    LockOut[] lockOutArr = new LockOut[i];
                    if (i3 % 2 != 0) {
                        int i5 = 60 / 0;
                    }
                    int i6 = i4 + 105;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return lockOutArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ LockOut createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 5;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    LockOut lockOutIsEnabledMessage = IsEnabledMessage(parcel);
                    int i4 = ColorUtils + 37;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return lockOutIsEnabledMessage;
                }

                private static LockOut IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    LockOut lockOut = new LockOut(parcel.readString());
                    int i2 = ColorUtils + 59;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return lockOut;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.description;
                StringBuilder sb = new StringBuilder("LockOut(description=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtilsCompanion + 29;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                String str = this.description;
                if (str == null) {
                    int i2 = ColorUtilsCompanion + 25;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                }
                int i4 = ColorUtils + 31;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final String getDescription() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str = this.description;
                int i5 = i2 + 95;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 115;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof LockOut)) {
                    int i5 = i3 + 5;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return false;
                }
                if (Intrinsics.areEqual(this.description, ((LockOut) p0).description)) {
                    return true;
                }
                int i7 = ColorUtilsCompanion;
                int i8 = i7 + 115;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                int i10 = i7 + 1;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 115;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }

            static {
                int i = IsEnabledMessage + 83;
                FlutterError = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ FacetecError(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "Inicializate", "UserStatus", "Validate", "VerifyUser", "NotProcessed", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$Inicializate;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$NotProcessed;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$UserStatus;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$Validate;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$VerifyUser;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class DataError extends FacialBiometricsResult {
        private DataError() {
            super(null);
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$Inicializate;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError;", "", "cause", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Inicializate extends DataError {
            public static final Parcelable.Creator<Inicializate> CREATOR = new Creator();
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;
            private final String cause;

            public Inicializate(String str) {
                super(null);
                this.cause = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Inicializate(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = IsEnabledMessageCompanion;
                    int i3 = i2 + 23;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        int i4 = 11 / 0;
                    }
                    int i5 = i2 + 17;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 2 % 2;
                    }
                    str = null;
                }
                this(str);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeString(this.cause);
                if (i3 == 0) {
                    int i4 = 56 / 0;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.cause;
                StringBuilder sb = new StringBuilder("Inicializate(cause=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 34 / 0;
                }
                return string;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Inicializate> {
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Inicializate[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 119;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Inicializate[] inicializateArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                    int i5 = IsEnabledMessageCompanion + 87;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        return inicializateArrIsEnabledMessageCompanion;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static Inicializate[] IsEnabledMessageCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 63;
                    int i4 = i3 % 128;
                    IsEnabledMessageCompanion = i4;
                    int i5 = i3 % 2;
                    Inicializate[] inicializateArr = new Inicializate[i];
                    int i6 = i4 + 99;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return inicializateArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Inicializate createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 93;
                    ColorUtils = i2 % 128;
                    if (i2 % 2 != 0) {
                        return IsEnabledMessage(parcel);
                    }
                    IsEnabledMessage(parcel);
                    throw null;
                }

                private static Inicializate IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    Inicializate inicializate = new Inicializate(parcel.readString());
                    int i2 = IsEnabledMessageCompanion + 107;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return inicializate;
                }
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = this.cause;
                if (str == null) {
                    int i5 = i2 + 53;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                }
                int i7 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return iHashCode;
            }

            public final String getCause() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                if (i2 % 2 != 0) {
                    throw null;
                }
                String str = this.cause;
                int i4 = i3 + 95;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 63 / 0;
                }
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessageCompanion + 37;
                    IsEnabledMessage = i2 % 128;
                    return i2 % 2 == 0;
                }
                if (!(p0 instanceof Inicializate)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.cause, ((Inicializate) p0).cause)) {
                    return true;
                }
                int i3 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 57;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 31;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return 0;
                }
                throw null;
            }

            public Inicializate() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            static {
                int i = FlutterError + 69;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$UserStatus;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError;", "", "cause", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class UserStatus extends DataError {
            public static final Parcelable.Creator<UserStatus> CREATOR = new Creator();
            private static int ColorUtils = 1;
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;
            private final String cause;

            public UserStatus(String str) {
                super(null);
                this.cause = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ UserStatus(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = IsEnabledMessageCompanion;
                    int i3 = i2 + 101;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    int i5 = i2 + 5;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    int i7 = 2 % 2;
                    str = null;
                }
                this(str);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                String str = this.cause;
                if (i3 == 0) {
                    p0.writeString(str);
                } else {
                    p0.writeString(str);
                    int i4 = 65 / 0;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.cause;
                StringBuilder sb = new StringBuilder("UserStatus(cause=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<UserStatus> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ UserStatus[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 19;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    UserStatus[] userStatusArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                    int i5 = IsEnabledMessage + 123;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return userStatusArrIsEnabledMessageCompanion;
                    }
                    throw null;
                }

                private static UserStatus[] IsEnabledMessageCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 125;
                    int i4 = i3 % 128;
                    IsEnabledMessage = i4;
                    int i5 = i3 % 2;
                    UserStatus[] userStatusArr = new UserStatus[i];
                    int i6 = i4 + 125;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        return userStatusArr;
                    }
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ UserStatus createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 47;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    UserStatus userStatusFlutterError = FlutterError(parcel);
                    int i4 = IsEnabledMessage + 29;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return userStatusFlutterError;
                }

                private static UserStatus FlutterError(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    UserStatus userStatus = new UserStatus(parcel.readString());
                    int i2 = ColorUtilsCompanion + 91;
                    IsEnabledMessage = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 30 / 0;
                    }
                    return userStatus;
                }
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 105;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                String str = this.cause;
                if (str != null) {
                    return str.hashCode();
                }
                int i5 = i3 + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            public final String getCause() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                String str = this.cause;
                if (i3 != 0) {
                    int i4 = 21 / 0;
                }
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 89;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    int i5 = i3 + 115;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (p0 instanceof UserStatus) {
                    return Intrinsics.areEqual(this.cause, ((UserStatus) p0).cause);
                }
                int i7 = i3 + 15;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2 == 0 ? 1 : 0;
                int i5 = i2 + 105;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return i4;
            }

            public UserStatus() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            static {
                int i = ColorUtils + 75;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$Validate;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError;", "", "cause", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Validate extends DataError {
            public static final Parcelable.Creator<Validate> CREATOR = new Creator();
            private static int ColorUtils = 1;
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;
            private final String cause;

            public Validate(String str) {
                super(null);
                this.cause = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Validate(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = IsEnabledMessageCompanion + 103;
                    IsEnabledMessage = i2 % 128;
                    Object obj = null;
                    if (i2 % 2 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    int i3 = 2 % 2;
                    str = null;
                }
                this(str);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeString(this.cause);
                int i4 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.cause;
                StringBuilder sb = new StringBuilder("Validate(cause=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 51 / 0;
                }
                return string;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Validate> {
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Validate[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 9;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Validate[] validateArrIsEnabledMessage = IsEnabledMessage(i);
                    int i5 = IsEnabledMessageCompanion + 111;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    return validateArrIsEnabledMessage;
                }

                private static Validate[] IsEnabledMessage(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 105;
                    FlutterError = i3 % 128;
                    Validate[] validateArr = new Validate[i];
                    if (i3 % 2 != 0) {
                        return validateArr;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Validate createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 69;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    Validate validateFlutterError = FlutterError(parcel);
                    int i4 = IsEnabledMessageCompanion + 125;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return validateFlutterError;
                }

                private static Validate FlutterError(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    Validate validate = new Validate(parcel.readString());
                    int i2 = IsEnabledMessageCompanion + 63;
                    FlutterError = i2 % 128;
                    if (i2 % 2 != 0) {
                        return validate;
                    }
                    throw null;
                }
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 71;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                String str = this.cause;
                if (str != null) {
                    return str.hashCode();
                }
                int i5 = i3 + 81;
                IsEnabledMessageCompanion = i5 % 128;
                return i5 % 2 == 0 ? 1 : 0;
            }

            public final String getCause() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return this.cause;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessage + 53;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof Validate)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.cause, ((Validate) p0).cause)) {
                    return true;
                }
                int i4 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }

            public Validate() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            static {
                int i = FlutterError + 47;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$VerifyUser;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError;", "", "cause", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class VerifyUser extends DataError {
            public static final Parcelable.Creator<VerifyUser> CREATOR = new Creator();
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;
            private static int IsEnabledMessageCompanion;
            private final String cause;

            public VerifyUser(String str) {
                super(null);
                this.cause = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ VerifyUser(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = IsEnabledMessage + 77;
                    int i3 = i2 % 128;
                    ColorUtils = i3;
                    Object obj = null;
                    if (i2 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    int i4 = i3 + 65;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    int i6 = 2 % 2;
                    str = null;
                }
                this(str);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 107;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeString(this.cause);
                if (i3 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.cause;
                StringBuilder sb = new StringBuilder("VerifyUser(cause=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 45;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<VerifyUser> {
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ VerifyUser[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 19;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    VerifyUser[] verifyUserArrColorUtilsCompanion = ColorUtilsCompanion(i);
                    int i5 = IsEnabledMessageCompanion + 17;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return verifyUserArrColorUtilsCompanion;
                }

                private static VerifyUser[] ColorUtilsCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 79;
                    int i4 = i3 % 128;
                    IsEnabledMessage = i4;
                    VerifyUser[] verifyUserArr = new VerifyUser[i];
                    if (i3 % 2 == 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    int i5 = i4 + 53;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 5 / 0;
                    }
                    return verifyUserArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ VerifyUser createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 13;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        return ColorUtils(parcel);
                    }
                    ColorUtils(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static VerifyUser ColorUtils(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    VerifyUser verifyUser = new VerifyUser(parcel.readString());
                    int i2 = IsEnabledMessage + 15;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return verifyUser;
                }
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 123;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String str = this.cause;
                if (str != null) {
                    return str.hashCode();
                }
                int i4 = i2 + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return 0;
            }

            public final String getCause() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 71;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.cause;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessage + 119;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof VerifyUser)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.cause, ((VerifyUser) p0).cause)) {
                    int i4 = IsEnabledMessage + 47;
                    ColorUtils = i4 % 128;
                    return i4 % 2 == 0;
                }
                int i5 = IsEnabledMessage + 61;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 115;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0 ? 1 : 0;
            }

            public VerifyUser() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            static {
                int i = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError$NotProcessed;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$DataError;", "", "cause", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class NotProcessed extends DataError {
            public static final Parcelable.Creator<NotProcessed> CREATOR = new Creator();
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessage = 1;
            private final String cause;

            public NotProcessed(String str) {
                super(null);
                this.cause = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ NotProcessed(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = ColorUtils + 63;
                    int i3 = i2 % 128;
                    IsEnabledMessage = i3;
                    int i4 = i2 % 2;
                    int i5 = i3 + 119;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 2 % 2;
                    }
                    str = null;
                }
                this(str);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 69;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i3 != 0) {
                    p0.writeString(this.cause);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                p0.writeString(this.cause);
                int i4 = ColorUtils + 119;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.cause;
                StringBuilder sb = new StringBuilder("NotProcessed(cause=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 79;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                throw null;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<NotProcessed> {
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ NotProcessed[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 65;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    NotProcessed[] notProcessedArrColorUtilsCompanion = ColorUtilsCompanion(i);
                    if (i4 != 0) {
                        int i5 = 32 / 0;
                    }
                    int i6 = FlutterError + 105;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 39 / 0;
                    }
                    return notProcessedArrColorUtilsCompanion;
                }

                private static NotProcessed[] ColorUtilsCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 71;
                    int i4 = i3 % 128;
                    ColorUtilsCompanion = i4;
                    int i5 = i3 % 2;
                    NotProcessed[] notProcessedArr = new NotProcessed[i];
                    int i6 = i4 + 121;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return notProcessedArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ NotProcessed createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 19;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    NotProcessed notProcessedIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                    int i4 = FlutterError + 71;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return notProcessedIsEnabledMessageCompanion;
                }

                private static NotProcessed IsEnabledMessageCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    NotProcessed notProcessed = new NotProcessed(parcel.readString());
                    int i2 = FlutterError + 87;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 != 0) {
                        return notProcessed;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = ColorUtils + 83;
                IsEnabledMessage = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    throw null;
                }
                String str = this.cause;
                if (str == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                    int i3 = IsEnabledMessage + 43;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                }
                int i5 = ColorUtils + 79;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return iHashCode;
                }
                obj.hashCode();
                throw null;
            }

            public final String getCause() {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 49;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String str = this.cause;
                int i4 = i2 + 47;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessage + 113;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof NotProcessed)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.cause, ((NotProcessed) p0).cause)) {
                    return true;
                }
                int i4 = IsEnabledMessage + 29;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 77;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            public NotProcessed() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            static {
                int i = ColorUtilsCompanion + 121;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }

        public /* synthetic */ DataError(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "PermissionDenied", "ValidationTimeout", "SkippedPictureError", "CameraBindError", "ImageCaptureError", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$CameraBindError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$ImageCaptureError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$PermissionDenied;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$SkippedPictureError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$ValidationTimeout;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Camera extends FacialBiometricsResult {
        private Camera() {
            super(null);
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$PermissionDenied;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class PermissionDenied extends Camera {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            public static final PermissionDenied INSTANCE = new PermissionDenied();
            public static final Parcelable.Creator<PermissionDenied> CREATOR = new Creator();

            private PermissionDenied() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PermissionDenied> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ PermissionDenied[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 15;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        return FlutterError(i);
                    }
                    FlutterError(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static PermissionDenied[] FlutterError(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion;
                    int i4 = i3 + 97;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    PermissionDenied[] permissionDeniedArr = new PermissionDenied[i];
                    int i6 = i3 + 43;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    return permissionDeniedArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ PermissionDenied createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 65;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    PermissionDenied permissionDeniedFlutterError = FlutterError(parcel);
                    int i4 = ColorUtilsCompanion + 9;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        return permissionDeniedFlutterError;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static PermissionDenied FlutterError(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 9;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    PermissionDenied permissionDenied = PermissionDenied.INSTANCE;
                    int i4 = IsEnabledMessage + 87;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 18 / 0;
                    }
                    return permissionDenied;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 81;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = ColorUtils + 115;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtils + 105;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }

            static {
                int i = FlutterError + 97;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$ValidationTimeout;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ValidationTimeout extends Camera {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;
            public static final ValidationTimeout INSTANCE = new ValidationTimeout();
            public static final Parcelable.Creator<ValidationTimeout> CREATOR = new Creator();

            private ValidationTimeout() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ValidationTimeout> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ ValidationTimeout[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 81;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return FlutterError(i);
                    }
                    FlutterError(i);
                    throw null;
                }

                private static ValidationTimeout[] FlutterError(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 3;
                    int i4 = i3 % 128;
                    IsEnabledMessageCompanion = i4;
                    ValidationTimeout[] validationTimeoutArr = new ValidationTimeout[i];
                    if (i3 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    int i5 = i4 + 123;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return validationTimeoutArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ ValidationTimeout createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 101;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    ValidationTimeout validationTimeoutIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                    int i4 = IsEnabledMessageCompanion + 75;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return validationTimeoutIsEnabledMessageCompanion;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static ValidationTimeout IsEnabledMessageCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 41;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    ValidationTimeout validationTimeout = ValidationTimeout.INSTANCE;
                    if (i3 == 0) {
                        return validationTimeout;
                    }
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 49 / 0;
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 91;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 97;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 54 / 0;
                }
                return 0;
            }

            static {
                int i = ColorUtils + 55;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$SkippedPictureError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class SkippedPictureError extends Camera {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;
            private static int IsEnabledMessageCompanion;
            public static final SkippedPictureError INSTANCE = new SkippedPictureError();
            public static final Parcelable.Creator<SkippedPictureError> CREATOR = new Creator();

            private SkippedPictureError() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SkippedPictureError> {
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ SkippedPictureError[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 79;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        return IsEnabledMessageCompanion(i);
                    }
                    IsEnabledMessageCompanion(i);
                    throw null;
                }

                private static SkippedPictureError[] IsEnabledMessageCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion;
                    int i4 = i3 + 37;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    SkippedPictureError[] skippedPictureErrorArr = new SkippedPictureError[i];
                    int i6 = i3 + 109;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return skippedPictureErrorArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ SkippedPictureError createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 59;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    SkippedPictureError skippedPictureErrorIsEnabledMessage = IsEnabledMessage(parcel);
                    int i4 = ColorUtils + 29;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 45 / 0;
                    }
                    return skippedPictureErrorIsEnabledMessage;
                }

                private static SkippedPictureError IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 99;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    SkippedPictureError skippedPictureError = SkippedPictureError.INSTANCE;
                    int i4 = ColorUtils + 103;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        return skippedPictureError;
                    }
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 65;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 89;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            static {
                int i = ColorUtils + 63;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 21 / 0;
                }
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$CameraBindError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera;", "", "cause", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class CameraBindError extends Camera {
            public static final Parcelable.Creator<CameraBindError> CREATOR = new Creator();
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;
            private final String cause;

            public CameraBindError(String str) {
                super(null);
                this.cause = str;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i3 != 0) {
                    p0.writeString(this.cause);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                p0.writeString(this.cause);
                int i4 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CameraBindError> {
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ CameraBindError[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 93;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 == 0) {
                        return ColorUtilsCompanion(i);
                    }
                    ColorUtilsCompanion(i);
                    throw null;
                }

                private static CameraBindError[] ColorUtilsCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage;
                    int i4 = i3 + 91;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    CameraBindError[] cameraBindErrorArr = new CameraBindError[i];
                    int i6 = i3 + 85;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return cameraBindErrorArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ CameraBindError createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 9;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    CameraBindError cameraBindErrorColorUtils = ColorUtils(parcel);
                    if (i3 == 0) {
                        int i4 = 25 / 0;
                    }
                    return cameraBindErrorColorUtils;
                }

                private static CameraBindError ColorUtils(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    CameraBindError cameraBindError = new CameraBindError(parcel.readString());
                    int i2 = IsEnabledMessage + 81;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return cameraBindError;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.cause;
                StringBuilder sb = new StringBuilder("CameraBindError(cause=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 39;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                String str = this.cause;
                if (str == null) {
                    int i5 = i3 + 41;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return 0;
                }
                int iHashCode = str.hashCode();
                int i7 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return iHashCode;
            }

            public final String getCause() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = this.cause;
                int i5 = i2 + 5;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 11;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof CameraBindError)) {
                    int i5 = i3 + 21;
                    IsEnabledMessage = i5 % 128;
                    return i5 % 2 != 0;
                }
                if (!Intrinsics.areEqual(this.cause, ((CameraBindError) p0).cause)) {
                    int i6 = IsEnabledMessage + 39;
                    IsEnabledMessageCompanion = i6 % 128;
                    return i6 % 2 == 0;
                }
                int i7 = IsEnabledMessageCompanion + 69;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 6 / 0;
                }
                return true;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 107;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 22 / 0;
                }
                return 0;
            }

            static {
                int i = ColorUtils + 47;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera$ImageCaptureError;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$Camera;", "", "cause", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCause"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ImageCaptureError extends Camera {
            public static final Parcelable.Creator<ImageCaptureError> CREATOR = new Creator();
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;
            private final String cause;

            public ImageCaptureError(String str) {
                super(null);
                this.cause = str;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 103;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeString(this.cause);
                int i4 = ColorUtils + 97;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ImageCaptureError> {
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ ImageCaptureError[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 55;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        return ColorUtilsCompanion(i);
                    }
                    ColorUtilsCompanion(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static ImageCaptureError[] ColorUtilsCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 95;
                    int i4 = i3 % 128;
                    IsEnabledMessage = i4;
                    Object obj = null;
                    ImageCaptureError[] imageCaptureErrorArr = new ImageCaptureError[i];
                    if (i3 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    int i5 = i4 + 1;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        return imageCaptureErrorArr;
                    }
                    obj.hashCode();
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ ImageCaptureError createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 5;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    ImageCaptureError imageCaptureErrorIsEnabledMessage = IsEnabledMessage(parcel);
                    if (i3 != 0) {
                        int i4 = 53 / 0;
                    }
                    int i5 = IsEnabledMessage + 59;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    return imageCaptureErrorIsEnabledMessage;
                }

                private static ImageCaptureError IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    ImageCaptureError imageCaptureError = new ImageCaptureError(parcel.readString());
                    int i2 = IsEnabledMessage + 85;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    return imageCaptureError;
                }
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.cause;
                StringBuilder sb = new StringBuilder("ImageCaptureError(cause=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtils + 79;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 93;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                String str = this.cause;
                int iHashCode = str == null ? 0 : str.hashCode();
                int i4 = IsEnabledMessageCompanion + 43;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final String getCause() {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 123;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                String str = this.cause;
                int i4 = i2 + 11;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return str;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 41;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    int i5 = i3 + 31;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (!(p0 instanceof ImageCaptureError)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.cause, ((ImageCaptureError) p0).cause)) {
                    int i7 = IsEnabledMessageCompanion + 89;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return false;
                }
                int i9 = ColorUtils + 71;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 52 / 0;
                }
                return true;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 101;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 87;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            static {
                int i = FlutterError + 31;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ Camera(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "<init>", "()V", "Active", AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, "Disapproved", "Inactive", "NotEligible", "Error", "Denied", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Active;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Denied;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Disapproved;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Error;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Inactive;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$NotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Pending;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class UserStatus extends FacialBiometricsResult {
        private UserStatus() {
            super(null);
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Active;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Active extends UserStatus {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            public static final Active INSTANCE = new Active();
            public static final Parcelable.Creator<Active> CREATOR = new Creator();

            private Active() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Active> {
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Active[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 69;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        FlutterError(i);
                        throw null;
                    }
                    Active[] activeArrFlutterError = FlutterError(i);
                    int i4 = ColorUtilsCompanion + 15;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return activeArrFlutterError;
                }

                private static Active[] FlutterError(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion;
                    int i4 = i3 + 111;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    Active[] activeArr = new Active[i];
                    int i6 = i3 + 19;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        return activeArr;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Active createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = FlutterError + 5;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 != 0) {
                        IsEnabledMessage(parcel);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    Active activeIsEnabledMessage = IsEnabledMessage(parcel);
                    int i3 = ColorUtilsCompanion + 9;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    return activeIsEnabledMessage;
                }

                private static Active IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = FlutterError + 35;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    Active active = Active.INSTANCE;
                    int i4 = ColorUtilsCompanion + 103;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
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
                int i2 = FlutterError + 63;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(i3 != 0 ? 0 : 1);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 125;
                FlutterError = i2 % 128;
                return i2 % 2 == 0 ? 1 : 0;
            }

            static {
                int i = ColorUtils + 47;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Pending;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Pending extends UserStatus {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;
            public static final Pending INSTANCE = new Pending();
            public static final Parcelable.Creator<Pending> CREATOR = new Creator();

            private Pending() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Pending> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Pending[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 3;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Pending[] pendingArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                    int i5 = ColorUtilsCompanion + 19;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return pendingArrIsEnabledMessageCompanion;
                }

                private static Pending[] IsEnabledMessageCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 65;
                    int i4 = i3 % 128;
                    IsEnabledMessageCompanion = i4;
                    int i5 = i3 % 2;
                    Pending[] pendingArr = new Pending[i];
                    int i6 = i4 + 11;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return pendingArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Pending createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 81;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Pending pendingColorUtilsCompanion = ColorUtilsCompanion(parcel);
                    if (i3 != 0) {
                        int i4 = 77 / 0;
                    }
                    int i5 = IsEnabledMessageCompanion + 31;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return pendingColorUtilsCompanion;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static Pending ColorUtilsCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 35;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    Pending pending = Pending.INSTANCE;
                    int i4 = ColorUtilsCompanion + 63;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 5 / 0;
                    }
                    return pending;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 101;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(i3 != 0 ? 0 : 1);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 71;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0 ? 1 : 0;
            }

            static {
                int i = FlutterError + 101;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Disapproved;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Disapproved extends UserStatus {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;
            public static final Disapproved INSTANCE = new Disapproved();
            public static final Parcelable.Creator<Disapproved> CREATOR = new Creator();

            private Disapproved() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Disapproved> {
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Disapproved[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 91;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        return FlutterError(i);
                    }
                    FlutterError(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                private static Disapproved[] FlutterError(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 49;
                    ColorUtils = i3 % 128;
                    Disapproved[] disapprovedArr = new Disapproved[i];
                    if (i3 % 2 == 0) {
                        return disapprovedArr;
                    }
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Disapproved createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 55;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    Disapproved disapprovedIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                    int i4 = IsEnabledMessage + 59;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return disapprovedIsEnabledMessageCompanion;
                }

                private static Disapproved IsEnabledMessageCompanion(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 87;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    Disapproved disapproved = Disapproved.INSTANCE;
                    if (i3 != 0) {
                        return disapproved;
                    }
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = FlutterError + 67;
                ColorUtils = i4 % 128;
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
                int i2 = FlutterError + 41;
                ColorUtils = i2 % 128;
                return i2 % 2 != 0 ? 1 : 0;
            }

            static {
                int i = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Inactive;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Inactive extends UserStatus {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            public static final Inactive INSTANCE = new Inactive();
            public static final Parcelable.Creator<Inactive> CREATOR = new Creator();

            private Inactive() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Inactive> {
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Inactive[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 97;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Inactive[] inactiveArrColorUtilsCompanion = ColorUtilsCompanion(i);
                    int i5 = IsEnabledMessage + 85;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 81 / 0;
                    }
                    return inactiveArrColorUtilsCompanion;
                }

                private static Inactive[] ColorUtilsCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 89;
                    int i4 = i3 % 128;
                    IsEnabledMessage = i4;
                    int i5 = i3 % 2;
                    Inactive[] inactiveArr = new Inactive[i];
                    int i6 = i4 + 55;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return inactiveArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Inactive createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 75;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    Inactive inactiveIsEnabledMessage = IsEnabledMessage(parcel);
                    if (i3 != 0) {
                        int i4 = 84 / 0;
                    }
                    int i5 = FlutterError + 125;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return inactiveIsEnabledMessage;
                }

                private static Inactive IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = FlutterError + 111;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    Inactive inactive = Inactive.INSTANCE;
                    int i4 = IsEnabledMessage + 115;
                    FlutterError = i4 % 128;
                    if (i4 % 2 == 0) {
                        return inactive;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 45;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = ColorUtilsCompanion + 35;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtils + 23;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2 != 0 ? 1 : 0;
                int i5 = i3 + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return i4;
                }
                throw null;
            }

            static {
                int i = FlutterError + 83;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$NotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class NotEligible extends UserStatus {
            private static int ColorUtils = 1;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            private static int IsEnabledMessageCompanion;
            public static final NotEligible INSTANCE = new NotEligible();
            public static final Parcelable.Creator<NotEligible> CREATOR = new Creator();

            private NotEligible() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<NotEligible> {
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ NotEligible[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 77;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    NotEligible[] notEligibleArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                    if (i4 != 0) {
                        int i5 = 17 / 0;
                    }
                    return notEligibleArrIsEnabledMessageCompanion;
                }

                private static NotEligible[] IsEnabledMessageCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 9;
                    int i4 = i3 % 128;
                    ColorUtils = i4;
                    NotEligible[] notEligibleArr = new NotEligible[i];
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    int i5 = i4 + 65;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return notEligibleArr;
                    }
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ NotEligible createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 15;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    NotEligible notEligibleColorUtils = ColorUtils(parcel);
                    if (i3 != 0) {
                        int i4 = 61 / 0;
                    }
                    return notEligibleColorUtils;
                }

                private static NotEligible ColorUtils(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 123;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    NotEligible notEligible = NotEligible.INSTANCE;
                    int i4 = ColorUtils + 93;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 94 / 0;
                    }
                    return notEligible;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 47;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = IsEnabledMessage + 115;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                int i = 2 % 2;
                int i2 = ColorUtils + 87;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }

            static {
                int i = FlutterError + 71;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 88 / 0;
                }
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Error;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Error extends UserStatus {
            private static int ColorUtils = 1;
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            private static int IsEnabledMessageCompanion;
            public static final Error INSTANCE = new Error();
            public static final Parcelable.Creator<Error> CREATOR = new Creator();

            private Error() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Error> {
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Error[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 49;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        ColorUtils(i);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    Error[] errorArrColorUtils = ColorUtils(i);
                    int i4 = ColorUtilsCompanion + 15;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return errorArrColorUtils;
                }

                private static Error[] ColorUtils(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 105;
                    int i4 = i3 % 128;
                    FlutterError = i4;
                    int i5 = i3 % 2;
                    Error[] errorArr = new Error[i];
                    int i6 = i4 + 39;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return errorArr;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Error createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 33;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    Error errorIsEnabledMessage = IsEnabledMessage(parcel);
                    int i4 = ColorUtilsCompanion + 115;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return errorIsEnabledMessage;
                }

                private static Error IsEnabledMessage(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = FlutterError + 35;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    Error error = Error.INSTANCE;
                    int i4 = ColorUtilsCompanion + 1;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return error;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 89;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = ColorUtils + 111;
                IsEnabledMessage = i4 % 128;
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
                int i2 = ColorUtils;
                int i3 = i2 + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 123;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }

            static {
                int i = IsEnabledMessageCompanion + 25;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus$Denied;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Denied extends UserStatus {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;
            public static final Denied INSTANCE = new Denied();
            public static final Parcelable.Creator<Denied> CREATOR = new Creator();

            private Denied() {
                super(null);
            }

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Denied> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Denied[] newArray(int i) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 31;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Denied[] deniedArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                    int i5 = IsEnabledMessageCompanion + 51;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 75 / 0;
                    }
                    return deniedArrIsEnabledMessageCompanion;
                }

                private static Denied[] IsEnabledMessageCompanion(int i) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion;
                    int i4 = i3 + 77;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    Denied[] deniedArr = new Denied[i];
                    int i6 = i3 + 1;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        return deniedArr;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ Denied createFromParcel(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 95;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Denied deniedFlutterError = FlutterError(parcel);
                    int i4 = IsEnabledMessageCompanion + 7;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return deniedFlutterError;
                }

                private static Denied FlutterError(Parcel parcel) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 83;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(parcel, "");
                    parcel.readInt();
                    if (i3 != 0) {
                        return Denied.INSTANCE;
                    }
                    Denied denied = Denied.INSTANCE;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel p0, int p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                p0.writeInt(1);
                int i4 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i4 % 128;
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
                int i3 = i2 + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2 != 0 ? 1 : 0;
                int i5 = i2 + 13;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 1 / 0;
                }
                return i4;
            }

            static {
                int i = FlutterError + 5;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ UserStatus(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FacialBiometricsResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
