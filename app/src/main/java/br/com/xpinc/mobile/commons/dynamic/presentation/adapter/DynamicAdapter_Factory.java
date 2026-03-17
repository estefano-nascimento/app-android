package br.com.xpinc.mobile.commons.dynamic.presentation.adapter;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class DynamicAdapter_Factory implements Factory<DynamicAdapter> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final DynamicAdapter_Factory FlutterError = new DynamicAdapter_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DynamicAdapter dynamicAdapterIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 10 / 0;
        }
        return dynamicAdapterIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static DynamicAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DynamicAdapter dynamicAdapter = new DynamicAdapter();
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return dynamicAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
