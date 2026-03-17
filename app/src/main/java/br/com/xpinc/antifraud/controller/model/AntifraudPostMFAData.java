package br.com.xpinc.antifraud.controller.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData;", "", "<init>", "()V", "FacialBiometrics", "Otp", "Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData$FacialBiometrics;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData$Otp;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AntifraudPostMFAData {
    private AntifraudPostMFAData() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData$FacialBiometrics;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData;", "", "facialBiometricId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData$FacialBiometrics;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFacialBiometricId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FacialBiometrics extends AntifraudPostMFAData {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String facialBiometricId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacialBiometrics(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.facialBiometricId = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.facialBiometricId;
            StringBuilder sb = new StringBuilder("FacialBiometrics(facialBiometricId=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.facialBiometricId.hashCode();
            int i4 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getFacialBiometricId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.facialBiometricId;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(!(other instanceof FacialBiometrics))) {
                if (Intrinsics.areEqual(this.facialBiometricId, ((FacialBiometrics) other).facialBiometricId)) {
                    return true;
                }
                int i2 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = IsEnabledMessage;
            int i5 = i4 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 19;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final FacialBiometrics copy(String facialBiometricId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(facialBiometricId, "");
            FacialBiometrics facialBiometrics = new FacialBiometrics(facialBiometricId);
            int i2 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return facialBiometrics;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.facialBiometricId;
            int i4 = i3 + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public static /* synthetic */ FacialBiometrics copy$default(FacialBiometrics facialBiometrics, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
                str = facialBiometrics.facialBiometricId;
                int i6 = i3 + 107;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return facialBiometrics.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData$Otp;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData;", "", "otp", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/antifraud/controller/model/AntifraudPostMFAData$Otp;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOtp"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Otp extends AntifraudPostMFAData {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String otp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Otp(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.otp = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.otp;
            StringBuilder sb = new StringBuilder("Otp(otp=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 47;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.otp.hashCode();
            int i4 = FlutterError + 67;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getOtp() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.otp;
            if (i3 != 0) {
                int i4 = 83 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 61;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof Otp)) {
                int i7 = i2 + 23;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.otp, ((Otp) other).otp)) {
                return true;
            }
            int i9 = ColorUtilsCompanion + 65;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }

        public final Otp copy(String otp) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(otp, "");
            Otp otp2 = new Otp(otp);
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return otp2;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 35;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.otp;
                int i4 = 65 / 0;
            } else {
                str = this.otp;
            }
            int i5 = i2 + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Otp copy$default(Otp otp, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 53;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 33;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    String str2 = otp.otp;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = otp.otp;
            }
            return otp.copy(str);
        }
    }

    public /* synthetic */ AntifraudPostMFAData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
