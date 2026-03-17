package org.slf4j;

/* JADX INFO: loaded from: classes5.dex */
public interface Logger {
    void ColorUtils(String str);

    void ColorUtils(String str, Object obj);

    void ColorUtils(String str, Object obj, Object obj2);

    void ColorUtils(String str, Throwable th);

    void ColorUtilsCompanion(String str);

    void ColorUtilsCompanion(String str, Object obj);

    void ColorUtilsCompanion(String str, Object... objArr);

    void FlutterError(String str);

    void FlutterError(String str, Object obj);

    void IsEnabledMessage(String str);

    void IsEnabledMessage(String str, Object obj);

    void IsEnabledMessage(String str, Object obj, Object obj2);

    void IsEnabledMessage(String str, Object... objArr);

    String IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(String str, Object obj);

    void IsEnabledMessageCompanion(String str, Object obj, Object obj2);

    void IsEnabledMessageCompanion(String str, Throwable th);
}
