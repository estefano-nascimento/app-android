package br.com.xpinc.stock.home.myadvisory.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState;", "", "<init>", "()V", "Idle", "InitWidget", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState$Idle;", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState$InitWidget;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState$Idle;", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Idle extends ScreenState {
        private static int ColorUtilsCompanion = 1;
        public static final Idle INSTANCE = new Idle();
        private static int IsEnabledMessage;

        private Idle() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 47;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 22 / 0;
            }
        }
    }

    private ScreenState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState$InitWidget;", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InitWidget extends ScreenState {
        private static int ColorUtils = 0;
        public static final InitWidget INSTANCE = new InitWidget();
        private static int IsEnabledMessage = 1;

        private InitWidget() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 61;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
