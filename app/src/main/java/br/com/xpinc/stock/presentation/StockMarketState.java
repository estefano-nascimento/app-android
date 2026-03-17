package br.com.xpinc.stock.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketState;", "", "<init>", "()V", "OpenScreen", "OpenHomeScreen", "Error", "Lbr/com/xpinc/stock/presentation/StockMarketState$Error;", "Lbr/com/xpinc/stock/presentation/StockMarketState$OpenHomeScreen;", "Lbr/com/xpinc/stock/presentation/StockMarketState$OpenScreen;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockMarketState {
    private StockMarketState() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketState$OpenScreen;", "Lbr/com/xpinc/stock/presentation/StockMarketState;", "", "Lbr/com/xpinc/stock/presentation/StockMarketTabModel;", "p0", "", "p1", "<init>", "(Ljava/util/List;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/util/List;", "()Ljava/util/List;", "IsEnabledMessageCompanion", "FlutterError", "I", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenScreen extends StockMarketState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final List<StockMarketTabModel> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenScreen(List<StockMarketTabModel> list, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessageCompanion = list;
            this.IsEnabledMessage = i;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockMarketTabModel> list = this.IsEnabledMessageCompanion;
            int i2 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OpenScreen(IsEnabledMessageCompanion=");
            sb.append(list);
            sb.append(", IsEnabledMessage=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 91 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            return i3 != 0 ? (iHashCode << 103) >>> this.IsEnabledMessage : (iHashCode * 31) + this.IsEnabledMessage;
        }

        public final List<StockMarketTabModel> ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 91;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<StockMarketTabModel> list = this.IsEnabledMessageCompanion;
            int i5 = i2 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.IsEnabledMessage;
            int i6 = i2 + 43;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 101;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (!(p0 instanceof OpenScreen)) {
                int i3 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            OpenScreen openScreen = (OpenScreen) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, openScreen.IsEnabledMessageCompanion)) {
                return this.IsEnabledMessage == openScreen.IsEnabledMessage;
            }
            int i5 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketState$OpenHomeScreen;", "Lbr/com/xpinc/stock/presentation/StockMarketState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenHomeScreen extends StockMarketState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final OpenHomeScreen INSTANCE = new OpenHomeScreen();

        private OpenHomeScreen() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 5;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketState$Error;", "Lbr/com/xpinc/stock/presentation/StockMarketState;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends StockMarketState {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            String str2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Error(ColorUtils=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            return i3 == 0 ? (iHashCode % 57) * this.FlutterError.hashCode() : (iHashCode * 31) + this.FlutterError.hashCode();
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (p0 instanceof Error) {
                Error error = (Error) p0;
                return Intrinsics.areEqual(this.ColorUtils, error.ColorUtils) && Intrinsics.areEqual(this.FlutterError, error.FlutterError);
            }
            int i4 = i3 + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    public /* synthetic */ StockMarketState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
