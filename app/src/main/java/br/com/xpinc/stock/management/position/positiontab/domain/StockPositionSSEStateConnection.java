package br.com.xpinc.stock.management.position.positiontab.domain;

import br.com.xpinc.commons.shared.sse.model.ConnectionInfo;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "", "<init>", "()V", "Connected", "UpdateCustody", "Error", "Reset", "Retry", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Connected;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Error;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Reset;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Retry;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$UpdateCustody;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockPositionSSEStateConnection {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Connected;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "p0", "<init>", "(Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "()Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Connected extends StockPositionSSEStateConnection {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final ConnectionInfo ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(ConnectionInfo connectionInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(connectionInfo, "");
            this.ColorUtils = connectionInfo;
        }

        public final String toString() {
            int i = 2 % 2;
            ConnectionInfo connectionInfo = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Connected(ColorUtils=");
            sb.append(connectionInfo);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 101;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = FlutterError + 39;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ConnectionInfo IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 95;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ConnectionInfo connectionInfo = this.ColorUtils;
            int i5 = i2 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 / 0;
            }
            return connectionInfo;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtils, ((br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected) r6).ColorUtils) == false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            r6 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.FlutterError + 123;
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.IsEnabledMessageCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 33;
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.FlutterError = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.FlutterError
                int r1 = r1 + 3
                int r2 = r1 % 128
                br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 != 0) goto L16
                r1 = 58
                int r1 = r1 / r4
                if (r5 != r6) goto L20
                goto L18
            L16:
                if (r5 != r6) goto L20
            L18:
                int r2 = r2 + 33
                int r6 = r2 % 128
                br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.FlutterError = r6
                int r2 = r2 % r0
                return r3
            L20:
                boolean r1 = r6 instanceof br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected
                if (r1 != 0) goto L25
                return r4
            L25:
                br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection$Connected r6 = (br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected) r6
                br.com.xpinc.commons.shared.sse.model.ConnectionInfo r1 = r5.ColorUtils
                br.com.xpinc.commons.shared.sse.model.ConnectionInfo r6 = r6.ColorUtils
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 == 0) goto L32
                return r3
            L32:
                int r6 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.FlutterError
                int r6 = r6 + 123
                int r1 = r6 % 128
                br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected.equals(java.lang.Object):boolean");
        }
    }

    private StockPositionSSEStateConnection() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$UpdateCustody;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "FlutterError", "()Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateCustody extends StockPositionSSEStateConnection {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final StockCustodyResponse ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateCustody(StockCustodyResponse stockCustodyResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(stockCustodyResponse, "");
            this.ColorUtilsCompanion = stockCustodyResponse;
        }

        public final String toString() {
            int i = 2 % 2;
            StockCustodyResponse stockCustodyResponse = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("UpdateCustody(ColorUtilsCompanion=");
            sb.append(stockCustodyResponse);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = FlutterError + 103;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 31 / 0;
            }
            return iHashCode;
        }

        public final StockCustodyResponse FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            StockCustodyResponse stockCustodyResponse = this.ColorUtilsCompanion;
            int i5 = i3 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return stockCustodyResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof UpdateCustody)) {
                int i4 = i3 + 95;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i3 + 61;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            if (!(!Intrinsics.areEqual(this.ColorUtilsCompanion, ((UpdateCustody) p0).ColorUtilsCompanion))) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 113;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 59;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Error;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends StockPositionSSEStateConnection {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Throwable ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "");
            this.ColorUtils = th;
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Error(ColorUtils=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Throwable FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 35;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.ColorUtils;
            int i5 = i2 + 15;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof Error) {
                return Intrinsics.areEqual(this.ColorUtils, ((Error) p0).ColorUtils);
            }
            int i5 = i3 + 11;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Reset;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Reset extends StockPositionSSEStateConnection {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Reset INSTANCE = new Reset();

        private Reset() {
            super(null);
        }

        static {
            int i = ColorUtils + 35;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Retry;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Retry extends StockPositionSSEStateConnection {
        private static int ColorUtilsCompanion = 1;
        public static final Retry INSTANCE = new Retry();
        private static int IsEnabledMessage;

        private Retry() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 125;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockPositionSSEStateConnection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
