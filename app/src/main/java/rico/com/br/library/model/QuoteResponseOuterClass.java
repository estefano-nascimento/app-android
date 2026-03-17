package rico.com.br.library.model;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import rico.com.br.library.model.QuoteEntityKeyPairOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class QuoteResponseOuterClass {

    public interface QuoteResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private QuoteResponseOuterClass() {
    }

    public static final class QuoteResponse extends GeneratedMessageLite<QuoteResponse, Builder> implements QuoteResponseOrBuilder {
        private static final QuoteResponse DEFAULT_INSTANCE;
        private static volatile Parser<QuoteResponse> PARSER = null;
        public static final int QUOTE_FIELD_NUMBER = 1;
        private Internal.ProtobufList<QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair> quote_ = emptyProtobufList();

        private QuoteResponse() {
        }

        public final int getQuoteCount() {
            return this.quote_.size();
        }

        public final QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair getQuote(int i) {
            return this.quote_.get(i);
        }

        public final QuoteEntityKeyPairOuterClass.QuoteEntityKeyPairOrBuilder getQuoteOrBuilder(int i) {
            return this.quote_.get(i);
        }

        private void ensureQuoteIsMutable() {
            Internal.ProtobufList<QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair> protobufList = this.quote_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.quote_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuote(int i, QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair quoteEntityKeyPair) {
            ensureQuoteIsMutable();
            this.quote_.set(i, quoteEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addQuote(QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair quoteEntityKeyPair) {
            ensureQuoteIsMutable();
            this.quote_.add(quoteEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addQuote(int i, QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair quoteEntityKeyPair) {
            ensureQuoteIsMutable();
            this.quote_.add(i, quoteEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllQuote(Iterable<? extends QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair> iterable) {
            ensureQuoteIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.quote_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuote() {
            this.quote_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeQuote(int i) {
            ensureQuoteIsMutable();
            this.quote_.remove(i);
        }

        public static QuoteResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static QuoteResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static QuoteResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static QuoteResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static QuoteResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static QuoteResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static QuoteResponse parseFrom(InputStream inputStream) throws IOException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuoteResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuoteResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (QuoteResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuoteResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuoteResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static QuoteResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(QuoteResponse quoteResponse) {
            return DEFAULT_INSTANCE.createBuilder(quoteResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<QuoteResponse, Builder> implements QuoteResponseOrBuilder {
            private Builder() {
                super(QuoteResponse.DEFAULT_INSTANCE);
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
                    return new QuoteResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"quote_", QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<QuoteResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (QuoteResponse.class) {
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
            QuoteResponse quoteResponse = new QuoteResponse();
            DEFAULT_INSTANCE = quoteResponse;
            GeneratedMessageLite.registerDefaultInstance(QuoteResponse.class, quoteResponse);
        }

        public static Parser<QuoteResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends QuoteEntityKeyPairOuterClass.QuoteEntityKeyPairOrBuilder> getQuoteOrBuilderList() {
            return this.quote_;
        }

        public final List<QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair> getQuoteList() {
            return this.quote_;
        }

        public static QuoteResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.QuoteResponseOuterClass$1, reason: invalid class name */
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
