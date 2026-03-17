package br.com.xpinc.finance.financecomponents.allowlist.portability.di;

import br.com.xpinc.finance.financecomponents.allowlist.portability.IPortabilityFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.portability.PortabilityFeatureFlag;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/portability/di/PortabilityFeatureFlagModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/financecomponents/allowlist/portability/PortabilityFeatureFlag;", "p0", "Lbr/com/xpinc/finance/financecomponents/allowlist/portability/IPortabilityFeatureFlag;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/financecomponents/allowlist/portability/PortabilityFeatureFlag;)Lbr/com/xpinc/finance/financecomponents/allowlist/portability/IPortabilityFeatureFlag;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PortabilityFeatureFlagModule {
    @Binds
    public abstract IPortabilityFeatureFlag ColorUtilsCompanion(PortabilityFeatureFlag p0);
}
