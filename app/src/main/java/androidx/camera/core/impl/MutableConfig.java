package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;

/* JADX INFO: loaded from: classes2.dex */
public interface MutableConfig extends Config {
    <ValueT> void ColorUtilsCompanion(Config.Option<ValueT> option, Config.OptionPriority optionPriority, ValueT valuet);

    <ValueT> void FlutterError(Config.Option<ValueT> option, ValueT valuet);
}
