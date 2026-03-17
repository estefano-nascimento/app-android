package androidx.camera.core.internal;

import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ReadableConfig;

/* JADX INFO: loaded from: classes2.dex */
public interface UseCaseEventConfig extends ReadableConfig {
    public static final Config.Option<UseCase.EventCallback> Messages_gKt = Config.Option.IsEnabledMessageCompanion("camerax.core.useCaseEventCallback", UseCase.EventCallback.class);

    public interface Builder<B> {
    }

    UseCase.EventCallback ToggleMessageCompanion();

    /* JADX INFO: renamed from: androidx.camera.core.internal.UseCaseEventConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static UseCase.EventCallback IsEnabledMessage(UseCaseEventConfig useCaseEventConfig, UseCase.EventCallback eventCallback) {
            return (UseCase.EventCallback) useCaseEventConfig.IsEnabledMessageCompanion(UseCaseEventConfig.Messages_gKt, (Object) null);
        }
    }
}
