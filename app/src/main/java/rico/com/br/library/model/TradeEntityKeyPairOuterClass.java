package rico.com.br.library.model;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import rico.com.br.library.model.TradeEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class TradeEntityKeyPairOuterClass {

    public interface TradeEntityKeyPairOrBuilder extends MessageLiteOrBuilder {
    }

    private TradeEntityKeyPairOuterClass() {
    }

    public static final class TradeEntityKeyPair extends GeneratedMessageLite<TradeEntityKeyPair, Builder> implements TradeEntityKeyPairOrBuilder {
        private static final TradeEntityKeyPair DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<TradeEntityKeyPair> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private String key_ = "";
        private TradeEntityOuterClass.TradeEntity value_;

        private TradeEntityKeyPair() {
        }

        public final ByteString getKeyBytes() {
            return ByteString.copyFromUtf8(this.key_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKey(String str) {
            this.key_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKey() {
            this.key_ = getDefaultInstance().getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKeyBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.key_ = byteString.toStringUtf8();
        }

        public final TradeEntityOuterClass.TradeEntity getValue() {
            TradeEntityOuterClass.TradeEntity tradeEntity = this.value_;
            return tradeEntity == null ? TradeEntityOuterClass.TradeEntity.getDefaultInstance() : tradeEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(TradeEntityOuterClass.TradeEntity tradeEntity) {
            this.value_ = tradeEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeValue(TradeEntityOuterClass.TradeEntity tradeEntity) {
            TradeEntityOuterClass.TradeEntity tradeEntity2 = this.value_;
            if (tradeEntity2 == null || tradeEntity2 == TradeEntityOuterClass.TradeEntity.getDefaultInstance()) {
                this.value_ = tradeEntity;
            } else {
                this.value_ = TradeEntityOuterClass.TradeEntity.newBuilder(this.value_).mergeFrom(tradeEntity).buildPartial();
            }
        }

        public static TradeEntityKeyPair parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static TradeEntityKeyPair parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static TradeEntityKeyPair parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TradeEntityKeyPair parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static TradeEntityKeyPair parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TradeEntityKeyPair parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static TradeEntityKeyPair parseFrom(InputStream inputStream) throws IOException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradeEntityKeyPair parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradeEntityKeyPair parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TradeEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradeEntityKeyPair parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradeEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradeEntityKeyPair parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static TradeEntityKeyPair parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradeEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(TradeEntityKeyPair tradeEntityKeyPair) {
            return DEFAULT_INSTANCE.createBuilder(tradeEntityKeyPair);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<TradeEntityKeyPair, Builder> implements TradeEntityKeyPairOrBuilder {
            private Builder() {
                super(TradeEntityKeyPair.DEFAULT_INSTANCE);
            }

            /* synthetic */ Builder(byte b) {
                this();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            byte b = 0;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new TradeEntityKeyPair();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"key_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TradeEntityKeyPair> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (TradeEntityKeyPair.class) {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            TradeEntityKeyPair tradeEntityKeyPair = new TradeEntityKeyPair();
            DEFAULT_INSTANCE = tradeEntityKeyPair;
            GeneratedMessageLite.registerDefaultInstance(TradeEntityKeyPair.class, tradeEntityKeyPair);
        }

        public static Parser<TradeEntityKeyPair> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasValue() {
            return this.value_ != null;
        }

        public final String getKey() {
            return this.key_;
        }

        public static TradeEntityKeyPair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.TradeEntityKeyPairOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
