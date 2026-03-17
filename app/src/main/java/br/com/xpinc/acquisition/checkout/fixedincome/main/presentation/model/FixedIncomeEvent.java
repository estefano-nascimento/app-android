package br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent;", "", "HideToolbar", "HideProgressbar", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent$HideProgressbar;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent$HideToolbar;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FixedIncomeEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent$HideToolbar;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HideToolbar implements FixedIncomeEvent {
        public static final HideToolbar INSTANCE = new HideToolbar();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private HideToolbar() {
        }

        static {
            int i = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent$HideProgressbar;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HideProgressbar implements FixedIncomeEvent {
        private static int ColorUtils = 1;
        public static final HideProgressbar INSTANCE = new HideProgressbar();
        private static int IsEnabledMessageCompanion;

        private HideProgressbar() {
        }

        static {
            int i = ColorUtils + 23;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
