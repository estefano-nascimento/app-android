package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes2.dex */
final class NewInstanceSchemaLite implements NewInstanceSchema {
    NewInstanceSchemaLite() {
    }

    @Override // androidx.content.preferences.protobuf.NewInstanceSchema
    public final Object IsEnabledMessageCompanion(Object obj) {
        return ((GeneratedMessageLite) obj).IsEnabledMessageCompanion(GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }
}
