package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.internal.util.UrlEncoder;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.rulesengine.Transformer;
import com.adobe.marketing.mobile.rulesengine.TransformerBlock;
import com.adobe.marketing.mobile.rulesengine.Transforming;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRuleTransformer;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/rulesengine/Transformer;", "transformer", "", "addConsequenceTransform", "(Lcom/adobe/marketing/mobile/rulesengine/Transformer;)V", "addTypeTransform", "Lcom/adobe/marketing/mobile/rulesengine/Transforming;", "createTransforming", "()Lcom/adobe/marketing/mobile/rulesengine/Transforming;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaunchRuleTransformer {
    public static final LaunchRuleTransformer INSTANCE = new LaunchRuleTransformer();

    private LaunchRuleTransformer() {
    }

    public final Transforming createTransforming() {
        Transformer transformer = new Transformer();
        addConsequenceTransform(transformer);
        addTypeTransform(transformer);
        return transformer;
    }

    private final void addConsequenceTransform(Transformer transformer) {
        transformer.register(LaunchRulesEngineConstants.Transform.URL_ENCODING_FUNCTION, new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda4
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addConsequenceTransform$lambda$0(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addConsequenceTransform$lambda$0(Object obj) {
        return obj instanceof String ? UrlEncoder.urlEncode((String) obj) : obj;
    }

    private final void addTypeTransform(Transformer transformer) {
        transformer.register("int", new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$1(obj);
            }
        });
        transformer.register("string", new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$2(obj);
            }
        });
        transformer.register("double", new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$3(obj);
            }
        });
        transformer.register("bool", new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$4(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$1(Object obj) {
        if (obj instanceof String) {
            Intrinsics.checkNotNullExpressionValue(obj, "");
            Integer intOrNull = StringsKt.toIntOrNull((String) obj);
            return intOrNull == null ? obj : intOrNull;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof Boolean)) {
            return obj;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "");
        return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$2(Object obj) {
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$3(Object obj) {
        if (obj instanceof String) {
            Intrinsics.checkNotNullExpressionValue(obj, "");
            Double doubleOrNull = StringsKt.toDoubleOrNull((String) obj);
            return doubleOrNull == null ? obj : doubleOrNull;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof Boolean)) {
            return obj;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "");
        return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$4(Object obj) {
        if (obj instanceof String) {
            return Boolean.valueOf(Boolean.parseBoolean((String) obj));
        }
        if (!(obj instanceof Number)) {
            return obj;
        }
        Number number = (Number) obj;
        return Boolean.valueOf(number.longValue() == 1 && number.doubleValue() == 1.0d);
    }
}
