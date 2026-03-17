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

/* JADX INFO: loaded from: classes11.dex */
public final class CancelOrderRequestOuterClass {

    public interface CancelOrderRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private CancelOrderRequestOuterClass() {
    }

    public static final class CancelOrderRequest extends GeneratedMessageLite<CancelOrderRequest, Builder> implements CancelOrderRequestOrBuilder {
        public static final int ADVISORFORCLIENT_FIELD_NUMBER = 8;
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        public static final int CLORDERID_FIELD_NUMBER = 3;
        public static final int COMMENT_FIELD_NUMBER = 4;
        public static final int COMPONENTID_FIELD_NUMBER = 7;
        private static final CancelOrderRequest DEFAULT_INSTANCE;
        public static final int ORDERTICKET_FIELD_NUMBER = 6;
        private static volatile Parser<CancelOrderRequest> PARSER = null;
        public static final int SENDERMODULE_FIELD_NUMBER = 5;
        public static final int VERIFYINGDIGIT_FIELD_NUMBER = 2;
        private boolean advisorForClient_;
        private long clientCode_;
        private int orderTicket_;
        private long verifyingDigit_;
        private String clOrderID_ = "";
        private String comment_ = "";
        private String senderModule_ = "";
        private String componentId_ = "";

        private CancelOrderRequest() {
        }

        public final ByteString getClOrderIDBytes() {
            return ByteString.copyFromUtf8(this.clOrderID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClOrderID(String str) {
            this.clOrderID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClOrderID() {
            this.clOrderID_ = getDefaultInstance().getClOrderID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClOrderIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.clOrderID_ = byteString.toStringUtf8();
        }

        public final ByteString getCommentBytes() {
            return ByteString.copyFromUtf8(this.comment_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComment(String str) {
            this.comment_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearComment() {
            this.comment_ = getDefaultInstance().getComment();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommentBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.comment_ = byteString.toStringUtf8();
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

        public static CancelOrderRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static CancelOrderRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CancelOrderRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CancelOrderRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CancelOrderRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CancelOrderRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CancelOrderRequest parseFrom(InputStream inputStream) throws IOException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CancelOrderRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CancelOrderRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CancelOrderRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CancelOrderRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CancelOrderRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CancelOrderRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CancelOrderRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CancelOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(CancelOrderRequest cancelOrderRequest) {
            return DEFAULT_INSTANCE.createBuilder(cancelOrderRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<CancelOrderRequest, Builder> implements CancelOrderRequestOrBuilder {
            private Builder() {
                super(CancelOrderRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessageCompanion(long j) {
                copyOnWrite();
                ((CancelOrderRequest) this.instance).setClientCode(j);
                return this;
            }

            public final Builder ColorUtilsCompanion(String str) {
                copyOnWrite();
                ((CancelOrderRequest) this.instance).setClOrderID(str);
                return this;
            }

            public final Builder IsEnabledMessage(int i) {
                copyOnWrite();
                ((CancelOrderRequest) this.instance).setOrderTicket(i);
                return this;
            }

            public final Builder IsEnabledMessage(String str) {
                copyOnWrite();
                ((CancelOrderRequest) this.instance).setComponentId(str);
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
                    return new CancelOrderRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u0002\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u0006\u0007Ȉ\b\u0007", new Object[]{"clientCode_", "verifyingDigit_", "clOrderID_", "comment_", "senderModule_", "orderTicket_", "componentId_", "advisorForClient_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CancelOrderRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CancelOrderRequest.class) {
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
            CancelOrderRequest cancelOrderRequest = new CancelOrderRequest();
            DEFAULT_INSTANCE = cancelOrderRequest;
            GeneratedMessageLite.registerDefaultInstance(CancelOrderRequest.class, cancelOrderRequest);
        }

        public static Parser<CancelOrderRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final long getVerifyingDigit() {
            return this.verifyingDigit_;
        }

        public final String getSenderModule() {
            return this.senderModule_;
        }

        public final int getOrderTicket() {
            return this.orderTicket_;
        }

        public final String getComponentId() {
            return this.componentId_;
        }

        public final String getComment() {
            return this.comment_;
        }

        public final long getClientCode() {
            return this.clientCode_;
        }

        public final String getClOrderID() {
            return this.clOrderID_;
        }

        public final boolean getAdvisorForClient() {
            return this.advisorForClient_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVerifyingDigit(long j) {
            this.verifyingDigit_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderTicket(int i) {
            this.orderTicket_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(long j) {
            this.clientCode_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdvisorForClient(boolean z) {
            this.advisorForClient_ = z;
        }

        public static CancelOrderRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVerifyingDigit() {
            this.verifyingDigit_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderTicket() {
            this.orderTicket_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdvisorForClient() {
            this.advisorForClient_ = false;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.CancelOrderRequestOuterClass$1, reason: invalid class name */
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
