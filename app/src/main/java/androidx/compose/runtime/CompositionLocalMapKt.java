package androidx.compose.runtime;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0007\u001a \u0010\b\u001a\u00020\t\"\u0004\b\u0000\u0010\n*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0000\u001a%\u0010\r\u001a\u0002H\n\"\u0004\b\u0000\u0010\n*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0000¢\u0006\u0002\u0010\u000e\u001a=\u0010\u000f\u001a\u00020\u0001*\u00020\u00012.\u0010\u0010\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00140\u0012\u0012\u0004\u0012\u00020\u00150\u0011H\u0080\b\u001a%\u0010\u0016\u001a\u0002H\n\"\u0004\b\u0000\u0010\n*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0000¢\u0006\u0002\u0010\u000e¨\u0006\u0017"}, d2 = {"updateCompositionMap", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "values", "", "Landroidx/compose/runtime/ProvidedValue;", "parentScope", "previous", "([Landroidx/compose/runtime/ProvidedValue;Landroidx/compose/runtime/PersistentCompositionLocalMap;Landroidx/compose/runtime/PersistentCompositionLocalMap;)Landroidx/compose/runtime/PersistentCompositionLocalMap;", "contains", "", "T", Constants.KEY, "Landroidx/compose/runtime/CompositionLocal;", "getValueOf", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "mutate", "mutator", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/State;", "", "read", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CompositionLocalMapKt {
    public static final <T> boolean FlutterError(PersistentCompositionLocalMap persistentCompositionLocalMap, CompositionLocal<T> compositionLocal) {
        Intrinsics.checkNotNull(compositionLocal, "");
        return persistentCompositionLocalMap.containsKey(compositionLocal);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.runtime.PersistentCompositionLocalMap IsEnabledMessageCompanion(androidx.compose.runtime.ProvidedValue<?>[] r7, androidx.compose.runtime.PersistentCompositionLocalMap r8, androidx.compose.runtime.PersistentCompositionLocalMap r9) {
        /*
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = androidx.compose.runtime.internal.PersistentCompositionLocalMapKt.ColorUtilsCompanion()
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder r1 = new androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder
            r1.<init>(r0)
            androidx.compose.runtime.PersistentCompositionLocalMap$Builder r1 = (androidx.compose.runtime.PersistentCompositionLocalMap.Builder) r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r9
            int r0 = r7.length
            r2 = 0
        Lf:
            if (r2 >= r0) goto L47
            r3 = r7[r2]
            androidx.compose.runtime.CompositionLocal r4 = r3.IsEnabledMessage()
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = (androidx.compose.runtime.ProvidableCompositionLocal) r4
            boolean r6 = r3.getIsEnabledMessageCompanion()
            if (r6 != 0) goto L30
            r6 = r4
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r5)
            boolean r5 = r8.containsKey(r6)
            if (r5 != 0) goto L44
        L30:
            java.lang.Object r5 = r9.get(r4)
            androidx.compose.runtime.State r5 = (androidx.compose.runtime.State) r5
            java.lang.Object r3 = r3.ColorUtils()
            androidx.compose.runtime.State r3 = r4.IsEnabledMessageCompanion(r3, r5)
            r5 = r1
            java.util.Map r5 = (java.util.Map) r5
            r5.put(r4, r3)
        L44:
            int r2 = r2 + 1
            goto Lf
        L47:
            androidx.compose.runtime.PersistentCompositionLocalMap r7 = r1.FlutterError()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionLocalMapKt.IsEnabledMessageCompanion(androidx.compose.runtime.ProvidedValue[], androidx.compose.runtime.PersistentCompositionLocalMap, androidx.compose.runtime.PersistentCompositionLocalMap):androidx.compose.runtime.PersistentCompositionLocalMap");
    }

    public static final <T> T ColorUtilsCompanion(PersistentCompositionLocalMap persistentCompositionLocalMap, CompositionLocal<T> compositionLocal) {
        Intrinsics.checkNotNull(compositionLocal, "");
        if (!persistentCompositionLocalMap.containsKey(compositionLocal)) {
            return compositionLocal.ColorUtils().getIsEnabledMessage();
        }
        Intrinsics.checkNotNull(compositionLocal, "");
        State state = (State) persistentCompositionLocalMap.get(compositionLocal);
        if (state != null) {
            return (T) state.getIsEnabledMessage();
        }
        return null;
    }
}
