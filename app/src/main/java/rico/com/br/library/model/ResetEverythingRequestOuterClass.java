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
public final class ResetEverythingRequestOuterClass {

    public interface ResetEverythingRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private ResetEverythingRequestOuterClass() {
    }

    public static final class ResetEverythingRequest extends GeneratedMessageLite<ResetEverythingRequest, Builder> implements ResetEverythingRequestOrBuilder {
        public static final int CANCELPENDINGORDERS_FIELD_NUMBER = 4;
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        private static final ResetEverythingRequest DEFAULT_INSTANCE;
        public static final int MODULE_FIELD_NUMBER = 2;
        private static volatile Parser<ResetEverythingRequest> PARSER = null;
        public static final int STOCK_FIELD_NUMBER = 3;
        public static final int TIMEINFORCE_FIELD_NUMBER = 5;
        private boolean cancelPendingOrders_;
        private int clientCode_;
        private int module_;
        private Internal.ProtobufList<String> stock_ = GeneratedMessageLite.emptyProtobufList();
        private int timeInForce_;

        private ResetEverythingRequest() {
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

        public static ResetEverythingRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ResetEverythingRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ResetEverythingRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ResetEverythingRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ResetEverythingRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ResetEverythingRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ResetEverythingRequest parseFrom(InputStream inputStream) throws IOException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResetEverythingRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResetEverythingRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ResetEverythingRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResetEverythingRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResetEverythingRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResetEverythingRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ResetEverythingRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResetEverythingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ResetEverythingRequest resetEverythingRequest) {
            return DEFAULT_INSTANCE.createBuilder(resetEverythingRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ResetEverythingRequest, Builder> implements ResetEverythingRequestOrBuilder {
            private Builder() {
                super(ResetEverythingRequest.DEFAULT_INSTANCE);
            }

            public final Builder ColorUtils(int i) {
                copyOnWrite();
                ((ResetEverythingRequest) this.instance).setClientCode(i);
                return this;
            }

            public final Builder FlutterError(int i) {
                copyOnWrite();
                ((ResetEverythingRequest) this.instance).setModule(i);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(String str) {
                copyOnWrite();
                ((ResetEverythingRequest) this.instance).addStock(str);
                return this;
            }

            public final Builder FlutterError(boolean z) {
                copyOnWrite();
                ((ResetEverythingRequest) this.instance).setCancelPendingOrders(z);
                return this;
            }

            public final Builder ColorUtilsCompanion(int i) {
                copyOnWrite();
                ((ResetEverythingRequest) this.instance).setTimeInForce(i);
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
                    return new ResetEverythingRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u0004\u0002\u0006\u0003Ț\u0004\u0007\u0005\u0006", new Object[]{"clientCode_", "module_", "stock_", "cancelPendingOrders_", "timeInForce_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ResetEverythingRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ResetEverythingRequest.class) {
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
            ResetEverythingRequest resetEverythingRequest = new ResetEverythingRequest();
            DEFAULT_INSTANCE = resetEverythingRequest;
            GeneratedMessageLite.registerDefaultInstance(ResetEverythingRequest.class, resetEverythingRequest);
        }

        public static Parser<ResetEverythingRequest> parser() {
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

        public final boolean getCancelPendingOrders() {
            return this.cancelPendingOrders_;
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

        /* JADX INFO: Access modifiers changed from: private */
        public void setCancelPendingOrders(boolean z) {
            this.cancelPendingOrders_ = z;
        }

        public static ResetEverythingRequest getDefaultInstance() {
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

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCancelPendingOrders() {
            this.cancelPendingOrders_ = false;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ResetEverythingRequestOuterClass$1, reason: invalid class name */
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
