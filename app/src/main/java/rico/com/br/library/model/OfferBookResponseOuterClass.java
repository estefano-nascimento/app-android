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
import rico.com.br.library.model.OfferBookEntityKeyPairOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class OfferBookResponseOuterClass {

    public interface OfferBookResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private OfferBookResponseOuterClass() {
    }

    public static final class OfferBookResponse extends GeneratedMessageLite<OfferBookResponse, Builder> implements OfferBookResponseOrBuilder {
        private static final OfferBookResponse DEFAULT_INSTANCE;
        public static final int OFFERBOOK_FIELD_NUMBER = 1;
        private static volatile Parser<OfferBookResponse> PARSER;
        private Internal.ProtobufList<OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair> offerBook_ = emptyProtobufList();

        private OfferBookResponse() {
        }

        public final int getOfferBookCount() {
            return this.offerBook_.size();
        }

        public final OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair getOfferBook(int i) {
            return this.offerBook_.get(i);
        }

        public final OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPairOrBuilder getOfferBookOrBuilder(int i) {
            return this.offerBook_.get(i);
        }

        private void ensureOfferBookIsMutable() {
            Internal.ProtobufList<OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair> protobufList = this.offerBook_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.offerBook_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOfferBook(int i, OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair offerBookEntityKeyPair) {
            ensureOfferBookIsMutable();
            this.offerBook_.set(i, offerBookEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOfferBook(OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair offerBookEntityKeyPair) {
            ensureOfferBookIsMutable();
            this.offerBook_.add(offerBookEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOfferBook(int i, OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair offerBookEntityKeyPair) {
            ensureOfferBookIsMutable();
            this.offerBook_.add(i, offerBookEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllOfferBook(Iterable<? extends OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair> iterable) {
            ensureOfferBookIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.offerBook_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOfferBook() {
            this.offerBook_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeOfferBook(int i) {
            ensureOfferBookIsMutable();
            this.offerBook_.remove(i);
        }

        public static OfferBookResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static OfferBookResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OfferBookResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OfferBookResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OfferBookResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OfferBookResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OfferBookResponse parseFrom(InputStream inputStream) throws IOException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OfferBookResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OfferBookResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(OfferBookResponse offerBookResponse) {
            return DEFAULT_INSTANCE.createBuilder(offerBookResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<OfferBookResponse, Builder> implements OfferBookResponseOrBuilder {
            private Builder() {
                super(OfferBookResponse.DEFAULT_INSTANCE);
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
                    return new OfferBookResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"offerBook_", OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OfferBookResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OfferBookResponse.class) {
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
            OfferBookResponse offerBookResponse = new OfferBookResponse();
            DEFAULT_INSTANCE = offerBookResponse;
            GeneratedMessageLite.registerDefaultInstance(OfferBookResponse.class, offerBookResponse);
        }

        public static Parser<OfferBookResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPairOrBuilder> getOfferBookOrBuilderList() {
            return this.offerBook_;
        }

        public final List<OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair> getOfferBookList() {
            return this.offerBook_;
        }

        public static OfferBookResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.OfferBookResponseOuterClass$1, reason: invalid class name */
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
