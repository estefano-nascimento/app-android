package br.com.xp.push.approvals.data;

import android.content.Context;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ApprovalsRepositoryMock_Factory implements Factory<ApprovalsRepositoryMock> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Context> FlutterError;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsRepositoryMock approvalsRepositoryMockColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return approvalsRepositoryMockColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ApprovalsRepositoryMock ColorUtils() {
        int i = 2 % 2;
        ApprovalsRepositoryMock approvalsRepositoryMock = new ApprovalsRepositoryMock(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return approvalsRepositoryMock;
    }
}
