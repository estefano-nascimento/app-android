package br.com.xp.push.summary.data;

import android.content.Context;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSummaryRepositoryMock_Factory implements Factory<PushSummaryRepositoryMock> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<Moshi> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryRepositoryMock pushSummaryRepositoryMockColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pushSummaryRepositoryMockColorUtilsCompanion;
    }

    private PushSummaryRepositoryMock ColorUtilsCompanion() {
        int i = 2 % 2;
        PushSummaryRepositoryMock pushSummaryRepositoryMock = new PushSummaryRepositoryMock(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pushSummaryRepositoryMock;
    }
}
