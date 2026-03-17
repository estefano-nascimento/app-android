package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.model.SymbolArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "<init>", "()V", "ShowDetail", "ShowMoreOption", "ShowMoreOptionWithAdd", "ShowFilter", "ShowCreate", "ShowAdd", "ShowDelete", "RedirectToLogin", "ShowOrdinate", "ShowEdit", "ShowWithDeeplink", "ShowTrade", "ShowNewWatchListTutorial", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$RedirectToLogin;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowAdd;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowCreate;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowDelete;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowDetail;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowEdit;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowFilter;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowMoreOption;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowMoreOptionWithAdd;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowNewWatchListTutorial;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowOrdinate;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowTrade;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowWithDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WatchlistAction {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowDetail;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowDetail extends WatchlistAction {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowDetail(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("ShowDetail(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 87;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i2 + 51;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 23;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 55;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof ShowDetail)) {
                int i7 = i2 + 43;
                IsEnabledMessage = i7 % 128;
                return i7 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessage, ((ShowDetail) p0).IsEnabledMessage)) {
                return false;
            }
            int i8 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private WatchlistAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowMoreOption;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowMoreOption extends WatchlistAction {
        private static int ColorUtilsCompanion = 0;
        public static final ShowMoreOption INSTANCE = new ShowMoreOption();
        private static int IsEnabledMessageCompanion = 1;

        private ShowMoreOption() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 55 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowMoreOptionWithAdd;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowMoreOptionWithAdd extends WatchlistAction {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final ShowMoreOptionWithAdd INSTANCE = new ShowMoreOptionWithAdd();

        private ShowMoreOptionWithAdd() {
            super(null);
        }

        static {
            int i = ColorUtils + 23;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 63 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowFilter;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowFilter extends WatchlistAction {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowFilter(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("ShowFilter(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.FlutterError.hashCode();
                int i3 = 65 / 0;
            } else {
                iHashCode = this.FlutterError.hashCode();
            }
            int i4 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ShowFilter)) {
                int i2 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.FlutterError, ((ShowFilter) p0).FlutterError))) {
                int i4 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            int i6 = IsEnabledMessageCompanion;
            int i7 = i6 + 75;
            ColorUtilsCompanion = i7 % 128;
            boolean z = i7 % 2 != 0;
            int i8 = i6 + 113;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return z;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowCreate;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowCreate extends WatchlistAction {
        private static int ColorUtils = 0;
        public static final ShowCreate INSTANCE = new ShowCreate();
        private static int IsEnabledMessage = 1;

        private ShowCreate() {
            super(null);
        }

        static {
            int i = ColorUtils + 121;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowAdd;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowAdd extends WatchlistAction {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int FlutterError;

        public ShowAdd(int i) {
            super(null);
            this.FlutterError = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("ShowAdd(FlutterError=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessage + 37;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 85;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                i = this.FlutterError;
                int i5 = 22 / 0;
            } else {
                i = this.FlutterError;
            }
            int i6 = i3 + 3;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 23;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.FlutterError;
            int i6 = i2 + 13;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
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
            if (!(p0 instanceof ShowAdd)) {
                int i2 = FlutterError + 69;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (this.FlutterError == ((ShowAdd) p0).FlutterError) {
                return true;
            }
            int i4 = FlutterError + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowDelete;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowDelete extends WatchlistAction {
        private static int ColorUtilsCompanion = 0;
        public static final ShowDelete INSTANCE = new ShowDelete();
        private static int IsEnabledMessageCompanion = 1;

        private ShowDelete() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$RedirectToLogin;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RedirectToLogin extends WatchlistAction {
        private static int FlutterError = 0;
        public static final RedirectToLogin INSTANCE = new RedirectToLogin();
        private static int IsEnabledMessageCompanion = 1;

        private RedirectToLogin() {
            super(null);
        }

        static {
            int i = FlutterError + 89;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowOrdinate;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/model/SymbolArgs;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtils", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowOrdinate extends WatchlistAction {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<SymbolArgs> ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowOrdinate(List<SymbolArgs> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtils = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<SymbolArgs> list = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ShowOrdinate(ColorUtils=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtilsCompanion + 81;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<SymbolArgs> ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<SymbolArgs> list = this.ColorUtils;
            int i5 = i2 + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ShowOrdinate) || (!Intrinsics.areEqual(this.ColorUtils, ((ShowOrdinate) p0).ColorUtils))) {
                return false;
            }
            int i3 = FlutterError + 9;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return true;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowEdit;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowEdit extends WatchlistAction {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowEdit(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessageCompanion = str;
            this.ColorUtilsCompanion = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            String str2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("ShowEdit(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 111;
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
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtils = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (this.IsEnabledMessageCompanion.hashCode() >> 33) % this.ColorUtilsCompanion.hashCode() : (this.IsEnabledMessageCompanion.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
            int i3 = IsEnabledMessageCompanion + 23;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 1 / 0;
            }
            return iHashCode;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.IsEnabledMessageCompanion;
            int i4 = i3 + 23;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 125;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 59;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof ShowEdit)) {
                int i7 = i2 + 103;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            ShowEdit showEdit = (ShowEdit) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, showEdit.IsEnabledMessageCompanion)) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, showEdit.ColorUtilsCompanion);
            }
            int i9 = ColorUtils + 77;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowWithDeeplink;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowWithDeeplink extends WatchlistAction {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowWithDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ShowWithDeeplink(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtils;
            if (i3 == 0) {
                return str.hashCode();
            }
            str.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtils;
            if (i3 == 0) {
                int i4 = 47 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 5;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof ShowWithDeeplink)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((ShowWithDeeplink) p0).ColorUtils)) {
                return true;
            }
            int i7 = ColorUtils + 11;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowTrade;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowTrade extends WatchlistAction {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowTrade(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("ShowTrade(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.FlutterError.hashCode();
                int i3 = 9 / 0;
            } else {
                iHashCode = this.FlutterError.hashCode();
            }
            int i4 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String ColorUtils() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 31;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.FlutterError;
                int i4 = 33 / 0;
            } else {
                str = this.FlutterError;
            }
            int i5 = i2 + 21;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        
            if ((r7 instanceof br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            r3 = r3 + 117;
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade.ColorUtilsCompanion = r3 % 128;
            r3 = r3 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r6.FlutterError, ((br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade) r7).FlutterError) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r1 = r1 + 101;
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade.IsEnabledMessageCompanion = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if ((r1 % 2) != 0) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade.ColorUtilsCompanion
                int r2 = r1 + 117
                int r3 = r2 % 128
                br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade.IsEnabledMessageCompanion = r3
                int r2 = r2 % r0
                r4 = 1
                r5 = 0
                if (r2 != 0) goto L16
                r2 = 86
                int r2 = r2 / r5
                if (r6 != r7) goto L23
                goto L18
            L16:
                if (r6 != r7) goto L23
            L18:
                int r1 = r1 + 101
                int r7 = r1 % 128
                br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade.IsEnabledMessageCompanion = r7
                int r1 = r1 % r0
                if (r1 != 0) goto L22
                return r5
            L22:
                return r4
            L23:
                boolean r1 = r7 instanceof br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade
                if (r1 != 0) goto L2f
                int r3 = r3 + 117
                int r7 = r3 % 128
                br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade.ColorUtilsCompanion = r7
                int r3 = r3 % r0
                return r5
            L2f:
                br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction$ShowTrade r7 = (br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade) r7
                java.lang.String r0 = r6.FlutterError
                java.lang.String r7 = r7.FlutterError
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
                if (r7 != 0) goto L3c
                return r5
            L3c:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction.ShowTrade.equals(java.lang.Object):boolean");
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction$ShowNewWatchListTutorial;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "()Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowNewWatchListTutorial extends WatchlistAction {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final boolean FlutterError;

        public ShowNewWatchListTutorial(boolean z) {
            super(null);
            this.FlutterError = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.FlutterError;
            StringBuilder sb = new StringBuilder("ShowNewWatchListTutorial(FlutterError=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 23;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
            int i3 = ColorUtilsCompanion + 109;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iM;
        }

        public final boolean ColorUtilsCompanion() {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                z = this.FlutterError;
                int i4 = 82 / 0;
            } else {
                z = this.FlutterError;
            }
            int i5 = i3 + 63;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ShowNewWatchListTutorial)) {
                int i2 = ColorUtilsCompanion + 43;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (this.FlutterError == ((ShowNewWatchListTutorial) p0).FlutterError) {
                return true;
            }
            int i4 = ColorUtils + 81;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 87 / 0;
            }
            return false;
        }
    }

    public /* synthetic */ WatchlistAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
