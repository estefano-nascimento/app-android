package com.dynatrace.android.agent.context;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;

/* JADX INFO: loaded from: classes9.dex */
public class BindingContext implements FlutterContext {
    private final FlutterPlugin.FlutterPluginBinding binding;

    public BindingContext(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.binding = flutterPluginBinding;
    }

    @Override // com.dynatrace.android.agent.context.FlutterContext
    public Context getContext() {
        return this.binding.getApplicationContext();
    }
}
