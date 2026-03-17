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
public final class ListLimitEntityKeyPairOuterClass {

    public interface ListLimitEntityKeyPairOrBuilder extends MessageLiteOrBuilder {
        LimitEntityOuterClass.LimitEntity getValue();
    }

    private ListLimitEntityKeyPairOuterClass() {
    }

    public static final class ListLimitEntityKeyPair extends GeneratedMessageLite<ListLimitEntityKeyPair, Builder> implements ListLimitEntityKeyPairOrBuilder {
        private static final ListLimitEntityKeyPair DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<ListLimitEntityKeyPair> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int key_;
        private LimitEntityOuterClass.LimitEntity value_;

        private ListLimitEntityKeyPair() {
        }

        @Override // rico.com.br.library.model.ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPairOrBuilder
        public final LimitEntityOuterClass.LimitEntity getValue() {
            LimitEntityOuterClass.LimitEntity limitEntity = this.value_;
            return limitEntity == null ? LimitEntityOuterClass.LimitEntity.getDefaultInstance() : limitEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(LimitEntityOuterClass.LimitEntity limitEntity) {
            this.value_ = limitEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeValue(LimitEntityOuterClass.LimitEntity limitEntity) {
            LimitEntityOuterClass.LimitEntity limitEntity2 = this.value_;
            if (limitEntity2 == null || limitEntity2 == LimitEntityOuterClass.LimitEntity.getDefaultInstance()) {
                this.value_ = limitEntity;
            } else {
                this.value_ = LimitEntityOuterClass.LimitEntity.newBuilder(this.value_).mergeFrom(limitEntity).buildPartial();
            }
        }

        public static ListLimitEntityKeyPair parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListLimitEntityKeyPair parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListLimitEntityKeyPair parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListLimitEntityKeyPair parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListLimitEntityKeyPair parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListLimitEntityKeyPair parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListLimitEntityKeyPair parseFrom(InputStream inputStream) throws IOException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListLimitEntityKeyPair parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListLimitEntityKeyPair parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListLimitEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListLimitEntityKeyPair parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListLimitEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListLimitEntityKeyPair parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListLimitEntityKeyPair parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListLimitEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListLimitEntityKeyPair listLimitEntityKeyPair) {
            return DEFAULT_INSTANCE.createBuilder(listLimitEntityKeyPair);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListLimitEntityKeyPair, Builder> implements ListLimitEntityKeyPairOrBuilder {
            private Builder() {
                super(ListLimitEntityKeyPair.DEFAULT_INSTANCE);
            }

            @Override // rico.com.br.library.model.ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPairOrBuilder
            public final LimitEntityOuterClass.LimitEntity getValue() {
                return ((ListLimitEntityKeyPair) this.instance).getValue();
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
                    return new ListLimitEntityKeyPair();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\t", new Object[]{"key_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListLimitEntityKeyPair> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListLimitEntityKeyPair.class) {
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
            ListLimitEntityKeyPair listLimitEntityKeyPair = new ListLimitEntityKeyPair();
            DEFAULT_INSTANCE = listLimitEntityKeyPair;
            GeneratedMessageLite.registerDefaultInstance(ListLimitEntityKeyPair.class, listLimitEntityKeyPair);
        }

        public static Parser<ListLimitEntityKeyPair> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasValue() {
            return this.value_ != null;
        }

        public final int getKey() {
            return this.key_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKey(int i) {
            this.key_ = i;
        }

        public static ListLimitEntityKeyPair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKey() {
            this.key_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListLimitEntityKeyPairOuterClass$1, reason: invalid class name */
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
