package br.com.xp.productoperations.redemption.data;

import android.content.Context;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowRepositoryMock_Factory implements Factory<RedemptionFlowRepositoryMock> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Context> ColorUtils;
    private final Provider<Moshi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        RedemptionFlowRepositoryMock redemptionFlowRepositoryMockFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 90 / 0;
        }
        return redemptionFlowRepositoryMockFlutterError;
    }

    private RedemptionFlowRepositoryMock FlutterError() {
        int i = 2 % 2;
        RedemptionFlowRepositoryMock redemptionFlowRepositoryMock = new RedemptionFlowRepositoryMock(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return redemptionFlowRepositoryMock;
    }
}
