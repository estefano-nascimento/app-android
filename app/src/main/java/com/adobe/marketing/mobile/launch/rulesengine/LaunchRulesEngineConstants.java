package com.adobe.marketing.mobile.launch.rulesengine;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngineConstants;", "", "<init>", "()V", "", "LOG_TAG", "Ljava/lang/String;", "Transform"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaunchRulesEngineConstants {
    public static final LaunchRulesEngineConstants INSTANCE = new LaunchRulesEngineConstants();
    public static final String LOG_TAG = "LaunchRulesEngine";

    private LaunchRulesEngineConstants() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngineConstants$Transform;", "", "<init>", "()V", "", "TRANSFORM_TO_BOOL", "Ljava/lang/String;", "TRANSFORM_TO_DOUBLE", "TRANSFORM_TO_INT", "TRANSFORM_TO_STRING", "URL_ENCODING_FUNCTION"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Transform {
        public static final Transform INSTANCE = new Transform();
        public static final String TRANSFORM_TO_BOOL = "bool";
        public static final String TRANSFORM_TO_DOUBLE = "double";
        public static final String TRANSFORM_TO_INT = "int";
        public static final String TRANSFORM_TO_STRING = "string";
        public static final String URL_ENCODING_FUNCTION = "urlenc";

        private Transform() {
        }
    }
}
