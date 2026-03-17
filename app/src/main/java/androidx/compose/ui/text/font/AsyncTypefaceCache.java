package androidx.compose.ui.text.font;

import androidx.compose.ui.text.caches.LruCache;
import androidx.compose.ui.text.caches.SimpleArrayMap;
import androidx.compose.ui.text.platform.Synchronization_jvmKt;
import androidx.compose.ui.text.platform.SynchronizedObject;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJJ\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u001e\u0010\u000f\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/Font;", "p0", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "p1", "Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "IsEnabledMessage", "(Landroidx/compose/ui/text/font/Font;Landroidx/compose/ui/text/font/PlatformFontLoader;)Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "", "p2", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "p3", "ColorUtils", "(Landroidx/compose/ui/text/font/Font;Landroidx/compose/ui/text/font/PlatformFontLoader;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "Landroidx/compose/ui/text/caches/SimpleArrayMap;", "Landroidx/compose/ui/text/font/AsyncTypefaceCache$Key;", "Landroidx/compose/ui/text/caches/SimpleArrayMap;", "Landroidx/compose/ui/text/caches/LruCache;", "Landroidx/compose/ui/text/caches/LruCache;", "AsyncTypefaceResult", "Key"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AsyncTypefaceCache {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Object IsEnabledMessageCompanion = AsyncTypefaceResult.ColorUtilsCompanion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LruCache<Key, AsyncTypefaceResult> IsEnabledMessage = new LruCache<>(16);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SimpleArrayMap<Key, AsyncTypefaceResult> ColorUtils = new SimpleArrayMap<>(0, 1, null);
    private final SynchronizedObject ColorUtilsCompanion = Synchronization_jvmKt.IsEnabledMessage();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0011\u0010\u0006\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0088\u0001\u000b\u0092\u0001\u0004\u0018\u00010\u0001"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "", "p0", "ColorUtilsCompanion", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Z", "IsEnabledMessage", "Ljava/lang/Object;", "ColorUtils", "result"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class AsyncTypefaceResult {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final Object ColorUtils;

        public static Object ColorUtilsCompanion(Object obj) {
            return obj;
        }

        public static final boolean IsEnabledMessageCompanion(Object obj) {
            return obj == null;
        }

        private /* synthetic */ AsyncTypefaceResult(Object obj) {
            this.ColorUtils = obj;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof AsyncTypefaceResult) && Intrinsics.areEqual(this.ColorUtils, ((AsyncTypefaceResult) obj).ColorUtils);
        }

        public final int hashCode() {
            Object obj = this.ColorUtils;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final String toString() {
            Object obj = this.ColorUtils;
            StringBuilder sb = new StringBuilder("AsyncTypefaceResult(result=");
            sb.append(obj);
            sb.append(')');
            return sb.toString();
        }

        public static final /* synthetic */ AsyncTypefaceResult FlutterError(Object obj) {
            return new AsyncTypefaceResult(obj);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$Key;", "", "Landroidx/compose/ui/text/font/Font;", "p0", "p1", "<init>", "(Landroidx/compose/ui/text/font/Font;Ljava/lang/Object;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/ui/text/font/Font;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Key {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Font ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Object ColorUtils;

        public Key(Font font, Object obj) {
            this.ColorUtilsCompanion = font;
            this.ColorUtils = obj;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Key(ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            Object obj = this.ColorUtils;
            return (iHashCode * 31) + (obj == null ? 0 : obj.hashCode());
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Key)) {
                return false;
            }
            Key key = (Key) p0;
            return Intrinsics.areEqual(this.ColorUtilsCompanion, key.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, key.ColorUtils);
        }
    }

    public final AsyncTypefaceResult IsEnabledMessage(Font p0, PlatformFontLoader p1) {
        AsyncTypefaceResult asyncTypefaceResultIsEnabledMessage;
        Key key = new Key(p0, p1.getIsEnabledMessageCompanion());
        synchronized (this.ColorUtilsCompanion) {
            asyncTypefaceResultIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(key);
            if (asyncTypefaceResultIsEnabledMessage == null) {
                asyncTypefaceResultIsEnabledMessage = this.ColorUtils.IsEnabledMessage(key);
            }
        }
        return asyncTypefaceResultIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(androidx.compose.ui.text.font.Font r6, androidx.compose.ui.text.font.PlatformFontLoader r7, boolean r8, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<java.lang.Object> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = (androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.ColorUtils
            int r10 = r10 + r2
            r0.ColorUtils = r10
            goto L19
        L14:
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            r0.<init>(r5, r10)
        L19:
            java.lang.Object r10 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r8 = r0.IsEnabledMessage
            java.lang.Object r6 = r0.FlutterError
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r6 = (androidx.compose.ui.text.font.AsyncTypefaceCache.Key) r6
            java.lang.Object r7 = r0.ColorUtilsCompanion
            androidx.compose.ui.text.font.AsyncTypefaceCache r7 = (androidx.compose.ui.text.font.AsyncTypefaceCache) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L79
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r10 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key
            java.lang.Object r7 = r7.getIsEnabledMessageCompanion()
            r10.<init>(r6, r7)
            androidx.compose.ui.text.platform.SynchronizedObject r6 = r5.ColorUtilsCompanion
            monitor-enter(r6)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r5.IsEnabledMessage     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r7 = r7.IsEnabledMessage(r10)     // Catch: java.lang.Throwable -> Laf
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r7 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r7     // Catch: java.lang.Throwable -> Laf
            if (r7 != 0) goto L5d
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r5.ColorUtils     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r7 = r7.IsEnabledMessage(r10)     // Catch: java.lang.Throwable -> Laf
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r7 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r7     // Catch: java.lang.Throwable -> Laf
        L5d:
            if (r7 == 0) goto L63
            java.lang.Object r7 = r7.ColorUtils     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r6)
            return r7
        L63:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r6)
            r0.ColorUtilsCompanion = r5
            r0.FlutterError = r10
            r0.IsEnabledMessage = r8
            r0.ColorUtils = r3
            java.lang.Object r6 = r9.invoke(r0)
            if (r6 != r1) goto L75
            return r1
        L75:
            r7 = r5
            r4 = r10
            r10 = r6
            r6 = r4
        L79:
            androidx.compose.ui.text.platform.SynchronizedObject r9 = r7.ColorUtilsCompanion
            monitor-enter(r9)
            if (r10 != 0) goto L8c
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r8 = r7.ColorUtils     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r7 = r7.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L8a
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r7 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.FlutterError(r7)     // Catch: java.lang.Throwable -> L8a
            r8.FlutterError(r6, r7)     // Catch: java.lang.Throwable -> L8a
            goto La9
        L8a:
            r6 = move-exception
            goto Lad
        L8c:
            if (r8 == 0) goto L9c
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r7.ColorUtils     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.ColorUtilsCompanion(r10)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.FlutterError(r8)     // Catch: java.lang.Throwable -> L8a
            r7.FlutterError(r6, r8)     // Catch: java.lang.Throwable -> L8a
            goto La9
        L9c:
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r7.IsEnabledMessage     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.ColorUtilsCompanion(r10)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.FlutterError(r8)     // Catch: java.lang.Throwable -> L8a
            r7.ColorUtils(r6, r8)     // Catch: java.lang.Throwable -> L8a
        La9:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r9)
            return r10
        Lad:
            monitor-exit(r9)
            throw r6
        Laf:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.AsyncTypefaceCache.ColorUtils(androidx.compose.ui.text.font.Font, androidx.compose.ui.text.font.PlatformFontLoader, boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(AsyncTypefaceCache asyncTypefaceCache, Font font, PlatformFontLoader platformFontLoader, Object obj) {
        Key key = new Key(font, platformFontLoader.getIsEnabledMessageCompanion());
        synchronized (asyncTypefaceCache.ColorUtilsCompanion) {
            if (obj == null) {
                asyncTypefaceCache.ColorUtils.FlutterError(key, AsyncTypefaceResult.FlutterError(asyncTypefaceCache.IsEnabledMessageCompanion));
            } else {
                asyncTypefaceCache.IsEnabledMessage.ColorUtils(key, AsyncTypefaceResult.FlutterError(AsyncTypefaceResult.ColorUtilsCompanion(obj)));
            }
        }
    }
}
