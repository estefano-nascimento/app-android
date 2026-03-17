package br.com.xp.dynamic.presentation.adapter;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class DynamicAdapter_Factory implements Factory<DynamicAdapter> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final DynamicAdapter_Factory INSTANCE = new DynamicAdapter_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DynamicAdapter dynamicAdapter = get();
        int i4 = IsEnabledMessage + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return dynamicAdapter;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // javax.inject.Provider
    public final DynamicAdapter get() {
        int i = 2 % 2;
        DynamicAdapter dynamicAdapter = new DynamicAdapter();
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return dynamicAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DynamicAdapter newInstance() {
        int i = 2 % 2;
        DynamicAdapter dynamicAdapter = new DynamicAdapter();
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return dynamicAdapter;
    }

    public static DynamicAdapter_Factory create() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        DynamicAdapter_Factory dynamicAdapter_Factory = INSTANCE;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return dynamicAdapter_Factory;
    }
}
