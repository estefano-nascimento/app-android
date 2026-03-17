package br.com.xpinc.financecomponenents.otp;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpState;", "", "<init>", "()V", "StopwatchPlaceholder", "TakeAction", "Lbr/com/xpinc/financecomponenents/otp/OtpState$StopwatchPlaceholder;", "Lbr/com/xpinc/financecomponenents/otp/OtpState$TakeAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OtpState {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpState$StopwatchPlaceholder;", "Lbr/com/xpinc/financecomponenents/otp/OtpState;", "", "p0", "<init>", "(J)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "J", "()J", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class StopwatchPlaceholder extends OtpState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final long IsEnabledMessage;

        public StopwatchPlaceholder(long j) {
            super(null);
            this.IsEnabledMessage = j;
        }

        public final String toString() {
            int i = 2 % 2;
            long j = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("StopwatchPlaceholder(IsEnabledMessage=");
            sb.append(j);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 51;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            }
            int i3 = 27 / 0;
            return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        }

        public final long ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 109;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 49;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(p0 instanceof StopwatchPlaceholder)) {
                int i8 = i4 + 29;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (this.IsEnabledMessage != ((StopwatchPlaceholder) p0).IsEnabledMessage) {
                return false;
            }
            int i10 = i4 + 87;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                return true;
            }
            throw null;
        }
    }

    private OtpState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpState$TakeAction;", "Lbr/com/xpinc/financecomponenents/otp/OtpState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TakeAction extends OtpState {
        private static int FlutterError = 1;
        public static final TakeAction INSTANCE = new TakeAction();
        private static int IsEnabledMessage;

        private TakeAction() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 83;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ OtpState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
