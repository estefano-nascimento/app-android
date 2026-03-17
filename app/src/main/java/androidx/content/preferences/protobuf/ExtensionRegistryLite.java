package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.GeneratedMessageLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ExtensionRegistryLite {
    private static final Class<?> ColorUtils = IsEnabledMessageCompanion();
    static final ExtensionRegistryLite FlutterError = new ExtensionRegistryLite((byte) 0);
    private static boolean IsEnabledMessage = true;
    private static volatile ExtensionRegistryLite IsEnabledMessageCompanion;
    final Map<ObjectIntPair, GeneratedMessageLite.GeneratedExtension<?, ?>> ColorUtilsCompanion;

    private static Class<?> IsEnabledMessageCompanion() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static ExtensionRegistryLite IsEnabledMessage() {
        ExtensionRegistryLite extensionRegistryLiteColorUtils;
        ExtensionRegistryLite extensionRegistryLite = IsEnabledMessageCompanion;
        if (extensionRegistryLite != null) {
            return extensionRegistryLite;
        }
        synchronized (ExtensionRegistryLite.class) {
            extensionRegistryLiteColorUtils = IsEnabledMessageCompanion;
            if (extensionRegistryLiteColorUtils == null) {
                extensionRegistryLiteColorUtils = IsEnabledMessage ? ExtensionRegistryFactory.ColorUtils() : FlutterError;
                IsEnabledMessageCompanion = extensionRegistryLiteColorUtils;
            }
        }
        return extensionRegistryLiteColorUtils;
    }

    ExtensionRegistryLite() {
        this.ColorUtilsCompanion = new HashMap();
    }

    private ExtensionRegistryLite(byte b) {
        this.ColorUtilsCompanion = Collections.emptyMap();
    }

    static final class ObjectIntPair {
        private final Object ColorUtilsCompanion;
        private final int IsEnabledMessageCompanion;

        ObjectIntPair(Object obj, int i) {
            this.ColorUtilsCompanion = obj;
            this.IsEnabledMessageCompanion = i;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.ColorUtilsCompanion) * 65535) + this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ObjectIntPair)) {
                return false;
            }
            ObjectIntPair objectIntPair = (ObjectIntPair) obj;
            return this.ColorUtilsCompanion == objectIntPair.ColorUtilsCompanion && this.IsEnabledMessageCompanion == objectIntPair.IsEnabledMessageCompanion;
        }
    }
}
