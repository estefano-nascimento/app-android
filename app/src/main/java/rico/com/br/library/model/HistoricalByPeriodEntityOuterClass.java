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
public final class HistoricalByPeriodEntityOuterClass {

    public interface HistoricalByPeriodEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private HistoricalByPeriodEntityOuterClass() {
    }

    public static final class HistoricalByPeriodEntity extends GeneratedMessageLite<HistoricalByPeriodEntity, Builder> implements HistoricalByPeriodEntityOrBuilder {
        public static final int BYADVISOR_FIELD_NUMBER = 6;
        private static final HistoricalByPeriodEntity DEFAULT_INSTANCE;
        public static final int ENDDATE_FIELD_NUMBER = 3;
        public static final int ENDUNIX_FIELD_NUMBER = 9;
        public static final int EXECUTION_FIELD_NUMBER = 4;
        public static final int INCLUSION_FIELD_NUMBER = 5;
        public static final int ORDSTATUS_FIELD_NUMBER = 7;
        private static volatile Parser<HistoricalByPeriodEntity> PARSER = null;
        public static final int STARTDATE_FIELD_NUMBER = 2;
        public static final int STATUNIX_FIELD_NUMBER = 8;
        public static final int STOCK_FIELD_NUMBER = 1;
        private boolean byAdvisor_;
        private long endDate_;
        private long endUnix_;
        private boolean execution_;
        private boolean inclusion_;
        private int ordStatus_;
        private long startDate_;
        private long statUnix_;
        private String stock_ = "";

        private HistoricalByPeriodEntity() {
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

        public static HistoricalByPeriodEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static HistoricalByPeriodEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HistoricalByPeriodEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HistoricalByPeriodEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HistoricalByPeriodEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HistoricalByPeriodEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HistoricalByPeriodEntity parseFrom(InputStream inputStream) throws IOException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HistoricalByPeriodEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HistoricalByPeriodEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HistoricalByPeriodEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HistoricalByPeriodEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoricalByPeriodEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HistoricalByPeriodEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HistoricalByPeriodEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoricalByPeriodEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(HistoricalByPeriodEntity historicalByPeriodEntity) {
            return DEFAULT_INSTANCE.createBuilder(historicalByPeriodEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<HistoricalByPeriodEntity, Builder> implements HistoricalByPeriodEntityOrBuilder {
            private Builder() {
                super(HistoricalByPeriodEntity.DEFAULT_INSTANCE);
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
                    return new HistoricalByPeriodEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0007\u0005\u0007\u0006\u0007\u0007\u0006\b\u0002\t\u0002", new Object[]{"stock_", "startDate_", "endDate_", "execution_", "inclusion_", "byAdvisor_", "ordStatus_", "statUnix_", "endUnix_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HistoricalByPeriodEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (HistoricalByPeriodEntity.class) {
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
            HistoricalByPeriodEntity historicalByPeriodEntity = new HistoricalByPeriodEntity();
            DEFAULT_INSTANCE = historicalByPeriodEntity;
            GeneratedMessageLite.registerDefaultInstance(HistoricalByPeriodEntity.class, historicalByPeriodEntity);
        }

        public static Parser<HistoricalByPeriodEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final String getStock() {
            return this.stock_;
        }

        public final long getStatUnix() {
            return this.statUnix_;
        }

        public final long getStartDate() {
            return this.startDate_;
        }

        public final int getOrdStatus() {
            return this.ordStatus_;
        }

        public final boolean getInclusion() {
            return this.inclusion_;
        }

        public final boolean getExecution() {
            return this.execution_;
        }

        public final long getEndUnix() {
            return this.endUnix_;
        }

        public final long getEndDate() {
            return this.endDate_;
        }

        public final boolean getByAdvisor() {
            return this.byAdvisor_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatUnix(long j) {
            this.statUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartDate(long j) {
            this.startDate_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrdStatus(int i) {
            this.ordStatus_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInclusion(boolean z) {
            this.inclusion_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExecution(boolean z) {
            this.execution_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndUnix(long j) {
            this.endUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndDate(long j) {
            this.endDate_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setByAdvisor(boolean z) {
            this.byAdvisor_ = z;
        }

        public static HistoricalByPeriodEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatUnix() {
            this.statUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartDate() {
            this.startDate_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrdStatus() {
            this.ordStatus_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInclusion() {
            this.inclusion_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExecution() {
            this.execution_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndUnix() {
            this.endUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndDate() {
            this.endDate_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearByAdvisor() {
            this.byAdvisor_ = false;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.HistoricalByPeriodEntityOuterClass$1, reason: invalid class name */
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
