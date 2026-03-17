package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class MapFieldSchemas {
    private static final MapFieldSchema FlutterError = ColorUtils();
    private static final MapFieldSchema ColorUtils = new MapFieldSchemaLite();

    MapFieldSchemas() {
    }

    private static MapFieldSchema ColorUtils() {
        try {
            return (MapFieldSchema) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static MapFieldSchema IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    static MapFieldSchema IsEnabledMessage() {
        return FlutterError;
    }
}
