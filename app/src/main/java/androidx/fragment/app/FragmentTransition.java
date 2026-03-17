package androidx.fragment.app;

import android.view.View;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0012J%\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\u0006\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u000f\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0016\u001a\u0004\u0018\u00010\n*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0018J3\u0010\u000f\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0019R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b"}, d2 = {"Landroidx/fragment/app/FragmentTransition;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "p0", "p1", "", "p2", "Landroidx/collection/ArrayMap;", "", "Landroid/view/View;", "p3", "p4", "", "FlutterError", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;ZLandroidx/collection/ArrayMap;)V", "Landroidx/fragment/app/FragmentTransitionImpl;", "()Landroidx/fragment/app/FragmentTransitionImpl;", "", "", "(Ljava/util/List;I)V", "IsEnabledMessageCompanion", "()Z", "(Landroidx/collection/ArrayMap;Ljava/lang/String;)Ljava/lang/String;", "(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V", "IsEnabledMessage", "Landroidx/fragment/app/FragmentTransitionImpl;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FragmentTransition {
    public static final FragmentTransition INSTANCE = new FragmentTransition();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public static final FragmentTransitionImpl IsEnabledMessageCompanion = new FragmentTransitionCompat21();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public static final FragmentTransitionImpl FlutterError = FlutterError();

    private FragmentTransition() {
    }

    private static FragmentTransitionImpl FlutterError() {
        try {
            Class<?> cls = Class.forName("androidx.transition.FragmentTransitionSupport");
            Intrinsics.checkNotNull(cls, "");
            return (FragmentTransitionImpl) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    public static final String IsEnabledMessageCompanion(ArrayMap<String, String> arrayMap, String str) {
        Intrinsics.checkNotNullParameter(arrayMap, "");
        Intrinsics.checkNotNullParameter(str, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : arrayMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return (String) CollectionsKt.firstOrNull((List) arrayList);
    }

    @JvmStatic
    public static final void FlutterError(ArrayMap<String, String> arrayMap, ArrayMap<String, View> arrayMap2) {
        Intrinsics.checkNotNullParameter(arrayMap, "");
        Intrinsics.checkNotNullParameter(arrayMap2, "");
        for (int size = arrayMap.getSize() - 1; size >= 0; size--) {
            if (!arrayMap2.containsKey(arrayMap.valueAt(size))) {
                arrayMap.removeAt(size);
            }
        }
    }

    @JvmStatic
    public static final void FlutterError(Fragment fragment, Fragment fragment2, boolean z, ArrayMap<String, View> arrayMap) {
        SharedElementCallback enterTransitionCallback;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(fragment2, "");
        Intrinsics.checkNotNullParameter(arrayMap, "");
        if (z) {
            enterTransitionCallback = fragment2.getEnterTransitionCallback();
        } else {
            enterTransitionCallback = fragment.getEnterTransitionCallback();
        }
        if (enterTransitionCallback != null) {
            ArrayMap<String, View> arrayMap2 = arrayMap;
            ArrayList arrayList = new ArrayList(arrayMap2.size());
            Iterator<Map.Entry<String, View>> it = arrayMap2.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            ArrayList arrayList2 = new ArrayList(arrayMap2.size());
            Iterator<Map.Entry<String, View>> it2 = arrayMap2.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().getKey());
            }
        }
    }

    @JvmStatic
    public static final void FlutterError(List<? extends View> p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(p1);
        }
    }

    @JvmStatic
    public static final boolean IsEnabledMessageCompanion() {
        return (IsEnabledMessageCompanion == null && FlutterError == null) ? false : true;
    }
}
