package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.MessageLite;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {
    private static final ExtensionRegistryLite IsEnabledMessage = ExtensionRegistryLite.IsEnabledMessage();

    private MessageType ColorUtils(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamFlutterError = byteString.FlutterError();
        MessageType messagetypeColorUtilsCompanion = ColorUtilsCompanion(codedInputStreamFlutterError, extensionRegistryLite);
        try {
            codedInputStreamFlutterError.IsEnabledMessage(0);
            return messagetypeColorUtilsCompanion;
        } catch (InvalidProtocolBufferException e) {
            e.ColorUtilsCompanion = messagetypeColorUtilsCompanion;
            throw e;
        }
    }

    @Override // androidx.content.preferences.protobuf.Parser
    public final /* synthetic */ Object IsEnabledMessage(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        UninitializedMessageException uninitializedMessageException;
        MessageLite messageLiteColorUtils = ColorUtils(byteString, extensionRegistryLite);
        if (messageLiteColorUtils == null || messageLiteColorUtils._BOUNDARY()) {
            return messageLiteColorUtils;
        }
        if (messageLiteColorUtils instanceof AbstractMessageLite) {
            uninitializedMessageException = ((AbstractMessageLite) messageLiteColorUtils).ToggleMessageCompanion();
        } else {
            uninitializedMessageException = new UninitializedMessageException();
        }
        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(uninitializedMessageException.getMessage());
        invalidProtocolBufferException.ColorUtilsCompanion = messageLiteColorUtils;
        throw invalidProtocolBufferException;
    }
}
