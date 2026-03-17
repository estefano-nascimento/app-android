package androidx.compose.runtime.saveable;

import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003BG\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR \u0010\u0017\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0016\u0010!\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableHolder;", "T", "Landroidx/compose/runtime/saveable/SaverScope;", "Landroidx/compose/runtime/RememberObserver;", "Landroidx/compose/runtime/saveable/Saver;", "", "p0", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "p1", "", "p2", "p3", "", "p4", "<init>", "(Landroidx/compose/runtime/saveable/Saver;Landroidx/compose/runtime/saveable/SaveableStateRegistry;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V", "", "FlutterError", "(Ljava/lang/Object;)Z", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "[Ljava/lang/Object;", "Ljava/lang/String;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "Landroidx/compose/runtime/saveable/Saver;", "ToggleMessage", "Ljava/lang/Object;", "WakelockPlusApiCompanion", "Lkotlin/Function0;", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SaveableHolder<T> implements SaverScope, RememberObserver {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Object[] IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    SaveableStateRegistry IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Saver<T, Object> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    SaveableStateRegistry.Entry ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    T WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function0<Object> ToggleMessage = new Function0<Object>(this) { // from class: androidx.compose.runtime.saveable.SaveableHolder$valueProvider$1
        final /* synthetic */ SaveableHolder<T> ColorUtils;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Saver saver = this.ColorUtils.ColorUtils;
            SaveableHolder<T> saveableHolder = this.ColorUtils;
            SaveableHolder<T> saveableHolder2 = saveableHolder;
            Object obj = saveableHolder.WakelockPlusApiCompanion;
            if (obj != null) {
                return saver.ColorUtils(saveableHolder2, obj);
            }
            throw new IllegalArgumentException("Value should be initialized".toString());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.ColorUtils = this;
        }
    };

    public SaveableHolder(Saver<T, Object> saver, SaveableStateRegistry saveableStateRegistry, String str, T t, Object[] objArr) {
        this.ColorUtils = saver;
        this.IsEnabledMessageCompanion = saveableStateRegistry;
        this.FlutterError = str;
        this.WakelockPlusApiCompanion = t;
        this.IsEnabledMessage = objArr;
    }

    final void ColorUtils() {
        SaveableStateRegistry saveableStateRegistry = this.IsEnabledMessageCompanion;
        if (this.ColorUtilsCompanion != null) {
            StringBuilder sb = new StringBuilder("entry(");
            sb.append(this.ColorUtilsCompanion);
            sb.append(") is not null");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (saveableStateRegistry != null) {
            RememberSaveableKt.IsEnabledMessage(saveableStateRegistry, this.ToggleMessage.invoke());
            this.ColorUtilsCompanion = saveableStateRegistry.ColorUtilsCompanion(this.FlutterError, this.ToggleMessage);
        }
    }

    @Override // androidx.compose.runtime.saveable.SaverScope
    public final boolean FlutterError(Object p0) {
        SaveableStateRegistry saveableStateRegistry = this.IsEnabledMessageCompanion;
        return saveableStateRegistry == null || saveableStateRegistry.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessage() {
        ColorUtils();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessageCompanion() {
        SaveableStateRegistry.Entry entry = this.ColorUtilsCompanion;
        if (entry != null) {
            entry.ColorUtils();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void ColorUtilsCompanion() {
        SaveableStateRegistry.Entry entry = this.ColorUtilsCompanion;
        if (entry != null) {
            entry.ColorUtils();
        }
    }
}
