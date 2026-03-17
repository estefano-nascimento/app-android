package br.com.xpinc.stock.dynamic.presentation.adapter;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DynamicAdapter_Factory implements Factory<DynamicAdapter> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static final DynamicAdapter_Factory IsEnabledMessage = new DynamicAdapter_Factory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        DynamicAdapter dynamicAdapterIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return dynamicAdapterIsEnabledMessage;
    }

    static {
        int i = FlutterError + 83;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static DynamicAdapter IsEnabledMessage() {
        int i = 2 % 2;
        DynamicAdapter dynamicAdapter = new DynamicAdapter();
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return dynamicAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DynamicAdapter_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        DynamicAdapter_Factory dynamicAdapter_Factory = IsEnabledMessage;
        int i4 = i3 + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dynamicAdapter_Factory;
    }
}
