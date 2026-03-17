package io.jsonwebtoken.lang;

/* JADX INFO: loaded from: classes10.dex */
public final class Classes {
    private static final ClassLoaderAccessor IsEnabledMessageCompanion = new ExceptionIgnoringAccessor() { // from class: io.jsonwebtoken.lang.Classes.1
        @Override // io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor
        protected final ClassLoader IsEnabledMessageCompanion() throws Throwable {
            return Thread.currentThread().getContextClassLoader();
        }
    };
    private static final ClassLoaderAccessor IsEnabledMessage = new ExceptionIgnoringAccessor() { // from class: io.jsonwebtoken.lang.Classes.2
        @Override // io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor
        protected final ClassLoader IsEnabledMessageCompanion() throws Throwable {
            return Classes.class.getClassLoader();
        }
    };
    private static final ClassLoaderAccessor ColorUtilsCompanion = new ExceptionIgnoringAccessor() { // from class: io.jsonwebtoken.lang.Classes.3
        @Override // io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor
        protected final ClassLoader IsEnabledMessageCompanion() throws Throwable {
            return ClassLoader.getSystemClassLoader();
        }
    };

    interface ClassLoaderAccessor {
        Class ColorUtilsCompanion(String str);
    }

    private Classes() {
    }

    public static <T> Class<T> ColorUtils(String str) throws UnknownClassException {
        Class clsColorUtilsCompanion = IsEnabledMessageCompanion.ColorUtilsCompanion(str);
        if (clsColorUtilsCompanion == null) {
            clsColorUtilsCompanion = IsEnabledMessage.ColorUtilsCompanion(str);
        }
        if (clsColorUtilsCompanion == null) {
            clsColorUtilsCompanion = ColorUtilsCompanion.ColorUtilsCompanion(str);
        }
        if (clsColorUtilsCompanion != null) {
            return clsColorUtilsCompanion;
        }
        StringBuilder sb = new StringBuilder("Unable to load class named [");
        sb.append(str);
        sb.append("] from the thread context, current, or system/application ClassLoaders.  All heuristics have been exhausted.  Class could not be found.");
        String string = sb.toString();
        if (str != null && str.startsWith("io.jsonwebtoken.impl")) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append("  Have you remembered to include the jjwt-impl.jar in your runtime classpath?");
            string = sb2.toString();
        }
        throw new UnknownClassException(string);
    }

    public static boolean FlutterError(String str) {
        try {
            ColorUtils(str);
            return true;
        } catch (UnknownClassException unused) {
            return false;
        }
    }

    public static <T> T IsEnabledMessageCompanion(String str) {
        return (T) IsEnabledMessageCompanion(ColorUtils(str));
    }

    public static <T> T IsEnabledMessageCompanion(Class<T> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Class method parameter cannot be null.");
        }
        try {
            return cls.newInstance();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Unable to instantiate class [");
            sb.append(cls.getName());
            sb.append("]");
            throw new InstantiationException(sb.toString(), e);
        }
    }

    static abstract class ExceptionIgnoringAccessor implements ClassLoaderAccessor {
        protected abstract ClassLoader IsEnabledMessageCompanion() throws Throwable;

        private ExceptionIgnoringAccessor() {
        }

        /* synthetic */ ExceptionIgnoringAccessor(byte b) {
            this();
        }

        @Override // io.jsonwebtoken.lang.Classes.ClassLoaderAccessor
        public final Class ColorUtilsCompanion(String str) {
            ClassLoader classLoaderIsEnabledMessage = IsEnabledMessage();
            if (classLoaderIsEnabledMessage != null) {
                try {
                    return classLoaderIsEnabledMessage.loadClass(str);
                } catch (ClassNotFoundException unused) {
                }
            }
            return null;
        }

        private ClassLoader IsEnabledMessage() {
            try {
                return IsEnabledMessageCompanion();
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
