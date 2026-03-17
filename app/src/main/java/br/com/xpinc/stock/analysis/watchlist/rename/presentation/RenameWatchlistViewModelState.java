package br.com.xpinc.stock.analysis.watchlist.rename.presentation;

import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState;", "", "<init>", "()V", "Success", "Failure", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState$Failure;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RenameWatchlistViewModelState {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState$Success;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "ColorUtils", "()Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RenameWatchlistViewModelState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Watchlist IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Watchlist watchlist) {
            super(null);
            Intrinsics.checkNotNullParameter(watchlist, "");
            this.IsEnabledMessageCompanion = watchlist;
        }

        public final String toString() {
            int i = 2 % 2;
            Watchlist watchlist = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessageCompanion=");
            sb.append(watchlist);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 111;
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
            int i2 = FlutterError + 3;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = IsEnabledMessageCompanion + 71;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 26 / 0;
            }
            return iHashCode;
        }

        public final Watchlist ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 101;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Watchlist watchlist = this.IsEnabledMessageCompanion;
            int i5 = i2 + 47;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return watchlist;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 15;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (p0 instanceof Success) {
                return Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Success) p0).IsEnabledMessageCompanion);
            }
            int i3 = IsEnabledMessageCompanion + 43;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 63;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private RenameWatchlistViewModelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState$Failure;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Failure extends RenameWatchlistViewModelState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Failure INSTANCE = new Failure();

        private Failure() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 113;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 32 / 0;
            }
        }
    }

    public /* synthetic */ RenameWatchlistViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
