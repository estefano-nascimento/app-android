package androidx.compose.ui.platform;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import androidx.compose.ui.R;
import androidx.view.SavedStateRegistry;
import androidx.view.SavedStateRegistryOwner;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\"\"\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010"}, d2 = {"Landroid/view/View;", "p0", "Landroidx/savedstate/SavedStateRegistryOwner;", "p1", "Landroidx/compose/ui/platform/DisposableSaveableStateRegistry;", "ColorUtils", "(Landroid/view/View;Landroidx/savedstate/SavedStateRegistryOwner;)Landroidx/compose/ui/platform/DisposableSaveableStateRegistry;", "", "FlutterError", "(Ljava/lang/String;Landroidx/savedstate/SavedStateRegistryOwner;)Landroidx/compose/ui/platform/DisposableSaveableStateRegistry;", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Z", "", "Ljava/lang/Class;", "[Ljava/lang/Class;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DisposableSaveableStateRegistry_androidKt {
    private static final Class<? extends Object>[] ColorUtils = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final DisposableSaveableStateRegistry ColorUtils(View view, SavedStateRegistryOwner savedStateRegistryOwner) {
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "");
        View view2 = (View) parent;
        Object tag = view2.getTag(R.id.IPostMessageServiceDefault);
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view2.getId());
        }
        return FlutterError(strValueOf, savedStateRegistryOwner);
    }

    private static DisposableSaveableStateRegistry FlutterError(String str, SavedStateRegistryOwner savedStateRegistryOwner) {
        LinkedHashMap linkedHashMap;
        final boolean z;
        StringBuilder sb = new StringBuilder("SaveableStateRegistry:");
        sb.append(str);
        final String string = sb.toString();
        final SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
        Bundle bundleColorUtilsCompanion = savedStateRegistry.ColorUtilsCompanion(string);
        if (bundleColorUtilsCompanion != null) {
            linkedHashMap = new LinkedHashMap();
            for (String str2 : bundleColorUtilsCompanion.keySet()) {
                ArrayList parcelableArrayList = bundleColorUtilsCompanion.getParcelableArrayList(str2);
                Intrinsics.checkNotNull(parcelableArrayList, "");
                linkedHashMap.put(str2, parcelableArrayList);
            }
        } else {
            linkedHashMap = null;
        }
        final SaveableStateRegistry saveableStateRegistryColorUtils = SaveableStateRegistryKt.ColorUtils(linkedHashMap, new Function1<Object, Boolean>() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(DisposableSaveableStateRegistry_androidKt.IsEnabledMessageCompanion(obj));
            }
        });
        try {
            savedStateRegistry.IsEnabledMessageCompanion(string, new SavedStateRegistry.SavedStateProvider() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0
                @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
                public final Bundle saveState() {
                    return DisposableSaveableStateRegistry_androidKt.ColorUtils(saveableStateRegistryColorUtils);
                }
            });
            z = true;
        } catch (IllegalArgumentException unused) {
            z = false;
        }
        return new DisposableSaveableStateRegistry(saveableStateRegistryColorUtils, new Function0<Unit>() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                if (z) {
                    SavedStateRegistry savedStateRegistry2 = savedStateRegistry;
                    String str3 = string;
                    Intrinsics.checkNotNullParameter(str3, "");
                    savedStateRegistry2.IsEnabledMessageCompanion.ColorUtils(str3);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
    }

    public static final boolean IsEnabledMessageCompanion(Object obj) {
        if (obj instanceof SnapshotMutableState) {
            SnapshotMutableState snapshotMutableState = (SnapshotMutableState) obj;
            if (snapshotMutableState.getPolicy() != SnapshotStateKt.IsEnabledMessageCompanion() && snapshotMutableState.getPolicy() != SnapshotStateKt.WakelockPlusApiCompanion() && snapshotMutableState.getPolicy() != SnapshotStateKt.ColorUtils()) {
                return false;
            }
            T tIsEnabledMessage = snapshotMutableState.getIsEnabledMessage();
            if (tIsEnabledMessage != 0) {
                return IsEnabledMessageCompanion(tIsEnabledMessage);
            }
            return true;
        }
        if ((obj instanceof Function) && (obj instanceof Serializable)) {
            return false;
        }
        for (Class<? extends Object> cls : ColorUtils) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ Bundle ColorUtils(SaveableStateRegistry saveableStateRegistry) {
        Map<String, List<Object>> mapIsEnabledMessageCompanion = saveableStateRegistry.IsEnabledMessageCompanion();
        Bundle bundle = new Bundle();
        for (Map.Entry<String, List<Object>> entry : mapIsEnabledMessageCompanion.entrySet()) {
            String key = entry.getKey();
            List<Object> value = entry.getValue();
            bundle.putParcelableArrayList(key, value instanceof ArrayList ? (ArrayList) value : new ArrayList<>(value));
        }
        return bundle;
    }
}
