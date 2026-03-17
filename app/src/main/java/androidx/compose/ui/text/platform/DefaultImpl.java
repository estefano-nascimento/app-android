package androidx.compose.ui.text.platform;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.emoji2.text.EmojiCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\n"}, d2 = {"Landroidx/compose/ui/text/platform/DefaultImpl;", "Landroidx/compose/ui/text/platform/EmojiCompatStatusDelegate;", "<init>", "()V", "Landroidx/compose/runtime/State;", "", "IsEnabledMessage", "()Landroidx/compose/runtime/State;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/State;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultImpl implements EmojiCompatStatusDelegate {
    private State<Boolean> IsEnabledMessage;

    public DefaultImpl() {
        this.IsEnabledMessage = EmojiCompat.IsEnabledMessage() ? IsEnabledMessage() : null;
    }

    @Override // androidx.compose.ui.text.platform.EmojiCompatStatusDelegate
    public final State<Boolean> ColorUtilsCompanion() {
        State<Boolean> state = this.IsEnabledMessage;
        if (state != null) {
            Intrinsics.checkNotNull(state);
            return state;
        }
        if (EmojiCompat.IsEnabledMessage()) {
            State<Boolean> stateIsEnabledMessage = IsEnabledMessage();
            this.IsEnabledMessage = stateIsEnabledMessage;
            Intrinsics.checkNotNull(stateIsEnabledMessage);
            return stateIsEnabledMessage;
        }
        return EmojiCompatStatus_androidKt.FlutterError;
    }

    private final State<Boolean> IsEnabledMessage() {
        EmojiCompat emojiCompatIsEnabledMessageCompanion = EmojiCompat.IsEnabledMessageCompanion();
        if (emojiCompatIsEnabledMessageCompanion.ColorUtils() != 1) {
            final MutableState mutableStateIsEnabledMessageCompanion$default = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
            emojiCompatIsEnabledMessageCompanion.ColorUtils(new EmojiCompat.InitCallback() { // from class: androidx.compose.ui.text.platform.DefaultImpl$getFontLoadState$initCallback$1
                @Override // androidx.emoji2.text.EmojiCompat.InitCallback
                public final void onInitialized() {
                    mutableStateIsEnabledMessageCompanion$default.IsEnabledMessage(Boolean.TRUE);
                    this.IsEnabledMessage = new ImmutableBool(true);
                }

                @Override // androidx.emoji2.text.EmojiCompat.InitCallback
                public final void onFailed(Throwable p0) {
                    this.IsEnabledMessage = EmojiCompatStatus_androidKt.FlutterError;
                }
            });
            return mutableStateIsEnabledMessageCompanion$default;
        }
        return new ImmutableBool(true);
    }
}
