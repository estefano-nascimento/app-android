package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;

/* JADX INFO: loaded from: classes6.dex */
public enum NullValue implements Internal.EnumLite {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    private static final Internal.EnumLiteMap<NullValue> IsEnabledMessage = new Internal.EnumLiteMap<NullValue>() { // from class: androidx.datastore.preferences.protobuf.NullValue.1
        @Override // androidx.datastore.preferences.protobuf.Internal.EnumLiteMap
        public final /* synthetic */ Internal.EnumLite IsEnabledMessageCompanion(int i) {
            return NullValue.IsEnabledMessage(i);
        }
    };
    private final int ColorUtilsCompanion;

    @Override // androidx.datastore.preferences.protobuf.Internal.EnumLite
    public final int FlutterError() {
        if (this != UNRECOGNIZED) {
            return this.ColorUtilsCompanion;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    static final class NullValueVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier ColorUtils = new NullValueVerifier();

        private NullValueVerifier() {
        }

        @Override // androidx.datastore.preferences.protobuf.Internal.EnumVerifier
        public final boolean ColorUtilsCompanion(int i) {
            return NullValue.IsEnabledMessage(i) != null;
        }
    }

    NullValue(int i) {
        this.ColorUtilsCompanion = i;
    }

    public static NullValue IsEnabledMessage(int i) {
        if (i != 0) {
            return null;
        }
        return NULL_VALUE;
    }
}
