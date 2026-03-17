package com.appsamurai.storyly.data.managers.processing;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    @Deprecated
    public static final ReentrantReadWriteLock d = new ReentrantReadWriteLock();
    public final Context a;
    public com.appsamurai.storyly.analytics.f b;
    public final Lazy c;

    public p(Context context, com.appsamurai.storyly.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        this.a = context;
        this.b = fVar;
        this.c = LazyKt.lazy(a.a);
    }

    public final boolean a(String str, String str2) {
        ReentrantReadWriteLock.WriteLock writeLock;
        boolean z;
        try {
            try {
                ReentrantReadWriteLock reentrantReadWriteLock = d;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    FileOutputStream fileOutputStreamOpenFileOutput = this.a.openFileOutput(str, 0);
                    try {
                        byte[] bytes = str2.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "");
                        fileOutputStreamOpenFileOutput.write(bytes);
                        fileOutputStreamOpenFileOutput.flush();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, null);
                        writeLock = reentrantReadWriteLock.writeLock();
                        z = true;
                    } finally {
                    }
                } catch (Exception e) {
                    com.appsamurai.storyly.analytics.f fVar = this.b;
                    com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.P;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("local:writeFile:write:", e.getMessage()));
                    Unit unit2 = Unit.INSTANCE;
                    fVar.b(aVar, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
                    writeLock = d.writeLock();
                    z = false;
                }
                writeLock.unlock();
                return z;
            } catch (Throwable th) {
                d.writeLock().unlock();
                throw th;
            }
        } catch (Exception e2) {
            com.appsamurai.storyly.analytics.f fVar2 = this.b;
            com.appsamurai.storyly.analytics.a aVar2 = com.appsamurai.storyly.analytics.a.P;
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("local:writeFile:writelock:", e2.getMessage()));
            Unit unit3 = Unit.INSTANCE;
            fVar2.b(aVar2, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder2.IsEnabledMessageCompanion), null, null, null, null, null);
            return false;
        }
    }

    public final String b(String str) {
        StringBuilder sb = new StringBuilder("stryly-local-cache-");
        sb.append(a(str));
        sb.append('-');
        sb.append(StringsKt.takeLast(str, 8));
        return sb.toString();
    }

    public final String c(String str) {
        StringBuilder sb = new StringBuilder("stryly-meta-cache-");
        sb.append(a(str));
        sb.append('-');
        sb.append(StringsKt.takeLast(str, 8));
        return sb.toString();
    }

    public final String d(String str) {
        ReentrantReadWriteLock.ReadLock lock;
        String text;
        File file = new File(this.a.getFilesDir(), str);
        try {
            try {
                ReentrantReadWriteLock reentrantReadWriteLock = d;
                reentrantReadWriteLock.readLock().lock();
                try {
                } catch (Exception e) {
                    com.appsamurai.storyly.analytics.f fVar = this.b;
                    com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.P;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("local:readFile:read:", e.getMessage()));
                    Unit unit = Unit.INSTANCE;
                    fVar.b(aVar, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
                    lock = d.readLock();
                    text = null;
                }
                if (!file.exists()) {
                    reentrantReadWriteLock.readLock().unlock();
                    return null;
                }
                FileInputStream fileInputStreamOpenFileInput = this.a.openFileInput(str);
                try {
                    Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenFileInput, "");
                    text = TextStreamsKt.readText(new BufferedReader(new InputStreamReader(fileInputStreamOpenFileInput, Charsets.UTF_8), 8192));
                    CloseableKt.closeFinally(fileInputStreamOpenFileInput, null);
                    lock = reentrantReadWriteLock.readLock();
                    lock.unlock();
                    try {
                        ReentrantReadWriteLock reentrantReadWriteLock2 = d;
                        reentrantReadWriteLock2.writeLock().lock();
                        try {
                            try {
                                file.delete();
                                reentrantReadWriteLock2.writeLock().unlock();
                                return text;
                            } finally {
                                d.writeLock().unlock();
                            }
                        } catch (Exception e2) {
                            com.appsamurai.storyly.analytics.f fVar2 = this.b;
                            com.appsamurai.storyly.analytics.a aVar2 = com.appsamurai.storyly.analytics.a.P;
                            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("local:readFile:delete:", e2.getMessage()));
                            Unit unit2 = Unit.INSTANCE;
                            fVar2.b(aVar2, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder2.IsEnabledMessageCompanion), null, null, null, null, null);
                            return null;
                        }
                    } catch (Exception e3) {
                        com.appsamurai.storyly.analytics.f fVar3 = this.b;
                        com.appsamurai.storyly.analytics.a aVar3 = com.appsamurai.storyly.analytics.a.P;
                        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder3, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("local:readFile:writelock:", e3));
                        Unit unit3 = Unit.INSTANCE;
                        fVar3.b(aVar3, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder3.IsEnabledMessageCompanion), null, null, null, null, null);
                        return null;
                    }
                } finally {
                }
            } catch (Throwable th) {
                d.readLock().unlock();
                throw th;
            }
        } catch (Exception e4) {
            com.appsamurai.storyly.analytics.f fVar4 = this.b;
            com.appsamurai.storyly.analytics.a aVar4 = com.appsamurai.storyly.analytics.a.P;
            JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder4, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("local:readFile:readlock:", e4));
            Unit unit4 = Unit.INSTANCE;
            fVar4.b(aVar4, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder4.IsEnabledMessageCompanion), null, null, null, null, null);
            return null;
        }
    }

    public final String a(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return StringsKt.padStart(string, 32, '0');
    }

    public static final class a extends Lambda implements Function0<Json> {
        public static final a a = new a();

        @Override // kotlin.jvm.functions.Function0
        public final Json invoke() {
            return JsonKt.IsEnabledMessageCompanion(o.a);
        }

        public a() {
            super(0);
        }
    }
}
