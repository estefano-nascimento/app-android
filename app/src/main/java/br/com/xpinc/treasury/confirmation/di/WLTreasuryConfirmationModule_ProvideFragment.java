package br.com.xpinc.treasury.confirmation.di;

import android.content.Context;
import android.media.AudioManager;
import br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class WLTreasuryConfirmationModule_ProvideFragment {
    public static int ColorUtilsCompanion;
    public static int IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes9.dex */
    @Subcomponent
    public interface TreasuryConfirmationFragmentSubcomponent extends AndroidInjector<TreasuryConfirmationFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TreasuryConfirmationFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(TreasuryConfirmationFragmentSubcomponent.Factory factory);

    private WLTreasuryConfirmationModule_ProvideFragment() {
    }

    public static int IsEnabledMessage() {
        int i = ColorUtilsCompanion;
        int i2 = i % 7454820;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int streamMaxVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamMaxVolume(3);
        IsEnabledMessageCompanion = streamMaxVolume;
        return streamMaxVolume;
    }
}
