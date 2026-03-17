package br.com.xpinc.finance.transference.commons.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "", "", "amount", "<init>", "(D)V", "D", "getAmount", "()D", "RequestWithOverdraft", "Request", "Schedule", "Lbr/com/xpinc/finance/transference/commons/model/OperationType$Request;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType$RequestWithOverdraft;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType$Schedule;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OperationType {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double amount;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/OperationType$RequestWithOverdraft;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "", "_amount", "usedValue", "", "canTransfer", "<init>", "(DDZ)V", "component1", "()D", "component2", "component3", "()Z", "copy", "(DDZ)Lbr/com/xpinc/finance/transference/commons/model/OperationType$RequestWithOverdraft;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getUsedValue", "Z", "getCanTransfer"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RequestWithOverdraft extends OperationType {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final double _amount;
        private final boolean canTransfer;
        private final double usedValue;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ RequestWithOverdraft(double d, double d2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessageCompanion + 119;
                ColorUtils = i2 % 128;
                d2 = i2 % 2 == 0 ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                int i3 = 2 % 2;
            }
            this(d, d2, z);
        }

        public RequestWithOverdraft(double d, double d2, boolean z) {
            super(d, null);
            this._amount = d;
            this.usedValue = d2;
            this.canTransfer = z;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this._amount;
            double d2 = this.usedValue;
            boolean z = this.canTransfer;
            StringBuilder sb = new StringBuilder("RequestWithOverdraft(_amount=");
            sb.append(d);
            sb.append(", usedValue=");
            sb.append(d2);
            sb.append(", canTransfer=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = (((UByte$$ExternalSyntheticBackport0.m(this._amount) * 31) + UByte$$ExternalSyntheticBackport0.m(this.usedValue)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.canTransfer);
            int i4 = IsEnabledMessageCompanion + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return iM;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final double getUsedValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 27;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            double d = this.usedValue;
            int i5 = i2 + 97;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return d;
            }
            throw null;
        }

        public final boolean getCanTransfer() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 65;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean z = this.canTransfer;
            int i4 = i2 + 119;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                int i4 = i3 + 115;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(other instanceof RequestWithOverdraft)) {
                int i6 = i3 + 107;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            RequestWithOverdraft requestWithOverdraft = (RequestWithOverdraft) other;
            if (Double.compare(this._amount, requestWithOverdraft._amount) == 0) {
                return Double.compare(this.usedValue, requestWithOverdraft.usedValue) == 0 && this.canTransfer == requestWithOverdraft.canTransfer;
            }
            int i8 = IsEnabledMessageCompanion + 9;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final RequestWithOverdraft copy(double _amount, double usedValue, boolean canTransfer) {
            int i = 2 % 2;
            RequestWithOverdraft requestWithOverdraft = new RequestWithOverdraft(_amount, usedValue, canTransfer);
            int i2 = ColorUtils + 85;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return requestWithOverdraft;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 83;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            boolean z = this.canTransfer;
            int i5 = i3 + 101;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final double component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.usedValue;
            }
            int i3 = 34 / 0;
            return this.usedValue;
        }

        public static /* synthetic */ RequestWithOverdraft copy$default(RequestWithOverdraft requestWithOverdraft, double d, double d2, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            Object obj2 = null;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 31;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    double d3 = requestWithOverdraft._amount;
                    obj2.hashCode();
                    throw null;
                }
                d = requestWithOverdraft._amount;
            }
            double d4 = d;
            if ((i & 2) != 0) {
                int i4 = ColorUtils + 73;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    double d5 = requestWithOverdraft.usedValue;
                    throw null;
                }
                d2 = requestWithOverdraft.usedValue;
            }
            double d6 = d2;
            if ((i & 4) != 0) {
                z = requestWithOverdraft.canTransfer;
            }
            return requestWithOverdraft.copy(d4, d6, z);
        }

        private final double component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            double d = this._amount;
            int i4 = i3 + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return d;
        }
    }

    private OperationType(double d) {
        this.amount = d;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/OperationType$Request;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "", "_amount", "<init>", "(D)V", "component1", "()D", "copy", "(D)Lbr/com/xpinc/finance/transference/commons/model/OperationType$Request;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Request extends OperationType {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final double _amount;

        public Request(double d) {
            super(d, null);
            this._amount = d;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this._amount;
            StringBuilder sb = new StringBuilder("Request(_amount=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return UByte$$ExternalSyntheticBackport0.m(this._amount);
            }
            UByte$$ExternalSyntheticBackport0.m(this._amount);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            if (Double.compare(this._amount, ((Request) other)._amount) == 0) {
                return true;
            }
            int i2 = FlutterError + 33;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            boolean z = i2 % 2 != 0;
            int i4 = i3 + 81;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            throw null;
        }

        public final Request copy(double _amount) {
            int i = 2 % 2;
            Request request = new Request(_amount);
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 47 / 0;
            }
            return request;
        }

        public static /* synthetic */ Request copy$default(Request request, double d, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 111;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 11;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    double d2 = request._amount;
                    throw null;
                }
                d = request._amount;
            }
            return request.copy(d);
        }

        private final double component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            double d = this._amount;
            int i5 = i2 + 37;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/OperationType$Schedule;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "", "_amount", "", "schedulingDate", "usedValue", "<init>", "(DLjava/lang/String;D)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "copy", "(DLjava/lang/String;D)Lbr/com/xpinc/finance/transference/commons/model/OperationType$Schedule;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "Ljava/lang/String;", "getSchedulingDate", "getUsedValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Schedule extends OperationType {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final double _amount;
        private final String schedulingDate;
        private final double usedValue;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Schedule(double d, String str, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 43;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 2 % 2;
                }
                d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            this(d, str, d2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Schedule(double d, String str, double d2) {
            super(d, null);
            Intrinsics.checkNotNullParameter(str, "");
            this._amount = d;
            this.schedulingDate = str;
            this.usedValue = d2;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this._amount;
            String str = this.schedulingDate;
            double d2 = this.usedValue;
            StringBuilder sb = new StringBuilder("Schedule(_amount=");
            sb.append(d);
            sb.append(", schedulingDate=");
            sb.append(str);
            sb.append(", usedValue=");
            sb.append(d2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = (((UByte$$ExternalSyntheticBackport0.m(this._amount) * 31) + this.schedulingDate.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.usedValue);
            int i4 = ColorUtils + 39;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iM;
            }
            throw null;
        }

        public final double getUsedValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 109;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            double d = this.usedValue;
            int i5 = i2 + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public final String getSchedulingDate() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.schedulingDate;
            int i5 = i2 + 97;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 117;
                ColorUtils = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof Schedule)) {
                return false;
            }
            Schedule schedule = (Schedule) other;
            if (Double.compare(this._amount, schedule._amount) != 0) {
                int i3 = ColorUtilsCompanion + 35;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.schedulingDate, schedule.schedulingDate)) {
                return false;
            }
            if (Double.compare(this.usedValue, schedule.usedValue) != 0) {
                int i5 = ColorUtilsCompanion + 3;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = ColorUtils + 125;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }

        public final Schedule copy(double _amount, String schedulingDate, double usedValue) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(schedulingDate, "");
            Schedule schedule = new Schedule(_amount, schedulingDate, usedValue);
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return schedule;
        }

        public final double component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            double d = this.usedValue;
            int i5 = i3 + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 93;
            ColorUtils = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.schedulingDate;
            int i4 = i2 + 55;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ Schedule copy$default(Schedule schedule, double d, String str, double d2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                d = schedule._amount;
                int i3 = ColorUtils + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            double d3 = d;
            if ((i & 2) != 0) {
                str = schedule.schedulingDate;
                int i5 = ColorUtilsCompanion + 21;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
            String str2 = str;
            if ((i & 4) != 0) {
                int i7 = ColorUtils + 51;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    double d4 = schedule.usedValue;
                    throw null;
                }
                d2 = schedule.usedValue;
            }
            return schedule.copy(d3, str2, d2);
        }

        private final double component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this._amount;
            }
            throw null;
        }
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ OperationType(double d, DefaultConstructorMarker defaultConstructorMarker) {
        this(d);
    }
}
