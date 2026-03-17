package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class ManifestSchemaFactory implements SchemaFactory {
    private static final MessageInfoFactory IsEnabledMessage = new MessageInfoFactory() { // from class: androidx.datastore.preferences.protobuf.ManifestSchemaFactory.1
        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public final boolean ColorUtils(Class<?> cls) {
            return false;
        }

        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public final MessageInfo IsEnabledMessage(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    };
    private final MessageInfoFactory IsEnabledMessageCompanion;

    private ManifestSchemaFactory(MessageInfoFactory messageInfoFactory) {
        this.IsEnabledMessageCompanion = (MessageInfoFactory) Internal.FlutterError(messageInfoFactory, "messageInfoFactory");
    }

    @Override // androidx.content.preferences.protobuf.SchemaFactory
    public final <T> Schema<T> IsEnabledMessage(Class<T> cls) {
        SchemaUtil.IsEnabledMessage((Class<?>) cls);
        MessageInfo messageInfoIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(cls);
        if (messageInfoIsEnabledMessage.ColorUtilsCompanion()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                return MessageSetSchema.IsEnabledMessage(SchemaUtil.ColorUtilsCompanion(), ExtensionSchemas.IsEnabledMessageCompanion(), messageInfoIsEnabledMessage.IsEnabledMessage());
            }
            return MessageSetSchema.IsEnabledMessage(SchemaUtil.FlutterError(), ExtensionSchemas.ColorUtilsCompanion(), messageInfoIsEnabledMessage.IsEnabledMessage());
        }
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            if (messageInfoIsEnabledMessage.IsEnabledMessageCompanion() == ProtoSyntax.PROTO2) {
                return MessageSchema.ColorUtils(messageInfoIsEnabledMessage, NewInstanceSchemas.IsEnabledMessage(), ListFieldSchema.FlutterError(), SchemaUtil.ColorUtilsCompanion(), ExtensionSchemas.IsEnabledMessageCompanion(), MapFieldSchemas.IsEnabledMessageCompanion());
            }
            return MessageSchema.ColorUtils(messageInfoIsEnabledMessage, NewInstanceSchemas.IsEnabledMessage(), ListFieldSchema.FlutterError(), SchemaUtil.ColorUtilsCompanion(), null, MapFieldSchemas.IsEnabledMessageCompanion());
        }
        if (messageInfoIsEnabledMessage.IsEnabledMessageCompanion() == ProtoSyntax.PROTO2) {
            return MessageSchema.ColorUtils(messageInfoIsEnabledMessage, NewInstanceSchemas.FlutterError(), ListFieldSchema.IsEnabledMessage(), SchemaUtil.FlutterError(), ExtensionSchemas.ColorUtilsCompanion(), MapFieldSchemas.IsEnabledMessage());
        }
        return MessageSchema.ColorUtils(messageInfoIsEnabledMessage, NewInstanceSchemas.FlutterError(), ListFieldSchema.IsEnabledMessage(), SchemaUtil.ColorUtils(), null, MapFieldSchemas.IsEnabledMessage());
    }

    static class CompositeMessageInfoFactory implements MessageInfoFactory {
        private MessageInfoFactory[] ColorUtilsCompanion;

        CompositeMessageInfoFactory(MessageInfoFactory... messageInfoFactoryArr) {
            this.ColorUtilsCompanion = messageInfoFactoryArr;
        }

        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public final boolean ColorUtils(Class<?> cls) {
            for (MessageInfoFactory messageInfoFactory : this.ColorUtilsCompanion) {
                if (messageInfoFactory.ColorUtils(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public final MessageInfo IsEnabledMessage(Class<?> cls) {
            for (MessageInfoFactory messageInfoFactory : this.ColorUtilsCompanion) {
                if (messageInfoFactory.ColorUtils(cls)) {
                    return messageInfoFactory.IsEnabledMessage(cls);
                }
            }
            StringBuilder sb = new StringBuilder("No factory is available for message type: ");
            sb.append(cls.getName());
            throw new UnsupportedOperationException(sb.toString());
        }
    }

    private static MessageInfoFactory IsEnabledMessageCompanion() {
        try {
            return (MessageInfoFactory) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return IsEnabledMessage;
        }
    }

    public ManifestSchemaFactory() {
        this(new CompositeMessageInfoFactory(GeneratedMessageInfoFactory.FlutterError(), IsEnabledMessageCompanion()));
    }
}
