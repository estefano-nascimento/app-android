package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di.ToOtherOwnershipTransferenceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public final class ToOtherOwnershipTransferenceModule_Companion_ProvideUUIDFactory implements Factory<UUID> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ToOtherOwnershipTransferenceModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UUID uuidColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return uuidColorUtils;
        }
        throw null;
    }

    private UUID ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UUID uuidIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return uuidIsEnabledMessageCompanion;
    }

    private static UUID IsEnabledMessageCompanion(ToOtherOwnershipTransferenceModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        UUID uuid = (UUID) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return uuid;
    }
}
