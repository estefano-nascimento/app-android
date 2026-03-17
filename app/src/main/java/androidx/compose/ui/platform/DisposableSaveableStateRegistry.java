package androidx.compose.ui.platform;

import androidx.compose.runtime.saveable.SaveableStateRegistry;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0002\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00100\u000fH\u0096\u0001¢\u0006\u0004\b\n\u0010\u0011J(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\f2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015"}, d2 = {"Landroidx/compose/ui/platform/DisposableSaveableStateRegistry;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "p0", "Lkotlin/Function0;", "", "p1", "<init>", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;Lkotlin/jvm/functions/Function0;)V", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Z", "", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/Object;", "", "", "()Ljava/util/Map;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "ColorUtilsCompanion", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DisposableSaveableStateRegistry implements SaveableStateRegistry {
    private final /* synthetic */ SaveableStateRegistry ColorUtils;
    final Function0<Unit> IsEnabledMessageCompanion;

    public DisposableSaveableStateRegistry(SaveableStateRegistry saveableStateRegistry, Function0<Unit> function0) {
        this.IsEnabledMessageCompanion = function0;
        this.ColorUtils = saveableStateRegistry;
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final SaveableStateRegistry.Entry ColorUtilsCompanion(String p0, Function0<? extends Object> p1) {
        return this.ColorUtils.ColorUtilsCompanion(p0, p1);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Map<String, List<Object>> IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Object ColorUtils(String p0) {
        return this.ColorUtils.ColorUtils(p0);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final boolean IsEnabledMessageCompanion(Object p0) {
        return this.ColorUtils.IsEnabledMessageCompanion(p0);
    }
}
