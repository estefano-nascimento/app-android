package io.flutter.embedding.engine.plugins.lifecycle;

import androidx.view.Lifecycle;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterLifecycleAdapter {
    public static Lifecycle getActivityLifecycle(ActivityPluginBinding activityPluginBinding) {
        return ((HiddenLifecycleReference) activityPluginBinding.getLifecycle()).getLifecycle();
    }
}
