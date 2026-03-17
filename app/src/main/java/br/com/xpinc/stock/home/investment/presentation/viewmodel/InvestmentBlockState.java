package br.com.xpinc.stock.home.investment.presentation.viewmodel;

import br.com.xpinc.stock.home.investment.domain.model.InvestmentLists;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "", "<init>", "()V", "Loading", "AssetsLoading", "Empty", "EmptyWatchlist", "Success", "Error", "AssetsError", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$AssetsError;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$AssetsLoading;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Empty;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$EmptyWatchlist;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Error;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Loading;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InvestmentBlockState {
    private InvestmentBlockState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Loading;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends InvestmentBlockState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 99;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 21 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$AssetsLoading;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AssetsLoading extends InvestmentBlockState {
        private static int FlutterError = 1;
        public static final AssetsLoading INSTANCE = new AssetsLoading();
        private static int IsEnabledMessageCompanion;

        private AssetsLoading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 125;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Empty;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends InvestmentBlockState {
        private static int FlutterError = 0;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessage = 1;

        private Empty() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 89;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$EmptyWatchlist;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "()Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class EmptyWatchlist extends InvestmentBlockState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final InvestmentLists FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyWatchlist(InvestmentLists investmentLists, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(investmentLists, "");
            this.FlutterError = investmentLists;
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            InvestmentLists investmentLists = this.FlutterError;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("EmptyWatchlist(FlutterError=");
            sb.append(investmentLists);
            sb.append(", ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.FlutterError.hashCode();
            String str = this.ColorUtils;
            if (str == null) {
                int i2 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i4 = (iHashCode2 * 31) + iHashCode;
            int i5 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final InvestmentLists FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            InvestmentLists investmentLists = this.FlutterError;
            int i5 = i2 + 27;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return investmentLists;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof EmptyWatchlist)) {
                return false;
            }
            EmptyWatchlist emptyWatchlist = (EmptyWatchlist) p0;
            if (Intrinsics.areEqual(this.FlutterError, emptyWatchlist.FlutterError)) {
                return Intrinsics.areEqual(this.ColorUtils, emptyWatchlist.ColorUtils);
            }
            int i3 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Success;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends InvestmentBlockState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final InvestmentLists FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(InvestmentLists investmentLists, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(investmentLists, "");
            this.FlutterError = investmentLists;
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            InvestmentLists investmentLists = this.FlutterError;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(investmentLists);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                this.FlutterError.hashCode();
                throw null;
            }
            int iHashCode = this.FlutterError.hashCode();
            String str = this.ColorUtilsCompanion;
            if (str == null) {
                i = 0;
            } else {
                int iHashCode2 = str.hashCode();
                int i4 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                i = iHashCode2;
            }
            return (iHashCode * 31) + i;
        }

        public final InvestmentLists IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 15;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            InvestmentLists investmentLists = this.FlutterError;
            int i4 = i2 + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return investmentLists;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (!(p0 instanceof Success)) {
                int i3 = IsEnabledMessage;
                int i4 = i3 + 27;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i3 + 25;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            Success success = (Success) p0;
            if (!Intrinsics.areEqual(this.FlutterError, success.FlutterError)) {
                int i8 = IsEnabledMessage + 25;
                IsEnabledMessageCompanion = i8 % 128;
                return i8 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, success.ColorUtilsCompanion)) {
                return true;
            }
            int i9 = IsEnabledMessage;
            int i10 = i9 + 93;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            int i12 = i9 + 55;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$Error;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends InvestmentBlockState {
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState$AssetsError;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AssetsError extends InvestmentBlockState {
        private static int ColorUtilsCompanion = 1;
        public static final AssetsError INSTANCE = new AssetsError();
        private static int IsEnabledMessageCompanion;

        private AssetsError() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ InvestmentBlockState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
