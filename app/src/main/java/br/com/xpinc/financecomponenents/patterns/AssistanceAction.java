package br.com.xpinc.financecomponenents.patterns;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V", "OnNeedHelpClicked", "OnFeedbackClicked", "Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction$OnFeedbackClicked;", "Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction$OnNeedHelpClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AssistanceAction implements IHomeAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction$OnNeedHelpClicked;", "Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnNeedHelpClicked extends AssistanceAction {
        private static int ColorUtilsCompanion = 1;
        public static final OnNeedHelpClicked INSTANCE = new OnNeedHelpClicked();
        private static int IsEnabledMessageCompanion;

        private OnNeedHelpClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private AssistanceAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction$OnFeedbackClicked;", "Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnFeedbackClicked extends AssistanceAction {
        private static int FlutterError = 0;
        public static final OnFeedbackClicked INSTANCE = new OnFeedbackClicked();
        private static int IsEnabledMessageCompanion = 1;

        private OnFeedbackClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 119;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ AssistanceAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
