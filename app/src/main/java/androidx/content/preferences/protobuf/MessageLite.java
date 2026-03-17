package androidx.content.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface MessageLite extends MessageLiteOrBuilder {

    public interface Builder extends MessageLiteOrBuilder, Cloneable {
        MessageLite ColorUtils();

        MessageLite FlutterError();

        Builder IsEnabledMessage(MessageLite messageLite);

        Builder IsEnabledMessageCompanion(byte[] bArr) throws InvalidProtocolBufferException;
    }

    void ColorUtils(CodedOutputStream codedOutputStream) throws IOException;

    Builder ICustomTabsCallbackStub();

    ByteString Messages_gKt();

    Parser<? extends MessageLite> WakelockPlusApiCodec();

    int WakelockPlusApiCompanionExternalSyntheticLambda0();

    Builder _CREATION();
}
