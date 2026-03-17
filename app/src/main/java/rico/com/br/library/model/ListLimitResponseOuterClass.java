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
import rico.com.br.library.model.ListLimitEntityKeyPairOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class ListLimitResponseOuterClass {

    public interface ListLimitResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private ListLimitResponseOuterClass() {
    }

    public static final class ListLimitResponse extends GeneratedMessageLite<ListLimitResponse, Builder> implements ListLimitResponseOrBuilder {
        private static final ListLimitResponse DEFAULT_INSTANCE;
        public static final int LIMITS_FIELD_NUMBER = 1;
        private static volatile Parser<ListLimitResponse> PARSER;
        private Internal.ProtobufList<ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair> limits_ = emptyProtobufList();

        private ListLimitResponse() {
        }

        public final int getLimitsCount() {
            return this.limits_.size();
        }

        public final ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair getLimits(int i) {
            return this.limits_.get(i);
        }

        public final ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPairOrBuilder getLimitsOrBuilder(int i) {
            return this.limits_.get(i);
        }

        private void ensureLimitsIsMutable() {
            Internal.ProtobufList<ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair> protobufList = this.limits_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.limits_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLimits(int i, ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair listLimitEntityKeyPair) {
            ensureLimitsIsMutable();
            this.limits_.set(i, listLimitEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLimits(ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair listLimitEntityKeyPair) {
            ensureLimitsIsMutable();
            this.limits_.add(listLimitEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLimits(int i, ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair listLimitEntityKeyPair) {
            ensureLimitsIsMutable();
            this.limits_.add(i, listLimitEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLimits(Iterable<? extends ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair> iterable) {
            ensureLimitsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.limits_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLimits() {
            this.limits_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeLimits(int i) {
            ensureLimitsIsMutable();
            this.limits_.remove(i);
        }

        public static ListLimitResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListLimitResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListLimitResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListLimitResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListLimitResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListLimitResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListLimitResponse parseFrom(InputStream inputStream) throws IOException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListLimitResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListLimitResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListLimitResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListLimitResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListLimitResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListLimitResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListLimitResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListLimitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListLimitResponse listLimitResponse) {
            return DEFAULT_INSTANCE.createBuilder(listLimitResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListLimitResponse, Builder> implements ListLimitResponseOrBuilder {
            private Builder() {
                super(ListLimitResponse.DEFAULT_INSTANCE);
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
                    return new ListLimitResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"limits_", ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListLimitResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListLimitResponse.class) {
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
            ListLimitResponse listLimitResponse = new ListLimitResponse();
            DEFAULT_INSTANCE = listLimitResponse;
            GeneratedMessageLite.registerDefaultInstance(ListLimitResponse.class, listLimitResponse);
        }

        public static Parser<ListLimitResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPairOrBuilder> getLimitsOrBuilderList() {
            return this.limits_;
        }

        public final List<ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPair> getLimitsList() {
            return this.limits_;
        }

        public static ListLimitResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListLimitResponseOuterClass$1, reason: invalid class name */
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
