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
public final class OfferBookEntityKeyPairOuterClass {

    public interface OfferBookEntityKeyPairOrBuilder extends MessageLiteOrBuilder {
    }

    private OfferBookEntityKeyPairOuterClass() {
    }

    public static final class OfferBookEntityKeyPair extends GeneratedMessageLite<OfferBookEntityKeyPair, Builder> implements OfferBookEntityKeyPairOrBuilder {
        private static final OfferBookEntityKeyPair DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<OfferBookEntityKeyPair> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private String key_ = "";
        private Internal.ProtobufList<OfferBookEntityOuterClass.OfferBookEntity> value_ = emptyProtobufList();

        private OfferBookEntityKeyPair() {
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

        public final int getValueCount() {
            return this.value_.size();
        }

        public final OfferBookEntityOuterClass.OfferBookEntity getValue(int i) {
            return this.value_.get(i);
        }

        public final OfferBookEntityOuterClass.OfferBookEntityOrBuilder getValueOrBuilder(int i) {
            return this.value_.get(i);
        }

        private void ensureValueIsMutable() {
            Internal.ProtobufList<OfferBookEntityOuterClass.OfferBookEntity> protobufList = this.value_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.value_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(int i, OfferBookEntityOuterClass.OfferBookEntity offerBookEntity) {
            ensureValueIsMutable();
            this.value_.set(i, offerBookEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(OfferBookEntityOuterClass.OfferBookEntity offerBookEntity) {
            ensureValueIsMutable();
            this.value_.add(offerBookEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(int i, OfferBookEntityOuterClass.OfferBookEntity offerBookEntity) {
            ensureValueIsMutable();
            this.value_.add(i, offerBookEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllValue(Iterable<? extends OfferBookEntityOuterClass.OfferBookEntity> iterable) {
            ensureValueIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.value_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeValue(int i) {
            ensureValueIsMutable();
            this.value_.remove(i);
        }

        public static OfferBookEntityKeyPair parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static OfferBookEntityKeyPair parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OfferBookEntityKeyPair parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OfferBookEntityKeyPair parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OfferBookEntityKeyPair parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OfferBookEntityKeyPair parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OfferBookEntityKeyPair parseFrom(InputStream inputStream) throws IOException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookEntityKeyPair parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookEntityKeyPair parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OfferBookEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookEntityKeyPair parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookEntityKeyPair parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OfferBookEntityKeyPair parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(OfferBookEntityKeyPair offerBookEntityKeyPair) {
            return DEFAULT_INSTANCE.createBuilder(offerBookEntityKeyPair);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<OfferBookEntityKeyPair, Builder> implements OfferBookEntityKeyPairOrBuilder {
            private Builder() {
                super(OfferBookEntityKeyPair.DEFAULT_INSTANCE);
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
                    return new OfferBookEntityKeyPair();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"key_", "value_", OfferBookEntityOuterClass.OfferBookEntity.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OfferBookEntityKeyPair> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OfferBookEntityKeyPair.class) {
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
            OfferBookEntityKeyPair offerBookEntityKeyPair = new OfferBookEntityKeyPair();
            DEFAULT_INSTANCE = offerBookEntityKeyPair;
            GeneratedMessageLite.registerDefaultInstance(OfferBookEntityKeyPair.class, offerBookEntityKeyPair);
        }

        public static Parser<OfferBookEntityKeyPair> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends OfferBookEntityOuterClass.OfferBookEntityOrBuilder> getValueOrBuilderList() {
            return this.value_;
        }

        public final List<OfferBookEntityOuterClass.OfferBookEntity> getValueList() {
            return this.value_;
        }

        public final String getKey() {
            return this.key_;
        }

        public static OfferBookEntityKeyPair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.OfferBookEntityKeyPairOuterClass$1, reason: invalid class name */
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
