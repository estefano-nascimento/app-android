package br.com.xpinc.credit.component.adapter;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/component/adapter/BindingAdapters;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtilsCompanion = 0;
    public static final BindingAdapters INSTANCE = new BindingAdapters();
    private static int IsEnabledMessage = 1;

    private BindingAdapters() {
    }

    static {
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
