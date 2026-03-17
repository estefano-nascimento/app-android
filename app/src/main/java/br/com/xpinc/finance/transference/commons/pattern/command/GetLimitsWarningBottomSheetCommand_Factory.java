package br.com.xpinc.finance.transference.commons.pattern.command;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class GetLimitsWarningBottomSheetCommand_Factory implements Factory<GetLimitsWarningBottomSheetCommand> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        GetLimitsWarningBottomSheetCommand getLimitsWarningBottomSheetCommandIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return getLimitsWarningBottomSheetCommandIsEnabledMessage;
        }
        throw null;
    }

    private GetLimitsWarningBottomSheetCommand_Factory(Provider<Resources> provider) {
        this.FlutterError = provider;
    }

    private GetLimitsWarningBottomSheetCommand IsEnabledMessage() {
        int i = 2 % 2;
        GetLimitsWarningBottomSheetCommand getLimitsWarningBottomSheetCommand = new GetLimitsWarningBottomSheetCommand(this.FlutterError.get());
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return getLimitsWarningBottomSheetCommand;
    }

    public static GetLimitsWarningBottomSheetCommand_Factory FlutterError(Provider<Resources> provider) {
        int i = 2 % 2;
        GetLimitsWarningBottomSheetCommand_Factory getLimitsWarningBottomSheetCommand_Factory = new GetLimitsWarningBottomSheetCommand_Factory(provider);
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return getLimitsWarningBottomSheetCommand_Factory;
    }
}
