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
import rico.com.br.library.model.OfferBookEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class OfferBookPublicationOuterClass {

    public interface OfferBookPublicationOrBuilder extends MessageLiteOrBuilder {
    }

    private OfferBookPublicationOuterClass() {
    }

    public static final class OfferBookPublication extends GeneratedMessageLite<OfferBookPublication, Builder> implements OfferBookPublicationOrBuilder {
        private static final OfferBookPublication DEFAULT_INSTANCE;
        public static final int OFFERBOOKENTITY_FIELD_NUMBER = 2;
        private static volatile Parser<OfferBookPublication> PARSER = null;
        public static final int STOCK_FIELD_NUMBER = 1;
        private String stock_ = "";
        private Internal.ProtobufList<OfferBookEntityOuterClass.OfferBookEntity> offerBookEntity_ = emptyProtobufList();

        private OfferBookPublication() {
        }

        public final ByteString getStockBytes() {
            return ByteString.copyFromUtf8(this.stock_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStock(String str) {
            this.stock_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStock() {
            this.stock_ = getDefaultInstance().getStock();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStockBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.stock_ = byteString.toStringUtf8();
        }

        public final int getOfferBookEntityCount() {
            return this.offerBookEntity_.size();
        }

        public final OfferBookEntityOuterClass.OfferBookEntity getOfferBookEntity(int i) {
            return this.offerBookEntity_.get(i);
        }

        public final OfferBookEntityOuterClass.OfferBookEntityOrBuilder getOfferBookEntityOrBuilder(int i) {
            return this.offerBookEntity_.get(i);
        }

        private void ensureOfferBookEntityIsMutable() {
            Internal.ProtobufList<OfferBookEntityOuterClass.OfferBookEntity> protobufList = this.offerBookEntity_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.offerBookEntity_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOfferBookEntity(int i, OfferBookEntityOuterClass.OfferBookEntity offerBookEntity) {
            ensureOfferBookEntityIsMutable();
            this.offerBookEntity_.set(i, offerBookEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOfferBookEntity(OfferBookEntityOuterClass.OfferBookEntity offerBookEntity) {
            ensureOfferBookEntityIsMutable();
            this.offerBookEntity_.add(offerBookEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOfferBookEntity(int i, OfferBookEntityOuterClass.OfferBookEntity offerBookEntity) {
            ensureOfferBookEntityIsMutable();
            this.offerBookEntity_.add(i, offerBookEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllOfferBookEntity(Iterable<? extends OfferBookEntityOuterClass.OfferBookEntity> iterable) {
            ensureOfferBookEntityIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.offerBookEntity_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOfferBookEntity() {
            this.offerBookEntity_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeOfferBookEntity(int i) {
            ensureOfferBookEntityIsMutable();
            this.offerBookEntity_.remove(i);
        }

        public static OfferBookPublication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static OfferBookPublication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OfferBookPublication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OfferBookPublication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OfferBookPublication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OfferBookPublication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OfferBookPublication parseFrom(InputStream inputStream) throws IOException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookPublication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookPublication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OfferBookPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookPublication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookPublication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OfferBookPublication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(OfferBookPublication offerBookPublication) {
            return DEFAULT_INSTANCE.createBuilder(offerBookPublication);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<OfferBookPublication, Builder> implements OfferBookPublicationOrBuilder {
            private Builder() {
                super(OfferBookPublication.DEFAULT_INSTANCE);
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
                    return new OfferBookPublication();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"stock_", "offerBookEntity_", OfferBookEntityOuterClass.OfferBookEntity.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OfferBookPublication> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OfferBookPublication.class) {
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
            OfferBookPublication offerBookPublication = new OfferBookPublication();
            DEFAULT_INSTANCE = offerBookPublication;
            GeneratedMessageLite.registerDefaultInstance(OfferBookPublication.class, offerBookPublication);
        }

        public static Parser<OfferBookPublication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final String getStock() {
            return this.stock_;
        }

        public final List<? extends OfferBookEntityOuterClass.OfferBookEntityOrBuilder> getOfferBookEntityOrBuilderList() {
            return this.offerBookEntity_;
        }

        public final List<OfferBookEntityOuterClass.OfferBookEntity> getOfferBookEntityList() {
            return this.offerBookEntity_;
        }

        public static OfferBookPublication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.OfferBookPublicationOuterClass$1, reason: invalid class name */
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
