package androidx.camera.core.impl;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface Config {

    /* JADX INFO: loaded from: classes6.dex */
    public interface OptionMatcher {
        boolean ColorUtils(Option<?> option);
    }

    public enum OptionPriority {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    boolean ColorUtils(Option<?> option);

    <ValueT> ValueT FlutterError(Option<ValueT> option);

    OptionPriority IsEnabledMessage(Option<?> option);

    <ValueT> ValueT IsEnabledMessage(Option<ValueT> option, OptionPriority optionPriority);

    <ValueT> ValueT IsEnabledMessageCompanion(Option<ValueT> option, ValueT valuet);

    Set<OptionPriority> IsEnabledMessageCompanion(Option<?> option);

    void IsEnabledMessageCompanion(String str, OptionMatcher optionMatcher);

    Set<Option<?>> Messages_gKt();

    public static abstract class Option<T> {
        public abstract Class<T> ColorUtils();

        public abstract Object FlutterError();

        public abstract String IsEnabledMessage();

        Option() {
        }

        public static <T> Option<T> ColorUtilsCompanion(String str, Class<?> cls, Object obj) {
            return new AutoValue_Config_Option(str, cls, obj);
        }

        public static <T> Option<T> IsEnabledMessageCompanion(String str, Class<?> cls) {
            return new AutoValue_Config_Option(str, cls, null);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.Config$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean IsEnabledMessageCompanion(OptionPriority optionPriority, OptionPriority optionPriority2) {
            if (optionPriority == OptionPriority.ALWAYS_OVERRIDE && optionPriority2 == OptionPriority.ALWAYS_OVERRIDE) {
                return true;
            }
            return optionPriority == OptionPriority.REQUIRED && optionPriority2 == OptionPriority.REQUIRED;
        }

        public static Config IsEnabledMessageCompanion(Config config, Config config2) {
            MutableOptionsBundle mutableOptionsBundleColorUtils;
            if (config == null && config2 == null) {
                return OptionsBundle.FlutterError();
            }
            if (config2 != null) {
                mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtilsCompanion(config2);
            } else {
                mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtils();
            }
            if (config != null) {
                for (Option<?> option : config.Messages_gKt()) {
                    mutableOptionsBundleColorUtils.ColorUtilsCompanion(option, config.IsEnabledMessage(option), config.FlutterError(option));
                }
            }
            return OptionsBundle.ColorUtils(mutableOptionsBundleColorUtils);
        }
    }
}
