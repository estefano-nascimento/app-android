package br.com.xpinc.financecomponenents.recycler.home.model.portability;

import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/PortabilitySectionAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V", "OnCheckCurrentPortabilityClicked", "Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/PortabilitySectionAction$OnCheckCurrentPortabilityClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PortabilitySectionAction implements IHomeAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/PortabilitySectionAction$OnCheckCurrentPortabilityClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/PortabilitySectionAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnCheckCurrentPortabilityClicked extends PortabilitySectionAction {
        private static int ColorUtilsCompanion = 1;
        public static final OnCheckCurrentPortabilityClicked INSTANCE = new OnCheckCurrentPortabilityClicked();
        private static int IsEnabledMessageCompanion;

        private OnCheckCurrentPortabilityClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private PortabilitySectionAction() {
    }

    public /* synthetic */ PortabilitySectionAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
