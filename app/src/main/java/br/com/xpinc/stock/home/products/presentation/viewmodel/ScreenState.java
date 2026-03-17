package br.com.xpinc.stock.home.products.presentation.viewmodel;

import br.com.xpinc.stock.home.products.presentation.model.ProductsUiModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 49;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private ScreenState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends ScreenState {
        private static int ColorUtilsCompanion = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final ProductsUiModel FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(ProductsUiModel productsUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(productsUiModel, "");
            this.FlutterError = productsUiModel;
        }

        public final String toString() {
            int i = 2 % 2;
            ProductsUiModel productsUiModel = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(productsUiModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 43;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 96 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            if (i3 == 0) {
                int i4 = 45 / 0;
            }
            return iHashCode;
        }

        public final ProductsUiModel IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 51;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            ProductsUiModel productsUiModel = this.FlutterError;
            int i5 = i2 + 1;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return productsUiModel;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 91;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof Success)) {
                int i3 = FlutterError + 35;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((Success) p0).FlutterError)) {
                return true;
            }
            int i5 = ColorUtils + 91;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
