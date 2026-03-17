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

/* JADX INFO: loaded from: classes6.dex */
public final class GenioSimulateResponseOuterClass {

    public interface GenioSimulateResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private GenioSimulateResponseOuterClass() {
    }

    public static final class GenioSimulateResponse extends GeneratedMessageLite<GenioSimulateResponse, Builder> implements GenioSimulateResponseOrBuilder {
        private static final GenioSimulateResponse DEFAULT_INSTANCE;
        public static final int ELAPSEDTIMEMS_FIELD_NUMBER = 8;
        private static volatile Parser<GenioSimulateResponse> PARSER = null;
        public static final int PODEOPERAR_FIELD_NUMBER = 1;
        public static final int POLICYLIMIT_FIELD_NUMBER = 6;
        public static final int PORTFOLIORISKWITHOPERATION_FIELD_NUMBER = 5;
        public static final int PORTFOLIORISK_FIELD_NUMBER = 4;
        public static final int PRODUTO_FIELD_NUMBER = 2;
        public static final int PROFILELIMIT_FIELD_NUMBER = 7;
        public static final int VALORINVESTIMENTOLIMIT_FIELD_NUMBER = 3;
        private float elapsedTimeMS_;
        private boolean podeOperar_;
        private int policyLimit_;
        private float portfolioRiskWithOperation_;
        private float portfolioRisk_;
        private String produto_ = "";
        private int profileLimit_;
        private float valorInvestimentoLimit_;

        private GenioSimulateResponse() {
        }

        public final ByteString getProdutoBytes() {
            return ByteString.copyFromUtf8(this.produto_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProduto(String str) {
            this.produto_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProduto() {
            this.produto_ = getDefaultInstance().getProduto();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProdutoBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.produto_ = byteString.toStringUtf8();
        }

        public static GenioSimulateResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static GenioSimulateResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GenioSimulateResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GenioSimulateResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GenioSimulateResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GenioSimulateResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GenioSimulateResponse parseFrom(InputStream inputStream) throws IOException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GenioSimulateResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GenioSimulateResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GenioSimulateResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GenioSimulateResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GenioSimulateResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GenioSimulateResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GenioSimulateResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GenioSimulateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(GenioSimulateResponse genioSimulateResponse) {
            return DEFAULT_INSTANCE.createBuilder(genioSimulateResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<GenioSimulateResponse, Builder> implements GenioSimulateResponseOrBuilder {
            private Builder() {
                super(GenioSimulateResponse.DEFAULT_INSTANCE);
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
                    return new GenioSimulateResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u0007\u0002Ȉ\u0003\u0001\u0004\u0001\u0005\u0001\u0006\u0004\u0007\u0004\b\u0001", new Object[]{"podeOperar_", "produto_", "valorInvestimentoLimit_", "portfolioRisk_", "portfolioRiskWithOperation_", "policyLimit_", "profileLimit_", "elapsedTimeMS_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GenioSimulateResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GenioSimulateResponse.class) {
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
            GenioSimulateResponse genioSimulateResponse = new GenioSimulateResponse();
            DEFAULT_INSTANCE = genioSimulateResponse;
            GeneratedMessageLite.registerDefaultInstance(GenioSimulateResponse.class, genioSimulateResponse);
        }

        public static Parser<GenioSimulateResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final float getValorInvestimentoLimit() {
            return this.valorInvestimentoLimit_;
        }

        public final int getProfileLimit() {
            return this.profileLimit_;
        }

        public final String getProduto() {
            return this.produto_;
        }

        public final float getPortfolioRiskWithOperation() {
            return this.portfolioRiskWithOperation_;
        }

        public final float getPortfolioRisk() {
            return this.portfolioRisk_;
        }

        public final int getPolicyLimit() {
            return this.policyLimit_;
        }

        public final boolean getPodeOperar() {
            return this.podeOperar_;
        }

        public final float getElapsedTimeMS() {
            return this.elapsedTimeMS_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValorInvestimentoLimit(float f) {
            this.valorInvestimentoLimit_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProfileLimit(int i) {
            this.profileLimit_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPortfolioRiskWithOperation(float f) {
            this.portfolioRiskWithOperation_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPortfolioRisk(float f) {
            this.portfolioRisk_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPolicyLimit(int i) {
            this.policyLimit_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPodeOperar(boolean z) {
            this.podeOperar_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setElapsedTimeMS(float f) {
            this.elapsedTimeMS_ = f;
        }

        public static GenioSimulateResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValorInvestimentoLimit() {
            this.valorInvestimentoLimit_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProfileLimit() {
            this.profileLimit_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPortfolioRiskWithOperation() {
            this.portfolioRiskWithOperation_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPortfolioRisk() {
            this.portfolioRisk_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPolicyLimit() {
            this.policyLimit_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPodeOperar() {
            this.podeOperar_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearElapsedTimeMS() {
            this.elapsedTimeMS_ = 0.0f;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.GenioSimulateResponseOuterClass$1, reason: invalid class name */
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
