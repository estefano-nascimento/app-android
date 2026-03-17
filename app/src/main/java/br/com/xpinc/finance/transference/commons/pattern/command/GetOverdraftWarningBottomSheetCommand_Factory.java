package br.com.xpinc.finance.transference.commons.pattern.command;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class GetOverdraftWarningBottomSheetCommand_Factory implements Factory<GetOverdraftWarningBottomSheetCommand> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Resources> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        GetOverdraftWarningBottomSheetCommand getOverdraftWarningBottomSheetCommandFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            getOverdraftWarningBottomSheetCommandFlutterError = FlutterError();
            int i3 = 63 / 0;
        } else {
            getOverdraftWarningBottomSheetCommandFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return getOverdraftWarningBottomSheetCommandFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private GetOverdraftWarningBottomSheetCommand_Factory(Provider<Resources> provider) {
        this.ColorUtils = provider;
    }

    private GetOverdraftWarningBottomSheetCommand FlutterError() {
        int i = 2 % 2;
        GetOverdraftWarningBottomSheetCommand getOverdraftWarningBottomSheetCommand = new GetOverdraftWarningBottomSheetCommand(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return getOverdraftWarningBottomSheetCommand;
        }
        throw null;
    }

    public static GetOverdraftWarningBottomSheetCommand_Factory ColorUtilsCompanion(Provider<Resources> provider) {
        int i = 2 % 2;
        GetOverdraftWarningBottomSheetCommand_Factory getOverdraftWarningBottomSheetCommand_Factory = new GetOverdraftWarningBottomSheetCommand_Factory(provider);
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return getOverdraftWarningBottomSheetCommand_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
