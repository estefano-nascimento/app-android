package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class ExtensionSchemas {
    private static final ExtensionSchema<?> FlutterError = new ExtensionSchemaLite();
    private static final ExtensionSchema<?> IsEnabledMessageCompanion = IsEnabledMessage();

    ExtensionSchemas() {
    }

    private static ExtensionSchema<?> IsEnabledMessage() {
        try {
            return (ExtensionSchema) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static ExtensionSchema<?> ColorUtilsCompanion() {
        ExtensionSchema<?> extensionSchema = IsEnabledMessageCompanion;
        if (extensionSchema != null) {
            return extensionSchema;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static ExtensionSchema<?> IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
