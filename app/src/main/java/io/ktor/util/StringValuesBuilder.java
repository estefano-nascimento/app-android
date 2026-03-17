package io.ktor.util;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010%\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J#\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001a\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001cJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\"0!0 ¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\"2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0 ¢\u0006\u0004\b+\u0010$J\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b,\u0010-J\u001d\u0010,\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b,\u0010\u001cJ\r\u0010.\u001a\u00020\u000b¢\u0006\u0004\b.\u0010\u0019J \u0010/\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b/\u0010\rJ\u0017\u00100\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b0\u0010-J\u0017\u00101\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b1\u0010-R\"\u00102\u001a\u00020\u00028\u0005@\u0005X\u0084\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u0010*\"\u0004\b5\u00106R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b7\u0010*R,\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001d088\u0005X\u0085\u0004¢\u0006\f\n\u0004\b\u0013\u00109\u001a\u0004\b:\u0010;"}, d2 = {"Lio/ktor/util/StringValuesBuilder;", "", "", "caseInsensitiveName", "", ContentDisposition.Parameters.Size, "<init>", "(ZI)V", "", "name", "value", "", "append", "(Ljava/lang/String;Ljava/lang/String;)V", "Lio/ktor/util/StringValues;", "stringValues", "appendAll", "(Lio/ktor/util/StringValues;)V", "", "values", "(Ljava/lang/String;Ljava/lang/Iterable;)V", "appendMissing", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lio/ktor/util/StringValues;", "clear", "()V", "contains", "(Ljava/lang/String;)Z", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "ensureListForKey", "(Ljava/lang/String;I)Ljava/util/List;", "", "", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "()Ljava/util/Set;", "get", "(Ljava/lang/String;)Ljava/lang/String;", "getAll", "(Ljava/lang/String;)Ljava/util/List;", "isEmpty", "()Z", "names", ProductAction.ACTION_REMOVE, "(Ljava/lang/String;)V", "removeKeysWithNoEntries", "set", "validateName", "validateValue", "built", "Z", "getBuilt", "setBuilt", "(Z)V", "getCaseInsensitiveName", "", "Ljava/util/Map;", "getValues", "()Ljava/util/Map;"}, k = 1, mv = {1, 4, 1})
public class StringValuesBuilder {
    private boolean built;
    private final boolean caseInsensitiveName;
    private final Map<String, List<String>> values;

