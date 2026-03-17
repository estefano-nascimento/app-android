package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.di;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.deeplink.ToOtherOwnershipTransferenceDeeplinkHandler;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/di/ToOtherOwnershipTransferenceModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "ColorUtils", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/deeplink/ToOtherOwnershipTransferenceDeeplinkHandler;", "p0", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/deeplink/ToOtherOwnershipTransferenceDeeplinkHandler;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ToOtherOwnershipTransferenceModuleBuilder {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract ToOtherOwnershipTransferenceActivity ColorUtils();

    @Binds
    @IntoSet
    public abstract XpFinanceDeepLink IsEnabledMessageCompanion(ToOtherOwnershipTransferenceDeeplinkHandler p0);
}
