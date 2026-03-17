package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;

/* JADX INFO: loaded from: classes6.dex */
public enum Syntax implements Internal.EnumLite {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);

    private static final Internal.EnumLiteMap<Syntax> IsEnabledMessageCompanion = new Internal.EnumLiteMap<Syntax>() { // from class: androidx.datastore.preferences.protobuf.Syntax.1
        @Override // androidx.datastore.preferences.protobuf.Internal.EnumLiteMap
        public final /* synthetic */ Internal.EnumLite IsEnabledMessageCompanion(int i) {
            return Syntax.IsEnabledMessage(i);
        }
    };
    private final int ToggleMessage;

    @Override // androidx.datastore.preferences.protobuf.Internal.EnumLite
    public final int FlutterError() {
        if (this != UNRECOGNIZED) {
            return this.ToggleMessage;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    static final class SyntaxVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier ColorUtils = new SyntaxVerifier();

        private SyntaxVerifier() {
        }

        @Override // androidx.datastore.preferences.protobuf.Internal.EnumVerifier
        public final boolean ColorUtilsCompanion(int i) {
            return Syntax.IsEnabledMessage(i) != null;
        }
    }

    Syntax(int i) {
        this.ToggleMessage = i;
    }

    public static Syntax IsEnabledMessage(int i) {
        if (i == 0) {
            return SYNTAX_PROTO2;
        }
        if (i != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }
}
