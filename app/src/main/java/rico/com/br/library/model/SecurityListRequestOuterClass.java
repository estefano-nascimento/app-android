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
public final class SecurityListRequestOuterClass {

    public interface SecurityListRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private SecurityListRequestOuterClass() {
    }

    public static final class SecurityListRequest extends GeneratedMessageLite<SecurityListRequest, Builder> implements SecurityListRequestOrBuilder {
        private static final SecurityListRequest DEFAULT_INSTANCE;
        public static final int EXCHANGEREAL_FIELD_NUMBER = 1;
        private static volatile Parser<SecurityListRequest> PARSER = null;
        public static final int SECURITYTYPE_FIELD_NUMBER = 3;
        public static final int STOCK_FIELD_NUMBER = 2;
        private Object exchange_;
        private int exchangeCase_ = 0;
        private Internal.ProtobufList<String> stock_ = GeneratedMessageLite.emptyProtobufList();
        private String securityType_ = "";

        private SecurityListRequest() {
        }

        public enum ExchangeCase {
            EXCHANGEREAL(1),
            EXCHANGE_NOT_SET(0);

            private final int value;

            ExchangeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static ExchangeCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static ExchangeCase forNumber(int i) {
                if (i == 0) {
                    return EXCHANGE_NOT_SET;
                }
                if (i != 1) {
                    return null;
                }
                return EXCHANGEREAL;
            }
        }

        public final ExchangeCase getExchangeCase() {
            return ExchangeCase.forNumber(this.exchangeCase_);
        }

        public final int getExchangeReal() {
            if (this.exchangeCase_ == 1) {
                return ((Integer) this.exchange_).intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExchangeReal(int i) {
            this.exchangeCase_ = 1;
            this.exchange_ = Integer.valueOf(i);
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

        public final ByteString getSecurityTypeBytes() {
            return ByteString.copyFromUtf8(this.securityType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityType(String str) {
            this.securityType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecurityType() {
            this.securityType_ = getDefaultInstance().getSecurityType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityTypeBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.securityType_ = byteString.toStringUtf8();
        }

        public static SecurityListRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SecurityListRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SecurityListRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SecurityListRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SecurityListRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SecurityListRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SecurityListRequest parseFrom(InputStream inputStream) throws IOException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SecurityListRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SecurityListRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SecurityListRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SecurityListRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SecurityListRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SecurityListRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SecurityListRequest securityListRequest) {
            return DEFAULT_INSTANCE.createBuilder(securityListRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SecurityListRequest, Builder> implements SecurityListRequestOrBuilder {
            private Builder() {
                super(SecurityListRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessage(Iterable<String> iterable) {
                copyOnWrite();
                ((SecurityListRequest) this.instance).addAllStock(iterable);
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
                    return new SecurityListRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u00017\u0000\u0002Ț\u0003Ȉ", new Object[]{"exchange_", "exchangeCase_", "stock_", "securityType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SecurityListRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SecurityListRequest.class) {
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
            SecurityListRequest securityListRequest = new SecurityListRequest();
            DEFAULT_INSTANCE = securityListRequest;
            GeneratedMessageLite.registerDefaultInstance(SecurityListRequest.class, securityListRequest);
        }

        public static Parser<SecurityListRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasExchangeReal() {
            return this.exchangeCase_ == 1;
        }

        public final List<String> getStockList() {
            return this.stock_;
        }

        public final String getSecurityType() {
            return this.securityType_;
        }

        public static SecurityListRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExchangeReal() {
            if (this.exchangeCase_ == 1) {
                this.exchangeCase_ = 0;
                this.exchange_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExchange() {
            this.exchangeCase_ = 0;
            this.exchange_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.SecurityListRequestOuterClass$1, reason: invalid class name */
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
