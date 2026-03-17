package br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushPdfViewModel_Factory implements Factory<PushPdfViewModel> {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private final Provider<XPDynamicPushPdf> ColorUtils;
    private final Provider<PushPdfInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PushPdfViewModel pushPdfViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return pushPdfViewModelIsEnabledMessage;
    }

    private PushPdfViewModel_Factory(Provider<PushPdfInteractor> provider, Provider<XPDynamicPushPdf> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private PushPdfViewModel IsEnabledMessage() {
        int i = 2 % 2;
        PushPdfViewModel pushPdfViewModel = new PushPdfViewModel(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pushPdfViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PushPdfViewModel_Factory IsEnabledMessage(Provider<PushPdfInteractor> provider, Provider<XPDynamicPushPdf> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        PushPdfViewModel_Factory pushPdfViewModel_Factory = new PushPdfViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = FlutterError + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return pushPdfViewModel_Factory;
    }
}
