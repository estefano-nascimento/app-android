package br.com.xpinc.widgets.shared.binding;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/shared/binding/BindingAdapters;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public static final BindingAdapters INSTANCE = new BindingAdapters();

    private BindingAdapters() {
    }

    static {
        int i = ColorUtils + 101;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
