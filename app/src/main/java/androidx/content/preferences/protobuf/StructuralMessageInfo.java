package androidx.content.preferences.protobuf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class StructuralMessageInfo implements MessageInfo {
    final int[] ColorUtils;
    final ProtoSyntax ColorUtilsCompanion;
    private final boolean FlutterError;
    final MessageLite IsEnabledMessage;
    final FieldInfo[] IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {
        private int[] ColorUtils = null;
        private final List<FieldInfo> ColorUtilsCompanion = new ArrayList();
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public final boolean ColorUtilsCompanion() {
        return this.FlutterError;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public final ProtoSyntax IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public final MessageLite IsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
