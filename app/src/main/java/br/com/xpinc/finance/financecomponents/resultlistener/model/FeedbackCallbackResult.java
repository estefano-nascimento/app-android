package br.com.xpinc.finance.financecomponents.resultlistener.model;

import br.com.xpinc.finance.financecomponents.resultlistener.ActivityResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/FeedbackCallbackResult;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResult;", "PrimaryButtonClick", "BackPressed", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/FeedbackCallbackResult$BackPressed;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/FeedbackCallbackResult$PrimaryButtonClick;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FeedbackCallbackResult extends ActivityResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/FeedbackCallbackResult$PrimaryButtonClick;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/FeedbackCallbackResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PrimaryButtonClick implements FeedbackCallbackResult {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final PrimaryButtonClick INSTANCE = new PrimaryButtonClick();

        private PrimaryButtonClick() {
        }

        static {
            int i = ColorUtils + 33;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/FeedbackCallbackResult$BackPressed;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/model/FeedbackCallbackResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BackPressed implements FeedbackCallbackResult {
        private static int ColorUtils = 1;
        public static final BackPressed INSTANCE = new BackPressed();
        private static int IsEnabledMessageCompanion;

        private BackPressed() {
        }

        static {
            int i = IsEnabledMessageCompanion + 81;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
