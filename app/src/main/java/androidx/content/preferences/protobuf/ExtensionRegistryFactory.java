package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class ExtensionRegistryFactory {
    static final Class<?> ColorUtilsCompanion = IsEnabledMessage();

    ExtensionRegistryFactory() {
    }

    private static Class<?> IsEnabledMessage() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static ExtensionRegistryLite ColorUtils() {
        Class<?> cls = ColorUtilsCompanion;
        if (cls != null) {
            try {
                return (ExtensionRegistryLite) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
            }
        }
        return ExtensionRegistryLite.FlutterError;
    }
}
