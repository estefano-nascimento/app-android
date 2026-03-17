package br.com.xpinc.mobile.commons.base;

import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseMvvmDialogFragment_MembersInjector implements MembersInjector<BaseMvvmDialogFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static void IsEnabledMessage(BaseMvvmDialogFragment baseMvvmDialogFragment, DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        baseMvvmDialogFragment.factory = daggerViewModelFactory;
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
    }
}
