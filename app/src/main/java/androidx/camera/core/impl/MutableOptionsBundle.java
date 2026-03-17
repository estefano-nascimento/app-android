package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class MutableOptionsBundle extends OptionsBundle implements MutableConfig {
    private static final Config.OptionPriority IsEnabledMessageCompanion = Config.OptionPriority.OPTIONAL;

    private MutableOptionsBundle(TreeMap<Config.Option<?>, Map<Config.OptionPriority, Object>> treeMap) {
        super(treeMap);
    }

    public static MutableOptionsBundle ColorUtils() {
        return new MutableOptionsBundle(new TreeMap(ColorUtils));
    }

    public static MutableOptionsBundle ColorUtilsCompanion(Config config) {
        TreeMap treeMap = new TreeMap(ColorUtils);
        for (Config.Option<?> option : config.Messages_gKt()) {
            Set<Config.OptionPriority> setIsEnabledMessageCompanion = config.IsEnabledMessageCompanion(option);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : setIsEnabledMessageCompanion) {
                arrayMap.put(optionPriority, config.IsEnabledMessage(option, optionPriority));
            }
            treeMap.put(option, arrayMap);
        }
        return new MutableOptionsBundle(treeMap);
    }

    public final <ValueT> ValueT ColorUtilsCompanion(Config.Option<ValueT> option) {
        return (ValueT) this.FlutterError.remove(option);
    }

    @Override // androidx.camera.core.impl.MutableConfig
    public final <ValueT> void FlutterError(Config.Option<ValueT> option, ValueT valuet) {
        ColorUtilsCompanion(option, IsEnabledMessageCompanion, valuet);
    }

    @Override // androidx.camera.core.impl.MutableConfig
    public final <ValueT> void ColorUtilsCompanion(Config.Option<ValueT> option, Config.OptionPriority optionPriority, ValueT valuet) {
        Map<Config.OptionPriority, Object> map = this.FlutterError.get(option);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.FlutterError.put(option, arrayMap);
            arrayMap.put(optionPriority, valuet);
            return;
        }
        Config.OptionPriority optionPriority2 = (Config.OptionPriority) Collections.min(map.keySet());
        if (!map.get(optionPriority2).equals(valuet) && Config.CC.IsEnabledMessageCompanion(optionPriority2, optionPriority)) {
            StringBuilder sb = new StringBuilder("Option values conflicts: ");
            sb.append(option.IsEnabledMessage());
            sb.append(", existing value (");
            sb.append(optionPriority2);
            sb.append(")=");
            sb.append(map.get(optionPriority2));
            sb.append(", conflicting (");
            sb.append(optionPriority);
            sb.append(")=");
            sb.append(valuet);
            throw new IllegalArgumentException(sb.toString());
        }
        map.put(optionPriority, valuet);
    }
}
