package br.com.xpinc.finance.transference.scheduled_list.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceScheduledListUIModel_Factory implements Factory<TransferenceScheduledListUIModel> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final TransferenceScheduledListUIModel_Factory IsEnabledMessage = new TransferenceScheduledListUIModel_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    static {
        int i = FlutterError + 85;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static TransferenceScheduledListUIModel FlutterError() {
        int i = 2 % 2;
        TransferenceScheduledListUIModel transferenceScheduledListUIModel = new TransferenceScheduledListUIModel();
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceScheduledListUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TransferenceScheduledListUIModel_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        TransferenceScheduledListUIModel_Factory transferenceScheduledListUIModel_Factory = IsEnabledMessage;
        int i4 = i2 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceScheduledListUIModel_Factory;
        }
        throw null;
    }
}
