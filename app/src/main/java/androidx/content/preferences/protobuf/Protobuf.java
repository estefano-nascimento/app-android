package androidx.content.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
final class Protobuf {
    private static final Protobuf IsEnabledMessage = new Protobuf();
    private final ConcurrentMap<Class<?>, Schema<?>> ColorUtils = new ConcurrentHashMap();
    private final SchemaFactory FlutterError = new ManifestSchemaFactory();

    public final <T> Schema<T> IsEnabledMessageCompanion(Class<T> cls) {
        Internal.FlutterError(cls, "messageType");
        Schema<T> schema = (Schema) this.ColorUtils.get(cls);
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaIsEnabledMessage = this.FlutterError.IsEnabledMessage(cls);
        Internal.FlutterError(cls, "messageType");
        Internal.FlutterError(schemaIsEnabledMessage, "schema");
        Schema<T> schema2 = (Schema) this.ColorUtils.putIfAbsent(cls, schemaIsEnabledMessage);
        return schema2 != null ? schema2 : schemaIsEnabledMessage;
    }

    private Protobuf() {
    }

    public static Protobuf ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
