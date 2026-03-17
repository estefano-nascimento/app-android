package androidx.camera.core.internal;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ReadableConfig;

/* JADX INFO: loaded from: classes2.dex */
public interface TargetConfig<T> extends ReadableConfig {
    public static final Config.Option<String> _BOUNDARY = Config.Option.IsEnabledMessageCompanion("camerax.core.target.name", String.class);
    public static final Config.Option<Class<?>> ICustomTabsCallback = Config.Option.IsEnabledMessageCompanion("camerax.core.target.class", Class.class);

    public interface Builder<T, B> {
    }

    String ColorUtilsCompanion(String str);

    /* JADX INFO: renamed from: androidx.camera.core.internal.TargetConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static String IsEnabledMessageCompanion(TargetConfig targetConfig, String str) {
            return (String) targetConfig.IsEnabledMessageCompanion(TargetConfig._BOUNDARY, str);
        }
    }
}
