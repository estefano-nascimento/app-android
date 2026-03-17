package br.com.xp.signature.screen.presentation;

import br.com.xp.signature.screen.domain.ElectronicSignatureContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ElectronicSignaturePresenter_Factory implements Factory<ElectronicSignaturePresenter> {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private final Provider<ElectronicSignatureContract.IInteractor> ColorUtils;
    private final Provider<ElectronicSignatureContract.IView> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ElectronicSignaturePresenter electronicSignaturePresenterColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = Messages_gKt + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return electronicSignaturePresenterColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private ElectronicSignaturePresenter ColorUtilsCompanion() {
        int i = 2 % 2;
        ElectronicSignaturePresenter electronicSignaturePresenter = new ElectronicSignaturePresenter(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return electronicSignaturePresenter;
    }
}
