package kotlinx.serialization.json;

import java.lang.annotation.ElementType;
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
@Target({ElementType.TYPE})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002R\u0011\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/serialization/json/JsonClassDiscriminator;", "", "", "discriminator", "ColorUtilsCompanion", "()Ljava/lang/String;", "FlutterError", "Impl"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonClassDiscriminator {
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    String getColorUtilsCompanion();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0007XÆ\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/serialization/json/JsonClassDiscriminator$Impl;", "Lkotlinx/serialization/json/JsonClassDiscriminator;", "<init>", "()V", "", "ColorUtilsCompanion", "()Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Impl implements JsonClassDiscriminator {
        private final /* synthetic */ String ColorUtilsCompanion;

        private Impl() {
        }

        @Override // kotlinx.serialization.json.JsonClassDiscriminator
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final /* synthetic */ String getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }
}
