package br.com.xpinc.mobile.commons.base;

import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseMvvmFragment_MembersInjector implements MembersInjector<BaseMvvmFragment> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static void ColorUtils(BaseMvvmFragment baseMvvmFragment, DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        baseMvvmFragment.factory = daggerViewModelFactory;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        int i5 = ColorUtils + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
    }
}
