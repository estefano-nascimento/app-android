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
public final class InformationEntityOuterClass {

    public interface InformationEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private InformationEntityOuterClass() {
    }

    public static final class InformationEntity extends GeneratedMessageLite<InformationEntity, Builder> implements InformationEntityOrBuilder {
        private static final InformationEntity DEFAULT_INSTANCE;
        private static volatile Parser<InformationEntity> PARSER = null;
        public static final int PHOTO_FIELD_NUMBER = 2;
        public static final int TRADINGUSER_FIELD_NUMBER = 3;
        public static final int USERLOGIN_FIELD_NUMBER = 5;
        public static final int USERNAME_FIELD_NUMBER = 1;
        public static final int USERTYPE_FIELD_NUMBER = 4;
        private int userType_;
        private String userName_ = "";
        private Internal.ProtobufList<ByteString> photo_ = emptyProtobufList();
        private String tradingUser_ = "";
        private String userLogin_ = "";

        private InformationEntity() {
        }

        public final ByteString getUserNameBytes() {
            return ByteString.copyFromUtf8(this.userName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserName(String str) {
            this.userName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUserName() {
            this.userName_ = getDefaultInstance().getUserName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserNameBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.userName_ = byteString.toStringUtf8();
        }

        public final int getPhotoCount() {
            return this.photo_.size();
        }

        public final ByteString getPhoto(int i) {
            return this.photo_.get(i);
        }

        private void ensurePhotoIsMutable() {
            Internal.ProtobufList<ByteString> protobufList = this.photo_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.photo_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhoto(int i, ByteString byteString) {
            ensurePhotoIsMutable();
            this.photo_.set(i, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPhoto(ByteString byteString) {
            ensurePhotoIsMutable();
            this.photo_.add(byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPhoto(Iterable<? extends ByteString> iterable) {
            ensurePhotoIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.photo_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhoto() {
            this.photo_ = emptyProtobufList();
        }

        public final ByteString getTradingUserBytes() {
            return ByteString.copyFromUtf8(this.tradingUser_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradingUser(String str) {
            this.tradingUser_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradingUser() {
            this.tradingUser_ = getDefaultInstance().getTradingUser();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradingUserBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.tradingUser_ = byteString.toStringUtf8();
        }

        public final ByteString getUserLoginBytes() {
            return ByteString.copyFromUtf8(this.userLogin_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserLogin(String str) {
            this.userLogin_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUserLogin() {
            this.userLogin_ = getDefaultInstance().getUserLogin();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserLoginBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.userLogin_ = byteString.toStringUtf8();
        }

        public static InformationEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InformationEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static InformationEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static InformationEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static InformationEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static InformationEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static InformationEntity parseFrom(InputStream inputStream) throws IOException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InformationEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static InformationEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (InformationEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InformationEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InformationEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static InformationEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static InformationEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InformationEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(InformationEntity informationEntity) {
            return DEFAULT_INSTANCE.createBuilder(informationEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<InformationEntity, Builder> implements InformationEntityOrBuilder {
            private Builder() {
                super(InformationEntity.DEFAULT_INSTANCE);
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
                    return new InformationEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001Ȉ\u0002\u001c\u0003Ȉ\u0004\u0004\u0005Ȉ", new Object[]{"userName_", "photo_", "tradingUser_", "userType_", "userLogin_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<InformationEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (InformationEntity.class) {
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
            InformationEntity informationEntity = new InformationEntity();
            DEFAULT_INSTANCE = informationEntity;
            GeneratedMessageLite.registerDefaultInstance(InformationEntity.class, informationEntity);
        }

        public static Parser<InformationEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final int getUserType() {
            return this.userType_;
        }

        public final String getUserName() {
            return this.userName_;
        }

        public final String getUserLogin() {
            return this.userLogin_;
        }

        public final String getTradingUser() {
            return this.tradingUser_;
        }

        public final List<ByteString> getPhotoList() {
            return this.photo_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserType(int i) {
            this.userType_ = i;
        }

        public static InformationEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUserType() {
            this.userType_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.InformationEntityOuterClass$1, reason: invalid class name */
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
