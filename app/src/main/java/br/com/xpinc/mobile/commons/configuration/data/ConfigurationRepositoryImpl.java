package br.com.xpinc.mobile.commons.configuration.data;

import br.com.xpinc.mobile.commons.configuration.data.service.ConfigurationService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/configuration/data/ConfigurationRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/configuration/data/ConfigRepository;", "Lbr/com/xpinc/mobile/commons/configuration/data/service/ConfigurationService;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/configuration/data/service/ConfigurationService;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/configuration/data/service/ConfigurationService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConfigurationRepositoryImpl implements ConfigRepository {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ConfigurationService FlutterError;

    @Inject
    public ConfigurationRepositoryImpl(ConfigurationService configurationService) {
        Intrinsics.checkNotNullParameter(configurationService, "");
        this.FlutterError = configurationService;
    }
}
