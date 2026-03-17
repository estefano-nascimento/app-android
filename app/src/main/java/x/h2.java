package x;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h2 implements Map<String, Object>, KMutableMap {
    public final transient String CoroutineDebuggingKt;
    public final /* synthetic */ LinkedHashMap ICustomTabsCallback_Parcel;

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "");
        return this.ICustomTabsCallback_Parcel.containsKey(str);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, Object>> entrySet() {
        return this.ICustomTabsCallback_Parcel.entrySet();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "");
        return this.ICustomTabsCallback_Parcel.get(str);
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.ICustomTabsCallback_Parcel.keySet();
    }

    @Override // java.util.Map
    public final Object put(String str, Object obj) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        return this.ICustomTabsCallback_Parcel.put(str2, obj);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "");
        return this.ICustomTabsCallback_Parcel.remove(str);
    }

    @Override // java.util.Map
    public final int size() {
        return this.ICustomTabsCallback_Parcel.size();
    }

    @Override // java.util.Map
    public final Collection<Object> values() {
        return this.ICustomTabsCallback_Parcel.values();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.ICustomTabsCallback_Parcel.putAll(map);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.ICustomTabsCallback_Parcel.isEmpty();
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.ICustomTabsCallback_Parcel.containsValue(obj);
    }

    @Override // java.util.Map
    public final void clear() {
        this.ICustomTabsCallback_Parcel.clear();
    }

    public /* synthetic */ h2(String str, byte b) {
        this(str);
    }

    private h2(String str) {
        this.CoroutineDebuggingKt = str;
        this.ICustomTabsCallback_Parcel = new LinkedHashMap();
    }
}
