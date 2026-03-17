package br.com.xpinc.finance.financecomponents.resultlistener.model;

import br.com.xpinc.finance.financecomponents.resultlistener.ActivityResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResult;", "RegisterSuccess", "ManageVehicleResult", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$RegisterSuccess;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface VehicleDebitsResult extends ActivityResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$RegisterSuccess;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RegisterSuccess implements VehicleDebitsResult {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final RegisterSuccess INSTANCE = new RegisterSuccess();

        private RegisterSuccess() {
        }

        static {
            int i = ColorUtilsCompanion + 83;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult;", "EditSuccess", "DeleteSuccess", "DeleteFailure", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult$DeleteFailure;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult$DeleteSuccess;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult$EditSuccess;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ManageVehicleResult extends VehicleDebitsResult {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult$EditSuccess;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class EditSuccess implements ManageVehicleResult {
            private static int ColorUtilsCompanion = 0;
            public static final EditSuccess INSTANCE = new EditSuccess();
            private static int IsEnabledMessageCompanion = 1;

            private EditSuccess() {
            }

            static {
                int i = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult$DeleteSuccess;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class DeleteSuccess implements ManageVehicleResult {
            private static int ColorUtils = 1;
            public static final DeleteSuccess INSTANCE = new DeleteSuccess();
            private static int IsEnabledMessage;

            private DeleteSuccess() {
            }

            static {
                int i = ColorUtils + 43;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult$DeleteFailure;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/VehicleDebitsResult$ManageVehicleResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class DeleteFailure implements ManageVehicleResult {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            public static final DeleteFailure INSTANCE = new DeleteFailure();

            private DeleteFailure() {
            }

            static {
                int i = ColorUtilsCompanion + 71;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 21 / 0;
                }
            }
        }
    }
}
