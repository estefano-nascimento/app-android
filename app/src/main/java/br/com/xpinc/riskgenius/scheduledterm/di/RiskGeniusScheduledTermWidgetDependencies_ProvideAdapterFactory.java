package br.com.xpinc.riskgenius.scheduledterm.di;

import br.com.xpinc.riskgenius.simulate.domain.model.TextContent;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RiskGeniusScheduledTermWidgetDependencies_ProvideAdapterFactory implements Factory<JsonAdapter<TextContent>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter<TextContent> jsonAdapterIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return jsonAdapterIsEnabledMessageCompanion;
        }
        throw null;
    }

    private RiskGeniusScheduledTermWidgetDependencies_ProvideAdapterFactory(Provider<Moshi> provider) {
        this.IsEnabledMessage = provider;
    }

    private JsonAdapter<TextContent> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter<TextContent> jsonAdapterIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return jsonAdapterIsEnabledMessage;
    }

    public static RiskGeniusScheduledTermWidgetDependencies_ProvideAdapterFactory FlutterError(Provider<Moshi> provider) {
        int i = 2 % 2;
        RiskGeniusScheduledTermWidgetDependencies_ProvideAdapterFactory riskGeniusScheduledTermWidgetDependencies_ProvideAdapterFactory = new RiskGeniusScheduledTermWidgetDependencies_ProvideAdapterFactory(provider);
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusScheduledTermWidgetDependencies_ProvideAdapterFactory;
    }

    private static JsonAdapter<TextContent> IsEnabledMessage(Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter<TextContent> jsonAdapter = (JsonAdapter) Preconditions.IsEnabledMessage(RiskGeniusScheduledTermWidgetDependencies.ColorUtils(moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return jsonAdapter;
    }
}
