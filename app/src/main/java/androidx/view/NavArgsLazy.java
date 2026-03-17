package androidx.view;

import android.os.Bundle;
import androidx.view.NavArgs;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00028\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015"}, d2 = {"Landroidx/navigation/NavArgsLazy;", "Landroidx/navigation/NavArgs;", "Args", "Lkotlin/Lazy;", "Lkotlin/reflect/KClass;", "p0", "Lkotlin/Function0;", "Landroid/os/Bundle;", "p1", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)V", "", "isInitialized", "()Z", "FlutterError", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "ColorUtils", "Landroidx/navigation/NavArgs;", "IsEnabledMessage", "Lkotlin/reflect/KClass;", "()Landroidx/navigation/NavArgs;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavArgsLazy<Args extends NavArgs> implements Lazy<Args> {
    private Args ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<Bundle> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final KClass<Args> FlutterError;

    public NavArgsLazy(KClass<Args> kClass, Function0<Bundle> function0) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.FlutterError = kClass;
        this.IsEnabledMessageCompanion = function0;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final Args getValue() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Args args = this.ColorUtils;
        if (args != null) {
            return args;
        }
        Bundle bundleInvoke = this.IsEnabledMessageCompanion.invoke();
        Method method = NavArgsLazyKt.ColorUtils().get(this.FlutterError);
        if (method == null) {
            Class javaClass = JvmClassMappingKt.getJavaClass((KClass) this.FlutterError);
            Class<Bundle>[] clsArrIsEnabledMessage = NavArgsLazyKt.IsEnabledMessage();
            method = javaClass.getMethod("fromBundle", (Class[]) Arrays.copyOf(clsArrIsEnabledMessage, clsArrIsEnabledMessage.length));
            NavArgsLazyKt.ColorUtils().put(this.FlutterError, method);
            Intrinsics.checkNotNullExpressionValue(method, "");
        }
        Object objInvoke = method.invoke(null, bundleInvoke);
        if (objInvoke == null) {
            throw new NullPointerException("null cannot be cast to non-null type Args of androidx.navigation.NavArgsLazy");
        }
        Args args2 = (Args) objInvoke;
        this.ColorUtils = args2;
        return args2;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.ColorUtils != null;
    }
}
