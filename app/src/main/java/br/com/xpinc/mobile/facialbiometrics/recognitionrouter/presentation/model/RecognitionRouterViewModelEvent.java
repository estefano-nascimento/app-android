package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.model;

import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "", "<init>", "()V", "OpenBiometrySignup", "OpenBiometryCheck", "ShowNotEligible", "ShowStatus", "Finish", "ShowOtpDialog", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$Finish;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$OpenBiometryCheck;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$OpenBiometrySignup;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowNotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowOtpDialog;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RecognitionRouterViewModelEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$OpenBiometrySignup;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenBiometrySignup extends RecognitionRouterViewModelEvent {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final OpenBiometrySignup INSTANCE = new OpenBiometrySignup();

        private OpenBiometrySignup() {
            super(null);
        }

        static {
            int i = FlutterError + 37;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 80 / 0;
            }
        }
    }

    private RecognitionRouterViewModelEvent() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$OpenBiometryCheck;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenBiometryCheck extends RecognitionRouterViewModelEvent {
        public static final OpenBiometryCheck INSTANCE = new OpenBiometryCheck();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private OpenBiometryCheck() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 1 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowNotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowNotEligible extends RecognitionRouterViewModelEvent {
        private static int ColorUtils = 1;
        public static final ShowNotEligible INSTANCE = new ShowNotEligible();
        private static int IsEnabledMessageCompanion;

        private ShowNotEligible() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 97;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowStatus;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "status", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)V", "component1", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "copy", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowStatus;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowStatus extends RecognitionRouterViewModelEvent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final FacialBiometricsUserStatusEnum status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowStatus(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
            super(null);
            Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
            this.status = facialBiometricsUserStatusEnum;
        }

        public final String toString() {
            int i = 2 % 2;
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
            StringBuilder sb = new StringBuilder("ShowStatus(status=");
            sb.append(facialBiometricsUserStatusEnum);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 43;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.status.hashCode();
            int i4 = ColorUtils + 65;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final FacialBiometricsUserStatusEnum getStatus() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 5;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
            int i4 = i2 + 35;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return facialBiometricsUserStatusEnum;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 71;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i4 + 87;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(other instanceof ShowStatus)) {
                return false;
            }
            if (this.status != ((ShowStatus) other).status) {
                int i8 = i2 + 111;
                IsEnabledMessageCompanion = i8 % 128;
                return i8 % 2 == 0;
            }
            int i9 = i2 + 95;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 83 / 0;
            }
            return true;
        }

        public final ShowStatus copy(FacialBiometricsUserStatusEnum status) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(status, "");
            ShowStatus showStatus = new ShowStatus(status);
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 94 / 0;
            }
            return showStatus;
        }

        public final FacialBiometricsUserStatusEnum component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 77;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
            int i5 = i2 + 47;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 66 / 0;
            }
            return facialBiometricsUserStatusEnum;
        }

        public static /* synthetic */ ShowStatus copy$default(ShowStatus showStatus, FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 65;
            ColorUtils = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
                facialBiometricsUserStatusEnum = showStatus.status;
                int i6 = i3 + 95;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return showStatus.copy(facialBiometricsUserStatusEnum);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$Finish;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "status", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)V", "component1", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "copy", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$Finish;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Finish extends RecognitionRouterViewModelEvent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final FacialBiometricsUserStatusEnum status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Finish(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
            super(null);
            Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
            this.status = facialBiometricsUserStatusEnum;
        }

        public final String toString() {
            int i = 2 % 2;
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
            StringBuilder sb = new StringBuilder("Finish(status=");
            sb.append(facialBiometricsUserStatusEnum);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
            if (i3 == 0) {
                return facialBiometricsUserStatusEnum.hashCode();
            }
            facialBiometricsUserStatusEnum.hashCode();
            throw null;
        }

        public final FacialBiometricsUserStatusEnum getStatus() {
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
            int i5 = i3 + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return facialBiometricsUserStatusEnum;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                return true;
            }
            if (!(!(other instanceof Finish))) {
                return this.status == ((Finish) other).status;
            }
            int i5 = i2 + 89;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }

        public final Finish copy(FacialBiometricsUserStatusEnum status) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(status, "");
            Finish finish = new Finish(status);
            int i2 = ColorUtils + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return finish;
        }

        public final FacialBiometricsUserStatusEnum component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
            int i5 = i3 + 39;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return facialBiometricsUserStatusEnum;
        }

        public static /* synthetic */ Finish copy$default(Finish finish, FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils;
                int i4 = i3 + 37;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum2 = finish.status;
                    throw null;
                }
                FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum3 = finish.status;
                int i5 = i3 + 71;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                facialBiometricsUserStatusEnum = facialBiometricsUserStatusEnum3;
            }
            return finish.copy(facialBiometricsUserStatusEnum);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowOtpDialog;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "otp", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;)V", "component1", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "copy", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowOtpDialog;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "getOtp"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowOtpDialog extends RecognitionRouterViewModelEvent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final OtpToken otp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowOtpDialog(OtpToken otpToken) {
            super(null);
            Intrinsics.checkNotNullParameter(otpToken, "");
            this.otp = otpToken;
        }

        public final String toString() {
            int i = 2 % 2;
            OtpToken otpToken = this.otp;
            StringBuilder sb = new StringBuilder("ShowOtpDialog(otp=");
            sb.append(otpToken);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 29;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            OtpToken otpToken = this.otp;
            if (i3 == 0) {
                return otpToken.hashCode();
            }
            otpToken.hashCode();
            throw null;
        }

        public final OtpToken getOtp() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 97;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            OtpToken otpToken = this.otp;
            int i5 = i2 + 93;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return otpToken;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowOtpDialog)) {
                int i5 = i2 + 3;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.otp, ((ShowOtpDialog) other).otp)) {
                return true;
            }
            int i7 = IsEnabledMessage + 45;
            ColorUtils = i7 % 128;
            return i7 % 2 != 0;
        }

        public final ShowOtpDialog copy(OtpToken otp) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(otp, "");
            ShowOtpDialog showOtpDialog = new ShowOtpDialog(otp);
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return showOtpDialog;
        }

        public final OtpToken component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.otp;
            }
            throw null;
        }

        public static /* synthetic */ ShowOtpDialog copy$default(ShowOtpDialog showOtpDialog, OtpToken otpToken, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 1;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                otpToken = showOtpDialog.otp;
                int i6 = i4 + 3;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            return showOtpDialog.copy(otpToken);
        }
    }

    public /* synthetic */ RecognitionRouterViewModelEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
