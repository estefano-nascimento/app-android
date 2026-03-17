package br.com.xpinc.stock.commonsui.booking.presentation.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState;", "", "<init>", "()V", "Loading", "Empty", "Success", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState$Empty;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState$Loading;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockBookingState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState$Loading;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockBookingState {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 1;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private StockBookingState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState$Empty;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends StockBookingState {
        private static int ColorUtilsCompanion = 0;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessage = 1;

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 61;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState$Success;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState;", "", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;", "bookings", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getBookings"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StockBookingState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final List<StockBookingUIModel> bookings;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<StockBookingUIModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.bookings = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockBookingUIModel> list = this.bookings;
            StringBuilder sb = new StringBuilder("Success(bookings=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.bookings.hashCode();
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.bookings.hashCode();
            int i3 = FlutterError + 85;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final List<StockBookingUIModel> getBookings() {
            int i = 2 % 2;
            int i2 = ColorUtils + 3;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.bookings;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 21;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Success)) {
                int i4 = FlutterError + 107;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.bookings, ((Success) other).bookings)) {
                int i6 = ColorUtils + 123;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = ColorUtils + 121;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final Success copy(List<StockBookingUIModel> bookings) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(bookings, "");
            Success success = new Success(bookings);
            int i2 = ColorUtils + 99;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return success;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<StockBookingUIModel> component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            List<StockBookingUIModel> list = this.bookings;
            int i5 = i3 + 29;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                list = success.bookings;
            }
            Success successCopy = success.copy(list);
            int i5 = ColorUtils + 57;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return successCopy;
            }
            throw null;
        }
    }

    public /* synthetic */ StockBookingState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
