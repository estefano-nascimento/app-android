package com.adobe.marketing.mobile.internal.util;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u000e\u001a\u00020\r2&\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00062\u0006\u0010\b\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u007f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2(\u0010\u0014\u001a$\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0013\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JU\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00192\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00192\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJE\u0010\u001c\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\t2\u0010\u0010\u0010\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\t2\u0010\u0010\u0011\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/EventDataMerger;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "Lkotlin/collections/IsEnabledMessage;", "targetMap", "wildcardKey", "", "data", "", "overwrite", "", "handleWildcardMerge", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/util/Map;Z)V", Constants.MessagePayloadKeys.FROM, "to", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "overwriteStrategy", "innerMerge", "(Ljava/util/Map;Ljava/util/Map;ZLkotlin/jvm/functions/Function2;)Ljava/util/Map;", "merge", "(Ljava/util/Map;Ljava/util/Map;Z)Ljava/util/Map;", "", "mergeCollection", "(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;", "mergeWildcardMaps", "WILD_CARD_SUFFIX_FOR_LIST", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EventDataMerger {
    public static final EventDataMerger INSTANCE = new EventDataMerger();
    private static final String WILD_CARD_SUFFIX_FOR_LIST = "[*]";

    private EventDataMerger() {
    }

    @JvmStatic
    public static final Map<String, Object> merge(Map<String, ? extends Object> from, Map<String, ? extends Object> to, final boolean overwrite) {
        return INSTANCE.innerMerge(from, to, overwrite, new Function2<Object, Object, Object>() { // from class: com.adobe.marketing.mobile.internal.util.EventDataMerger.merge.1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                if ((obj instanceof Map) && (obj2 instanceof Map)) {
                    return EventDataMerger.INSTANCE.mergeWildcardMaps((Map) obj, (Map) obj2, overwrite);
                }
                return !overwrite ? obj2 : ((obj instanceof Collection) && (obj2 instanceof Collection)) ? EventDataMerger.INSTANCE.mergeCollection((Collection) obj, (Collection) obj2) : obj;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<Object> mergeCollection(Collection<?> from, Collection<?> to) {
        return new ArrayList<Object>(from, to) { // from class: com.adobe.marketing.mobile.internal.util.EventDataMerger.mergeCollection.1
            {
                if (from != null) {
                    addAll(from);
                }
                if (to != null) {
                    addAll(to);
                }
            }

            public final int getSize() {
                return super.size();
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final Object remove(int i) {
                return removeAt(i);
            }

            public final Object removeAt(int i) {
                return super.remove(i);
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return getSize();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<?, ?> mergeWildcardMaps(Map<?, ?> from, Map<?, ?> to, boolean overwrite) {
        if (from != null && !SetExtensionsKt.isAllString(from.keySet())) {
            return to;
        }
        if (to != null && !SetExtensionsKt.isAllString(to.keySet())) {
            return to;
        }
        if (from == null) {
            from = null;
        }
        try {
            return merge(from, to != null ? to : null, overwrite);
        } catch (Exception unused) {
            return to;
        }
    }

    private final Map<String, Object> innerMerge(Map<String, ? extends Object> from, Map<String, ? extends Object> to, boolean overwrite, Function2<Object, Object, ? extends Object> overwriteStrategy) {
        HashMap<String, Object> map = new HashMap<>();
        if (to != null) {
            map.putAll(to);
        }
        if (from != null) {
            for (Map.Entry<String, ? extends Object> entry : from.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (map.containsKey(key)) {
                    Object objInvoke = overwriteStrategy.invoke(value, map.get(key));
                    if (objInvoke != null) {
                        map.put(key, objInvoke);
                    } else {
                        map.remove(key);
                    }
                } else if (StringsKt.endsWith$default(key, WILD_CARD_SUFFIX_FOR_LIST, false, 2, (Object) null)) {
                    if (value instanceof Map) {
                        INSTANCE.handleWildcardMerge(map, key, (Map) value, overwrite);
                    }
                } else {
                    map.put(key, value);
                }
            }
        }
        return map;
    }

    private final void handleWildcardMerge(HashMap<String, Object> targetMap, String wildcardKey, Map<?, ?> data, boolean overwrite) {
        String strDropLast = StringsKt.dropLast(wildcardKey, 3);
        Object obj = targetMap.get(strDropLast);
        if (obj instanceof Collection) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                Map<?, ?> map = obj2 instanceof Map ? (Map) obj2 : null;
                if (map != null) {
                    arrayList.add(INSTANCE.mergeWildcardMaps(data, map, overwrite));
                } else {
                    arrayList.add(obj2);
                }
            }
            targetMap.put(strDropLast, arrayList);
        }
    }
}
