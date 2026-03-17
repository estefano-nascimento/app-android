package com.appsflyer.internal;

import android.content.Context;
import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1eSDK;
import com.appsflyer.internal.AFd1lSDK;
import com.dynatrace.android.agent.Global;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public final class AFd1gSDK implements AFd1jSDK {
    private final AFd1nSDK valueOf;

    public AFd1gSDK(AFd1nSDK aFd1nSDK) {
        Intrinsics.checkNotNullParameter(aFd1nSDK, "");
        this.valueOf = aFd1nSDK;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    public final String AFInAppEventParameterName(Throwable th, String str) {
        String str2;
        File file;
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        synchronized (this) {
            File fileValueOf = valueOf();
            str2 = null;
            if (fileValueOf != null) {
                file = new File(fileValueOf, "6.12.6");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } else {
                file = null;
            }
            if (file != null) {
                try {
                    Intrinsics.checkNotNullParameter(th, "");
                    Intrinsics.checkNotNullParameter(str, "");
                    StringBuilder sb = new StringBuilder();
                    Intrinsics.checkNotNullParameter(th, "");
                    String name = th.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "");
                    sb.append(name);
                    sb.append(": ");
                    sb.append(str);
                    String string = sb.toString();
                    Intrinsics.checkNotNullParameter(th, "");
                    Intrinsics.checkNotNullParameter(th, "");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(th);
                    sb2.append('\n');
                    sb2.append(CollectionsKt.joinToString$default(AFd1eSDK.AFInAppEventType(th), Global.NEWLINE, null, null, 0, null, AFd1eSDK.AnonymousClass5.AFInAppEventParameterName, 30, null));
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullParameter(string2, "");
                    AFd1lSDK aFd1lSDK = new AFd1lSDK(string, AFe1zSDK.AFInAppEventType(string2, "SHA-256"), ExceptionsKt.stackTraceToString(th), 0, 8, null);
                    String str3 = aFd1lSDK.AFKeystoreWrapper;
                    File file2 = new File(file, str3);
                    if (file2.exists()) {
                        AFd1lSDK.Companion companion = AFd1lSDK.INSTANCE;
                        AFd1lSDK aFd1lSDKAFKeystoreWrapper = AFd1lSDK.Companion.AFKeystoreWrapper(FilesKt.readText$default(file2, null, 1, null));
                        if (aFd1lSDKAFKeystoreWrapper != null) {
                            aFd1lSDKAFKeystoreWrapper.values++;
                            aFd1lSDK = aFd1lSDKAFKeystoreWrapper;
                        }
                    }
                    StringBuilder sb3 = new StringBuilder("label=");
                    String str4 = aFd1lSDK.AFInAppEventParameterName;
                    Intrinsics.checkNotNullParameter(str4, "");
                    byte[] bytes = str4.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "");
                    sb3.append(Base64.encodeToString(bytes, 2));
                    sb3.append("\nhashName=");
                    String str5 = aFd1lSDK.AFKeystoreWrapper;
                    Intrinsics.checkNotNullParameter(str5, "");
                    byte[] bytes2 = str5.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "");
                    sb3.append(Base64.encodeToString(bytes2, 2));
                    sb3.append("\nstackTrace=");
                    String str6 = aFd1lSDK.valueOf;
                    Intrinsics.checkNotNullParameter(str6, "");
                    byte[] bytes3 = str6.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "");
                    sb3.append(Base64.encodeToString(bytes3, 2));
                    sb3.append("\nc=");
                    sb3.append(aFd1lSDK.values);
                    FilesKt.writeText$default(file2, sb3.toString(), null, 2, null);
                    str2 = str3;
                } catch (Exception e) {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1jSDK aFg1jSDK = AFg1jSDK.EXCEPTION_MANAGER;
                    StringBuilder sb4 = new StringBuilder("Could not cache exception\n ");
                    sb4.append(e.getMessage());
                    AFg1pSDK.v$default(aFLogger, aFg1jSDK, sb4.toString(), false, 4, null);
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x001a, B:24:0x0072, B:25:0x0075, B:21:0x0050, B:26:0x0078, B:28:0x0082, B:10:0x001c, B:12:0x0022, B:14:0x0032, B:16:0x0046, B:17:0x0049, B:18:0x004c), top: B:34:0x0001, inners: #1 }] */
    @Override // com.appsflyer.internal.AFd1jSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.appsflyer.internal.AFd1lSDK> AFKeystoreWrapper() {
        /*
            r14 = this;
            monitor-enter(r14)
            java.io.File r0 = r14.valueOf()     // Catch: java.lang.Throwable -> L88
            r1 = 0
            if (r0 == 0) goto L80
            java.io.File[] r0 = r0.listFiles()     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L80
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L88
            r2.<init>()     // Catch: java.lang.Throwable -> L88
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L88
            int r3 = r0.length     // Catch: java.lang.Throwable -> L88
            r4 = 0
            r5 = r4
        L18:
            if (r5 >= r3) goto L78
            r6 = r0[r5]     // Catch: java.lang.Throwable -> L88
            java.io.File[] r6 = r6.listFiles()     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L6f
            java.lang.String r7 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4f
            r7.<init>()     // Catch: java.lang.Throwable -> L4f
            java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Throwable -> L4f
            int r8 = r6.length     // Catch: java.lang.Throwable -> L4f
            r9 = r4
        L30:
            if (r9 >= r8) goto L4c
            r10 = r6[r9]     // Catch: java.lang.Throwable -> L4f
            com.appsflyer.internal.AFd1lSDK$AFa1vSDK r11 = com.appsflyer.internal.AFd1lSDK.INSTANCE     // Catch: java.lang.Throwable -> L4f
            java.lang.String r11 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)     // Catch: java.lang.Throwable -> L4f
            r11 = 1
            java.lang.String r10 = kotlin.io.FilesKt.readText$default(r10, r1, r11, r1)     // Catch: java.lang.Throwable -> L4f
            com.appsflyer.internal.AFd1lSDK r10 = com.appsflyer.internal.AFd1lSDK.Companion.AFKeystoreWrapper(r10)     // Catch: java.lang.Throwable -> L4f
            if (r10 == 0) goto L49
            r7.add(r10)     // Catch: java.lang.Throwable -> L4f
        L49:
            int r9 = r9 + 1
            goto L30
        L4c:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L4f
            goto L70
        L4f:
            r6 = move-exception
            com.appsflyer.AFLogger r7 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Throwable -> L88
            r8 = r7
            com.appsflyer.internal.AFg1pSDK r8 = (com.appsflyer.internal.AFg1pSDK) r8     // Catch: java.lang.Throwable -> L88
            com.appsflyer.internal.AFg1jSDK r9 = com.appsflyer.internal.AFg1jSDK.EXCEPTION_MANAGER     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88
            java.lang.String r10 = "Could not get stored exceptions\n "
            r7.<init>(r10)     // Catch: java.lang.Throwable -> L88
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L88
            r7.append(r6)     // Catch: java.lang.Throwable -> L88
            java.lang.String r10 = r7.toString()     // Catch: java.lang.Throwable -> L88
            r11 = 0
            r12 = 4
            r13 = 0
            com.appsflyer.internal.AFg1pSDK.v$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L88
        L6f:
            r7 = r1
        L70:
            if (r7 == 0) goto L75
            r2.add(r7)     // Catch: java.lang.Throwable -> L88
        L75:
            int r5 = r5 + 1
            goto L18
        L78:
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L88
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L88
            java.util.List r1 = kotlin.collections.CollectionsKt.flatten(r2)     // Catch: java.lang.Throwable -> L88
        L80:
            if (r1 != 0) goto L86
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L88
        L86:
            monitor-exit(r14)
            return r1
        L88:
            r0 = move-exception
            monitor-exit(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1gSDK.AFKeystoreWrapper():java.util.List");
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    public final int AFInAppEventParameterName() {
        Iterator<T> it = AFKeystoreWrapper().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((AFd1lSDK) it.next()).values;
        }
        return i;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    public final boolean values() {
        return AFInAppEventType(new String[0]);
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    public final boolean AFInAppEventType(String... strArr) {
        boolean zDeleteRecursively;
        Intrinsics.checkNotNullParameter(strArr, "");
        synchronized (this) {
            File fileValueOf = valueOf();
            zDeleteRecursively = true;
            if (fileValueOf != null) {
                if (strArr.length == 0) {
                    AFg1pSDK.v$default(AFLogger.INSTANCE, AFg1jSDK.EXCEPTION_MANAGER, "delete all exceptions", false, 4, null);
                    zDeleteRecursively = FilesKt.deleteRecursively(fileValueOf);
                } else {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1jSDK aFg1jSDK = AFg1jSDK.EXCEPTION_MANAGER;
                    StringBuilder sb = new StringBuilder("delete all exceptions except for: ");
                    sb.append(ArraysKt.joinToString$default(strArr, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                    AFg1pSDK.v$default(aFLogger, aFg1jSDK, sb.toString(), false, 4, null);
                    File[] fileArrListFiles = fileValueOf.listFiles();
                    if (fileArrListFiles != null) {
                        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "");
                        ArrayList arrayList = new ArrayList();
                        for (File file : fileArrListFiles) {
                            if (!ArraysKt.contains(strArr, file.getName())) {
                                arrayList.add(file);
                            }
                        }
                        ArrayList<File> arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        for (File file2 : arrayList2) {
                            Intrinsics.checkNotNullExpressionValue(file2, "");
                            arrayList3.add(Boolean.valueOf(FilesKt.deleteRecursively(file2)));
                        }
                        Set set = CollectionsKt.toSet(arrayList3);
                        if (set.isEmpty()) {
                            set = SetsKt.setOf(Boolean.TRUE);
                        }
                        Set set2 = set;
                        if (set2.size() != 1 || !((Boolean) CollectionsKt.first(set2)).booleanValue()) {
                            zDeleteRecursively = false;
                        }
                    }
                }
            }
        }
        return zDeleteRecursively;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    public final void AFKeystoreWrapper(int i, int i2) {
        File[] fileArrListFiles;
        synchronized (this) {
            File fileValueOf = valueOf();
            if (fileValueOf != null && (fileArrListFiles = fileValueOf.listFiles()) != null) {
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "");
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "");
                    int iAFInAppEventParameterName = AFc1tSDK.AFInAppEventParameterName(name);
                    if (i > iAFInAppEventParameterName || iAFInAppEventParameterName > i2) {
                        arrayList.add(file);
                    }
                }
                ArrayList<File> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (File file2 : arrayList2) {
                    Intrinsics.checkNotNullExpressionValue(file2, "");
                    arrayList3.add(Boolean.valueOf(FilesKt.deleteRecursively(file2)));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final File valueOf() {
        Context context = this.valueOf.AFKeystoreWrapper;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "AFExceptionsCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
