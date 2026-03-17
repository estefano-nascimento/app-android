package br.com.xpinc.mobile.commons.configuration.data.service;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002"}, d2 = {"Lbr/com/xpinc/mobile/commons/configuration/data/service/ConfigurationService;", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ConfigurationService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.FlutterError;
    public static final String GET_CONFIGURATIONS = "xpinc-featuremanager/feature-manager/v1//brands/{brand}/platforms/{platform}?";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/configuration/data/service/ConfigurationService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        static final /* synthetic */ Companion FlutterError = new Companion();
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = IsEnabledMessageCompanion + 71;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
