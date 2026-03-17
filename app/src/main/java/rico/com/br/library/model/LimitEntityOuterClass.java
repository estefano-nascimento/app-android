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
public final class LimitEntityOuterClass {

    public interface LimitEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private LimitEntityOuterClass() {
    }

    public static final class LimitEntity extends GeneratedMessageLite<LimitEntity, Builder> implements LimitEntityOrBuilder {
        public static final int CHECKSPECIAL_FIELD_NUMBER = 9;
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        public static final int CURRENTACCOUNTBALANCE_FIELD_NUMBER = 2;
        private static final LimitEntity DEFAULT_INSTANCE;
        public static final int DIRECTIONALHAZARD_FIELD_NUMBER = 5;
        public static final int EXPOSITION_FIELD_NUMBER = 8;
        public static final int HEDGE_FIELD_NUMBER = 6;
        private static volatile Parser<LimitEntity> PARSER = null;
        public static final int TOTALPATRIMONY_FIELD_NUMBER = 4;
        public static final int WARRANTIESAVAILABLE_FIELD_NUMBER = 3;
        public static final int WARRANTIESUSED_FIELD_NUMBER = 7;
        private double checkSpecial_;
        private int clientCode_;
        private double currentAccountBalance_;
        private double directionalHazard_;
        private double exposition_;
        private double hedge_;
        private double totalPatrimony_;
        private double warrantiesAvailable_;
        private double warrantiesUsed_;

        private LimitEntity() {
        }

        public static LimitEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static LimitEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LimitEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LimitEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LimitEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LimitEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LimitEntity parseFrom(InputStream inputStream) throws IOException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LimitEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LimitEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LimitEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LimitEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LimitEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LimitEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LimitEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LimitEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(LimitEntity limitEntity) {
            return DEFAULT_INSTANCE.createBuilder(limitEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<LimitEntity, Builder> implements LimitEntityOrBuilder {
            private Builder() {
                super(LimitEntity.DEFAULT_INSTANCE);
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
                    return new LimitEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u0006\u0002\u0000\u0003\u0000\u0004\u0000\u0005\u0000\u0006\u0000\u0007\u0000\b\u0000\t\u0000", new Object[]{"clientCode_", "currentAccountBalance_", "warrantiesAvailable_", "totalPatrimony_", "directionalHazard_", "hedge_", "warrantiesUsed_", "exposition_", "checkSpecial_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LimitEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LimitEntity.class) {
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
            LimitEntity limitEntity = new LimitEntity();
            DEFAULT_INSTANCE = limitEntity;
            GeneratedMessageLite.registerDefaultInstance(LimitEntity.class, limitEntity);
        }

        public static Parser<LimitEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final double getWarrantiesUsed() {
            return this.warrantiesUsed_;
        }

        public final double getWarrantiesAvailable() {
            return this.warrantiesAvailable_;
        }

        public final double getTotalPatrimony() {
            return this.totalPatrimony_;
        }

        public final double getHedge() {
            return this.hedge_;
        }

        public final double getExposition() {
            return this.exposition_;
        }

        public final double getDirectionalHazard() {
            return this.directionalHazard_;
        }

        public final double getCurrentAccountBalance() {
            return this.currentAccountBalance_;
        }

        public final int getClientCode() {
            return this.clientCode_;
        }

        public final double getCheckSpecial() {
            return this.checkSpecial_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWarrantiesUsed(double d) {
            this.warrantiesUsed_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWarrantiesAvailable(double d) {
            this.warrantiesAvailable_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalPatrimony(double d) {
            this.totalPatrimony_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHedge(double d) {
            this.hedge_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExposition(double d) {
            this.exposition_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDirectionalHazard(double d) {
            this.directionalHazard_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentAccountBalance(double d) {
            this.currentAccountBalance_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(int i) {
            this.clientCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCheckSpecial(double d) {
            this.checkSpecial_ = d;
        }

        public static LimitEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWarrantiesUsed() {
            this.warrantiesUsed_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWarrantiesAvailable() {
            this.warrantiesAvailable_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTotalPatrimony() {
            this.totalPatrimony_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHedge() {
            this.hedge_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExposition() {
            this.exposition_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDirectionalHazard() {
            this.directionalHazard_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentAccountBalance() {
            this.currentAccountBalance_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCheckSpecial() {
            this.checkSpecial_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.LimitEntityOuterClass$1, reason: invalid class name */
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
