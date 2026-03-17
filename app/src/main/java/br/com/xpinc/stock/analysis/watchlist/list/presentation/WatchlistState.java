package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState;", "", "<init>", "()V", "Success", "Empty", "Error", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState$Empty;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState$Error;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WatchlistState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState$Success;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends WatchlistState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        static {
            int i = FlutterError + 15;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    private WatchlistState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState$Empty;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends WatchlistState {
        private static int ColorUtils = 1;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessageCompanion;

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtils + 45;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u001c\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState$Error;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState;", "", "p0", "p1", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "p2", "Lkotlin/Function0;", "", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;Lkotlin/jvm/functions/Function0;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "()Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "ColorUtils", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends WatchlistState {
        private static int IsEnabledMessageCompanion = 0;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Function0<Unit> IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final SomaXpFeedbackMessageView.State ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, String str2, SomaXpFeedbackMessageView.State state, Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(state, "");
            Intrinsics.checkNotNullParameter(function0, "");
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessageCompanion = str2;
            this.ColorUtils = state;
            this.IsEnabledMessage = function0;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            String str2 = this.IsEnabledMessageCompanion;
            SomaXpFeedbackMessageView.State state = this.ColorUtils;
            Function0<Unit> function0 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Error(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str2);
            sb.append(", ColorUtils=");
            sb.append(state);
            sb.append(", IsEnabledMessage=");
            sb.append(function0);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 15;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 111;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.ColorUtilsCompanion.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtils.hashCode()) * 31) + this.IsEnabledMessage.hashCode();
            int i4 = WakelockPlusApiCompanion + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            if (i3 == 0) {
                int i4 = 25 / 0;
            }
            return str;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 115;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i3 + 101;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 10 / 0;
            }
            return str;
        }

        public final SomaXpFeedbackMessageView.State IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 71;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            SomaXpFeedbackMessageView.State state = this.ColorUtils;
            int i5 = i3 + 121;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return state;
        }

        public final Function0<Unit> ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = WakelockPlusApiCompanion + 65;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i4 = IsEnabledMessageCompanion + 59;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            Error error = (Error) p0;
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, error.ColorUtilsCompanion)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, error.IsEnabledMessageCompanion)) {
                int i6 = IsEnabledMessageCompanion + 69;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.ColorUtils == error.ColorUtils) {
                return Intrinsics.areEqual(this.IsEnabledMessage, error.IsEnabledMessage);
            }
            int i8 = IsEnabledMessageCompanion + 33;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
    }

    public /* synthetic */ WatchlistState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
