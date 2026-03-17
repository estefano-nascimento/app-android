package br.com.xpinc.pix.pix_charge.qrcode.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState;", "", "<init>", "()V", "OnShareQrCode", "OnShareCode", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState$OnShareCode;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState$OnShareQrCode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PixChargeQrCodeViewModelState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState$OnShareQrCode;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnShareQrCode extends PixChargeQrCodeViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnShareQrCode(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OnShareQrCode(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = FlutterError + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof OnShareQrCode)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((OnShareQrCode) p0).IsEnabledMessage)) {
                return true;
            }
            int i3 = ColorUtilsCompanion + 115;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
    }

    private PixChargeQrCodeViewModelState() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState$OnShareCode;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnShareCode extends PixChargeQrCodeViewModelState {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnShareCode(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessage = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            String str2 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OnShareCode(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(", IsEnabledMessage=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 87;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (this.ColorUtilsCompanion.hashCode() * 64) << this.IsEnabledMessage.hashCode() : (this.ColorUtilsCompanion.hashCode() * 31) + this.IsEnabledMessage.hashCode();
            int i3 = IsEnabledMessageCompanion + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 29;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            int i4 = i2 + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 92 / 0;
            }
            return str;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 1;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i2 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof OnShareCode)) {
                int i2 = FlutterError + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            OnShareCode onShareCode = (OnShareCode) p0;
            if (!(!Intrinsics.areEqual(this.ColorUtilsCompanion, onShareCode.ColorUtilsCompanion))) {
                return Intrinsics.areEqual(this.IsEnabledMessage, onShareCode.IsEnabledMessage);
            }
            int i4 = FlutterError + 67;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
    }

    public /* synthetic */ PixChargeQrCodeViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
