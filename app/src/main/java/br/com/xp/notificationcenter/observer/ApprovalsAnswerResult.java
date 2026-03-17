package br.com.xp.notificationcenter.observer;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult;", "", "<init>", "()V", "Success", "Error", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult$Error;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ApprovalsAnswerResult {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult$Success;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult;", "signatureKeys", "", "", "<init>", "(Ljava/util/List;)V", "getSignatureKeys", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "notificationcenter_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ApprovalsAnswerResult {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final List<String> ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtilsCompanion = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<String> list = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(signatureKeys=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtilsCompanion.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i3 = IsEnabledMessage + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final List<String> ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            List<String> list = this.ColorUtilsCompanion;
            int i5 = i2 + 125;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 43;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Success) other).ColorUtilsCompanion)) {
                return true;
            }
            int i3 = IsEnabledMessage + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        private static Success IsEnabledMessage(List<String> list) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(list, "");
            Success success = new Success(list);
            int i2 = FlutterError + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError;
                int i4 = i3 + 51;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                List<String> list2 = success.ColorUtilsCompanion;
                int i6 = i3 + 43;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                list = list2;
            }
            return IsEnabledMessage(list);
        }
    }

    private ApprovalsAnswerResult() {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult$Error;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "notificationcenter_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends ApprovalsAnswerResult {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final Throwable FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "");
            this.FlutterError = th;
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.FlutterError;
            StringBuilder sb = new StringBuilder("Error(throwable=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 7;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.hashCode();
                throw null;
            }
            int iHashCode = this.FlutterError.hashCode();
            int i3 = IsEnabledMessageCompanion + 101;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 24 / 0;
            }
            return iHashCode;
        }

        public final Throwable FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Throwable th = this.FlutterError;
            if (i3 == 0) {
                int i4 = 91 / 0;
            }
            return th;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this != other) {
                return (other instanceof Error) && Intrinsics.areEqual(this.FlutterError, ((Error) other).FlutterError);
            }
            int i5 = i2 + 79;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }

        private static Error ColorUtils(Throwable th) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(th, "");
            Error error = new Error(th);
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return error;
            }
            throw null;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 105;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i & 1;
            if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
                th = error.FlutterError;
                int i6 = i4 + 75;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return ColorUtils(th);
        }
    }

    public /* synthetic */ ApprovalsAnswerResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
