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
import rico.com.br.library.model.SubscribersOuterClass;

/* JADX INFO: loaded from: classes11.dex */
public final class SubscriberRequestOuterClass {

    public interface SubscriberRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private SubscriberRequestOuterClass() {
    }

    public static final class SubscriberRequest extends GeneratedMessageLite<SubscriberRequest, Builder> implements SubscriberRequestOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 1;
        private static final SubscriberRequest DEFAULT_INSTANCE;
        private static volatile Parser<SubscriberRequest> PARSER = null;
        public static final int SUBSCRIBERS_FIELD_NUMBER = 2;
        private int action_;
        private SubscribersOuterClass.Subscribers subscribers_;

        private SubscriberRequest() {
        }

        public final SubscribersOuterClass.Subscribers getSubscribers() {
            SubscribersOuterClass.Subscribers subscribers = this.subscribers_;
            return subscribers == null ? SubscribersOuterClass.Subscribers.getDefaultInstance() : subscribers;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubscribers(SubscribersOuterClass.Subscribers subscribers) {
            this.subscribers_ = subscribers;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSubscribers(SubscribersOuterClass.Subscribers subscribers) {
            SubscribersOuterClass.Subscribers subscribers2 = this.subscribers_;
            if (subscribers2 == null || subscribers2 == SubscribersOuterClass.Subscribers.getDefaultInstance()) {
                this.subscribers_ = subscribers;
            } else {
                this.subscribers_ = SubscribersOuterClass.Subscribers.newBuilder(this.subscribers_).mergeFrom(subscribers).buildPartial();
            }
        }

        public static SubscriberRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SubscriberRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SubscriberRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SubscriberRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SubscriberRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SubscriberRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SubscriberRequest parseFrom(InputStream inputStream) throws IOException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubscriberRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubscriberRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SubscriberRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubscriberRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscriberRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubscriberRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SubscriberRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscriberRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SubscriberRequest subscriberRequest) {
            return DEFAULT_INSTANCE.createBuilder(subscriberRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SubscriberRequest, Builder> implements SubscriberRequestOrBuilder {
            private Builder() {
                super(SubscriberRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessageCompanion(int i) {
                copyOnWrite();
                ((SubscriberRequest) this.instance).setAction(i);
                return this;
            }

            public final Builder FlutterError(SubscribersOuterClass.Subscribers subscribers) {
                copyOnWrite();
                ((SubscriberRequest) this.instance).setSubscribers(subscribers);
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
                    return new SubscriberRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\t", new Object[]{"action_", "subscribers_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubscriberRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SubscriberRequest.class) {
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
            SubscriberRequest subscriberRequest = new SubscriberRequest();
            DEFAULT_INSTANCE = subscriberRequest;
            GeneratedMessageLite.registerDefaultInstance(SubscriberRequest.class, subscriberRequest);
        }

        public static Parser<SubscriberRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasSubscribers() {
            return this.subscribers_ != null;
        }

        public final int getAction() {
            return this.action_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(int i) {
            this.action_ = i;
        }

        public static SubscriberRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSubscribers() {
            this.subscribers_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.SubscriberRequestOuterClass$1, reason: invalid class name */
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