    /* JADX INFO: renamed from: io.ktor.util.StringValuesBuilder$appendAll$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "name", "", "values", "", "invoke", "(Ljava/lang/String;Ljava/util/List;)V"}, k = 3, mv = {1, 4, 1})
    static final class AnonymousClass1 extends Lambda implements Function2<String, List<? extends String>, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends String> list) {
            invoke2(str, (List<String>) list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(String str, List<String> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            StringValuesBuilder.this.appendAll(str, list);
        }

        AnonymousClass1() {
            super(2);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.StringValuesBuilder$appendMissing$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "name", "", "values", "", "invoke", "(Ljava/lang/String;Ljava/util/List;)V"}, k = 3, mv = {1, 4, 1})
    static final class C04981 extends Lambda implements Function2<String, List<? extends String>, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends String> list) {
            invoke2(str, (List<String>) list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(String str, List<String> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            StringValuesBuilder.this.appendMissing(str, list);
        }

        C04981() {
            super(2);
        }
    }

    public StringValuesBuilder(boolean z, int i) {
        this.caseInsensitiveName = z;
        this.values = z ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap(i);
    }

    public /* synthetic */ StringValuesBuilder(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 8 : i);
    }

    public final List<String> getAll(String name) {
        Intrinsics.checkNotNullParameter(name, "");
        return this.values.get(name);
    }

    public final boolean contains(String name) {
        Intrinsics.checkNotNullParameter(name, "");
        return this.values.containsKey(name);
    }

    public final boolean contains(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(value, "");
        List<String> list = this.values.get(name);
        if (list != null) {
            return list.contains(value);
        }
        return false;
    }

    public final Set<String> names() {
        return this.values.keySet();
    }

    public final boolean isEmpty() {
        return this.values.isEmpty();
    }

    public final Set<Map.Entry<String, List<String>>> entries() {
        return CollectionsJvmKt.unmodifiable(this.values.entrySet());
    }

    public final void set(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(value, "");
        validateValue(value);
        List<String> listEnsureListForKey = ensureListForKey(name, 1);
        listEnsureListForKey.clear();
        listEnsureListForKey.add(value);
    }

    public final String get(String name) {
        Intrinsics.checkNotNullParameter(name, "");
        List<String> all = getAll(name);
        if (all != null) {
            return (String) kotlin.collections.CollectionsKt.firstOrNull((List) all);
        }
        return null;
    }

    public final void append(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(value, "");
        validateValue(value);
        ensureListForKey(name, 1).add(value);
    }

    public final void appendAll(StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "");
        stringValues.forEach(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.util.StringValuesBuilder.appendAll.1
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends String> list) {
                invoke2(str, (List<String>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke */
            public final void invoke2(String str, List<String> list) {
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(list, "");
                StringValuesBuilder.this.appendAll(str, list);
            }

            AnonymousClass1() {
                super(2);
            }
        });
    }

    public final void appendMissing(StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "");
        stringValues.forEach(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.util.StringValuesBuilder.appendMissing.1
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends String> list) {
                invoke2(str, (List<String>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke */
            public final void invoke2(String str, List<String> list) {
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(list, "");
                StringValuesBuilder.this.appendMissing(str, list);
            }

            C04981() {
                super(2);
            }
        });
    }

    public final void appendAll(String name, Iterable<String> values) {
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(values, "");
        Collection collection = (Collection) (!(values instanceof Collection) ? null : values);
        List<String> listEnsureListForKey = ensureListForKey(name, collection != null ? collection.size() : 2);
        for (String str : values) {
            validateValue(str);
            listEnsureListForKey.add(str);
        }
    }

    public final void appendMissing(String name, Iterable<String> values) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(values, "");
        List<String> list = this.values.get(name);
        if (list == null || (setEmptySet = kotlin.collections.CollectionsKt.toSet(list)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : values) {
            if (!setEmptySet.contains(str)) {
                arrayList.add(str);
            }
        }
        appendAll(name, arrayList);
    }

    public final void remove(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.values.remove(str);
    }

    public final boolean remove(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        List<String> list = this.values.get(str);
        if (list != null) {
            return list.remove(str2);
        }
        return false;
    }

    public final void clear() {
        this.values.clear();
    }

    public StringValues build() {
        if (!(!this.built)) {
            throw new IllegalArgumentException("ValueMapBuilder can only build a single ValueMap".toString());
        }
        this.built = true;
        return new StringValuesImpl(this.caseInsensitiveName, this.values);
    }

    private final List<String> ensureListForKey(String name, int i) {
        if (this.built) {
            throw new IllegalStateException("Cannot modify a builder when final structure has already been built");
        }
        List<String> list = this.values.get(name);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(i);
        validateName(name);
        this.values.put(name, arrayList);
        return arrayList;
    }

    public final void removeKeysWithNoEntries() {
        Map<String, List<String>> map = this.values;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getValue().isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            remove((String) ((Map.Entry) it.next()).getKey());
        }
    }

    public void validateValue(String value) {
        Intrinsics.checkNotNullParameter(value, "");
    }

    public void validateName(String name) {
        Intrinsics.checkNotNullParameter(name, "");
    }

    protected final void setBuilt(boolean z) {
        this.built = z;
    }

    protected final Map<String, List<String>> getValues() {
        return this.values;
    }

    public final boolean getCaseInsensitiveName() {
        return this.caseInsensitiveName;
    }

    protected final boolean getBuilt() {
        return this.built;
    }

    public StringValuesBuilder() {
        this(false, 0, 3, null);
    }
}
