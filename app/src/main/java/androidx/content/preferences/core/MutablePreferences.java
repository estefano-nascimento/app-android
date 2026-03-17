package androidx.content.preferences.core;

import androidx.content.preferences.core.Preferences;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0015\u0010\u0011J%\u0010\u0015\u001a\u00020\u00162\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "Landroidx/datastore/preferences/core/Preferences;", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "p0", "", "p1", "<init>", "(Ljava/util/Map;Z)V", "", "IsEnabledMessageCompanion", "()Ljava/util/Map;", "equals", "(Ljava/lang/Object;)Z", "T", "FlutterError", "(Landroidx/datastore/preferences/core/Preferences$Key;)Ljava/lang/Object;", "", "hashCode", "()I", "IsEnabledMessage", "", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtilsCompanion", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/Map;", "ColorUtils"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MutablePreferences extends Preferences {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final AtomicBoolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Map<Preferences.Key<?>, Object> ColorUtils;

    public /* synthetic */ MutablePreferences(LinkedHashMap linkedHashMap, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : linkedHashMap, (i & 2) != 0 ? true : z);
    }

    public MutablePreferences(Map<Preferences.Key<?>, Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "");
        this.ColorUtils = map;
        this.IsEnabledMessageCompanion = new AtomicBoolean(z);
    }

    @Override // androidx.content.preferences.core.Preferences
    public final <T> T FlutterError(Preferences.Key<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return (T) this.ColorUtils.get(p0);
    }

    @Override // androidx.content.preferences.core.Preferences
    public final Map<Preferences.Key<?>, Object> IsEnabledMessageCompanion() {
        Map<Preferences.Key<?>, Object> mapUnmodifiableMap = Collections.unmodifiableMap(this.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "");
        return mapUnmodifiableMap;
    }

    public final void IsEnabledMessage(Preferences.Key<?> p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.IsEnabledMessageCompanion.get())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
        if (p1 == null) {
            IsEnabledMessage(p0);
            return;
        }
        if (!(p1 instanceof Set)) {
            this.ColorUtils.put(p0, p1);
            return;
        }
        Map<Preferences.Key<?>, Object> map = this.ColorUtils;
        Set setUnmodifiableSet = Collections.unmodifiableSet(CollectionsKt.toSet((Iterable) p1));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "");
        map.put(p0, setUnmodifiableSet);
    }

    public final <T> T IsEnabledMessage(Preferences.Key<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.IsEnabledMessageCompanion.get()) {
            return (T) this.ColorUtils.remove(p0);
        }
        throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof MutablePreferences) {
            return Intrinsics.areEqual(this.ColorUtils, ((MutablePreferences) p0).ColorUtils);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    public final String toString() {
        return CollectionsKt.joinToString$default(this.ColorUtils.entrySet(), ",\n", "{\n", "\n}", 0, null, new Function1<Map.Entry<Preferences.Key<?>, Object>, CharSequence>() { // from class: androidx.datastore.preferences.core.MutablePreferences.toString.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Map.Entry<Preferences.Key<?>, Object> entry) {
                Intrinsics.checkNotNullParameter(entry, "");
                StringBuilder sb = new StringBuilder("  ");
                sb.append(entry.getKey().getFlutterError());
                sb.append(" = ");
                sb.append(entry.getValue());
                return sb.toString();
            }
        }, 24, null);
    }

    public MutablePreferences() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }
}
