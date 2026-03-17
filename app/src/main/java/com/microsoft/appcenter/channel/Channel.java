package com.microsoft.appcenter.channel;

import com.microsoft.appcenter.ingestion.models.Log;

/* JADX INFO: loaded from: classes10.dex */
public interface Channel {

    public interface GroupListener {
        void ColorUtils();

        void ColorUtilsCompanion();

        void IsEnabledMessage();
    }

    public interface Listener {
        void ColorUtilsCompanion(Log log);
    }

    void ColorUtils(String str);

    void ColorUtils(boolean z);

    void ColorUtilsCompanion(Listener listener);

    void ColorUtilsCompanion(Log log, String str);

    void ColorUtilsCompanion(String str, int i, long j, int i2, GroupListener groupListener);

    void FlutterError(String str);

    void IsEnabledMessage(String str);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Listener listener);
}
