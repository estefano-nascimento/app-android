package br.com.xpinc.mobile.commons.rasp.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.rasp.domain.RaspDetection;
import br.com.xpinc.mobile.commons.rasp.domain.RaspDetectionImpl;
import br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity;
import br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/di/RaspBlockModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetectionImpl;", "p0", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetection;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetectionImpl;)Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetection;", "Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockActivity;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockActivity;", "RaspBlockViewModelModule"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RaspBlockModule {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/di/RaspBlockModule$RaspBlockViewModelModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static abstract class RaspBlockViewModelModule {
        @ViewModelKey
        @Binds
        @IntoMap
        public abstract ViewModel IsEnabledMessageCompanion(RaspBlockViewModel p0);
    }

    @Binds
    public abstract RaspDetection ColorUtilsCompanion(RaspDetectionImpl p0);

    @ContributesAndroidInjector
    public abstract RaspBlockActivity IsEnabledMessage();
}
