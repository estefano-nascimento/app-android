package br.com.xpinc.preferencecenter.di;

import br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity;
import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/preferencecenter/di/PreferenceCenterModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesActivity;", "FlutterError", "()Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesActivity;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsActivity;", "ColorUtils", "()Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsActivity;", "Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PreferenceCenterModuleBuilder {
    @ContributesAndroidInjector
    public abstract PreferenceCenterChannelsActivity ColorUtils();

    @ContributesAndroidInjector
    public abstract PreferenceCenterInformationActivity ColorUtilsCompanion();

    @ContributesAndroidInjector
    public abstract PreferenceCenterCategoriesActivity FlutterError();
}
