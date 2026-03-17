package rico.com.br.library.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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
public final class ProviderConnectionEntityOuterClass {

    public interface ProviderConnectionEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private ProviderConnectionEntityOuterClass() {
    }

    public static final class ProviderConnectionEntity extends GeneratedMessageLite<ProviderConnectionEntity, Builder> implements ProviderConnectionEntityOrBuilder {
        public static final int ACCESSTOKENURL_FIELD_NUMBER = 10;
        public static final int AUTHORIZEURL_FIELD_NUMBER = 9;
        public static final int BRAND_FIELD_NUMBER = 4;
        public static final int CLIENTID_FIELD_NUMBER = 13;
        public static final int CLIENTSECRET_FIELD_NUMBER = 14;
        private static final ProviderConnectionEntity DEFAULT_INSTANCE;
        public static final int EXCLUDECLIENTIDANDSECRETINTOKENREFRESH_FIELD_NUMBER = 21;
        public static final int EXCLUDECLIENTIDINTOKENREQUEST_FIELD_NUMBER = 20;
        public static final int EXCLUDECLIENTSECRETINTOKENREQUEST_FIELD_NUMBER = 19;
        public static final int ICONHEIGHT_FIELD_NUMBER = 7;
        public static final int ICONWEIGHT_FIELD_NUMBER = 8;
        public static final int ICON_FIELD_NUMBER = 6;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int INCLUDEREDIRECTURLINREFRESHTOKENREQUEST_FIELD_NUMBER = 18;
        public static final int INCLUDEREDIRECTURLINTOKENREQUEST_FIELD_NUMBER = 17;
        public static final int INCLUDESTATEINAUTHORIZE_FIELD_NUMBER = 16;
        public static final int ISOPERATOR_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 5;
        private static volatile Parser<ProviderConnectionEntity> PARSER = null;
        public static final int REDIRECTURL_FIELD_NUMBER = 12;
        public static final int REFRESHAUTHORIZATIONBASICAUTHHEADER_FIELD_NUMBER = 23;
        public static final int REVOKEURL_FIELD_NUMBER = 11;
        public static final int SCOPES_FIELD_NUMBER = 15;
        public static final int SEPARATOR_FIELD_NUMBER = 24;
        public static final int TOKENAUTHORIZATIONBASICAUTHHEADER_FIELD_NUMBER = 22;
        public static final int URLLITE_FIELD_NUMBER = 3;
        private int brand_;
        private boolean excludeClientIdAndSecretInTokenRefresh_;
        private boolean excludeClientIdInTokenRequest_;
        private boolean excludeClientSecretInTokenRequest_;
        private double iconHeight_;
        private double iconWeight_;
        private int id_;
        private boolean includeRedirectUrlInRefreshTokenRequest_;
        private boolean includeRedirectUrlInTokenRequest_;
        private boolean includeStateInAuthorize_;
        private boolean isOperator_;
        private boolean refreshAuthorizationBasicAuthHeader_;
        private boolean tokenAuthorizationBasicAuthHeader_;
        private Internal.ProtobufList<String> urlLite_ = GeneratedMessageLite.emptyProtobufList();
        private String name_ = "";
        private Internal.ProtobufList<ByteString> icon_ = emptyProtobufList();
        private String authorizeUrl_ = "";
        private String accessTokenUrl_ = "";
        private String revokeUrl_ = "";
        private String redirectUrl_ = "";
        private String clientId_ = "";
        private String clientSecret_ = "";
        private Internal.ProtobufList<String> scopes_ = GeneratedMessageLite.emptyProtobufList();
        private String separator_ = "";

        private ProviderConnectionEntity() {
        }

        public final int getUrlLiteCount() {
            return this.urlLite_.size();
        }

        public final String getUrlLite(int i) {
            return this.urlLite_.get(i);
        }

        public final ByteString getUrlLiteBytes(int i) {
            return ByteString.copyFromUtf8(this.urlLite_.get(i));
        }

