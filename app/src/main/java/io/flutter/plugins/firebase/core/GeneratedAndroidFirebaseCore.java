package io.flutter.plugins.firebase.core;

import android.util.Log;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class GeneratedAndroidFirebaseCore {

    /* JADX INFO: renamed from: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ boolean $assertionsDisabled = false;
    }

    public interface Result<T> {
        void error(Throwable th);

        void success(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<Object> wrapError(Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        StringBuilder sb = new StringBuilder("Cause: ");
        sb.append(th.getCause());
        sb.append(", Stacktrace: ");
        sb.append(Log.getStackTraceString(th));
        arrayList.add(sb.toString());
        return arrayList;
    }

    public static final class PigeonFirebaseOptions {
        private String androidClientId;
        private String apiKey;
        private String appGroupId;
        private String appId;
        private String authDomain;
        private String databaseURL;
        private String deepLinkURLScheme;
        private String iosBundleId;
        private String iosClientId;
        private String measurementId;
        private String messagingSenderId;
        private String projectId;
        private String storageBucket;
        private String trackingId;

        public final void setApiKey(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
            }
            this.apiKey = str;
        }

        public final void setAppId(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"appId\" is null.");
            }
            this.appId = str;
        }

        public final void setMessagingSenderId(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
            }
            this.messagingSenderId = str;
        }

        public final void setProjectId(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"projectId\" is null.");
            }
            this.projectId = str;
        }

        private PigeonFirebaseOptions() {
        }

        public static final class Builder {
            private String androidClientId;
            private String apiKey;
            private String appGroupId;
            private String appId;
            private String authDomain;
            private String databaseURL;
            private String deepLinkURLScheme;
            private String iosBundleId;
            private String iosClientId;
            private String measurementId;
            private String messagingSenderId;
            private String projectId;
            private String storageBucket;
            private String trackingId;

            public final PigeonFirebaseOptions build() {
                PigeonFirebaseOptions pigeonFirebaseOptions = new PigeonFirebaseOptions();
                pigeonFirebaseOptions.setApiKey(this.apiKey);
                pigeonFirebaseOptions.setAppId(this.appId);
                pigeonFirebaseOptions.setMessagingSenderId(this.messagingSenderId);
                pigeonFirebaseOptions.setProjectId(this.projectId);
                pigeonFirebaseOptions.setAuthDomain(this.authDomain);
                pigeonFirebaseOptions.setDatabaseURL(this.databaseURL);
                pigeonFirebaseOptions.setStorageBucket(this.storageBucket);
                pigeonFirebaseOptions.setMeasurementId(this.measurementId);
                pigeonFirebaseOptions.setTrackingId(this.trackingId);
                pigeonFirebaseOptions.setDeepLinkURLScheme(this.deepLinkURLScheme);
                pigeonFirebaseOptions.setAndroidClientId(this.androidClientId);
                pigeonFirebaseOptions.setIosClientId(this.iosClientId);
                pigeonFirebaseOptions.setIosBundleId(this.iosBundleId);
                pigeonFirebaseOptions.setAppGroupId(this.appGroupId);
                return pigeonFirebaseOptions;
            }

            public final Builder setTrackingId(String str) {
                this.trackingId = str;
                return this;
            }

            public final Builder setStorageBucket(String str) {
                this.storageBucket = str;
                return this;
            }

            public final Builder setProjectId(String str) {
                this.projectId = str;
                return this;
            }

            public final Builder setMessagingSenderId(String str) {
                this.messagingSenderId = str;
                return this;
            }

            public final Builder setMeasurementId(String str) {
                this.measurementId = str;
                return this;
            }

            public final Builder setIosClientId(String str) {
                this.iosClientId = str;
                return this;
            }

            public final Builder setIosBundleId(String str) {
                this.iosBundleId = str;
                return this;
            }

            public final Builder setDeepLinkURLScheme(String str) {
                this.deepLinkURLScheme = str;
                return this;
            }

            public final Builder setDatabaseURL(String str) {
                this.databaseURL = str;
                return this;
            }

            public final Builder setAuthDomain(String str) {
                this.authDomain = str;
                return this;
            }

            public final Builder setAppId(String str) {
                this.appId = str;
                return this;
            }

            public final Builder setAppGroupId(String str) {
                this.appGroupId = str;
                return this;
            }

            public final Builder setApiKey(String str) {
                this.apiKey = str;
                return this;
            }

            public final Builder setAndroidClientId(String str) {
                this.androidClientId = str;
                return this;
            }
        }

        final ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(14);
            arrayList.add(this.apiKey);
            arrayList.add(this.appId);
            arrayList.add(this.messagingSenderId);
            arrayList.add(this.projectId);
            arrayList.add(this.authDomain);
            arrayList.add(this.databaseURL);
            arrayList.add(this.storageBucket);
            arrayList.add(this.measurementId);
            arrayList.add(this.trackingId);
            arrayList.add(this.deepLinkURLScheme);
            arrayList.add(this.androidClientId);
            arrayList.add(this.iosClientId);
            arrayList.add(this.iosBundleId);
            arrayList.add(this.appGroupId);
            return arrayList;
        }

        static PigeonFirebaseOptions fromList(ArrayList<Object> arrayList) {
            PigeonFirebaseOptions pigeonFirebaseOptions = new PigeonFirebaseOptions();
            pigeonFirebaseOptions.setApiKey((String) arrayList.get(0));
            pigeonFirebaseOptions.setAppId((String) arrayList.get(1));
            pigeonFirebaseOptions.setMessagingSenderId((String) arrayList.get(2));
            pigeonFirebaseOptions.setProjectId((String) arrayList.get(3));
            pigeonFirebaseOptions.setAuthDomain((String) arrayList.get(4));
            pigeonFirebaseOptions.setDatabaseURL((String) arrayList.get(5));
            pigeonFirebaseOptions.setStorageBucket((String) arrayList.get(6));
            pigeonFirebaseOptions.setMeasurementId((String) arrayList.get(7));
            pigeonFirebaseOptions.setTrackingId((String) arrayList.get(8));
            pigeonFirebaseOptions.setDeepLinkURLScheme((String) arrayList.get(9));
            pigeonFirebaseOptions.setAndroidClientId((String) arrayList.get(10));
            pigeonFirebaseOptions.setIosClientId((String) arrayList.get(11));
            pigeonFirebaseOptions.setIosBundleId((String) arrayList.get(12));
            pigeonFirebaseOptions.setAppGroupId((String) arrayList.get(13));
            return pigeonFirebaseOptions;
        }

        public final void setTrackingId(String str) {
            this.trackingId = str;
        }

        public final void setStorageBucket(String str) {
            this.storageBucket = str;
        }

        public final void setMeasurementId(String str) {
            this.measurementId = str;
        }

        public final void setIosClientId(String str) {
            this.iosClientId = str;
        }

        public final void setIosBundleId(String str) {
            this.iosBundleId = str;
        }

        public final void setDeepLinkURLScheme(String str) {
            this.deepLinkURLScheme = str;
        }

        public final void setDatabaseURL(String str) {
            this.databaseURL = str;
        }

        public final void setAuthDomain(String str) {
            this.authDomain = str;
        }

        public final void setAppGroupId(String str) {
            this.appGroupId = str;
        }

        public final void setAndroidClientId(String str) {
            this.androidClientId = str;
        }

        public final String getTrackingId() {
            return this.trackingId;
        }

        public final String getStorageBucket() {
            return this.storageBucket;
        }

        public final String getProjectId() {
            return this.projectId;
        }

        public final String getMessagingSenderId() {
            return this.messagingSenderId;
        }

        public final String getMeasurementId() {
            return this.measurementId;
        }

        public final String getIosClientId() {
            return this.iosClientId;
        }

        public final String getIosBundleId() {
            return this.iosBundleId;
        }

        public final String getDeepLinkURLScheme() {
            return this.deepLinkURLScheme;
        }

        public final String getDatabaseURL() {
            return this.databaseURL;
        }

        public final String getAuthDomain() {
            return this.authDomain;
        }

        public final String getAppId() {
            return this.appId;
        }

        public final String getAppGroupId() {
            return this.appGroupId;
        }

        public final String getApiKey() {
            return this.apiKey;
        }

        public final String getAndroidClientId() {
            return this.androidClientId;
        }
    }

    public static final class PigeonInitializeResponse {
        private Boolean isAutomaticDataCollectionEnabled;
        private String name;
        private PigeonFirebaseOptions options;
        private Map<String, Object> pluginConstants;

        public final void setName(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            this.name = str;
        }

        public final void setOptions(PigeonFirebaseOptions pigeonFirebaseOptions) {
            if (pigeonFirebaseOptions == null) {
                throw new IllegalStateException("Nonnull field \"options\" is null.");
            }
            this.options = pigeonFirebaseOptions;
        }

        public final void setPluginConstants(Map<String, Object> map) {
            if (map == null) {
                throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
            }
            this.pluginConstants = map;
        }

        private PigeonInitializeResponse() {
        }

        public static final class Builder {
            private Boolean isAutomaticDataCollectionEnabled;
            private String name;
            private PigeonFirebaseOptions options;
            private Map<String, Object> pluginConstants;

            public final PigeonInitializeResponse build() {
                PigeonInitializeResponse pigeonInitializeResponse = new PigeonInitializeResponse();
                pigeonInitializeResponse.setName(this.name);
                pigeonInitializeResponse.setOptions(this.options);
                pigeonInitializeResponse.setIsAutomaticDataCollectionEnabled(this.isAutomaticDataCollectionEnabled);
                pigeonInitializeResponse.setPluginConstants(this.pluginConstants);
                return pigeonInitializeResponse;
            }

            public final Builder setPluginConstants(Map<String, Object> map) {
                this.pluginConstants = map;
                return this;
            }

            public final Builder setOptions(PigeonFirebaseOptions pigeonFirebaseOptions) {
                this.options = pigeonFirebaseOptions;
                return this;
            }

            public final Builder setName(String str) {
                this.name = str;
                return this;
            }

            public final Builder setIsAutomaticDataCollectionEnabled(Boolean bool) {
                this.isAutomaticDataCollectionEnabled = bool;
                return this;
            }
        }

        final ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(4);
            arrayList.add(this.name);
            PigeonFirebaseOptions pigeonFirebaseOptions = this.options;
            arrayList.add(pigeonFirebaseOptions == null ? null : pigeonFirebaseOptions.toList());
            arrayList.add(this.isAutomaticDataCollectionEnabled);
            arrayList.add(this.pluginConstants);
            return arrayList;
        }

        static PigeonInitializeResponse fromList(ArrayList<Object> arrayList) {
            PigeonInitializeResponse pigeonInitializeResponse = new PigeonInitializeResponse();
            pigeonInitializeResponse.setName((String) arrayList.get(0));
            Object obj = arrayList.get(1);
            pigeonInitializeResponse.setOptions(obj == null ? null : PigeonFirebaseOptions.fromList((ArrayList) obj));
            pigeonInitializeResponse.setIsAutomaticDataCollectionEnabled((Boolean) arrayList.get(2));
            pigeonInitializeResponse.setPluginConstants((Map) arrayList.get(3));
            return pigeonInitializeResponse;
        }

        public final void setIsAutomaticDataCollectionEnabled(Boolean bool) {
            this.isAutomaticDataCollectionEnabled = bool;
        }

        public final Map<String, Object> getPluginConstants() {
            return this.pluginConstants;
        }

        public final PigeonFirebaseOptions getOptions() {
            return this.options;
        }

        public final String getName() {
            return this.name;
        }

        public final Boolean getIsAutomaticDataCollectionEnabled() {
            return this.isAutomaticDataCollectionEnabled;
        }
    }

    static class FirebaseCoreHostApiCodec extends StandardMessageCodec {
        public static final FirebaseCoreHostApiCodec INSTANCE = new FirebaseCoreHostApiCodec();

        private FirebaseCoreHostApiCodec() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public Object readValueOfType(byte b, ByteBuffer byteBuffer) {
            if (b == -128) {
                return PigeonFirebaseOptions.fromList((ArrayList) readValue(byteBuffer));
            }
            if (b == -127) {
                return PigeonInitializeResponse.fromList((ArrayList) readValue(byteBuffer));
            }
            return super.readValueOfType(b, byteBuffer);
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) throws IOException {
            if (obj instanceof PigeonFirebaseOptions) {
                byteArrayOutputStream.write(128);
                writeValue(byteArrayOutputStream, ((PigeonFirebaseOptions) obj).toList());
            } else if (obj instanceof PigeonInitializeResponse) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_AC3);
                writeValue(byteArrayOutputStream, ((PigeonInitializeResponse) obj).toList());
            } else {
                super.writeValue(byteArrayOutputStream, obj);
            }
        }
    }

    public interface FirebaseCoreHostApi {
        static /* synthetic */ int $desugar$clinit;

        void initializeApp(String str, PigeonFirebaseOptions pigeonFirebaseOptions, Result<PigeonInitializeResponse> result);

        void initializeCore(Result<List<PigeonInitializeResponse>> result);

        void optionsFromResource(Result<PigeonFirebaseOptions> result);

        static {
            boolean z = AnonymousClass2.$assertionsDisabled;
        }

        /* JADX INFO: renamed from: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseCoreHostApi$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static MessageCodec<Object> getCodec() {
                return FirebaseCoreHostApiCodec.INSTANCE;
            }

            public static void setup(BinaryMessenger binaryMessenger, final FirebaseCoreHostApi firebaseCoreHostApi) {
                BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeApp", getCodec());
                if (firebaseCoreHostApi != null) {
                    basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseCoreHostApi$$ExternalSyntheticLambda0
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.CC.lambda$setup$0(firebaseCoreHostApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel.setMessageHandler(null);
                }
                BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeCore", getCodec());
                if (firebaseCoreHostApi != null) {
                    basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseCoreHostApi$$ExternalSyntheticLambda1
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.CC.lambda$setup$1(firebaseCoreHostApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel2.setMessageHandler(null);
                }
                BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FirebaseCoreHostApi.optionsFromResource", getCodec());
                if (firebaseCoreHostApi != null) {
                    basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseCoreHostApi$$ExternalSyntheticLambda2
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.CC.lambda$setup$2(firebaseCoreHostApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel3.setMessageHandler(null);
                }
            }

            public static /* synthetic */ void lambda$setup$0(FirebaseCoreHostApi firebaseCoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                try {
                    ArrayList arrayList2 = (ArrayList) obj;
                    if (!AnonymousClass2.$assertionsDisabled && arrayList2 == null) {
                        throw new AssertionError();
                    }
                    String str = (String) arrayList2.get(0);
                    if (str == null) {
                        throw new NullPointerException("appNameArg unexpectedly null.");
                    }
                    PigeonFirebaseOptions pigeonFirebaseOptions = (PigeonFirebaseOptions) arrayList2.get(1);
                    if (pigeonFirebaseOptions == null) {
                        throw new NullPointerException("initializeAppRequestArg unexpectedly null.");
                    }
                    firebaseCoreHostApi.initializeApp(str, pigeonFirebaseOptions, new Result<PigeonInitializeResponse>() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.1
                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void success(PigeonInitializeResponse pigeonInitializeResponse) {
                            arrayList.add(0, pigeonInitializeResponse);
                            reply.reply(arrayList);
                        }

                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void error(Throwable th) {
                            reply.reply(GeneratedAndroidFirebaseCore.wrapError(th));
                        }
                    });
                } catch (Error | RuntimeException e) {
                    reply.reply(GeneratedAndroidFirebaseCore.wrapError(e));
                }
            }

            public static /* synthetic */ void lambda$setup$1(FirebaseCoreHostApi firebaseCoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                try {
                    firebaseCoreHostApi.initializeCore(new Result<List<PigeonInitializeResponse>>() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.2
                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void success(List<PigeonInitializeResponse> list) {
                            arrayList.add(0, list);
                            reply.reply(arrayList);
                        }

                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void error(Throwable th) {
                            reply.reply(GeneratedAndroidFirebaseCore.wrapError(th));
                        }
                    });
                } catch (Error | RuntimeException e) {
                    reply.reply(GeneratedAndroidFirebaseCore.wrapError(e));
                }
            }

            public static /* synthetic */ void lambda$setup$2(FirebaseCoreHostApi firebaseCoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                try {
                    firebaseCoreHostApi.optionsFromResource(new Result<PigeonFirebaseOptions>() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.3
                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void success(PigeonFirebaseOptions pigeonFirebaseOptions) {
                            arrayList.add(0, pigeonFirebaseOptions);
                            reply.reply(arrayList);
                        }

                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void error(Throwable th) {
                            reply.reply(GeneratedAndroidFirebaseCore.wrapError(th));
                        }
                    });
                } catch (Error | RuntimeException e) {
                    reply.reply(GeneratedAndroidFirebaseCore.wrapError(e));
                }
            }

            static {
                int i = FirebaseCoreHostApi.$desugar$clinit;
            }
        }
    }

    public interface FirebaseAppHostApi {
        void delete(String str, Result<Void> result);

        void setAutomaticDataCollectionEnabled(String str, Boolean bool, Result<Void> result);

        void setAutomaticResourceManagementEnabled(String str, Boolean bool, Result<Void> result);

        /* JADX INFO: renamed from: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseAppHostApi$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static MessageCodec<Object> getCodec() {
                return new StandardMessageCodec();
            }

            public static void setup(BinaryMessenger binaryMessenger, final FirebaseAppHostApi firebaseAppHostApi) {
                BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticDataCollectionEnabled", getCodec());
                if (firebaseAppHostApi != null) {
                    basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseAppHostApi$$ExternalSyntheticLambda0
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            GeneratedAndroidFirebaseCore.FirebaseAppHostApi.CC.lambda$setup$0(firebaseAppHostApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel.setMessageHandler(null);
                }
                BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticResourceManagementEnabled", getCodec());
                if (firebaseAppHostApi != null) {
                    basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseAppHostApi$$ExternalSyntheticLambda1
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            GeneratedAndroidFirebaseCore.FirebaseAppHostApi.CC.lambda$setup$1(firebaseAppHostApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel2.setMessageHandler(null);
                }
                BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FirebaseAppHostApi.delete", getCodec());
                if (firebaseAppHostApi != null) {
                    basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$FirebaseAppHostApi$$ExternalSyntheticLambda2
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            GeneratedAndroidFirebaseCore.FirebaseAppHostApi.CC.lambda$setup$2(firebaseAppHostApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel3.setMessageHandler(null);
                }
            }

            public static /* synthetic */ void lambda$setup$0(FirebaseAppHostApi firebaseAppHostApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                try {
                    ArrayList arrayList2 = (ArrayList) obj;
                    if (!AnonymousClass2.$assertionsDisabled && arrayList2 == null) {
                        throw new AssertionError();
                    }
                    String str = (String) arrayList2.get(0);
                    if (str == null) {
                        throw new NullPointerException("appNameArg unexpectedly null.");
                    }
                    Boolean bool = (Boolean) arrayList2.get(1);
                    if (bool == null) {
                        throw new NullPointerException("enabledArg unexpectedly null.");
                    }
                    firebaseAppHostApi.setAutomaticDataCollectionEnabled(str, bool, new Result<Void>() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseAppHostApi.1
                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void success(Void r3) {
                            arrayList.add(0, null);
                            reply.reply(arrayList);
                        }

                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void error(Throwable th) {
                            reply.reply(GeneratedAndroidFirebaseCore.wrapError(th));
                        }
                    });
                } catch (Error | RuntimeException e) {
                    reply.reply(GeneratedAndroidFirebaseCore.wrapError(e));
                }
            }

            public static /* synthetic */ void lambda$setup$1(FirebaseAppHostApi firebaseAppHostApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                try {
                    ArrayList arrayList2 = (ArrayList) obj;
                    if (!AnonymousClass2.$assertionsDisabled && arrayList2 == null) {
                        throw new AssertionError();
                    }
                    String str = (String) arrayList2.get(0);
                    if (str == null) {
                        throw new NullPointerException("appNameArg unexpectedly null.");
                    }
                    Boolean bool = (Boolean) arrayList2.get(1);
                    if (bool == null) {
                        throw new NullPointerException("enabledArg unexpectedly null.");
                    }
                    firebaseAppHostApi.setAutomaticResourceManagementEnabled(str, bool, new Result<Void>() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseAppHostApi.2
                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void success(Void r3) {
                            arrayList.add(0, null);
                            reply.reply(arrayList);
                        }

                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void error(Throwable th) {
                            reply.reply(GeneratedAndroidFirebaseCore.wrapError(th));
                        }
                    });
                } catch (Error | RuntimeException e) {
                    reply.reply(GeneratedAndroidFirebaseCore.wrapError(e));
                }
            }

            public static /* synthetic */ void lambda$setup$2(FirebaseAppHostApi firebaseAppHostApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                try {
                    ArrayList arrayList2 = (ArrayList) obj;
                    if (!AnonymousClass2.$assertionsDisabled && arrayList2 == null) {
                        throw new AssertionError();
                    }
                    String str = (String) arrayList2.get(0);
                    if (str == null) {
                        throw new NullPointerException("appNameArg unexpectedly null.");
                    }
                    firebaseAppHostApi.delete(str, new Result<Void>() { // from class: io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseAppHostApi.3
                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void success(Void r3) {
                            arrayList.add(0, null);
                            reply.reply(arrayList);
                        }

                        @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.Result
                        public void error(Throwable th) {
                            reply.reply(GeneratedAndroidFirebaseCore.wrapError(th));
                        }
                    });
                } catch (Error | RuntimeException e) {
                    reply.reply(GeneratedAndroidFirebaseCore.wrapError(e));
                }
            }
        }
    }
}
