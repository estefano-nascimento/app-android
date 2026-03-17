package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class DataSourceException extends IOException {
    public final int IsEnabledMessageCompanion;

    public static boolean IsEnabledMessageCompanion(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).IsEnabledMessageCompanion == 2008) {
                return true;
            }
        }
        return false;
    }

    public DataSourceException(int i) {
        this.IsEnabledMessageCompanion = i;
    }

    public DataSourceException(Throwable th, int i) {
        super(th);
        this.IsEnabledMessageCompanion = i;
    }

    public DataSourceException(String str, int i) {
        super(str);
        this.IsEnabledMessageCompanion = i;
    }

    public DataSourceException(String str, Throwable th, int i) {
        super(str, th);
        this.IsEnabledMessageCompanion = i;
    }
}
