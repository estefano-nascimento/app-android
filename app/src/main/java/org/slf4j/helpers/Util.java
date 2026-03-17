package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes5.dex */
public final class Util {
    private static boolean IsEnabledMessage = false;
    private static ClassContextSecurityManager IsEnabledMessageCompanion;

    private Util() {
    }

    public static String IsEnabledMessage(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null input");
        }
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static boolean FlutterError(String str) {
        String strIsEnabledMessage = IsEnabledMessage(str);
        if (strIsEnabledMessage == null) {
            return false;
        }
        return strIsEnabledMessage.equalsIgnoreCase("true");
    }

    static final class ClassContextSecurityManager extends SecurityManager {
        private ClassContextSecurityManager() {
        }

        /* synthetic */ ClassContextSecurityManager(byte b) {
            this();
        }

        @Override // java.lang.SecurityManager
        protected final Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    private static ClassContextSecurityManager ColorUtilsCompanion() {
        try {
            return new ClassContextSecurityManager((byte) 0);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static Class<?> IsEnabledMessageCompanion() {
        int i;
        ClassContextSecurityManager classContextSecurityManagerColorUtilsCompanion = IsEnabledMessageCompanion;
        if (classContextSecurityManagerColorUtilsCompanion == null) {
            if (IsEnabledMessage) {
                classContextSecurityManagerColorUtilsCompanion = null;
            } else {
                classContextSecurityManagerColorUtilsCompanion = ColorUtilsCompanion();
                IsEnabledMessageCompanion = classContextSecurityManagerColorUtilsCompanion;
                IsEnabledMessage = true;
            }
        }
        if (classContextSecurityManagerColorUtilsCompanion == null) {
            return null;
        }
        Class<?>[] classContext = classContextSecurityManagerColorUtilsCompanion.getClassContext();
        String name = Util.class.getName();
        int i2 = 0;
        while (i2 < classContext.length && !name.equals(classContext[i2].getName())) {
            i2++;
        }
        if (i2 >= classContext.length || (i = i2 + 2) >= classContext.length) {
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i];
    }

    public static final void FlutterError(String str, Throwable th) {
        System.err.println(str);
        System.err.println("Reported exception:");
        th.printStackTrace();
    }

    public static final void ColorUtilsCompanion(String str) {
        PrintStream printStream = System.err;
        StringBuilder sb = new StringBuilder("SLF4J: ");
        sb.append(str);
        printStream.println(sb.toString());
    }
}
