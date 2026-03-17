package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateHolder;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/saveable/SaveableStateHolder;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SaveableStateHolderKt {
    public static final SaveableStateHolder ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(15454635);
        SaveableStateHolderImpl.Companion companion = SaveableStateHolderImpl.INSTANCE;
        SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) RememberSaveableKt.ColorUtilsCompanion(new Object[0], SaveableStateHolderImpl.Companion.ColorUtilsCompanion(), null, new Function0<SaveableStateHolderImpl>() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderKt$rememberSaveableStateHolder$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final SaveableStateHolderImpl invoke() {
                return new SaveableStateHolderImpl(null, 1, null);
            }
        }, composer, 4);
        saveableStateHolderImpl.IsEnabledMessageCompanion = (SaveableStateRegistry) composer.IsEnabledMessage((CompositionLocal) SaveableStateRegistryKt.ColorUtilsCompanion());
        composer.Messages_gKt();
        return saveableStateHolderImpl;
    }
}
