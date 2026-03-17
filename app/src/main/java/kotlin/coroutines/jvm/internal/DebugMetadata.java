package kotlin.coroutines.jvm.internal;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE})
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0012\b\u0081\u0002\u0018\u00002\u00020\u0001B\\\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004R\u0011\u0010\u0010\u001a\u00020\u00048\u0007¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00068\u0007¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00068\u0007¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0007¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0013\u001a\u00020\u00048\u0007¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0017\u001a\u00020\u00048\u0007¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0007¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00028\u0007¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lkotlin/coroutines/jvm/internal/DebugMetadata;", "", "", EventHubConstants.EventDataKeys.VERSION, "", "sourceFile", "", "lineNumbers", "", "localNames", "spilled", "indexToLabel", "methodName", InternalConst.EXTRA_CLASS_NAME, "FlutterError", "()Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "()[I", "IsEnabledMessageCompanion", "ColorUtils", "ToggleMessageCompanion", "()[Ljava/lang/String;", "ToggleMessage", "WakelockPlusApiCompanion", "()I", "Messages_gKt"}, k = 1, mv = {1, 9, 0}, xi = 48)
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(RetentionPolicy.RUNTIME)
public @interface DebugMetadata {
    String ColorUtils() default "";

    String ColorUtilsCompanion() default "";

    String FlutterError() default "";

    int[] IsEnabledMessage() default {};

    int[] IsEnabledMessageCompanion() default {};

    String[] ToggleMessage() default {};

    String[] ToggleMessageCompanion() default {};

    int WakelockPlusApiCompanion() default 1;
}
