package br.com.xpinc.riskgenius.scheduledterm.di;

import br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies;
import br.com.xpinc.riskgenius.simulate.domain.model.TextContent;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusScheduledTermWidgetDependencies_Companion_ProvideAdapterFactory implements Factory<JsonAdapter<TextContent>> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final RiskGeniusScheduledTermWidgetDependencies.Companion FlutterError;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter<TextContent> jsonAdapterIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return jsonAdapterIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private JsonAdapter<TextContent> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        JsonAdapter<TextContent> jsonAdapterColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessage.get());
        int i3 = ColorUtils + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 56 / 0;
        }
        return jsonAdapterColorUtilsCompanion;
    }

    private static JsonAdapter<TextContent> ColorUtilsCompanion(RiskGeniusScheduledTermWidgetDependencies.Companion companion, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter<TextContent> jsonAdapter = (JsonAdapter) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return jsonAdapter;
    }
}
