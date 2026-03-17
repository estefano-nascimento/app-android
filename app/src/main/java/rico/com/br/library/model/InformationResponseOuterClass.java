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
import rico.com.br.library.model.InformationEntityOuterClass;

/* JADX INFO: loaded from: classes11.dex */
public final class InformationResponseOuterClass {

    public interface InformationResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private InformationResponseOuterClass() {
    }

    public static final class InformationResponse extends GeneratedMessageLite<InformationResponse, Builder> implements InformationResponseOrBuilder {
        private static final InformationResponse DEFAULT_INSTANCE;
        public static final int INFORMATION_FIELD_NUMBER = 1;
        private static volatile Parser<InformationResponse> PARSER;
        private InformationEntityOuterClass.InformationEntity information_;

        private InformationResponse() {
        }

        public final InformationEntityOuterClass.InformationEntity getInformation() {
            InformationEntityOuterClass.InformationEntity informationEntity = this.information_;
            return informationEntity == null ? InformationEntityOuterClass.InformationEntity.getDefaultInstance() : informationEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInformation(InformationEntityOuterClass.InformationEntity informationEntity) {
            this.information_ = informationEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInformation(InformationEntityOuterClass.InformationEntity informationEntity) {
            InformationEntityOuterClass.InformationEntity informationEntity2 = this.information_;
            if (informationEntity2 == null || informationEntity2 == InformationEntityOuterClass.InformationEntity.getDefaultInstance()) {
                this.information_ = informationEntity;
            } else {
                this.information_ = InformationEntityOuterClass.InformationEntity.newBuilder(this.information_).mergeFrom(informationEntity).buildPartial();
            }
        }

        public static InformationResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InformationResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static InformationResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static InformationResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static InformationResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static InformationResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static InformationResponse parseFrom(InputStream inputStream) throws IOException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InformationResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static InformationResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (InformationResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InformationResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InformationResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static InformationResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static InformationResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InformationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(InformationResponse informationResponse) {
            return DEFAULT_INSTANCE.createBuilder(informationResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<InformationResponse, Builder> implements InformationResponseOrBuilder {
            private Builder() {
                super(InformationResponse.DEFAULT_INSTANCE);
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
                    return new InformationResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"information_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<InformationResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (InformationResponse.class) {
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
            InformationResponse informationResponse = new InformationResponse();
            DEFAULT_INSTANCE = informationResponse;
            GeneratedMessageLite.registerDefaultInstance(InformationResponse.class, informationResponse);
        }

        public static Parser<InformationResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasInformation() {
            return this.information_ != null;
        }

        public static InformationResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInformation() {
            this.information_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.InformationResponseOuterClass$1, reason: invalid class name */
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
