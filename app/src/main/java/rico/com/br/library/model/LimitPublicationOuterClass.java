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
import rico.com.br.library.model.LimitEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class LimitPublicationOuterClass {

    public interface LimitPublicationOrBuilder extends MessageLiteOrBuilder {
    }

    private LimitPublicationOuterClass() {
    }

    public static final class LimitPublication extends GeneratedMessageLite<LimitPublication, Builder> implements LimitPublicationOrBuilder {
        private static final LimitPublication DEFAULT_INSTANCE;
        public static final int LIMIT_FIELD_NUMBER = 1;
        private static volatile Parser<LimitPublication> PARSER;
        private LimitEntityOuterClass.LimitEntity limit_;

        private LimitPublication() {
        }

        public final LimitEntityOuterClass.LimitEntity getLimit() {
            LimitEntityOuterClass.LimitEntity limitEntity = this.limit_;
            return limitEntity == null ? LimitEntityOuterClass.LimitEntity.getDefaultInstance() : limitEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLimit(LimitEntityOuterClass.LimitEntity limitEntity) {
            this.limit_ = limitEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeLimit(LimitEntityOuterClass.LimitEntity limitEntity) {
            LimitEntityOuterClass.LimitEntity limitEntity2 = this.limit_;
            if (limitEntity2 == null || limitEntity2 == LimitEntityOuterClass.LimitEntity.getDefaultInstance()) {
                this.limit_ = limitEntity;
            } else {
                this.limit_ = LimitEntityOuterClass.LimitEntity.newBuilder(this.limit_).mergeFrom(limitEntity).buildPartial();
            }
        }

        public static LimitPublication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static LimitPublication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LimitPublication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LimitPublication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LimitPublication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LimitPublication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LimitPublication parseFrom(InputStream inputStream) throws IOException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LimitPublication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LimitPublication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LimitPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LimitPublication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LimitPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LimitPublication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LimitPublication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LimitPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(LimitPublication limitPublication) {
            return DEFAULT_INSTANCE.createBuilder(limitPublication);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<LimitPublication, Builder> implements LimitPublicationOrBuilder {
            private Builder() {
                super(LimitPublication.DEFAULT_INSTANCE);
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
                    return new LimitPublication();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"limit_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LimitPublication> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LimitPublication.class) {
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
            LimitPublication limitPublication = new LimitPublication();
            DEFAULT_INSTANCE = limitPublication;
            GeneratedMessageLite.registerDefaultInstance(LimitPublication.class, limitPublication);
        }

        public static Parser<LimitPublication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasLimit() {
            return this.limit_ != null;
        }

        public static LimitPublication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLimit() {
            this.limit_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.LimitPublicationOuterClass$1, reason: invalid class name */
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