        private void ensureUrlLiteIsMutable() {
            Internal.ProtobufList<String> protobufList = this.urlLite_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.urlLite_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUrlLite(int i, String str) {
            ensureUrlLiteIsMutable();
            this.urlLite_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUrlLite(String str) {
            ensureUrlLiteIsMutable();
            this.urlLite_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUrlLite(Iterable<String> iterable) {
            ensureUrlLiteIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.urlLite_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUrlLite() {
            this.urlLite_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUrlLiteBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            ensureUrlLiteIsMutable();
            this.urlLite_.add(byteString.toStringUtf8());
        }

        public final ByteString getNameBytes() {
            return ByteString.copyFromUtf8(this.name_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.name_ = byteString.toStringUtf8();
        }

        public final int getIconCount() {
            return this.icon_.size();
        }

        public final ByteString getIcon(int i) {
            return this.icon_.get(i);
        }

        private void ensureIconIsMutable() {
            Internal.ProtobufList<ByteString> protobufList = this.icon_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.icon_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIcon(int i, ByteString byteString) {
            ensureIconIsMutable();
            this.icon_.set(i, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addIcon(ByteString byteString) {
            ensureIconIsMutable();
            this.icon_.add(byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllIcon(Iterable<? extends ByteString> iterable) {
            ensureIconIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.icon_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIcon() {
            this.icon_ = emptyProtobufList();
        }

        public final ByteString getAuthorizeUrlBytes() {
            return ByteString.copyFromUtf8(this.authorizeUrl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAuthorizeUrl(String str) {
            this.authorizeUrl_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAuthorizeUrl() {
            this.authorizeUrl_ = getDefaultInstance().getAuthorizeUrl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAuthorizeUrlBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.authorizeUrl_ = byteString.toStringUtf8();
        }

        public final ByteString getAccessTokenUrlBytes() {
            return ByteString.copyFromUtf8(this.accessTokenUrl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccessTokenUrl(String str) {
            this.accessTokenUrl_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAccessTokenUrl() {
            this.accessTokenUrl_ = getDefaultInstance().getAccessTokenUrl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccessTokenUrlBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.accessTokenUrl_ = byteString.toStringUtf8();
        }

        public final ByteString getRevokeUrlBytes() {
            return ByteString.copyFromUtf8(this.revokeUrl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRevokeUrl(String str) {
            this.revokeUrl_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRevokeUrl() {
            this.revokeUrl_ = getDefaultInstance().getRevokeUrl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRevokeUrlBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.revokeUrl_ = byteString.toStringUtf8();
        }

        public final ByteString getRedirectUrlBytes() {
            return ByteString.copyFromUtf8(this.redirectUrl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRedirectUrl(String str) {
            this.redirectUrl_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRedirectUrl() {
            this.redirectUrl_ = getDefaultInstance().getRedirectUrl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRedirectUrlBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.redirectUrl_ = byteString.toStringUtf8();
        }

        public final ByteString getClientIdBytes() {
            return ByteString.copyFromUtf8(this.clientId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientId(String str) {
            this.clientId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientId() {
            this.clientId_ = getDefaultInstance().getClientId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientIdBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.clientId_ = byteString.toStringUtf8();
        }

        public final ByteString getClientSecretBytes() {
            return ByteString.copyFromUtf8(this.clientSecret_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientSecret(String str) {
            this.clientSecret_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientSecret() {
            this.clientSecret_ = getDefaultInstance().getClientSecret();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientSecretBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.clientSecret_ = byteString.toStringUtf8();
        }

        public final int getScopesCount() {
            return this.scopes_.size();
        }

        public final String getScopes(int i) {
            return this.scopes_.get(i);
        }

        public final ByteString getScopesBytes(int i) {
            return ByteString.copyFromUtf8(this.scopes_.get(i));
        }

        private void ensureScopesIsMutable() {
            Internal.ProtobufList<String> protobufList = this.scopes_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.scopes_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScopes(int i, String str) {
            ensureScopesIsMutable();
            this.scopes_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addScopes(String str) {
            ensureScopesIsMutable();
            this.scopes_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllScopes(Iterable<String> iterable) {
            ensureScopesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.scopes_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScopes() {
            this.scopes_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addScopesBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            ensureScopesIsMutable();
            this.scopes_.add(byteString.toStringUtf8());
        }

        public final ByteString getSeparatorBytes() {
            return ByteString.copyFromUtf8(this.separator_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSeparator(String str) {
            this.separator_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSeparator() {
            this.separator_ = getDefaultInstance().getSeparator();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSeparatorBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.separator_ = byteString.toStringUtf8();
        }

        public static ProviderConnectionEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ProviderConnectionEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ProviderConnectionEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ProviderConnectionEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ProviderConnectionEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ProviderConnectionEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ProviderConnectionEntity parseFrom(InputStream inputStream) throws IOException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ProviderConnectionEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ProviderConnectionEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ProviderConnectionEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ProviderConnectionEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ProviderConnectionEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ProviderConnectionEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ProviderConnectionEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ProviderConnectionEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ProviderConnectionEntity providerConnectionEntity) {
            return DEFAULT_INSTANCE.createBuilder(providerConnectionEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ProviderConnectionEntity, Builder> implements ProviderConnectionEntityOrBuilder {
            private Builder() {
                super(ProviderConnectionEntity.DEFAULT_INSTANCE);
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
                    return new ProviderConnectionEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0018\u0000\u0000\u0001\u0018\u0018\u0000\u0003\u0000\u0001\u0004\u0002\u0007\u0003Ț\u0004\u0004\u0005Ȉ\u0006\u001c\u0007\u0000\b\u0000\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000eȈ\u000fȚ\u0010\u0007\u0011\u0007\u0012\u0007\u0013\u0007\u0014\u0007\u0015\u0007\u0016\u0007\u0017\u0007\u0018Ȉ", new Object[]{"id_", "isOperator_", "urlLite_", "brand_", "name_", "icon_", "iconHeight_", "iconWeight_", "authorizeUrl_", "accessTokenUrl_", "revokeUrl_", "redirectUrl_", "clientId_", "clientSecret_", "scopes_", "includeStateInAuthorize_", "includeRedirectUrlInTokenRequest_", "includeRedirectUrlInRefreshTokenRequest_", "excludeClientSecretInTokenRequest_", "excludeClientIdInTokenRequest_", "excludeClientIdAndSecretInTokenRefresh_", "tokenAuthorizationBasicAuthHeader_", "refreshAuthorizationBasicAuthHeader_", "separator_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ProviderConnectionEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ProviderConnectionEntity.class) {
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
            ProviderConnectionEntity providerConnectionEntity = new ProviderConnectionEntity();
            DEFAULT_INSTANCE = providerConnectionEntity;
            GeneratedMessageLite.registerDefaultInstance(ProviderConnectionEntity.class, providerConnectionEntity);
        }

        public static Parser<ProviderConnectionEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<String> getUrlLiteList() {
            return this.urlLite_;
        }

        public final boolean getTokenAuthorizationBasicAuthHeader() {
            return this.tokenAuthorizationBasicAuthHeader_;
        }

        public final String getSeparator() {
            return this.separator_;
        }

        public final List<String> getScopesList() {
            return this.scopes_;
        }

        public final String getRevokeUrl() {
            return this.revokeUrl_;
        }

        public final boolean getRefreshAuthorizationBasicAuthHeader() {
            return this.refreshAuthorizationBasicAuthHeader_;
        }

        public final String getRedirectUrl() {
            return this.redirectUrl_;
        }

        public final String getName() {
            return this.name_;
        }

        public final boolean getIsOperator() {
            return this.isOperator_;
        }

        public final boolean getIncludeStateInAuthorize() {
            return this.includeStateInAuthorize_;
        }

        public final boolean getIncludeRedirectUrlInTokenRequest() {
            return this.includeRedirectUrlInTokenRequest_;
        }

        public final boolean getIncludeRedirectUrlInRefreshTokenRequest() {
            return this.includeRedirectUrlInRefreshTokenRequest_;
        }

        public final int getId() {
            return this.id_;
        }

        public final double getIconWeight() {
            return this.iconWeight_;
        }

        public final List<ByteString> getIconList() {
            return this.icon_;
        }

        public final double getIconHeight() {
            return this.iconHeight_;
        }

        public final boolean getExcludeClientSecretInTokenRequest() {
            return this.excludeClientSecretInTokenRequest_;
        }

        public final boolean getExcludeClientIdInTokenRequest() {
            return this.excludeClientIdInTokenRequest_;
        }

        public final boolean getExcludeClientIdAndSecretInTokenRefresh() {
            return this.excludeClientIdAndSecretInTokenRefresh_;
        }

        public final String getClientSecret() {
            return this.clientSecret_;
        }

        public final String getClientId() {
            return this.clientId_;
        }

        public final int getBrand() {
            return this.brand_;
        }

        public final String getAuthorizeUrl() {
            return this.authorizeUrl_;
        }

        public final String getAccessTokenUrl() {
            return this.accessTokenUrl_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTokenAuthorizationBasicAuthHeader(boolean z) {
            this.tokenAuthorizationBasicAuthHeader_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRefreshAuthorizationBasicAuthHeader(boolean z) {
            this.refreshAuthorizationBasicAuthHeader_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsOperator(boolean z) {
            this.isOperator_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIncludeStateInAuthorize(boolean z) {
            this.includeStateInAuthorize_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIncludeRedirectUrlInTokenRequest(boolean z) {
            this.includeRedirectUrlInTokenRequest_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIncludeRedirectUrlInRefreshTokenRequest(boolean z) {
            this.includeRedirectUrlInRefreshTokenRequest_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(int i) {
            this.id_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIconWeight(double d) {
            this.iconWeight_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIconHeight(double d) {
            this.iconHeight_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExcludeClientSecretInTokenRequest(boolean z) {
            this.excludeClientSecretInTokenRequest_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExcludeClientIdInTokenRequest(boolean z) {
            this.excludeClientIdInTokenRequest_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExcludeClientIdAndSecretInTokenRefresh(boolean z) {
            this.excludeClientIdAndSecretInTokenRefresh_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBrand(int i) {
            this.brand_ = i;
        }

        public static ProviderConnectionEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTokenAuthorizationBasicAuthHeader() {
            this.tokenAuthorizationBasicAuthHeader_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRefreshAuthorizationBasicAuthHeader() {
            this.refreshAuthorizationBasicAuthHeader_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsOperator() {
            this.isOperator_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIncludeStateInAuthorize() {
            this.includeStateInAuthorize_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIncludeRedirectUrlInTokenRequest() {
            this.includeRedirectUrlInTokenRequest_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIncludeRedirectUrlInRefreshTokenRequest() {
            this.includeRedirectUrlInRefreshTokenRequest_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIconWeight() {
            this.iconWeight_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIconHeight() {
            this.iconHeight_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExcludeClientSecretInTokenRequest() {
            this.excludeClientSecretInTokenRequest_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExcludeClientIdInTokenRequest() {
            this.excludeClientIdInTokenRequest_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExcludeClientIdAndSecretInTokenRefresh() {
            this.excludeClientIdAndSecretInTokenRefresh_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBrand() {
            this.brand_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ProviderConnectionEntityOuterClass$1, reason: invalid class name */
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
