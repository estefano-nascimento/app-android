package br.com.xp.signature.screen.presentation;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.signature.screen.data.ElectronicSignatureAnalytics;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ElectronicSignatureActivity_MembersInjector implements MembersInjector<ElectronicSignatureActivity> {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;
    private final Provider<ElectronicSignatureAnalytics> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;
    private final Provider<IAdobe> IsEnabledMessage;
    private final Provider<ElectronicSignaturePresenter> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((ElectronicSignatureActivity) obj);
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
    }

    private void ColorUtilsCompanion(ElectronicSignatureActivity electronicSignatureActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(electronicSignatureActivity, this.FlutterError.get());
        BaseActivity_MembersInjector.injectAdobe(electronicSignatureActivity, this.IsEnabledMessage.get());
        IsEnabledMessageCompanion(electronicSignatureActivity, this.IsEnabledMessageCompanion.get());
        FlutterError(electronicSignatureActivity, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 111;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
    }

    public static void IsEnabledMessageCompanion(ElectronicSignatureActivity electronicSignatureActivity, ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        electronicSignatureActivity.presenter = electronicSignaturePresenter;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        int i5 = ColorUtils + 53;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void FlutterError(ElectronicSignatureActivity electronicSignatureActivity, ElectronicSignatureAnalytics electronicSignatureAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        electronicSignatureActivity.analytics = electronicSignatureAnalytics;
        int i4 = ToggleMessage + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
