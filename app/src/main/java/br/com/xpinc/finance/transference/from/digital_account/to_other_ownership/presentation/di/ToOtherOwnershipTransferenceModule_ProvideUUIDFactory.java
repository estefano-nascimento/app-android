package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class ToOtherOwnershipTransferenceModule_ProvideUUIDFactory implements Factory<UUID> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final ToOtherOwnershipTransferenceModule_ProvideUUIDFactory IsEnabledMessage = new ToOtherOwnershipTransferenceModule_ProvideUUIDFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UUID uuidIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return uuidIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 81;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static UUID IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UUID uuidFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return uuidFlutterError;
    }

    private static UUID FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (UUID) Preconditions.IsEnabledMessage(ToOtherOwnershipTransferenceModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        }
        throw null;
    }

    public static ToOtherOwnershipTransferenceModule_ProvideUUIDFactory ColorUtilsCompanion() {
        ToOtherOwnershipTransferenceModule_ProvideUUIDFactory toOtherOwnershipTransferenceModule_ProvideUUIDFactory;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            toOtherOwnershipTransferenceModule_ProvideUUIDFactory = IsEnabledMessage;
            int i4 = 30 / 0;
        } else {
            toOtherOwnershipTransferenceModule_ProvideUUIDFactory = IsEnabledMessage;
        }
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return toOtherOwnershipTransferenceModule_ProvideUUIDFactory;
    }
}
