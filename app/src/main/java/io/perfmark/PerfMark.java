package io.perfmark;

/* JADX INFO: loaded from: classes5.dex */
public final class PerfMark {
    private static final Impl IsEnabledMessageCompanion;

    public static void FlutterError() {
    }

    public static void IsEnabledMessage() {
    }

    public static void IsEnabledMessageCompanion() {
    }

    public static void Messages_gKt() {
    }

    public static void ToggleMessageCompanion() {
    }

    public static void WakelockPlusApi() {
    }

    public static void WakelockPlusApiCodec() {
    }

    public static void WakelockPlusApiCompanion() {
    }

    public static Tag ColorUtilsCompanion() {
        return Impl.IsEnabledMessage();
    }

    public static Tag ColorUtils() {
        return Impl.IsEnabledMessage();
    }

    public static Link ToggleMessage() {
        return Impl.ColorUtils();
    }

    static {
        Class<?> cls;
        Impl impl;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            th = null;
        } catch (Throwable th) {
            th = th;
            cls = null;
        }
        if (cls != null) {
            try {
                impl = (Impl) cls.asSubclass(Impl.class).getConstructor(Tag.class).newInstance(Impl.FlutterError);
            } catch (Throwable th2) {
                th = th2;
                impl = null;
            }
        } else {
            impl = null;
        }
        if (impl != null) {
            IsEnabledMessageCompanion = impl;
        } else {
            IsEnabledMessageCompanion = new Impl(Impl.FlutterError);
        }
        if (th != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, PerfMark.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", th);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private PerfMark() {
    }
}
