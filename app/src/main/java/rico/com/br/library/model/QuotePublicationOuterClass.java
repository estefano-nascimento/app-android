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
public final class QuotePublicationOuterClass {

    public interface QuotePublicationOrBuilder extends MessageLiteOrBuilder {
    }

    private QuotePublicationOuterClass() {
    }

    public static final class QuotePublication extends GeneratedMessageLite<QuotePublication, Builder> implements QuotePublicationOrBuilder {
        private static final QuotePublication DEFAULT_INSTANCE;
        private static volatile Parser<QuotePublication> PARSER = null;
        public static final int QUOTE_FIELD_NUMBER = 1;
        private QuoteEntityOuterClass.QuoteEntity quote_;

        private QuotePublication() {
        }

        public final QuoteEntityOuterClass.QuoteEntity getQuote() {
            QuoteEntityOuterClass.QuoteEntity quoteEntity = this.quote_;
            return quoteEntity == null ? QuoteEntityOuterClass.QuoteEntity.getDefaultInstance() : quoteEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuote(QuoteEntityOuterClass.QuoteEntity quoteEntity) {
            this.quote_ = quoteEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeQuote(QuoteEntityOuterClass.QuoteEntity quoteEntity) {
            QuoteEntityOuterClass.QuoteEntity quoteEntity2 = this.quote_;
            if (quoteEntity2 == null || quoteEntity2 == QuoteEntityOuterClass.QuoteEntity.getDefaultInstance()) {
                this.quote_ = quoteEntity;
            } else {
                this.quote_ = QuoteEntityOuterClass.QuoteEntity.newBuilder(this.quote_).mergeFrom(quoteEntity).buildPartial();
            }
        }

        public static QuotePublication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static QuotePublication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static QuotePublication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static QuotePublication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static QuotePublication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static QuotePublication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static QuotePublication parseFrom(InputStream inputStream) throws IOException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuotePublication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuotePublication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (QuotePublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuotePublication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuotePublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuotePublication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static QuotePublication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuotePublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(QuotePublication quotePublication) {
            return DEFAULT_INSTANCE.createBuilder(quotePublication);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<QuotePublication, Builder> implements QuotePublicationOrBuilder {
            private Builder() {
                super(QuotePublication.DEFAULT_INSTANCE);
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
                    return new QuotePublication();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"quote_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<QuotePublication> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (QuotePublication.class) {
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
            QuotePublication quotePublication = new QuotePublication();
            DEFAULT_INSTANCE = quotePublication;
            GeneratedMessageLite.registerDefaultInstance(QuotePublication.class, quotePublication);
        }

        public static Parser<QuotePublication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasQuote() {
            return this.quote_ != null;
        }

        public static QuotePublication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuote() {
            this.quote_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.QuotePublicationOuterClass$1, reason: invalid class name */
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
