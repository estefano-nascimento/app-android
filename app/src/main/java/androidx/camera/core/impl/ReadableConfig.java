package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface ReadableConfig extends Config {
    Config ColorUtils();

    @Override // androidx.camera.core.impl.Config
    boolean ColorUtils(Config.Option<?> option);

    @Override // androidx.camera.core.impl.Config
    <ValueT> ValueT FlutterError(Config.Option<ValueT> option);

    @Override // androidx.camera.core.impl.Config
    Config.OptionPriority IsEnabledMessage(Config.Option<?> option);

    @Override // androidx.camera.core.impl.Config
    <ValueT> ValueT IsEnabledMessageCompanion(Config.Option<ValueT> option, ValueT valuet);

    @Override // androidx.camera.core.impl.Config
    Set<Config.Option<?>> Messages_gKt();

    /* JADX INFO: renamed from: androidx.camera.core.impl.ReadableConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean IsEnabledMessage(ReadableConfig readableConfig, Config.Option option) {
            return readableConfig.ColorUtils().ColorUtils(option);
        }

        public static Object ColorUtilsCompanion(ReadableConfig readableConfig, Config.Option option) {
            return readableConfig.ColorUtils().FlutterError(option);
        }

        public static Object ColorUtilsCompanion(ReadableConfig readableConfig, Config.Option option, Object obj) {
            return readableConfig.ColorUtils().IsEnabledMessageCompanion((Config.Option<Object>) option, obj);
        }

        public static void FlutterError(ReadableConfig readableConfig, String str, Config.OptionMatcher optionMatcher) {
            readableConfig.ColorUtils().IsEnabledMessageCompanion(str, optionMatcher);
        }

        public static Set IsEnabledMessage(ReadableConfig readableConfig) {
            return readableConfig.ColorUtils().Messages_gKt();
        }

        public static Object ColorUtilsCompanion(ReadableConfig readableConfig, Config.Option option, Config.OptionPriority optionPriority) {
            return readableConfig.ColorUtils().IsEnabledMessage(option, optionPriority);
        }

        public static Config.OptionPriority ColorUtils(ReadableConfig readableConfig, Config.Option option) {
            return readableConfig.ColorUtils().IsEnabledMessage(option);
        }

        public static Set FlutterError(ReadableConfig readableConfig, Config.Option option) {
            return readableConfig.ColorUtils().IsEnabledMessageCompanion(option);
        }
    }
}
