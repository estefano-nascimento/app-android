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
import rico.com.br.library.model.CustodyEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class ListCustodyPublicationOuterClass {

    public interface ListCustodyPublicationOrBuilder extends MessageLiteOrBuilder {
    }

    private ListCustodyPublicationOuterClass() {
    }

    public static final class ListCustodyPublication extends GeneratedMessageLite<ListCustodyPublication, Builder> implements ListCustodyPublicationOrBuilder {
        public static final int CUSTODY_FIELD_NUMBER = 1;
        private static final ListCustodyPublication DEFAULT_INSTANCE;
        private static volatile Parser<ListCustodyPublication> PARSER;
        private CustodyEntityOuterClass.CustodyEntity custody_;

        private ListCustodyPublication() {
        }

        public final CustodyEntityOuterClass.CustodyEntity getCustody() {
            CustodyEntityOuterClass.CustodyEntity custodyEntity = this.custody_;
            return custodyEntity == null ? CustodyEntityOuterClass.CustodyEntity.getDefaultInstance() : custodyEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCustody(CustodyEntityOuterClass.CustodyEntity custodyEntity) {
            this.custody_ = custodyEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCustody(CustodyEntityOuterClass.CustodyEntity custodyEntity) {
            CustodyEntityOuterClass.CustodyEntity custodyEntity2 = this.custody_;
            if (custodyEntity2 == null || custodyEntity2 == CustodyEntityOuterClass.CustodyEntity.getDefaultInstance()) {
                this.custody_ = custodyEntity;
            } else {
                this.custody_ = CustodyEntityOuterClass.CustodyEntity.newBuilder(this.custody_).mergeFrom(custodyEntity).buildPartial();
            }
        }

        public static ListCustodyPublication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListCustodyPublication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListCustodyPublication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListCustodyPublication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListCustodyPublication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListCustodyPublication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListCustodyPublication parseFrom(InputStream inputStream) throws IOException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyPublication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyPublication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListCustodyPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyPublication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyPublication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListCustodyPublication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListCustodyPublication listCustodyPublication) {
            return DEFAULT_INSTANCE.createBuilder(listCustodyPublication);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListCustodyPublication, Builder> implements ListCustodyPublicationOrBuilder {
            private Builder() {
                super(ListCustodyPublication.DEFAULT_INSTANCE);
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
                    return new ListCustodyPublication();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"custody_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListCustodyPublication> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListCustodyPublication.class) {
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
            ListCustodyPublication listCustodyPublication = new ListCustodyPublication();
            DEFAULT_INSTANCE = listCustodyPublication;
            GeneratedMessageLite.registerDefaultInstance(ListCustodyPublication.class, listCustodyPublication);
        }

        public static Parser<ListCustodyPublication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasCustody() {
            return this.custody_ != null;
        }

        public static ListCustodyPublication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCustody() {
            this.custody_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListCustodyPublicationOuterClass$1, reason: invalid class name */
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
