package com.dynatrace.android.agent.context;

import android.content.Context;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes9.dex */
public class RegistrarContext implements FlutterContext {
    private final PluginRegistry.Registrar registrar;

    public RegistrarContext(PluginRegistry.Registrar registrar) {
        this.registrar = registrar;
    }

    @Override // com.dynatrace.android.agent.context.FlutterContext
    public Context getContext() {
        return this.registrar.activeContext();
    }
}
