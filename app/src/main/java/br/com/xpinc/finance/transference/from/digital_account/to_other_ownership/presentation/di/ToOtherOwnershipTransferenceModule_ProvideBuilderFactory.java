package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class ToOtherOwnershipTransferenceModule_ProvideBuilderFactory implements Factory<IUsingXPAccountTransferenceBuilder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final ToOtherOwnershipTransferenceModule_ProvideBuilderFactory FlutterError = new ToOtherOwnershipTransferenceModule_ProvideBuilderFactory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilderIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iUsingXPAccountTransferenceBuilderIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 117;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static IUsingXPAccountTransferenceBuilder IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilderFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iUsingXPAccountTransferenceBuilderFlutterError;
        }
        throw null;
    }

    private static IUsingXPAccountTransferenceBuilder FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder = (IUsingXPAccountTransferenceBuilder) Preconditions.IsEnabledMessage(ToOtherOwnershipTransferenceModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iUsingXPAccountTransferenceBuilder;
        }
        throw null;
    }

    public static ToOtherOwnershipTransferenceModule_ProvideBuilderFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ToOtherOwnershipTransferenceModule_ProvideBuilderFactory toOtherOwnershipTransferenceModule_ProvideBuilderFactory = FlutterError;
        int i4 = i2 + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return toOtherOwnershipTransferenceModule_ProvideBuilderFactory;
    }
}
