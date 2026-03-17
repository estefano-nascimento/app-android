package androidx.view.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/NavArgs;", "Args", "Landroid/os/Bundle;", "ColorUtils", "()Landroid/os/Bundle;"}, k = 3, mv = {1, 6, 0}, xi = 176)
public final class FragmentNavArgsLazyKt$navArgs$1 extends Lambda implements Function0<Bundle> {
    final /* synthetic */ Fragment $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final Bundle invoke() {
        Bundle arguments = this.$IsEnabledMessage.getArguments();
        if (arguments != null) {
            return arguments;
        }
        StringBuilder sb = new StringBuilder("Fragment ");
        sb.append(this.$IsEnabledMessage);
        sb.append(" has null arguments");
        throw new IllegalStateException(sb.toString());
    }
}
