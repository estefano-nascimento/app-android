package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class NewInstanceSchemas {
    private static final NewInstanceSchema ColorUtils = ColorUtilsCompanion();
    private static final NewInstanceSchema IsEnabledMessageCompanion = new NewInstanceSchemaLite();

    NewInstanceSchemas() {
    }

    private static NewInstanceSchema ColorUtilsCompanion() {
        try {
            return (NewInstanceSchema) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static NewInstanceSchema IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    static NewInstanceSchema FlutterError() {
        return ColorUtils;
    }
}
