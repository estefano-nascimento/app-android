package br.com.xpinc.financecomponenents.patterns;

import br.com.xpinc.mobile.commons.session.eye.data.EyeControlPrefs;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class EyeToggleCommand_Factory implements Factory<EyeToggleCommand> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<EyeControlPrefs> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private EyeToggleCommand_Factory(Provider<EyeControlPrefs> provider) {
        this.ColorUtils = provider;
    }

    private EyeToggleCommand ColorUtilsCompanion() {
        int i = 2 % 2;
        EyeToggleCommand eyeToggleCommand = new EyeToggleCommand(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return eyeToggleCommand;
        }
        throw null;
    }

    public static EyeToggleCommand_Factory ColorUtilsCompanion(Provider<EyeControlPrefs> provider) {
        int i = 2 % 2;
        EyeToggleCommand_Factory eyeToggleCommand_Factory = new EyeToggleCommand_Factory(provider);
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return eyeToggleCommand_Factory;
    }
}
