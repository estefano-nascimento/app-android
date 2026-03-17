package io.ktor.client.features.cookies;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.client.utils.SharedCollectionsKt;
import io.ktor.http.Cookie;
import io.ktor.util.date.GMTDate;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/features/cookies/AcceptAllCookiesStorage;", "Lio/ktor/client/features/cookies/CookiesStorage;", "<init>", "()V", "Lio/ktor/http/Url;", "requestUrl", "Lio/ktor/http/Cookie;", "cookie", "", "addCookie", "(Lio/ktor/http/Url;Lio/ktor/http/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", Constants.TIMESTAMP, "cleanup", "(J)V", "close", "", "get", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", TtmlNode.RUBY_CONTAINER, "Ljava/util/List;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;"}, k = 1, mv = {1, 4, 1})
public final class AcceptAllCookiesStorage implements CookiesStorage {
    private final List<Cookie> container = SharedCollectionsKt.sharedList();
    private volatile long oldestCookie = 0;
    private final Mutex mutex = MutexKt.IsEnabledMessageCompanion();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.client.features.cookies.CookiesStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object get(io.ktor.http.Url r8, kotlin.coroutines.Continuation<? super java.util.List<io.ktor.http.Cookie>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.client.features.cookies.AcceptAllCookiesStorage.C04041
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.client.features.cookies.AcceptAllCookiesStorage$get$1 r0 = (io.ktor.client.features.cookies.AcceptAllCookiesStorage.C04041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 + r2
            r0.label = r9
            goto L19
        L14:
            io.ktor.client.features.cookies.AcceptAllCookiesStorage$get$1 r0 = new io.ktor.client.features.cookies.AcceptAllCookiesStorage$get$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r8 = r0.L$2
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r1 = r0.L$1
            io.ktor.http.Url r1 = (io.ktor.http.Url) r1
            java.lang.Object r0 = r0.L$0
            io.ktor.client.features.cookies.AcceptAllCookiesStorage r0 = (io.ktor.client.features.cookies.AcceptAllCookiesStorage) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L56
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.Mutex r9 = r7.mutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r0 = r9.ColorUtils(r4, r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r0 = r7
            r1 = r8
            r8 = r9
        L56:
            io.ktor.util.date.GMTDate r9 = io.ktor.util.date.DateJvmKt.GMTDate$default(r4, r3, r4)     // Catch: java.lang.Throwable -> L9f
            long r2 = r9.getTimestamp()     // Catch: java.lang.Throwable -> L9f
            long r5 = r0.oldestCookie     // Catch: java.lang.Throwable -> L9f
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L6b
            long r2 = r9.getTimestamp()     // Catch: java.lang.Throwable -> L9f
            r0.cleanup(r2)     // Catch: java.lang.Throwable -> L9f
        L6b:
            java.util.List<io.ktor.http.Cookie> r9 = r0.container     // Catch: java.lang.Throwable -> L9f
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch: java.lang.Throwable -> L9f
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9f
            r0.<init>()     // Catch: java.lang.Throwable -> L9f
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L9f
        L7a:
            boolean r2 = r9.hasNext()     // Catch: java.lang.Throwable -> L9f
            if (r2 == 0) goto L99
            java.lang.Object r2 = r9.next()     // Catch: java.lang.Throwable -> L9f
            r3 = r2
            io.ktor.http.Cookie r3 = (io.ktor.http.Cookie) r3     // Catch: java.lang.Throwable -> L9f
            boolean r3 = io.ktor.client.features.cookies.CookiesStorageKt.matches(r3, r1)     // Catch: java.lang.Throwable -> L9f
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)     // Catch: java.lang.Throwable -> L9f
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L9f
            if (r3 == 0) goto L7a
            r0.add(r2)     // Catch: java.lang.Throwable -> L9f
            goto L7a
        L99:
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L9f
            r8.ColorUtils(r4)
            return r0
        L9f:
            r9 = move-exception
            r8.ColorUtils(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.cookies.AcceptAllCookiesStorage.get(io.ktor.http.Url, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.client.features.cookies.CookiesStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object addCookie(final io.ktor.http.Url r6, final io.ktor.http.Cookie r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.client.features.cookies.AcceptAllCookiesStorage.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r8
            io.ktor.client.features.cookies.AcceptAllCookiesStorage$addCookie$1 r0 = (io.ktor.client.features.cookies.AcceptAllCookiesStorage.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 + r2
            r0.label = r8
            goto L19
        L14:
            io.ktor.client.features.cookies.AcceptAllCookiesStorage$addCookie$1 r0 = new io.ktor.client.features.cookies.AcceptAllCookiesStorage$addCookie$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r7 = r0.L$2
            io.ktor.http.Cookie r7 = (io.ktor.http.Cookie) r7
            java.lang.Object r1 = r0.L$1
            io.ktor.http.Url r1 = (io.ktor.http.Url) r1
            java.lang.Object r0 = r0.L$0
            io.ktor.client.features.cookies.AcceptAllCookiesStorage r0 = (io.ktor.client.features.cookies.AcceptAllCookiesStorage) r0
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r6
            r6 = r1
            goto L5c
        L3d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.Mutex r8 = r5.mutex
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r8
            r0.label = r3
            java.lang.Object r0 = r8.ColorUtils(r4, r0)
            if (r0 != r1) goto L5b
            return r1
        L5b:
            r0 = r5
        L5c:
            java.lang.String r1 = r7.getName()     // Catch: java.lang.Throwable -> La2
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> La2
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> La2
            if (r1 == 0) goto L69
            goto L9c
        L69:
            java.util.List<io.ktor.http.Cookie> r1 = r0.container     // Catch: java.lang.Throwable -> La2
            io.ktor.client.features.cookies.AcceptAllCookiesStorage$addCookie$$inlined$withLock$lambda$1 r2 = new io.ktor.client.features.cookies.AcceptAllCookiesStorage$addCookie$$inlined$withLock$lambda$1     // Catch: java.lang.Throwable -> La2
            r2.<init>()     // Catch: java.lang.Throwable -> La2
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> La2
            kotlin.collections.CollectionsKt.removeAll(r1, r2)     // Catch: java.lang.Throwable -> La2
            java.util.List<io.ktor.http.Cookie> r1 = r0.container     // Catch: java.lang.Throwable -> La2
            io.ktor.http.Cookie r6 = io.ktor.client.features.cookies.CookiesStorageKt.fillDefaults(r7, r6)     // Catch: java.lang.Throwable -> La2
            r1.add(r6)     // Catch: java.lang.Throwable -> La2
            io.ktor.util.date.GMTDate r6 = r7.getExpires()     // Catch: java.lang.Throwable -> La2
            if (r6 == 0) goto L9c
            long r6 = r6.getTimestamp()     // Catch: java.lang.Throwable -> La2
            java.lang.Long r6 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r6)     // Catch: java.lang.Throwable -> La2
            if (r6 == 0) goto L9c
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.Throwable -> La2
            long r6 = r6.longValue()     // Catch: java.lang.Throwable -> La2
            long r1 = r0.oldestCookie     // Catch: java.lang.Throwable -> La2
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 <= 0) goto L9c
            r0.oldestCookie = r6     // Catch: java.lang.Throwable -> La2
        L9c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La2
            r8.ColorUtils(r4)
            return r6
        La2:
            r6 = move-exception
            r8.ColorUtils(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.cookies.AcceptAllCookiesStorage.addCookie(io.ktor.http.Url, io.ktor.http.Cookie, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void cleanup(final long timestamp) {
        CollectionsKt.removeAll((List) this.container, (Function1) new Function1<Cookie, Boolean>() { // from class: io.ktor.client.features.cookies.AcceptAllCookiesStorage.cleanup.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Cookie cookie) {
                return Boolean.valueOf(invoke2(cookie));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(Cookie cookie) {
                Intrinsics.checkNotNullParameter(cookie, "");
                GMTDate expires = cookie.getExpires();
                return expires != null && expires.getTimestamp() < timestamp;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        Iterator<T> it = this.container.iterator();
        long jMin = Long.MAX_VALUE;
        while (it.hasNext()) {
            GMTDate expires = ((Cookie) it.next()).getExpires();
            if (expires != null) {
                jMin = Math.min(jMin, expires.getTimestamp());
            }
        }
        this.oldestCookie = jMin;
    }

    /* JADX INFO: renamed from: io.ktor.client.features.cookies.AcceptAllCookiesStorage$addCookie$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0096@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lio/ktor/http/Url;", "requestUrl", "Lio/ktor/http/Cookie;", "cookie", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "addCookie", "(Lio/ktor/http/Url;Lio/ktor/http/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "addCookie", ColorUtilsCompanion = "AcceptAllCookiesStorage.kt", FlutterError = "io.ktor.client.features.cookies.AcceptAllCookiesStorage", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {81}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"this", "requestUrl", "cookie", "$this$withLock$iv"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcceptAllCookiesStorage.this.addCookie(null, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.features.cookies.AcceptAllCookiesStorage$get$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u0096@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/http/Url;", "requestUrl", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/http/Cookie;", "continuation", "", "get", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "get", ColorUtilsCompanion = "AcceptAllCookiesStorage.kt", FlutterError = "io.ktor.client.features.cookies.AcceptAllCookiesStorage", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {68}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "requestUrl", "$this$withLock$iv"})
    static final class C04041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcceptAllCookiesStorage.this.get(null, this);
        }

        C04041(Continuation continuation) {
            super(continuation);
        }
    }
}
