package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class OptionsBundle implements Config {
    protected static final Comparator<Config.Option<?>> ColorUtils;
    private static final OptionsBundle ColorUtilsCompanion;
    protected final TreeMap<Config.Option<?>, Map<Config.OptionPriority, Object>> FlutterError;

    static {
        Comparator<Config.Option<?>> comparator = new Comparator() { // from class: androidx.camera.core.impl.OptionsBundle$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Config.Option) obj).IsEnabledMessage().compareTo(((Config.Option) obj2).IsEnabledMessage());
            }
        };
        ColorUtils = comparator;
        ColorUtilsCompanion = new OptionsBundle(new TreeMap(comparator));
    }

    OptionsBundle(TreeMap<Config.Option<?>, Map<Config.OptionPriority, Object>> treeMap) {
        this.FlutterError = treeMap;
    }

    public static OptionsBundle ColorUtils(Config config) {
        if (OptionsBundle.class.equals(config.getClass())) {
            return (OptionsBundle) config;
        }
        TreeMap treeMap = new TreeMap(ColorUtils);
        for (Config.Option<?> option : config.Messages_gKt()) {
            Set<Config.OptionPriority> setIsEnabledMessageCompanion = config.IsEnabledMessageCompanion(option);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : setIsEnabledMessageCompanion) {
                arrayMap.put(optionPriority, config.IsEnabledMessage(option, optionPriority));
            }
            treeMap.put(option, arrayMap);
        }
        return new OptionsBundle(treeMap);
    }

    @Override // androidx.camera.core.impl.Config
    public final Set<Config.Option<?>> Messages_gKt() {
        return Collections.unmodifiableSet(this.FlutterError.keySet());
    }

    @Override // androidx.camera.core.impl.Config
    public final boolean ColorUtils(Config.Option<?> option) {
        return this.FlutterError.containsKey(option);
    }

    @Override // androidx.camera.core.impl.Config
    public final <ValueT> ValueT FlutterError(Config.Option<ValueT> option) {
        Map<Config.OptionPriority, Object> map = this.FlutterError.get(option);
        if (map == null) {
            StringBuilder sb = new StringBuilder("Option does not exist: ");
            sb.append(option);
            throw new IllegalArgumentException(sb.toString());
        }
        return (ValueT) map.get((Config.OptionPriority) Collections.min(map.keySet()));
    }

    @Override // androidx.camera.core.impl.Config
    public final <ValueT> ValueT IsEnabledMessageCompanion(Config.Option<ValueT> option, ValueT valuet) {
        try {
            return (ValueT) FlutterError(option);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @Override // androidx.camera.core.impl.Config
    public final <ValueT> ValueT IsEnabledMessage(Config.Option<ValueT> option, Config.OptionPriority optionPriority) {
        Map<Config.OptionPriority, Object> map = this.FlutterError.get(option);
        if (map == null) {
            StringBuilder sb = new StringBuilder("Option does not exist: ");
            sb.append(option);
            throw new IllegalArgumentException(sb.toString());
        }
        if (!map.containsKey(optionPriority)) {
            StringBuilder sb2 = new StringBuilder("Option does not exist: ");
            sb2.append(option);
            sb2.append(" with priority=");
            sb2.append(optionPriority);
            throw new IllegalArgumentException(sb2.toString());
        }
        return (ValueT) map.get(optionPriority);
    }

    @Override // androidx.camera.core.impl.Config
    public final Config.OptionPriority IsEnabledMessage(Config.Option<?> option) {
        Map<Config.OptionPriority, Object> map = this.FlutterError.get(option);
        if (map == null) {
            StringBuilder sb = new StringBuilder("Option does not exist: ");
            sb.append(option);
            throw new IllegalArgumentException(sb.toString());
        }
        return (Config.OptionPriority) Collections.min(map.keySet());
    }

    @Override // androidx.camera.core.impl.Config
    public final void IsEnabledMessageCompanion(String str, Config.OptionMatcher optionMatcher) {
        for (Map.Entry<Config.Option<?>, Map<Config.OptionPriority, Object>> entry : this.FlutterError.tailMap(Config.Option.IsEnabledMessageCompanion(str, Void.class)).entrySet()) {
            if (!entry.getKey().IsEnabledMessage().startsWith(str) || !optionMatcher.ColorUtils(entry.getKey())) {
                return;
            }
        }
    }

    @Override // androidx.camera.core.impl.Config
    public final Set<Config.OptionPriority> IsEnabledMessageCompanion(Config.Option<?> option) {
        Map<Config.OptionPriority, Object> map = this.FlutterError.get(option);
        if (map == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(map.keySet());
    }

    public static OptionsBundle FlutterError() {
        return ColorUtilsCompanion;
    }
}
