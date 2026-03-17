package com.appsflyer.internal;

import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class AFi1oSDK {
    final Intent AFKeystoreWrapper;

    public AFi1oSDK(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.AFKeystoreWrapper = intent;
    }

    public final String AFInAppEventType(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<String> function0 = new Function0<String>() { // from class: com.appsflyer.internal.AFi1oSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return AFi1oSDK.this.AFKeystoreWrapper.getStringExtra(str);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        StringBuilder sb = new StringBuilder("Error while trying to read ");
        sb.append(str);
        sb.append(" extra from intent");
        return (String) AFInAppEventType(function0, sb.toString(), null, true);
    }

    public final boolean AFInAppEventParameterName(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.appsflyer.internal.AFi1oSDK.5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(AFi1oSDK.this.AFKeystoreWrapper.hasExtra(str));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        StringBuilder sb = new StringBuilder("Error while trying to check presence of ");
        sb.append(str);
        sb.append(" extra from intent");
        Boolean bool = (Boolean) AFInAppEventType(function0, sb.toString(), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Intent valueOf(final String str, final long j) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<Intent> function0 = new Function0<Intent>() { // from class: com.appsflyer.internal.AFi1oSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            public final Intent invoke() {
                return AFi1oSDK.this.AFKeystoreWrapper.putExtra(str, j);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        StringBuilder sb = new StringBuilder("Error while trying to write ");
        sb.append(str);
        sb.append(" extra to intent");
        return (Intent) AFInAppEventType(function0, sb.toString(), null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> T AFInAppEventType(kotlin.jvm.functions.Function0<? extends T> r7, java.lang.String r8, T r9, boolean r10) {
        /*
            r6 = this;
            android.content.Intent r0 = r6.AFKeystoreWrapper
            monitor-enter(r0)
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L11
            r1 = r6
            com.appsflyer.internal.AFi1oSDK r1 = (com.appsflyer.internal.AFi1oSDK) r1     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = r7.invoke()     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = kotlin.Result.m1872constructorimpl(r1)     // Catch: java.lang.Throwable -> L11
            goto L1c
        L11:
            r1 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r1 = kotlin.Result.m1872constructorimpl(r1)     // Catch: java.lang.Throwable -> L9e
        L1c:
            r2 = 2
            kotlin.reflect.KClass[] r2 = new kotlin.reflect.KClass[r2]     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<java.util.ConcurrentModificationException> r3 = java.util.ConcurrentModificationException.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)     // Catch: java.lang.Throwable -> L9e
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<java.lang.ArrayIndexOutOfBoundsException> r3 = java.lang.ArrayIndexOutOfBoundsException.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)     // Catch: java.lang.Throwable -> L9e
            r5 = 1
            r2[r5] = r3     // Catch: java.lang.Throwable -> L9e
            java.lang.Throwable r3 = kotlin.Result.m1875exceptionOrNullimpl(r1)     // Catch: java.lang.Throwable -> L9e
            if (r3 == 0) goto L64
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L58
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L58
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)     // Catch: java.lang.Throwable -> L58
            boolean r1 = kotlin.collections.ArraysKt.contains(r2, r1)     // Catch: java.lang.Throwable -> L58
            if (r1 == 0) goto L57
            if (r10 == 0) goto L4e
            java.lang.Object r7 = r6.AFInAppEventType(r7, r8, r9, r4)     // Catch: java.lang.Throwable -> L58
            goto L52
        L4e:
            com.appsflyer.AFLogger.afErrorLog(r8, r3, r4, r4)     // Catch: java.lang.Throwable -> L58
            r7 = r9
        L52:
            java.lang.Object r7 = kotlin.Result.m1872constructorimpl(r7)     // Catch: java.lang.Throwable -> L58
            goto L63
        L57:
            throw r3     // Catch: java.lang.Throwable -> L58
        L58:
            r7 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r7 = kotlin.Result.m1872constructorimpl(r7)     // Catch: java.lang.Throwable -> L9e
        L63:
            r1 = r7
        L64:
            kotlin.reflect.KClass[] r7 = new kotlin.reflect.KClass[r5]     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<java.lang.RuntimeException> r10 = java.lang.RuntimeException.class
            kotlin.reflect.KClass r10 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r10)     // Catch: java.lang.Throwable -> L9e
            r7[r4] = r10     // Catch: java.lang.Throwable -> L9e
            java.lang.Throwable r10 = kotlin.Result.m1875exceptionOrNullimpl(r1)     // Catch: java.lang.Throwable -> L9e
            if (r10 == 0) goto L99
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L8d
            java.lang.Class r1 = r10.getClass()     // Catch: java.lang.Throwable -> L8d
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)     // Catch: java.lang.Throwable -> L8d
            boolean r7 = kotlin.collections.ArraysKt.contains(r7, r1)     // Catch: java.lang.Throwable -> L8d
            if (r7 == 0) goto L8c
            com.appsflyer.AFLogger.afErrorLog(r8, r10, r4, r4)     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r7 = kotlin.Result.m1872constructorimpl(r9)     // Catch: java.lang.Throwable -> L8d
            goto L98
        L8c:
            throw r10     // Catch: java.lang.Throwable -> L8d
        L8d:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r7 = kotlin.Result.m1872constructorimpl(r7)     // Catch: java.lang.Throwable -> L9e
        L98:
            r1 = r7
        L99:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L9e
            monitor-exit(r0)
            return r1
        L9e:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1oSDK.AFInAppEventType(kotlin.jvm.functions.Function0, java.lang.String, java.lang.Object, boolean):java.lang.Object");
    }
}
