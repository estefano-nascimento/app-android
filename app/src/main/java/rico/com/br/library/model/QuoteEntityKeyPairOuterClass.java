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
import rico.com.br.library.model.QuoteEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class QuoteEntityKeyPairOuterClass {

    public interface QuoteEntityKeyPairOrBuilder extends MessageLiteOrBuilder {
    }

    private QuoteEntityKeyPairOuterClass() {
    }

    public static final class QuoteEntityKeyPair extends GeneratedMessageLite<QuoteEntityKeyPair, Builder> implements QuoteEntityKeyPairOrBuilder {
        private static final QuoteEntityKeyPair DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<QuoteEntityKeyPair> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private String key_ = "";
        private QuoteEntityOuterClass.QuoteEntity value_;

        private QuoteEntityKeyPair() {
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

        public final QuoteEntityOuterClass.QuoteEntity getValue() {
            QuoteEntityOuterClass.QuoteEntity quoteEntity = this.value_;
            return quoteEntity == null ? QuoteEntityOuterClass.QuoteEntity.getDefaultInstance() : quoteEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(QuoteEntityOuterClass.QuoteEntity quoteEntity) {
            this.value_ = quoteEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeValue(QuoteEntityOuterClass.QuoteEntity quoteEntity) {
            QuoteEntityOuterClass.QuoteEntity quoteEntity2 = this.value_;
            if (quoteEntity2 == null || quoteEntity2 == QuoteEntityOuterClass.QuoteEntity.getDefaultInstance()) {
                this.value_ = quoteEntity;
            } else {
                this.value_ = QuoteEntityOuterClass.QuoteEntity.newBuilder(this.value_).mergeFrom(quoteEntity).buildPartial();
            }
        }

        public static QuoteEntityKeyPair parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static QuoteEntityKeyPair parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static QuoteEntityKeyPair parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static QuoteEntityKeyPair parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static QuoteEntityKeyPair parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static QuoteEntityKeyPair parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static QuoteEntityKeyPair parseFrom(InputStream inputStream) throws IOException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuoteEntityKeyPair parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuoteEntityKeyPair parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (QuoteEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuoteEntityKeyPair parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuoteEntityKeyPair parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static QuoteEntityKeyPair parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(QuoteEntityKeyPair quoteEntityKeyPair) {
            return DEFAULT_INSTANCE.createBuilder(quoteEntityKeyPair);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<QuoteEntityKeyPair, Builder> implements QuoteEntityKeyPairOrBuilder {
            private Builder() {
                super(QuoteEntityKeyPair.DEFAULT_INSTANCE);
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
                    return new QuoteEntityKeyPair();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"key_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<QuoteEntityKeyPair> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (QuoteEntityKeyPair.class) {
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
            QuoteEntityKeyPair quoteEntityKeyPair = new QuoteEntityKeyPair();
            DEFAULT_INSTANCE = quoteEntityKeyPair;
            GeneratedMessageLite.registerDefaultInstance(QuoteEntityKeyPair.class, quoteEntityKeyPair);
        }

        public static Parser<QuoteEntityKeyPair> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasValue() {
            return this.value_ != null;
        }

        public final String getKey() {
            return this.key_;
        }

        public static QuoteEntityKeyPair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.QuoteEntityKeyPairOuterClass$1, reason: invalid class name */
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
