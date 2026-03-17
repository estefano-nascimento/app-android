package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
class GeneratedMessageInfoFactory implements MessageInfoFactory {
    private static final GeneratedMessageInfoFactory IsEnabledMessage = new GeneratedMessageInfoFactory();

    private GeneratedMessageInfoFactory() {
    }

    @Override // androidx.content.preferences.protobuf.MessageInfoFactory
    public final boolean ColorUtils(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // androidx.content.preferences.protobuf.MessageInfoFactory
    public final MessageInfo IsEnabledMessage(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            StringBuilder sb = new StringBuilder("Unsupported message type: ");
            sb.append(cls.getName());
            throw new IllegalArgumentException(sb.toString());
        }
        try {
            return (MessageInfo) GeneratedMessageLite.ColorUtils(cls.asSubclass(GeneratedMessageLite.class)).WakelockPlusApi();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("Unable to get message info for ");
            sb2.append(cls.getName());
            throw new RuntimeException(sb2.toString(), e);
        }
    }

    public static GeneratedMessageInfoFactory FlutterError() {
        return IsEnabledMessage;
    }
}
