package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class RawMessageInfo implements MessageInfo {
    final String ColorUtils;
    final MessageLite ColorUtilsCompanion;
    final int FlutterError;
    final Object[] IsEnabledMessageCompanion;

    RawMessageInfo(MessageLite messageLite, String str, Object[] objArr) {
        this.ColorUtilsCompanion = messageLite;
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.FlutterError = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.FlutterError = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2++;
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public final ProtoSyntax IsEnabledMessageCompanion() {
        return (this.FlutterError & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public final boolean ColorUtilsCompanion() {
        return (this.FlutterError & 2) == 2;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public final MessageLite IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}
