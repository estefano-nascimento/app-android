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

/* JADX INFO: loaded from: classes6.dex */
public final class TradesRequestOuterClass {

    public interface TradesRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private TradesRequestOuterClass() {
    }

    public static final class TradesRequest extends GeneratedMessageLite<TradesRequest, Builder> implements TradesRequestOrBuilder {
        public static final int DEEP_FIELD_NUMBER = 2;
        private static final TradesRequest DEFAULT_INSTANCE;
        private static volatile Parser<TradesRequest> PARSER = null;
        public static final int STOCK_FIELD_NUMBER = 1;
        public static final int TRADEID_FIELD_NUMBER = 3;
        private int deep_;
        private Internal.ProtobufList<String> stock_ = GeneratedMessageLite.emptyProtobufList();
        private String tradeID_ = "";

        private TradesRequest() {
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

        public final ByteString getTradeIDBytes() {
            return ByteString.copyFromUtf8(this.tradeID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeID(String str) {
            this.tradeID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeID() {
            this.tradeID_ = getDefaultInstance().getTradeID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.tradeID_ = byteString.toStringUtf8();
        }

        public static TradesRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static TradesRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static TradesRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TradesRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static TradesRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TradesRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static TradesRequest parseFrom(InputStream inputStream) throws IOException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradesRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradesRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TradesRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradesRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradesRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static TradesRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(TradesRequest tradesRequest) {
            return DEFAULT_INSTANCE.createBuilder(tradesRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<TradesRequest, Builder> implements TradesRequestOrBuilder {
            private Builder() {
                super(TradesRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessageCompanion(Iterable<String> iterable) {
                copyOnWrite();
                ((TradesRequest) this.instance).addAllStock(iterable);
                return this;
            }

            public final Builder ColorUtilsCompanion(int i) {
                copyOnWrite();
                ((TradesRequest) this.instance).setDeep(i);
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
                    return new TradesRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ț\u0002\u0004\u0003Ȉ", new Object[]{"stock_", "deep_", "tradeID_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TradesRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (TradesRequest.class) {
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
            TradesRequest tradesRequest = new TradesRequest();
            DEFAULT_INSTANCE = tradesRequest;
            GeneratedMessageLite.registerDefaultInstance(TradesRequest.class, tradesRequest);
        }

        public static Parser<TradesRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final String getTradeID() {
            return this.tradeID_;
        }

        public final List<String> getStockList() {
            return this.stock_;
        }

        public final int getDeep() {
            return this.deep_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeep(int i) {
            this.deep_ = i;
        }

        public static TradesRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeep() {
            this.deep_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.TradesRequestOuterClass$1, reason: invalid class name */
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
