package androidx.window.reflection;

import com.appsamurai.storyly.exoplayer2.core.offline.DownloadService;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00052\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u0007*\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0015\u001a\u00020\u0007*\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0000¢\u0006\u0004\b\u0015\u0010\u0018R\u0018\u0010\u001b\u001a\u00020\u0007*\u00020\u00138AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a"}, d2 = {"Landroidx/window/reflection/ReflectionUtils;", "", "<init>", "()V", "Lkotlin/Function0;", "Ljava/lang/Class;", "classLoader", "", "checkIsPresent$window_release", "(Lkotlin/jvm/functions/Function0;)Z", "implementation", DownloadService.KEY_REQUIREMENTS, "validateImplementation$window_release", "(Ljava/lang/Class;Ljava/lang/Class;)Z", "", "errorMessage", "block", "validateReflection$window_release", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z", "Ljava/lang/reflect/Method;", "clazz", "doesReturn$window_release", "(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z", "Lkotlin/reflect/KClass;", "(Ljava/lang/reflect/Method;Lkotlin/reflect/KClass;)Z", "isPublic$window_release", "(Ljava/lang/reflect/Method;)Z", "isPublic"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ReflectionUtils {
    public static final ReflectionUtils INSTANCE = new ReflectionUtils();

    private ReflectionUtils() {
    }

    public final boolean checkIsPresent$window_release(Function0<? extends Class<?>> classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "");
        try {
            classLoader.invoke();
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean validateReflection$window_release$default(String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return validateReflection$window_release(str, function0);
    }

    @JvmStatic
    public static final boolean validateReflection$window_release(String errorMessage, Function0<Boolean> block) {
        Intrinsics.checkNotNullParameter(block, "");
        try {
            return block.invoke().booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    public final boolean isPublic$window_release(Method method) {
        Intrinsics.checkNotNullParameter(method, "");
        return Modifier.isPublic(method.getModifiers());
    }

    public final boolean doesReturn$window_release(Method method, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(method, "");
        Intrinsics.checkNotNullParameter(kClass, "");
        return doesReturn$window_release(method, JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public final boolean doesReturn$window_release(Method method, Class<?> cls) {
        Intrinsics.checkNotNullParameter(method, "");
        Intrinsics.checkNotNullParameter(cls, "");
        return method.getReturnType().equals(cls);
    }

    public final boolean validateImplementation$window_release(final Class<?> implementation, Class<?> requirements) {
        Intrinsics.checkNotNullParameter(implementation, "");
        Intrinsics.checkNotNullParameter(requirements, "");
        Method[] methods = requirements.getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "");
        for (final Method method : methods) {
            StringBuilder sb = new StringBuilder();
            sb.append(implementation.getName());
            sb.append('#');
            sb.append(method.getName());
            sb.append(" is not valid");
            if (!validateReflection$window_release(sb.toString(), new Function0<Boolean>() { // from class: androidx.window.reflection.ReflectionUtils$validateImplementation$1$1
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Boolean invoke() throws java.lang.NoSuchMethodException {
                    /*
                        r4 = this;
                        java.lang.Class<?> r0 = r1
                        java.lang.reflect.Method r1 = r2
                        java.lang.String r1 = r1.getName()
                        java.lang.reflect.Method r2 = r2
                        java.lang.Class[] r2 = r2.getParameterTypes()
                        int r3 = r2.length
                        java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
                        java.lang.Class[] r2 = (java.lang.Class[]) r2
                        java.lang.reflect.Method r0 = r0.getMethod(r1, r2)
                        androidx.window.reflection.ReflectionUtils r1 = androidx.window.reflection.ReflectionUtils.INSTANCE
                        java.lang.String r2 = ""
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                        boolean r1 = r1.isPublic$window_release(r0)
                        if (r1 == 0) goto L39
                        androidx.window.reflection.ReflectionUtils r1 = androidx.window.reflection.ReflectionUtils.INSTANCE
                        java.lang.reflect.Method r3 = r2
                        java.lang.Class r3 = r3.getReturnType()
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
                        boolean r0 = r1.doesReturn$window_release(r0, r3)
                        if (r0 == 0) goto L39
                        r0 = 1
                        goto L3a
                    L39:
                        r0 = 0
                    L3a:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.window.reflection.ReflectionUtils$validateImplementation$1$1.invoke():java.lang.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            })) {
                return false;
            }
        }
        return true;
    }
}
