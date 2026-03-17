package rico.com.br.library.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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
public final class FactorStressPublicationOuterClass {

    public interface FactorStressPublicationOrBuilder extends MessageLiteOrBuilder {
    }

    private FactorStressPublicationOuterClass() {
    }

    public static final class FactorStressPublication extends GeneratedMessageLite<FactorStressPublication, Builder> implements FactorStressPublicationOrBuilder {
        public static final int CODEFACTORCERM_FIELD_NUMBER = 4;
        private static final FactorStressPublication DEFAULT_INSTANCE;
        public static final int FACTORCERM_FIELD_NUMBER = 5;
        private static volatile Parser<FactorStressPublication> PARSER = null;
        public static final int STOCK_FIELD_NUMBER = 1;
        public static final int STRESS_FIELD_NUMBER = 2;
        public static final int VALUECERM_FIELD_NUMBER = 3;
        private int codeFactorCERM_;
        private int factorCERM_;
        private String stock_ = "";
        private double stress_;
        private double valueCerm_;

        private FactorStressPublication() {
        }

        public final ByteString getStockBytes() {
            return ByteString.copyFromUtf8(this.stock_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStock(String str) {
            this.stock_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStock() {
            this.stock_ = getDefaultInstance().getStock();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStockBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.stock_ = byteString.toStringUtf8();
        }

        public static FactorStressPublication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static FactorStressPublication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static FactorStressPublication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static FactorStressPublication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static FactorStressPublication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FactorStressPublication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static FactorStressPublication parseFrom(InputStream inputStream) throws IOException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FactorStressPublication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FactorStressPublication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FactorStressPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FactorStressPublication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FactorStressPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FactorStressPublication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static FactorStressPublication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FactorStressPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(FactorStressPublication factorStressPublication) {
            return DEFAULT_INSTANCE.createBuilder(factorStressPublication);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<FactorStressPublication, Builder> implements FactorStressPublicationOrBuilder {
            private Builder() {
                super(FactorStressPublication.DEFAULT_INSTANCE);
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
                    return new FactorStressPublication();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\u0000\u0003\u0000\u0004\u0004\u0005\u0006", new Object[]{"stock_", "stress_", "valueCerm_", "codeFactorCERM_", "factorCERM_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FactorStressPublication> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (FactorStressPublication.class) {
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
            FactorStressPublication factorStressPublication = new FactorStressPublication();
            DEFAULT_INSTANCE = factorStressPublication;
            GeneratedMessageLite.registerDefaultInstance(FactorStressPublication.class, factorStressPublication);
        }

        public static Parser<FactorStressPublication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final double getValueCerm() {
            return this.valueCerm_;
        }

        public final double getStress() {
            return this.stress_;
        }

        public final String getStock() {
            return this.stock_;
        }

        public final int getFactorCERM() {
            return this.factorCERM_;
        }

        public final int getCodeFactorCERM() {
            return this.codeFactorCERM_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValueCerm(double d) {
            this.valueCerm_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStress(double d) {
            this.stress_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFactorCERM(int i) {
            this.factorCERM_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCodeFactorCERM(int i) {
            this.codeFactorCERM_ = i;
        }

        public static FactorStressPublication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValueCerm() {
            this.valueCerm_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStress() {
            this.stress_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFactorCERM() {
            this.factorCERM_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCodeFactorCERM() {
            this.codeFactorCERM_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.FactorStressPublicationOuterClass$1, reason: invalid class name */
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
