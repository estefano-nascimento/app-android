package com.microsoft.appcenter;

import android.app.Application;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.ingestion.models.json.LogFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface AppCenterService extends Application.ActivityLifecycleCallbacks {
    void ColorUtilsCompanion(Channel channel);

    boolean FlutterError();

    Map<String, LogFactory> IsEnabledMessage();

    void IsEnabledMessage(boolean z);

    String ToggleMessageCompanion();
}
