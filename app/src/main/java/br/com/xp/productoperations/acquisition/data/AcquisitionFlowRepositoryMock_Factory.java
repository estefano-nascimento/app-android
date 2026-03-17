package br.com.xp.productoperations.acquisition.data;

import android.content.Context;
import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowRepositoryMock_Factory implements Factory<AcquisitionFlowRepositoryMock> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Moshi> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<AcquisitionFlowService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowRepositoryMock acquisitionFlowRepositoryMockFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionFlowRepositoryMockFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionFlowRepositoryMock FlutterError() {
        int i = 2 % 2;
        AcquisitionFlowRepositoryMock acquisitionFlowRepositoryMock = new AcquisitionFlowRepositoryMock(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowRepositoryMock;
    }
}
