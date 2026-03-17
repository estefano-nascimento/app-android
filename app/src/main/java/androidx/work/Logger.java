package androidx.work;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Logger {
    private static final int ColorUtilsCompanion = 20;
    private static Logger IsEnabledMessageCompanion;

    public static void IsEnabledMessageCompanion(Logger logger) {
        synchronized (Logger.class) {
            IsEnabledMessageCompanion = logger;
        }
    }

    public static String ColorUtilsCompanion(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i = ColorUtilsCompanion;
        if (length >= i) {
            sb.append(str.substring(0, i));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public static Logger FlutterError() {
        Logger logger;
        synchronized (Logger.class) {
            if (IsEnabledMessageCompanion == null) {
                IsEnabledMessageCompanion = new LogcatLogger(3);
            }
            logger = IsEnabledMessageCompanion;
        }
        return logger;
    }

    public static class LogcatLogger extends Logger {
        private int IsEnabledMessageCompanion;

        public LogcatLogger(int i) {
            this.IsEnabledMessageCompanion = i;
        }
    }
}
