package br.com.xpinc.pix.pix_charge.flow.presentation;

import br.com.xpinc.finance.navigations.model.pix.PixChargeVO;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState;", "", "<init>", "()V", "OnChangeToolbarTitle", "OnChargeVOReceived", "OnGenerateQrCodeSuccess", "OnGenerateQrCodeError", "OnGoToSummary", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnChangeToolbarTitle;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnChargeVOReceived;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnGenerateQrCodeError;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnGenerateQrCodeSuccess;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnGoToSummary;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PixChargeFlowViewModelState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnChangeToolbarTitle;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnChangeToolbarTitle extends PixChargeFlowViewModelState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnChangeToolbarTitle(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("OnChangeToolbarTitle(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 29 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.FlutterError;
            int i5 = i3 + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 11;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof OnChangeToolbarTitle) || !Intrinsics.areEqual(this.FlutterError, ((OnChangeToolbarTitle) p0).FlutterError)) {
                return false;
            }
            int i7 = IsEnabledMessageCompanion + 101;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
    }

    private PixChargeFlowViewModelState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnChargeVOReceived;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState;", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "p0", "<init>", "(Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnChargeVOReceived extends PixChargeFlowViewModelState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final PixChargeVO IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnChargeVOReceived(PixChargeVO pixChargeVO) {
            super(null);
            Intrinsics.checkNotNullParameter(pixChargeVO, "");
            this.IsEnabledMessageCompanion = pixChargeVO;
        }

        public final String toString() {
            int i = 2 % 2;
            PixChargeVO pixChargeVO = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("OnChargeVOReceived(IsEnabledMessageCompanion=");
            sb.append(pixChargeVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i3 = IsEnabledMessageCompanion + 19;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final PixChargeVO IsEnabledMessage() {
            PixChargeVO pixChargeVO;
            int i = 2 % 2;
            int i2 = ColorUtils + 33;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                pixChargeVO = this.IsEnabledMessageCompanion;
                int i4 = 7 / 0;
            } else {
                pixChargeVO = this.IsEnabledMessageCompanion;
            }
            int i5 = i3 + 41;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return pixChargeVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 121;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof OnChargeVOReceived) {
                if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((OnChargeVOReceived) p0).IsEnabledMessageCompanion)) {
                    return true;
                }
                int i4 = ColorUtils + 37;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = ColorUtils + 53;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 83;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnGenerateQrCodeSuccess;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState;", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "FlutterError", "()Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnGenerateQrCodeSuccess extends PixChargeFlowViewModelState {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final QrCodeData FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnGenerateQrCodeSuccess(QrCodeData qrCodeData) {
            super(null);
            Intrinsics.checkNotNullParameter(qrCodeData, "");
            this.FlutterError = qrCodeData;
        }

        public final String toString() {
            int i = 2 % 2;
            QrCodeData qrCodeData = this.FlutterError;
            StringBuilder sb = new StringBuilder("OnGenerateQrCodeSuccess(FlutterError=");
            sb.append(qrCodeData);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.FlutterError.hashCode();
                throw null;
            }
            int iHashCode = this.FlutterError.hashCode();
            int i3 = FlutterError + 59;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final QrCodeData FlutterError() {
            QrCodeData qrCodeData;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 33;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                qrCodeData = this.FlutterError;
                int i4 = 77 / 0;
            } else {
                qrCodeData = this.FlutterError;
            }
            int i5 = i2 + 57;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return qrCodeData;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 103;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (p0 instanceof OnGenerateQrCodeSuccess) {
                return Intrinsics.areEqual(this.FlutterError, ((OnGenerateQrCodeSuccess) p0).FlutterError);
            }
            int i4 = i2 + 25;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnGenerateQrCodeError;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnGenerateQrCodeError extends PixChargeFlowViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final OnGenerateQrCodeError INSTANCE = new OnGenerateQrCodeError();
        private static int IsEnabledMessage;

        private OnGenerateQrCodeError() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 37;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState$OnGoToSummary;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnGoToSummary extends PixChargeFlowViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final OnGoToSummary INSTANCE = new OnGoToSummary();

        private OnGoToSummary() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 45;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 72 / 0;
            }
        }
    }

    public /* synthetic */ PixChargeFlowViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
