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
import rico.com.br.library.model.HistoricalByPeriodEntityOuterClass;

/* JADX INFO: loaded from: classes11.dex */
public final class ListOrdersRequestOuterClass {

    public interface ListOrdersRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private ListOrdersRequestOuterClass() {
    }

    public static final class ListOrdersRequest extends GeneratedMessageLite<ListOrdersRequest, Builder> implements ListOrdersRequestOrBuilder {
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        public static final int COMPONENTID_FIELD_NUMBER = 5;
        private static final ListOrdersRequest DEFAULT_INSTANCE;
        public static final int ORDERTICKETENUMS_FIELD_NUMBER = 2;
        private static volatile Parser<ListOrdersRequest> PARSER = null;
        public static final int SEARCHPARAMETERS_FIELD_NUMBER = 4;
        public static final int SENDERMODULE_FIELD_NUMBER = 3;
        private long clientCode_;
        private int orderTicketEnums_;
        private HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity searchParameters_;
        private String senderModule_ = "";
        private String componentId_ = "";

        private ListOrdersRequest() {
        }

        public final ByteString getSenderModuleBytes() {
            return ByteString.copyFromUtf8(this.senderModule_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSenderModule(String str) {
            this.senderModule_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSenderModule() {
            this.senderModule_ = getDefaultInstance().getSenderModule();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSenderModuleBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.senderModule_ = byteString.toStringUtf8();
        }

        public final HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity getSearchParameters() {
            HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity historicalByPeriodEntity = this.searchParameters_;
            return historicalByPeriodEntity == null ? HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity.getDefaultInstance() : historicalByPeriodEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSearchParameters(HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity historicalByPeriodEntity) {
            this.searchParameters_ = historicalByPeriodEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSearchParameters(HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity historicalByPeriodEntity) {
            HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity historicalByPeriodEntity2 = this.searchParameters_;
            if (historicalByPeriodEntity2 == null || historicalByPeriodEntity2 == HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity.getDefaultInstance()) {
                this.searchParameters_ = historicalByPeriodEntity;
            } else {
                this.searchParameters_ = HistoricalByPeriodEntityOuterClass.HistoricalByPeriodEntity.newBuilder(this.searchParameters_).mergeFrom(historicalByPeriodEntity).buildPartial();
            }
        }

        public final ByteString getComponentIdBytes() {
            return ByteString.copyFromUtf8(this.componentId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComponentId(String str) {
            this.componentId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearComponentId() {
            this.componentId_ = getDefaultInstance().getComponentId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComponentIdBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.componentId_ = byteString.toStringUtf8();
        }

        public static ListOrdersRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListOrdersRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListOrdersRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListOrdersRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListOrdersRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListOrdersRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListOrdersRequest parseFrom(InputStream inputStream) throws IOException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListOrdersRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListOrdersRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListOrdersRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListOrdersRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListOrdersRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListOrdersRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListOrdersRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListOrdersRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListOrdersRequest listOrdersRequest) {
            return DEFAULT_INSTANCE.createBuilder(listOrdersRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListOrdersRequest, Builder> implements ListOrdersRequestOrBuilder {
            private Builder() {
                super(ListOrdersRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessage(long j) {
                copyOnWrite();
                ((ListOrdersRequest) this.instance).setClientCode(j);
                return this;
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
                    return new ListOrdersRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0002\u0002\u0006\u0003Ȉ\u0004\t\u0005Ȉ", new Object[]{"clientCode_", "orderTicketEnums_", "senderModule_", "searchParameters_", "componentId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListOrdersRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListOrdersRequest.class) {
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
            ListOrdersRequest listOrdersRequest = new ListOrdersRequest();
            DEFAULT_INSTANCE = listOrdersRequest;
            GeneratedMessageLite.registerDefaultInstance(ListOrdersRequest.class, listOrdersRequest);
        }

        public static Parser<ListOrdersRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasSearchParameters() {
            return this.searchParameters_ != null;
        }

        public final String getSenderModule() {
            return this.senderModule_;
        }

        public final int getOrderTicketEnums() {
            return this.orderTicketEnums_;
        }

        public final String getComponentId() {
            return this.componentId_;
        }

        public final long getClientCode() {
            return this.clientCode_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderTicketEnums(int i) {
            this.orderTicketEnums_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(long j) {
            this.clientCode_ = j;
        }

        public static ListOrdersRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSearchParameters() {
            this.searchParameters_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderTicketEnums() {
            this.orderTicketEnums_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0L;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListOrdersRequestOuterClass$1, reason: invalid class name */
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
