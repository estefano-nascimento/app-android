package kotlinx.serialization.json;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.annotation.AnnotationTarget;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes2.dex */
@Target({})
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\bB\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002R\u0019\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00048\u0007¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/serialization/json/JsonNames;", "", "", "names", "", "ColorUtilsCompanion", "()[Ljava/lang/String;", "ColorUtils", "Impl"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.PROPERTY})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonNames {
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    String[] getColorUtils();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0007XÆ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/serialization/json/JsonNames$Impl;", "Lkotlinx/serialization/json/JsonNames;", "<init>", "()V", "", "", "ColorUtilsCompanion", "()[Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Impl implements JsonNames {
        private final /* synthetic */ String[] ColorUtils;

        private Impl() {
        }

        @Override // kotlinx.serialization.json.JsonNames
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final /* synthetic */ String[] getColorUtils() {
            return this.ColorUtils;
        }
    }
}
