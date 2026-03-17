package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes.dex */
public final class ConfigurationFactory {
    public static Configuration getConfiguration() {
        return ConfigurationPreset.generateImproperConfiguration();
    }
}
