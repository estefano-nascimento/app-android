package com.microsoft.appcenter.persistence;

import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.json.LogSerializer;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Persistence implements Closeable {
    public LogSerializer ColorUtils;

    public abstract long ColorUtils(String str, Log log) throws PersistenceException;

    public abstract void ColorUtils();

    public abstract int ColorUtilsCompanion(String str);

    public abstract void FlutterError(String str);

    public abstract String IsEnabledMessageCompanion(String str, int i, List<Log> list);

    public abstract void IsEnabledMessageCompanion(String str, String str2);

    public static class PersistenceException extends Exception {
        public PersistenceException(String str, Throwable th) {
            super(str, th);
        }
    }
}
