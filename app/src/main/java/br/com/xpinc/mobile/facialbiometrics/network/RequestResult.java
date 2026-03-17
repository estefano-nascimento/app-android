package br.com.xpinc.mobile.facialbiometrics.network;

import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "T", "", "<init>", "()V", "Error", "Success", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult$Error;", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RequestResult<T> {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult$Error;", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RequestResult {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final FacialBiometricsResult ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(FacialBiometricsResult facialBiometricsResult) {
            super(null);
            Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
            this.ColorUtils = facialBiometricsResult;
        }

        public final String toString() {
            int i = 2 % 2;
            FacialBiometricsResult facialBiometricsResult = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Error(ColorUtils=");
            sb.append(facialBiometricsResult);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtils.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtils.hashCode();
            int i3 = FlutterError + 69;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final FacialBiometricsResult IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            FacialBiometricsResult facialBiometricsResult = this.ColorUtils;
            int i5 = i3 + 97;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return facialBiometricsResult;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 5;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Error)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((Error) p0).ColorUtils)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 109;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    private RequestResult() {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00028\u00018\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult$Success;", "T", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "p0", "<init>", "(Ljava/lang/Object;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/Object;", "()Ljava/lang/Object;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success<T> extends RequestResult<T> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final T IsEnabledMessage;

        public Success(T t) {
            super(null);
            this.IsEnabledMessage = t;
        }

        public final String toString() {
            int i = 2 % 2;
            T t = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(t);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            T t = this.IsEnabledMessage;
            if (t != null) {
                return t.hashCode();
            }
            int i4 = i3 + 25;
            FlutterError = i4 % 128;
            return i4 % 2 != 0 ? 1 : 0;
        }

        public final T ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            T t = this.IsEnabledMessage;
            int i4 = i2 + 85;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return t;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 103;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i4 = IsEnabledMessage + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage)) {
                return true;
            }
            int i6 = IsEnabledMessage + 45;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    public /* synthetic */ RequestResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
