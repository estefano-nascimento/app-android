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

/* JADX INFO: loaded from: classes11.dex */
public final class ReversePositionRequestOuterClass {

    public interface ReversePositionRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private ReversePositionRequestOuterClass() {
    }

    public static final class ReversePositionRequest extends GeneratedMessageLite<ReversePositionRequest, Builder> implements ReversePositionRequestOrBuilder {
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        private static final ReversePositionRequest DEFAULT_INSTANCE;
        public static final int MODULE_FIELD_NUMBER = 2;
        private static volatile Parser<ReversePositionRequest> PARSER = null;
        public static final int STOCK_FIELD_NUMBER = 3;
        public static final int TIMEINFORCE_FIELD_NUMBER = 4;
        private int clientCode_;
        private int module_;
        private Internal.ProtobufList<String> stock_ = GeneratedMessageLite.emptyProtobufList();
        private int timeInForce_;

        private ReversePositionRequest() {
        }

        public final int getStockCount() {
            return this.stock_.size();
        }

        public final String getStock(int i) {
            return this.stock_.get(i);
        }

        public final ByteString getStockBytes(int i) {
            return ByteString.copyFromUtf8(this.stock_.get(i));
        }

        private void ensureStockIsMutable() {
            Internal.ProtobufList<String> protobufList = this.stock_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.stock_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStock(int i, String str) {
            ensureStockIsMutable();
            this.stock_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStock(String str) {
            ensureStockIsMutable();
            this.stock_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStock(Iterable<String> iterable) {
            ensureStockIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.stock_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStock() {
            this.stock_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStockBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            ensureStockIsMutable();
            this.stock_.add(byteString.toStringUtf8());
        }

        public static ReversePositionRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ReversePositionRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ReversePositionRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ReversePositionRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ReversePositionRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ReversePositionRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ReversePositionRequest parseFrom(InputStream inputStream) throws IOException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ReversePositionRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ReversePositionRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ReversePositionRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ReversePositionRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ReversePositionRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ReversePositionRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ReversePositionRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ReversePositionRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ReversePositionRequest reversePositionRequest) {
            return DEFAULT_INSTANCE.createBuilder(reversePositionRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ReversePositionRequest, Builder> implements ReversePositionRequestOrBuilder {
            private Builder() {
                super(ReversePositionRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessageCompanion(int i) {
                copyOnWrite();
                ((ReversePositionRequest) this.instance).setClientCode(i);
                return this;
            }

            public final Builder ColorUtils(int i) {
                copyOnWrite();
                ((ReversePositionRequest) this.instance).setModule(i);
                return this;
            }

            public final Builder ColorUtilsCompanion(String str) {
                copyOnWrite();
                ((ReversePositionRequest) this.instance).addStock(str);
                return this;
            }

            public final Builder IsEnabledMessage(int i) {
                copyOnWrite();
                ((ReversePositionRequest) this.instance).setTimeInForce(i);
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
                    return new ReversePositionRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0004\u0002\u0006\u0003Ț\u0004\u0006", new Object[]{"clientCode_", "module_", "stock_", "timeInForce_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ReversePositionRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ReversePositionRequest.class) {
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
            ReversePositionRequest reversePositionRequest = new ReversePositionRequest();
            DEFAULT_INSTANCE = reversePositionRequest;
            GeneratedMessageLite.registerDefaultInstance(ReversePositionRequest.class, reversePositionRequest);
        }

        public static Parser<ReversePositionRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final int getTimeInForce() {
            return this.timeInForce_;
        }

        public final List<String> getStockList() {
            return this.stock_;
        }

        public final int getModule() {
            return this.module_;
        }

        public final int getClientCode() {
            return this.clientCode_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimeInForce(int i) {
            this.timeInForce_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModule(int i) {
            this.module_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(int i) {
            this.clientCode_ = i;
        }

        public static ReversePositionRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimeInForce() {
            this.timeInForce_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModule() {
            this.module_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ReversePositionRequestOuterClass$1, reason: invalid class name */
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
