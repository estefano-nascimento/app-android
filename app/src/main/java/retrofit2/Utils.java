package retrofit2;

import com.dynatrace.android.agent.Global;
import com.google.maps.android.BuildConfig;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
public final class Utils {
    static final Type[] IsEnabledMessageCompanion = new Type[0];

    private Utils() {
    }

    static RuntimeException IsEnabledMessage(Method method, String str, Object... objArr) {
        return ColorUtils(method, null, str, objArr);
    }

    static RuntimeException ColorUtils(Method method, @Nullable Throwable th, String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("\n    for method ");
        sb.append(method.getDeclaringClass().getSimpleName());
        sb.append(".");
        sb.append(method.getName());
        return new IllegalArgumentException(sb.toString(), th);
    }

    static RuntimeException ColorUtilsCompanion(Method method, Throwable th, int i, String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" (parameter #");
        sb.append(i + 1);
        sb.append(")");
        return ColorUtils(method, th, sb.toString(), objArr);
    }

    static RuntimeException FlutterError(Method method, int i, String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" (parameter #");
        sb.append(i + 1);
        sb.append(")");
        return ColorUtils(method, null, sb.toString(), objArr);
    }

    public static Class<?> IsEnabledMessage(Type type) {
        while (true) {
            Objects.requireNonNull(type, "type == null");
            if (type instanceof Class) {
                return (Class) type;
            }
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (!(rawType instanceof Class)) {
                    throw new IllegalArgumentException();
                }
                return (Class) rawType;
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(IsEnabledMessage(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            } else {
                StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
                sb.append(type);
                sb.append("> is of type ");
                sb.append(type.getClass().getName());
                throw new IllegalArgumentException(sb.toString());
            }
        }
    }

    static boolean FlutterError(Type type, Type type2) {
        while (type != type2) {
            if (type instanceof Class) {
                return type.equals(type2);
            }
            if (type instanceof ParameterizedType) {
                if (!(type2 instanceof ParameterizedType)) {
                    return false;
                }
                ParameterizedType parameterizedType = (ParameterizedType) type;
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                Type ownerType = parameterizedType.getOwnerType();
                Type ownerType2 = parameterizedType2.getOwnerType();
                return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
            }
            if (type instanceof GenericArrayType) {
                if (!(type2 instanceof GenericArrayType)) {
                    return false;
                }
                type = ((GenericArrayType) type).getGenericComponentType();
                type2 = ((GenericArrayType) type2).getGenericComponentType();
            } else {
                if (type instanceof WildcardType) {
                    if (!(type2 instanceof WildcardType)) {
                        return false;
                    }
                    WildcardType wildcardType = (WildcardType) type;
                    WildcardType wildcardType2 = (WildcardType) type2;
                    return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
                }
                if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) type;
                TypeVariable typeVariable2 = (TypeVariable) type2;
                return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034 A[LOOP:2: B:18:0x0034->B:28:0x0051, LOOP_START, PHI: r5
      0x0034: PHI (r5v2 java.lang.Class<?>) = (r5v1 java.lang.Class<?>), (r5v4 java.lang.Class<?>) binds: [B:17:0x0032, B:28:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.reflect.Type IsEnabledMessage(java.lang.reflect.Type r4, java.lang.Class<?> r5, java.lang.Class<?> r6) {
        /*
        L0:
            if (r6 != r5) goto L3
            return r4
        L3:
            boolean r4 = r6.isInterface()
            if (r4 == 0) goto L2e
            java.lang.Class[] r4 = r5.getInterfaces()
            int r0 = r4.length
            r1 = 0
        Lf:
            if (r1 >= r0) goto L2e
            r2 = r4[r1]
            if (r2 != r6) goto L1c
            java.lang.reflect.Type[] r4 = r5.getGenericInterfaces()
            r4 = r4[r1]
            return r4
        L1c:
            boolean r2 = r6.isAssignableFrom(r2)
            if (r2 == 0) goto L2b
            java.lang.reflect.Type[] r5 = r5.getGenericInterfaces()
            r5 = r5[r1]
            r4 = r4[r1]
            goto L4d
        L2b:
            int r1 = r1 + 1
            goto Lf
        L2e:
            boolean r4 = r5.isInterface()
            if (r4 != 0) goto L53
        L34:
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            if (r5 == r4) goto L53
            java.lang.Class r4 = r5.getSuperclass()
            if (r4 != r6) goto L43
            java.lang.reflect.Type r4 = r5.getGenericSuperclass()
            return r4
        L43:
            boolean r0 = r6.isAssignableFrom(r4)
            if (r0 == 0) goto L51
            java.lang.reflect.Type r5 = r5.getGenericSuperclass()
        L4d:
            r3 = r5
            r5 = r4
            r4 = r3
            goto L0
        L51:
            r5 = r4
            goto L34
        L53:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Utils.IsEnabledMessage(java.lang.reflect.Type, java.lang.Class, java.lang.Class):java.lang.reflect.Type");
    }

    static String IsEnabledMessageCompanion(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    static Type ColorUtils(Type type, Class<?> cls, Class<?> cls2) {
        if (!cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException();
        }
        return FlutterError(type, cls, IsEnabledMessage(type, cls, cls2));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.reflect.Type FlutterError(java.lang.reflect.Type r8, java.lang.Class<?> r9, java.lang.reflect.Type r10) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Utils.FlutterError(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type):java.lang.reflect.Type");
    }

    static void ColorUtilsCompanion(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    static boolean FlutterError(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    static ResponseBody ColorUtils(ResponseBody responseBody) throws IOException {
        Buffer buffer = new Buffer();
        responseBody.source().FlutterError(buffer);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), buffer);
    }

    public static Type ColorUtilsCompanion(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i < 0 || i >= actualTypeArguments.length) {
            StringBuilder sb = new StringBuilder("Index ");
            sb.append(i);
            sb.append(" not in range [0,");
            sb.append(actualTypeArguments.length);
            sb.append(") for ");
            sb.append(parameterizedType);
            throw new IllegalArgumentException(sb.toString());
        }
        Type type = actualTypeArguments[i];
        return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
    }

    static Type IsEnabledMessage(ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[0];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    static boolean FlutterError(@Nullable Type type) {
        while (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                    if (FlutterError(type2)) {
                        return true;
                    }
                }
                return false;
            }
            if (type instanceof GenericArrayType) {
                type = ((GenericArrayType) type).getGenericComponentType();
            } else {
                if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                    return true;
                }
                String name = type == null ? BuildConfig.TRAVIS : type.getClass().getName();
                StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
                sb.append(type);
                sb.append("> is of type ");
                sb.append(name);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return false;
    }

    static final class ParameterizedTypeImpl implements ParameterizedType {
        private final Type[] ColorUtilsCompanion;

        @Nullable
        private final Type FlutterError;
        private final Type IsEnabledMessage;

        ParameterizedTypeImpl(@Nullable Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                Utils.ColorUtilsCompanion(type3);
            }
            this.FlutterError = type;
            this.IsEnabledMessage = type2;
            this.ColorUtilsCompanion = (Type[]) typeArr.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.ColorUtilsCompanion.clone();
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && Utils.FlutterError(this, (ParameterizedType) obj);
        }

        public final int hashCode() {
            int iHashCode = Arrays.hashCode(this.ColorUtilsCompanion);
            int iHashCode2 = this.IsEnabledMessage.hashCode();
            Type type = this.FlutterError;
            return (iHashCode ^ iHashCode2) ^ (type != null ? type.hashCode() : 0);
        }

        public final String toString() {
            Type[] typeArr = this.ColorUtilsCompanion;
            if (typeArr.length == 0) {
                return Utils.IsEnabledMessageCompanion(this.IsEnabledMessage);
            }
            StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
            sb.append(Utils.IsEnabledMessageCompanion(this.IsEnabledMessage));
            sb.append("<");
            sb.append(Utils.IsEnabledMessageCompanion(this.ColorUtilsCompanion[0]));
            for (int i = 1; i < this.ColorUtilsCompanion.length; i++) {
                sb.append(", ");
                sb.append(Utils.IsEnabledMessageCompanion(this.ColorUtilsCompanion[i]));
            }
            sb.append(">");
            return sb.toString();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.IsEnabledMessage;
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public final Type getOwnerType() {
            return this.FlutterError;
        }
    }

    static final class GenericArrayTypeImpl implements GenericArrayType {
        private final Type IsEnabledMessageCompanion;

        GenericArrayTypeImpl(Type type) {
            this.IsEnabledMessageCompanion = type;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && Utils.FlutterError(this, (GenericArrayType) obj);
        }

        public final int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Utils.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
            sb.append(WeJson.EMPTY_ARR);
            return sb.toString();
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static final class WildcardTypeImpl implements WildcardType {

        @Nullable
        private final Type ColorUtils;
        private final Type FlutterError;

        WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            int length = typeArr.length;
            if (typeArr2.length == 1) {
                Utils.ColorUtilsCompanion(typeArr2[0]);
                if (typeArr[0] != Object.class) {
                    throw new IllegalArgumentException();
                }
                this.ColorUtils = typeArr2[0];
                this.FlutterError = Object.class;
                return;
            }
            Utils.ColorUtilsCompanion(typeArr[0]);
            this.ColorUtils = null;
            this.FlutterError = typeArr[0];
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.ColorUtils;
            return type != null ? new Type[]{type} : Utils.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && Utils.FlutterError(this, (WildcardType) obj);
        }

        public final int hashCode() {
            Type type = this.ColorUtils;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.FlutterError.hashCode() + 31);
        }

        public final String toString() {
            if (this.ColorUtils != null) {
                StringBuilder sb = new StringBuilder("? super ");
                sb.append(Utils.IsEnabledMessageCompanion(this.ColorUtils));
                return sb.toString();
            }
            if (this.FlutterError == Object.class) {
                return Global.QUESTION;
            }
            StringBuilder sb2 = new StringBuilder("? extends ");
            sb2.append(Utils.IsEnabledMessageCompanion(this.FlutterError));
            return sb2.toString();
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.FlutterError};
        }
    }

    static void IsEnabledMessage(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
