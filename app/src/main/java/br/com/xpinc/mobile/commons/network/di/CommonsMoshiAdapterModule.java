package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsMoshiAdapters;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/di/CommonsMoshiAdapterModule;", "", "<init>", "()V", "Lcom/squareup/moshi/JsonAdapter$Factory;", "IsEnabledMessage", "()Lcom/squareup/moshi/JsonAdapter$Factory;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsMoshiAdapterModule {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Provides
    @IntoSet
    @Singleton
    @CommonsMoshiAdapters
    public final JsonAdapter.Factory IsEnabledMessage() {
        int i = 2 % 2;
        KotlinJsonAdapterFactory kotlinJsonAdapterFactory = new KotlinJsonAdapterFactory();
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return kotlinJsonAdapterFactory;
        }
        throw null;
    }
}
