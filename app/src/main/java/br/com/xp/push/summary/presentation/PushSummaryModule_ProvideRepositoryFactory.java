package br.com.xp.push.summary.presentation;

import android.content.Context;
import br.com.xp.push.summary.data.service.PushSummaryService;
import br.com.xp.push.summary.domain.PushSummaryContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushSummaryModule_ProvideRepositoryFactory implements Factory<PushSummaryContract.IRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Moshi> ColorUtils;
    private final Provider<PushSummaryService> FlutterError;
    private final Provider<Context> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        PushSummaryContract.IRepository iRepositoryFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iRepositoryFlutterError;
    }

    private PushSummaryContract.IRepository FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryContract.IRepository iRepositoryFlutterError = FlutterError(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryFlutterError;
    }

    public static PushSummaryContract.IRepository FlutterError(PushSummaryService pushSummaryService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryContract.IRepository iRepository = (PushSummaryContract.IRepository) Preconditions.IsEnabledMessage(PushSummaryModule.ColorUtilsCompanion(pushSummaryService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepository;
    }
}
