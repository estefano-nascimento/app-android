package br.com.xpinc.finance.transference.commons.pattern.command;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class GetDuplicityWarningBottomSheetCommand_Factory implements Factory<GetDuplicityWarningBottomSheetCommand> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Resources> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GetDuplicityWarningBottomSheetCommand getDuplicityWarningBottomSheetCommandIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        return getDuplicityWarningBottomSheetCommandIsEnabledMessage;
    }

    private GetDuplicityWarningBottomSheetCommand_Factory(Provider<Resources> provider) {
        this.IsEnabledMessage = provider;
    }

    private GetDuplicityWarningBottomSheetCommand IsEnabledMessage() {
        int i = 2 % 2;
        GetDuplicityWarningBottomSheetCommand getDuplicityWarningBottomSheetCommand = new GetDuplicityWarningBottomSheetCommand(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return getDuplicityWarningBottomSheetCommand;
    }

    public static GetDuplicityWarningBottomSheetCommand_Factory IsEnabledMessageCompanion(Provider<Resources> provider) {
        int i = 2 % 2;
        GetDuplicityWarningBottomSheetCommand_Factory getDuplicityWarningBottomSheetCommand_Factory = new GetDuplicityWarningBottomSheetCommand_Factory(provider);
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return getDuplicityWarningBottomSheetCommand_Factory;
        }
        throw null;
    }
}
