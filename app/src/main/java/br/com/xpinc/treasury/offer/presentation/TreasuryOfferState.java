package br.com.xpinc.treasury.offer.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState$Error;", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState$Loading;", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TreasuryOfferState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState$Loading;", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends TreasuryOfferState {
        private static int ColorUtilsCompanion = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 99;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private TreasuryOfferState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState$Error;", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends TreasuryOfferState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = FlutterError + 91;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 60 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState$Success;", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends TreasuryOfferState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        static {
            int i = ColorUtils + 23;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ TreasuryOfferState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
