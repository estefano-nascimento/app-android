package br.com.xpinc.mobile.commons.flutter.configuration;

import br.com.xpinc.mobile.commons.flutter.configuration.exception.FlutterInitialRouteNotSpecifiedException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/configuration/FlutterEngineConfigurationsManagerImpl;", "Lbr/com/xpinc/mobile/commons/flutter/configuration/FlutterEngineConfigurationsManager;", "<init>", "()V", "", "engineId", "", "setEngineId", "(Ljava/lang/String;)V", "getEngineId", "()Ljava/lang/String;", "initialRoute", "setInitialRoute", "getInitialRoute", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterEngineConfigurationsManagerImpl implements FlutterEngineConfigurationsManager {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DEFAULT_ENGINE_ID = "xpinc_flutter_engine_id";
    public static final String DEFAULT_NAVIGATION_ENGINE_ID = "default_navigation_engine_id";
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private String engineId = DEFAULT_ENGINE_ID;
    private String initialRoute;

    @Inject
    public FlutterEngineConfigurationsManagerImpl() {
    }

    @Override // br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManager
    public final String getInitialRoute() throws FlutterInitialRouteNotSpecifiedException {
        int i = 2 % 2;
        String str = this.initialRoute;
        if (str == null) {
            throw new FlutterInitialRouteNotSpecifiedException();
        }
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/configuration/FlutterEngineConfigurationsManagerImpl$Companion;", "", "<init>", "()V", "", "DEFAULT_ENGINE_ID", "Ljava/lang/String;", "DEFAULT_NAVIGATION_ENGINE_ID"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManager
    public final void setInitialRoute(String initialRoute) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(initialRoute, "");
        this.initialRoute = initialRoute;
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManager
    public final void setEngineId(String engineId) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(engineId, "");
        this.engineId = engineId;
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManager
    public final String getEngineId() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.engineId;
            int i4 = 83 / 0;
        } else {
            str = this.engineId;
        }
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 105;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
