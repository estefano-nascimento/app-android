package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public interface Parser<MessageType> {
    MessageType ColorUtilsCompanion(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException;

    MessageType IsEnabledMessage(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException;
}
